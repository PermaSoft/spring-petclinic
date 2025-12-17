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
package org.springframework.samples.petclinic.vet;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * Web controller for veterinarian directory operations.
 * <p>
 * Provides read-only access to the clinic's veterinarian roster.
 * Supports both HTML (paginated) and JSON (full list) representations.
 * </p>
 *
 * <h2>Endpoints</h2>
 * <ul>
 *   <li>{@code GET /vets.html} - Paginated HTML view (UC-VET-01)</li>
 *   <li>{@code GET /vets} - Full JSON list for API consumers (UC-VET-02)</li>
 * </ul>
 *
 * <h2>Performance</h2>
 * Vet data is cached at the repository layer (BR-VET-03).
 * @see VetRepository
 * @see org.springframework.samples.petclinic.system.CacheConfiguration
 *
 * @author Juergen Hoeller
 * @author Mark Fisher
 * @author Ken Krebs
 * @author Arjen Poutsma
 * @see Vet
 * @see Vets XML/JSON wrapper
 */
@Controller
class VetController {

	private final VetRepository vetRepository;

	public VetController(VetRepository vetRepository) {
		this.vetRepository = vetRepository;
	}

	/**
	 * Displays paginated HTML view of veterinarians (UC-VET-01).
	 * <p>
	 * Uses {@link Vets} wrapper for simpler XML marshalling compatibility.
	 * Page size is 5 vets per page for consistent UX with owner search.
	 * </p>
	 * @param page 1-based page number
	 * @param model view model for Thymeleaf
	 * @return view name
	 */
	@GetMapping("/vets.html")
	public String showVetList(@RequestParam(defaultValue = "1") int page, Model model) {
		// Here we are returning an object of type 'Vets' rather than a collection of Vet
		// objects so it is simpler for Object-Xml mapping
		Vets vets = new Vets();
		Page<Vet> paginated = findPaginated(page);
		vets.getVetList().addAll(paginated.toList());
		return addPaginationModel(page, paginated, model);
	}

	/**
	 * Adds pagination attributes to the model for the vets list view.
	 */
	private String addPaginationModel(int page, Page<Vet> paginated, Model model) {
		List<Vet> listVets = paginated.getContent();
		model.addAttribute("currentPage", page);
		model.addAttribute("totalPages", paginated.getTotalPages());
		model.addAttribute("totalItems", paginated.getTotalElements());
		model.addAttribute("listVets", listVets);
		return "vets/vetList";
	}

	/**
	 * Executes paginated query for vets.
	 * Page size matches owner listing for consistent UX.
	 */
	private Page<Vet> findPaginated(int page) {
		int pageSize = 5;
		Pageable pageable = PageRequest.of(page - 1, pageSize);
		return vetRepository.findAll(pageable);
	}

	/**
	 * REST endpoint returning all vets as JSON (UC-VET-02).
	 * <p>
	 * Uses {@link Vets} wrapper for simpler JSON serialization.
	 * Returns full list (no pagination) for API consumers who need complete data.
	 * </p>
	 * @return Vets wrapper containing all veterinarians
	 */
	@GetMapping({ "/vets" })
	public @ResponseBody Vets showResourcesVetList() {
		// Here we are returning an object of type 'Vets' rather than a collection of Vet
		// objects so it is simpler for JSon/Object mapping
		Vets vets = new Vets();
		vets.getVetList().addAll(this.vetRepository.findAll());
		return vets;
	}

}
