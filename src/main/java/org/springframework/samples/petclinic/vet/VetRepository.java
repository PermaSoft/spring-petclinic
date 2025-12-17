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

import org.springframework.cache.annotation.Cacheable;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;

/**
 * Spring Data repository for {@link Vet} read-only operations.
 * <p>
 * Provides cached access to veterinarian data. This is a read-only repository since vet
 * data is reference data managed externally (no CRUD UI).
 * </p>
 *
 * <h2>Caching (BR-VET-03)</h2> All methods are cached using the "vets" cache region. Vet
 * data rarely changes, making it ideal for caching to reduce database load.
 *
 * <h2>Transactions</h2> Read-only transactions enable Hibernate optimizations (no dirty
 * checking).
 *
 * @author Ken Krebs
 * @author Juergen Hoeller
 * @author Sam Brannen
 * @author Michael Isvy
 * @see Vet
 * @see org.springframework.samples.petclinic.system.CacheConfiguration
 * @see <a href=
 * "https://docs.spring.io/spring-data/jpa/docs/current/reference/html/#repositories.query-methods.query-creation">Spring
 * Data Query Methods</a>
 */
public interface VetRepository extends Repository<Vet, Integer> {

	/**
	 * Retrieves all veterinarians for JSON API (UC-VET-02).
	 * <p>
	 * <b>BR-VET-03:</b> Results are cached. First call hits database, subsequent calls
	 * return cached data.
	 * </p>
	 * @return all vets (never null)
	 * @throws DataAccessException if database access fails
	 */
	@Transactional(readOnly = true)
	@Cacheable("vets")
	Collection<Vet> findAll() throws DataAccessException;

	/**
	 * Retrieves paginated veterinarians for HTML view (UC-VET-01).
	 * <p>
	 * <b>BR-VET-03:</b> Results are cached per page parameters.
	 * </p>
	 * @param pageable pagination parameters
	 * @return page of vets
	 * @throws DataAccessException if database access fails
	 */
	@Transactional(readOnly = true)
	@Cacheable("vets")
	Page<Vet> findAll(Pageable pageable) throws DataAccessException;

}
