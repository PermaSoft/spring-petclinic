/*
 * Copyright 2012-2025 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.springframework.samples.petclinic.owner;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import jakarta.validation.Valid;

import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Web controller for {@link Owner} management operations.
 * <p>
 * Handles all HTTP requests related to creating, searching, viewing, and updating
 * pet owners. This is the primary entry point for customer management in the clinic.
 * </p>
 *
 * <h2>Endpoints</h2>
 * <ul>
 *   <li>{@code GET /owners/new} - Display owner creation form</li>
 *   <li>{@code POST /owners/new} - Process owner creation (UC-OWN-01)</li>
 *   <li>{@code GET /owners/find} - Display owner search form</li>
 *   <li>{@code GET /owners} - Search owners by last name (UC-OWN-02)</li>
 *   <li>{@code GET /owners/{id}} - View owner details with pets (UC-OWN-04)</li>
 *   <li>{@code GET /owners/{id}/edit} - Display owner edit form</li>
 *   <li>{@code POST /owners/{id}/edit} - Process owner update (UC-OWN-03)</li>
 * </ul>
 *
 * <h2>Security</h2>
 * Uses {@link WebDataBinder} to prevent ID tampering via form submission.
 *
 * @author Juergen Hoeller
 * @author Ken Krebs
 * @author Arjen Poutsma
 * @author Michael Isvy
 * @author Wick Dynex
 * @see Owner
 * @see OwnerRepository
 */
@Controller
class OwnerController {

	private static final String VIEWS_OWNER_CREATE_OR_UPDATE_FORM = "owners/createOrUpdateOwnerForm";

	private final OwnerRepository owners;

	public OwnerController(OwnerRepository owners) {
		this.owners = owners;
	}

	/**
	 * Configures data binding to prevent malicious ID injection.
	 * <p>
	 * The 'id' field is disallowed to prevent attackers from overwriting
	 * other owners' data by manipulating form hidden fields.
	 * </p>
	 * @see <a href="https://owasp.org/www-project-web-security-testing-guide/">OWASP - Mass Assignment</a>
	 */
	@InitBinder
	public void setAllowedFields(WebDataBinder dataBinder) {
		dataBinder.setDisallowedFields("id");
	}

	/**
	 * Loads the owner for requests that include {ownerId} in the path.
	 * <p>
	 * Spring MVC calls this before handler methods to pre-populate the model.
	 * Returns a new Owner for creation forms (no ID), or fetches existing owner.
	 * </p>
	 * @param ownerId path variable, null for creation forms
	 * @return Owner instance (new or from database)
	 * @throws IllegalArgumentException if ownerId provided but not found
	 */
	@ModelAttribute("owner")
	public Owner findOwner(@PathVariable(name = "ownerId", required = false) Integer ownerId) {
		return ownerId == null ? new Owner()
				: this.owners.findById(ownerId)
					.orElseThrow(() -> new IllegalArgumentException("Owner not found with id: " + ownerId
							+ ". Please ensure the ID is correct " + "and the owner exists in the database."));
	}

	/**
	 * Displays the owner creation form.
	 * @return view name for the creation form
	 */
	@GetMapping("/owners/new")
	public String initCreationForm() {
		return VIEWS_OWNER_CREATE_OR_UPDATE_FORM;
	}

	/**
	 * Processes owner registration (UC-OWN-01).
	 * <p>
	 * Validates owner data against business rules (BR-OWN-01, BR-OWN-02) via
	 * Bean Validation annotations on {@link Owner}. On success, persists the
	 * owner and redirects to their detail page.
	 * </p>
	 * @param owner populated from form submission
	 * @param result validation errors
	 * @param redirectAttributes flash messages for success/error feedback
	 * @return redirect to owner details or back to form on error
	 */
	@PostMapping("/owners/new")
	public String processCreationForm(@Valid Owner owner, BindingResult result, RedirectAttributes redirectAttributes) {
		if (result.hasErrors()) {
			redirectAttributes.addFlashAttribute("error", "There was an error in creating the owner.");
			return VIEWS_OWNER_CREATE_OR_UPDATE_FORM;
		}

		this.owners.save(owner);
		redirectAttributes.addFlashAttribute("message", "New Owner Created");
		return "redirect:/owners/" + owner.getId();
	}

	/**
	 * Displays the owner search form.
	 * @return view name for the search form
	 */
	@GetMapping("/owners/find")
	public String initFindForm() {
		return "owners/findOwners";
	}

	/**
	 * Searches owners by last name prefix (UC-OWN-02).
	 * <p>
	 * Implements smart navigation:
	 * <ul>
	 *   <li>No matches: returns to search form with error message</li>
	 *   <li>Single match: redirects directly to owner details</li>
	 *   <li>Multiple matches: displays paginated list</li>
	 * </ul>
	 * Empty search returns all owners (useful for browsing).
	 * </p>
	 * @param page 1-based page number for pagination
	 * @param owner contains lastName search criteria from form
	 * @param result for adding validation errors
	 * @param model for pagination attributes
	 * @return view name or redirect based on result count
	 */
	@GetMapping("/owners")
	public String processFindForm(@RequestParam(defaultValue = "1") int page, Owner owner, BindingResult result,
			Model model) {
		// allow parameterless GET request for /owners to return all records
		String lastName = owner.getLastName();
		if (lastName == null) {
			lastName = ""; // empty string signifies broadest possible search
		}

		// find owners by last name
		Page<Owner> ownersResults = findPaginatedForOwnersLastName(page, lastName);
		if (ownersResults.isEmpty()) {
			// no owners found
			result.rejectValue("lastName", "notFound", "not found");
			return "owners/findOwners";
		}

		if (ownersResults.getTotalElements() == 1) {
			// 1 owner found
			owner = ownersResults.iterator().next();
			return "redirect:/owners/" + owner.getId();
		}

		// multiple owners found
		return addPaginationModel(page, model, ownersResults);
	}

	/**
	 * Adds pagination attributes to the model for the owners list view.
	 */
	private String addPaginationModel(int page, Model model, Page<Owner> paginated) {
		List<Owner> listOwners = paginated.getContent();
		model.addAttribute("currentPage", page);
		model.addAttribute("totalPages", paginated.getTotalPages());
		model.addAttribute("totalItems", paginated.getTotalElements());
		model.addAttribute("listOwners", listOwners);
		return "owners/ownersList";
	}

	/**
	 * Executes paginated search for owners by last name prefix.
	 * <p>
	 * Page size of 5 balances usability with performance.
	 * Case-insensitive prefix matching via repository query.
	 * </p>
	 */
	private Page<Owner> findPaginatedForOwnersLastName(int page, String lastname) {
		int pageSize = 5;
		Pageable pageable = PageRequest.of(page - 1, pageSize);
		return owners.findByLastNameStartingWith(lastname, pageable);
	}

	@GetMapping("/owners/{ownerId}/edit")
	public String initUpdateOwnerForm() {
		return VIEWS_OWNER_CREATE_OR_UPDATE_FORM;
	}

	@PostMapping("/owners/{ownerId}/edit")
	public String processUpdateOwnerForm(@Valid Owner owner, BindingResult result, @PathVariable("ownerId") int ownerId,
			RedirectAttributes redirectAttributes) {
		if (result.hasErrors()) {
			redirectAttributes.addFlashAttribute("error", "There was an error in updating the owner.");
			return VIEWS_OWNER_CREATE_OR_UPDATE_FORM;
		}

		if (!Objects.equals(owner.getId(), ownerId)) {
			result.rejectValue("id", "mismatch", "The owner ID in the form does not match the URL.");
			redirectAttributes.addFlashAttribute("error", "Owner ID mismatch. Please try again.");
			return "redirect:/owners/{ownerId}/edit";
		}

		owner.setId(ownerId);
		this.owners.save(owner);
		redirectAttributes.addFlashAttribute("message", "Owner Values Updated");
		return "redirect:/owners/{ownerId}";
	}

	/**
	 * Custom handler for displaying an owner.
	 * @param ownerId the ID of the owner to display
	 * @return a ModelMap with the model attributes for the view
	 */
	@GetMapping("/owners/{ownerId}")
	public ModelAndView showOwner(@PathVariable("ownerId") int ownerId) {
		ModelAndView mav = new ModelAndView("owners/ownerDetails");
		Optional<Owner> optionalOwner = this.owners.findById(ownerId);
		Owner owner = optionalOwner.orElseThrow(() -> new IllegalArgumentException(
				"Owner not found with id: " + ownerId + ". Please ensure the ID is correct "));
		mav.addObject(owner);
		return mav;
	}

}
