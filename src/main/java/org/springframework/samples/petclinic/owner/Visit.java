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

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.samples.petclinic.model.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

/**
 * Domain entity representing a veterinary visit for a pet.
 * <p>
 * A visit records a single appointment where a pet receives care at the clinic. Visits
 * are the primary transactional records in the system, capturing the history of
 * veterinary care for each pet.
 * </p>
 *
 * <h2>Business Rules</h2>
 * <ul>
 * <li><b>BR-VIS-01:</b> Visit description is mandatory (reason for visit)</li>
 * <li><b>BR-VIS-02:</b> New visits default to current date for convenience</li>
 * <li><b>BR-VIS-03:</b> Visit date can be adjusted for past or future appointments</li>
 * </ul>
 *
 * <h2>Use Cases</h2>
 * <ul>
 * <li><b>UC-VIS-01:</b> Schedule new visit -
 * {@link VisitController#processNewVisitForm}</li>
 * </ul>
 *
 * @author Ken Krebs
 * @author Dave Syer
 * @see Pet
 * @see Owner#addVisit(Integer, Visit)
 */
@Entity
@Table(name = "visits")
public class Visit extends BaseEntity {

	/**
	 * Date of the veterinary appointment.
	 * <p>
	 * <b>BR-VIS-02/03:</b> Defaults to today but can be changed.
	 * </p>
	 */
	@Column(name = "visit_date")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate date;

	/**
	 * Reason for the visit and/or treatment notes.
	 * <p>
	 * <b>BR-VIS-01:</b> Mandatory - captures why the pet was brought in.
	 * </p>
	 */
	@NotBlank
	private String description;

	/**
	 * Creates a new visit defaulting to the current date.
	 * <p>
	 * <b>BR-VIS-02:</b> Most visits are scheduled for today, reducing form input.
	 * </p>
	 */
	public Visit() {
		this.date = LocalDate.now();
	}

	public LocalDate getDate() {
		return this.date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

}
