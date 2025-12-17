# Pet Management

> **Partial Disclosure Pattern:** See code documentation for implementation details.

## Responsibilities

- Register pets for existing owners
- Track pet species/type and birth date
- Maintain pet visit history
- Support veterinary record keeping

## Standards Applied

- Validation: → [validation.md](validation.md)
- Persistence: → [persistence.md](persistence.md)
- Formatting: → [formatting.md](formatting.md)
- Web MVC: → [web-mvc.md](web-mvc.md)

## Business Rules

### BR-PET-01: Unique Name per Owner
Pet names must be unique within an owner's collection.
→ [PetController.java:109-110](../../main/java/org/springframework/samples/petclinic/owner/PetController.java) (duplicate check)
→ [PetValidator.java](../../main/java/org/springframework/samples/petclinic/owner/PetValidator.java) (validation logic)

### BR-PET-02: No Future Birth Date
Birth date cannot be in the future.
→ [PetController.java:112-115](../../main/java/org/springframework/samples/petclinic/owner/PetController.java) (date validation)
→ [PetValidator.java](../../main/java/org/springframework/samples/petclinic/owner/PetValidator.java) (validation logic)

### BR-PET-03: Required Pet Type
Every pet must have a type (cat, dog, etc.).
→ [PetValidator.java](../../main/java/org/springframework/samples/petclinic/owner/PetValidator.java) (type required check)
→ [Pet.java:82-84](../../main/java/org/springframework/samples/petclinic/owner/Pet.java) (@ManyToOne type field)

### BR-PET-04: Cascade Delete
Deleting a pet removes all its visits.
→ [Pet.java:94-97](../../main/java/org/springframework/samples/petclinic/owner/Pet.java) (CascadeType.ALL on visits)

### BR-PET-05: Unique Type per Owner
By law, owners cannot have multiple pets of the same type. Existing duplicates are grandfathered (legal), but no new pet of an already-owned type can be added. When editing, changing to a type the owner already has is also rejected.
→ [PetController.java:135-142](../../main/java/org/springframework/samples/petclinic/owner/PetController.java) (creation check)
→ [PetController.java:179-187](../../main/java/org/springframework/samples/petclinic/owner/PetController.java) (update check)

## Use Cases

### UC-PET-01: Add Pet to Owner
Register a new pet with name, type, and birth date.
→ [PetController.java:105](../../main/java/org/springframework/samples/petclinic/owner/PetController.java) (processCreationForm)

### UC-PET-02: Edit Pet Details
Update pet name, type, or birth date.
→ [PetController.java:132](../../main/java/org/springframework/samples/petclinic/owner/PetController.java) (processUpdateForm)

## Supported Pet Types

Defined in database, default types:
- cat, dog, lizard, snake, bird, hamster
→ [data.sql](../../main/resources/db/h2/data.sql) (pet type seed data)
→ [PetTypeRepository.java](../../main/java/org/springframework/samples/petclinic/owner/PetTypeRepository.java) (findPetTypes query)

## Tests

### Controller Tests
→ [PetControllerTests.java](../../test/java/org/springframework/samples/petclinic/owner/PetControllerTests.java)

| Test Method | Validates |
|-------------|-----------|
| testProcessCreationFormSuccess | UC-PET-01 happy path |
| testProcessCreationFormHasErrors | UC-PET-01 validation errors |
| testProcessCreationFormWithDuplicateType | BR-PET-05 reject new pet with existing type |
| testProcessUpdateFormSuccess | UC-PET-02 happy path |
| testProcessUpdateFormHasErrors | UC-PET-02 validation errors |
| testProcessUpdateFormWithDuplicateType | BR-PET-05 reject type change to existing type |

### Validator Tests
→ [PetValidatorTests.java](../../test/java/org/springframework/samples/petclinic/owner/PetValidatorTests.java)

| Test Method | Validates |
|-------------|-----------|
| testValidateNameRequired | BR-PET-01 name required |
| testValidateDuplicatePetName | BR-PET-01 unique name per owner |
| testValidateFutureBirthDate | BR-PET-02 no future dates |
| testValidateTypeRequired | BR-PET-03 type required |
