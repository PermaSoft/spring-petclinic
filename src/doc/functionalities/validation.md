# Validation & Error Handling

> **Partial Disclosure Pattern:** See linked documentation for implementation details.

## Purpose

Ensure data integrity through input validation at multiple levels:
form binding, bean validation, and custom validators.

## Standards & Best Practices

- [Jakarta Bean Validation](https://beanvalidation.org/)
- [Spring Validation](https://docs.spring.io/spring-framework/reference/core/validation.html)
- [OWASP Input Validation](https://cheatsheetseries.owasp.org/cheatsheets/Input_Validation_Cheat_Sheet.html)

## Project Guidelines

### Bean Validation Annotations
Used for declarative validation on entity fields:
- `@NotBlank` - Required text fields
- `@Pattern` - Regex validation (e.g., phone format)

→ [Owner.java:78-99](../../main/java/org/springframework/samples/petclinic/owner/Owner.java) (field annotations)

### Custom Validators
Used for complex business rules requiring Java logic:
→ [PetValidator.java](../../main/java/org/springframework/samples/petclinic/owner/PetValidator.java) (implements Spring Validator)

### Data Binding Security
Prevent mass assignment attacks via WebDataBinder:
→ [OwnerController.java:89-92](../../main/java/org/springframework/samples/petclinic/owner/OwnerController.java) (setDisallowedFields)

### Error Display
Validation errors displayed via Thymeleaf templates:
→ [createOrUpdateOwnerForm.html](../../main/resources/templates/owners/createOrUpdateOwnerForm.html) (error messages)

## Implementation

### Owner Validation
- BR-OWN-01: Phone format → `@Pattern(regexp = "\\d{10}")`
- BR-OWN-02: Required fields → `@NotBlank`

### Pet Validation
- BR-PET-01/02/03: Custom validator → [PetValidator.java](../../main/java/org/springframework/samples/petclinic/owner/PetValidator.java)
- Controller-level checks → [PetController.java:109-115](../../main/java/org/springframework/samples/petclinic/owner/PetController.java)

### Visit Validation
- BR-VIS-01: Required description → `@NotBlank`

## Tests

### Pet Validator Tests
→ [PetValidatorTests.java](../../test/java/org/springframework/samples/petclinic/owner/PetValidatorTests.java)

| Test Method | Validates |
|-------------|-----------|
| testValidateNameRequired | Name cannot be empty |
| testValidateDuplicatePetName | BR-PET-01 unique name per owner |
| testValidateFutureBirthDate | BR-PET-02 no future dates |
| testValidateTypeRequired | BR-PET-03 type required |

### Controller Validation Tests
→ [OwnerControllerTests.java](../../test/java/org/springframework/samples/petclinic/owner/OwnerControllerTests.java) (testProcessCreationFormHasErrors)
→ [PetControllerTests.java](../../test/java/org/springframework/samples/petclinic/owner/PetControllerTests.java) (testProcessCreationFormHasErrors)
→ [VisitControllerTests.java](../../test/java/org/springframework/samples/petclinic/owner/VisitControllerTests.java) (testProcessNewVisitFormHasErrors)
