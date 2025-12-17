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
package org.springframework.samples.petclinic.model;

import java.io.Serializable;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;

/**
 * Abstract base class for all persistent domain entities.
 * <p>
 * Provides identity management with auto-generated primary key using database
 * IDENTITY strategy. All domain entities in the system inherit from this class
 * to ensure consistent identity handling.
 * </p>
 *
 * <h2>Design Rationale</h2>
 * <ul>
 *   <li>Uses {@code Integer} for ID to support null checks via {@link #isNew()}</li>
 *   <li>IDENTITY strategy delegates ID generation to the database for portability</li>
 *   <li>Implements {@link Serializable} for session replication and caching</li>
 * </ul>
 *
 * @author Ken Krebs
 * @author Juergen Hoeller
 * @see NamedEntity
 * @see Person
 */
@MappedSuperclass
public class BaseEntity implements Serializable {

	/**
	 * Unique identifier for this entity. Null indicates a transient (not yet persisted) entity.
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	/**
	 * Determines if this entity has been persisted to the database.
	 * <p>
	 * Used by controllers and services to distinguish between create (POST) and
	 * update (PUT) operations. A new entity will trigger INSERT, while an existing
	 * entity triggers UPDATE.
	 * </p>
	 * @return {@code true} if the entity has not yet been persisted (id is null)
	 */
	public boolean isNew() {
		return this.id == null;
	}

}
