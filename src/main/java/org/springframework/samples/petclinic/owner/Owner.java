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

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.springframework.core.style.ToStringCreator;
import org.springframework.samples.petclinic.model.Person;
import org.springframework.util.Assert;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.NotBlank;

/**
 * Domain entity representing a pet owner - the primary customer of the clinic.
 * <p>
 * An owner is a person who brings pets to the clinic for veterinary care. Owners are the
 * main actors in the system, responsible for registering pets and scheduling visits.
 * </p>
 *
 * <h2>Business Rules</h2>
 * <ul>
 * <li><b>BR-OWN-01:</b> Telephone must be exactly 10 digits (no formatting)</li>
 * <li><b>BR-OWN-02:</b> Address and city are mandatory for contact purposes</li>
 * <li><b>BR-OWN-03:</b> Pet names must be unique within an owner's pets</li>
 * <li><b>BR-OWN-04:</b> Deleting an owner cascades to their pets and visits</li>
 * </ul>
 *
 * <h2>Use Cases</h2>
 * <ul>
 * <li><b>UC-OWN-01:</b> Register new owner -
 * {@link OwnerController#processCreationForm}</li>
 * <li><b>UC-OWN-02:</b> Search owners by last name -
 * {@link OwnerController#processFindForm}</li>
 * <li><b>UC-OWN-03:</b> Update owner contact info -
 * {@link OwnerController#processUpdateOwnerForm}</li>
 * <li><b>UC-OWN-04:</b> View owner with pets and visits -
 * {@link OwnerController#showOwner}</li>
 * </ul>
 *
 * @author Ken Krebs
 * @author Juergen Hoeller
 * @author Sam Brannen
 * @author Michael Isvy
 * @author Oliver Drotbohm
 * @author Wick Dynex
 * @see Pet
 * @see Visit
 */
@Entity
@Table(name = "owners")
public class Owner extends Person {

	/**
	 * Street address for correspondence and home visits.
	 * <p>
	 * <b>BR-OWN-02:</b> Mandatory field.
	 * </p>
	 */
	@Column(name = "address")
	@NotBlank
	private String address;

	/**
	 * City for geographical grouping and correspondence.
	 * <p>
	 * <b>BR-OWN-02:</b> Mandatory field.
	 * </p>
	 */
	@Column(name = "city")
	@NotBlank
	private String city;

	/**
	 * Contact telephone number.
	 * <p>
	 * <b>BR-OWN-01:</b> Must be exactly 10 digits without formatting (e.g., "6085551023"
	 * not "608-555-1023"). This simplifies validation and storage while allowing flexible
	 * display formatting.
	 * </p>
	 */
	@Column(name = "telephone")
	@NotBlank
	@Pattern(regexp = "\\d{10}", message = "{telephone.invalid}")
	private String telephone;

	/**
	 * Collection of pets belonging to this owner.
	 * <p>
	 * <b>BR-OWN-04:</b> Cascade ALL ensures pets are persisted/deleted with owner. EAGER
	 * fetch loads pets with owner to display on owner details page. Ordered
	 * alphabetically by name for consistent display.
	 * </p>
	 */
	@OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JoinColumn(name = "owner_id")
	@OrderBy("name")
	private final List<Pet> pets = new ArrayList<>();

	public String getAddress() {
		return this.address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getCity() {
		return this.city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getTelephone() {
		return this.telephone;
	}

	public void setTelephone(String telephone) {
		this.telephone = telephone;
	}

	/**
	 * Returns all pets for this owner, sorted alphabetically by name.
	 * @return unmodifiable view would be safer, but mutable for JPA compatibility
	 */
	public List<Pet> getPets() {
		return this.pets;
	}

	/**
	 * Associates a new pet with this owner.
	 * <p>
	 * <b>BR-OWN-03:</b> Only accepts pets that haven't been persisted yet (isNew).
	 * Existing pets should be updated directly, not re-added. This prevents duplicate
	 * associations and maintains collection integrity.
	 * </p>
	 * @param pet the new pet to add (must satisfy {@code pet.isNew() == true})
	 */
	public void addPet(Pet pet) {
		if (pet.isNew()) {
			getPets().add(pet);
		}
	}

	/**
	 * Return the Pet with the given name, or null if none found for this Owner.
	 * @param name to test
	 * @return the Pet with the given name, or null if no such Pet exists for this Owner
	 */
	public Pet getPet(String name) {
		return getPet(name, false);
	}

	/**
	 * Return the Pet with the given id, or null if none found for this Owner.
	 * @param id to test
	 * @return the Pet with the given id, or null if no such Pet exists for this Owner
	 */
	public Pet getPet(Integer id) {
		for (Pet pet : getPets()) {
			if (!pet.isNew()) {
				Integer compId = pet.getId();
				if (Objects.equals(compId, id)) {
					return pet;
				}
			}
		}
		return null;
	}

	/**
	 * Return the Pet with the given name, or null if none found for this Owner.
	 * @param name to test
	 * @param ignoreNew whether to ignore new pets (pets that are not saved yet)
	 * @return the Pet with the given name, or null if no such Pet exists for this Owner
	 */
	public Pet getPet(String name, boolean ignoreNew) {
		for (Pet pet : getPets()) {
			String compName = pet.getName();
			if (compName != null && compName.equalsIgnoreCase(name)) {
				if (!ignoreNew || !pet.isNew()) {
					return pet;
				}
			}
		}
		return null;
	}

	@Override
	public String toString() {
		return new ToStringCreator(this).append("id", this.getId())
			.append("new", this.isNew())
			.append("lastName", this.getLastName())
			.append("firstName", this.getFirstName())
			.append("address", this.address)
			.append("city", this.city)
			.append("telephone", this.telephone)
			.toString();
	}

	/**
	 * Adds the given {@link Visit} to the {@link Pet} with the given identifier.
	 * @param petId the identifier of the {@link Pet}, must not be {@literal null}.
	 * @param visit the visit to add, must not be {@literal null}.
	 */
	public void addVisit(Integer petId, Visit visit) {

		Assert.notNull(petId, "Pet identifier must not be null!");
		Assert.notNull(visit, "Visit must not be null!");

		Pet pet = getPet(petId);

		Assert.notNull(pet, "Invalid Pet identifier!");

		pet.addVisit(visit);
	}

}
