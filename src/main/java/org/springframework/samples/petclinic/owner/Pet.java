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

import java.time.LocalDate;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.samples.petclinic.model.NamedEntity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;

/**
 * Domain entity representing a pet registered at the clinic.
 * <p>
 * A pet belongs to exactly one {@link Owner} and can have multiple {@link Visit}s over
 * its lifetime. Pets are the subjects of veterinary care in the system.
 * </p>
 *
 * <h2>Business Rules</h2>
 * <ul>
 * <li><b>BR-PET-01:</b> Pet name must be unique within an owner's pets</li>
 * <li><b>BR-PET-02:</b> Birth date cannot be in the future</li>
 * <li><b>BR-PET-03:</b> Pet type is required (cat, dog, etc.)</li>
 * <li><b>BR-PET-04:</b> Deleting a pet cascades to all its visits</li>
 * </ul>
 *
 * <h2>Use Cases</h2>
 * <ul>
 * <li><b>UC-PET-01:</b> Add pet to owner - {@link PetController#processCreationForm}</li>
 * <li><b>UC-PET-02:</b> Edit pet details - {@link PetController#processUpdateForm}</li>
 * </ul>
 *
 * @author Ken Krebs
 * @author Juergen Hoeller
 * @author Sam Brannen
 * @author Wick Dynex
 * @see Owner
 * @see Visit
 * @see PetType
 * @see PetValidator validates BR-PET-01, BR-PET-02, BR-PET-03
 */
@Entity
@Table(name = "pets")
public class Pet extends NamedEntity {

	/**
	 * Pet's date of birth for age tracking and medical history.
	 * <p>
	 * <b>BR-PET-02:</b> Validated by {@link PetValidator} to prevent future dates.
	 * </p>
	 */
	@Column(name = "birth_date")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate birthDate;

	/**
	 * Species/breed category (e.g., cat, dog, lizard).
	 * <p>
	 * <b>BR-PET-03:</b> Required field - validated by {@link PetValidator}.
	 * </p>
	 */
	@ManyToOne
	@JoinColumn(name = "type_id")
	private PetType type;

	/**
	 * Veterinary visit history for this pet.
	 * <p>
	 * <b>BR-PET-04:</b> Cascade ALL ensures visits are deleted with the pet. EAGER fetch
	 * for displaying visit history on pet/owner views. Ordered chronologically (oldest
	 * first) for timeline display.
	 * </p>
	 */
	@OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JoinColumn(name = "pet_id")
	@OrderBy("date ASC")
	private final Set<Visit> visits = new LinkedHashSet<>();

	public void setBirthDate(LocalDate birthDate) {
		this.birthDate = birthDate;
	}

	public LocalDate getBirthDate() {
		return this.birthDate;
	}

	public PetType getType() {
		return this.type;
	}

	public void setType(PetType type) {
		this.type = type;
	}

	public Collection<Visit> getVisits() {
		return this.visits;
	}

	public void addVisit(Visit visit) {
		getVisits().add(visit);
	}

}
