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

import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.samples.petclinic.model.NamedEntity;
import org.springframework.samples.petclinic.model.Person;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.xml.bind.annotation.XmlElement;

/**
 * Domain entity representing a veterinarian employed by the clinic.
 * <p>
 * Veterinarians are the service providers who treat pets. Each vet can have multiple
 * specialties (e.g., radiology, surgery, dentistry) that indicate their areas of
 * expertise.
 * </p>
 *
 * <h2>Business Rules</h2>
 * <ul>
 * <li><b>BR-VET-01:</b> A vet can have zero or more specialties</li>
 * <li><b>BR-VET-02:</b> Specialties are displayed alphabetically by name</li>
 * <li><b>BR-VET-03:</b> Vet list is cached for performance (read-only data)</li>
 * </ul>
 *
 * <h2>Use Cases</h2>
 * <ul>
 * <li><b>UC-VET-01:</b> Browse all vets - {@link VetController#showVetList}</li>
 * <li><b>UC-VET-02:</b> API: Get vets as JSON -
 * {@link VetController#showResourcesVetList}</li>
 * </ul>
 *
 * @author Ken Krebs
 * @author Juergen Hoeller
 * @author Sam Brannen
 * @author Arjen Poutsma
 * @see Specialty
 * @see VetRepository caching applied via
 * {@link org.springframework.samples.petclinic.system.CacheConfiguration}
 */
@Entity
@Table(name = "vets")
public class Vet extends Person {

	/**
	 * Areas of expertise for this veterinarian.
	 * <p>
	 * <b>BR-VET-01:</b> Many-to-many relationship allows flexible specialty assignment.
	 * EAGER fetch ensures specialties are always available for display.
	 * </p>
	 */
	@ManyToMany(fetch = FetchType.EAGER)
	@JoinTable(name = "vet_specialties", joinColumns = @JoinColumn(name = "vet_id"),
			inverseJoinColumns = @JoinColumn(name = "specialty_id"))
	private Set<Specialty> specialties;

	protected Set<Specialty> getSpecialtiesInternal() {
		if (this.specialties == null) {
			this.specialties = new HashSet<>();
		}
		return this.specialties;
	}

	/**
	 * Returns specialties sorted alphabetically for consistent display.
	 * <p>
	 * <b>BR-VET-02:</b> Alphabetical ordering provides predictable UI.
	 * </p>
	 * @return sorted list of specialties (never null)
	 */
	@XmlElement
	public List<Specialty> getSpecialties() {
		return getSpecialtiesInternal().stream()
			.sorted(Comparator.comparing(NamedEntity::getName))
			.collect(Collectors.toList());
	}

	public int getNrOfSpecialties() {
		return getSpecialtiesInternal().size();
	}

	public void addSpecialty(Specialty specialty) {
		getSpecialtiesInternal().add(specialty);
	}

}
