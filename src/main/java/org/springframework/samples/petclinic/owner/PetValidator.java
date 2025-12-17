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

import org.springframework.util.StringUtils;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

/**
 * Spring {@link Validator} implementing pet business rules.
 * <p>
 * Custom validator used instead of Bean Validation annotations for complex rules
 * that require Java logic (e.g., conditional validation based on entity state).
 * </p>
 *
 * <h2>Business Rules Validated</h2>
 * <ul>
 *   <li><b>BR-PET-01:</b> Pet name is required (unique check done in controller)</li>
 *   <li><b>BR-PET-02:</b> Birth date is required (future date check in controller)</li>
 *   <li><b>BR-PET-03:</b> Pet type is required for new pets</li>
 * </ul>
 *
 * <h2>Usage</h2>
 * Registered via {@code @InitBinder} in {@link PetController#initPetBinder}.
 *
 * @author Ken Krebs
 * @author Juergen Hoeller
 * @see Pet
 * @see PetController
 * @see <a href="https://docs.spring.io/spring-framework/reference/core/validation.html">Spring Validation</a>
 */
public class PetValidator implements Validator {

	private static final String REQUIRED = "required";

	/**
	 * Validates pet against business rules.
	 * <p>
	 * Validates:
	 * <ul>
	 *   <li><b>name:</b> Required for all pets</li>
	 *   <li><b>type:</b> Required for new pets only (existing pets retain type)</li>
	 *   <li><b>birthDate:</b> Required for all pets</li>
	 * </ul>
	 * Note: Duplicate name check (BR-PET-01) is handled in controller
	 * as it requires owner context.
	 * </p>
	 * @param obj the Pet to validate
	 * @param errors accumulator for validation errors
	 */
	@Override
	public void validate(Object obj, Errors errors) {
		Pet pet = (Pet) obj;
		String name = pet.getName();
		// BR-PET-01: name validation (required part; uniqueness checked in controller)
		if (!StringUtils.hasText(name)) {
			errors.rejectValue("name", REQUIRED, REQUIRED);
		}

		// BR-PET-03: type validation - only required for new pets
		if (pet.isNew() && pet.getType() == null) {
			errors.rejectValue("type", REQUIRED, REQUIRED);
		}

		// BR-PET-02: birth date validation (required; future date checked in controller)
		if (pet.getBirthDate() == null) {
			errors.rejectValue("birthDate", REQUIRED, REQUIRED);
		}
	}

	/**
	 * This Validator validates *just* Pet instances
	 */
	@Override
	public boolean supports(Class<?> clazz) {
		return Pet.class.isAssignableFrom(clazz);
	}

}
