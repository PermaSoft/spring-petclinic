# Owner Management

> **Partial Disclosure Pattern:** See code documentation for implementation details.

## Responsibilities

- Register new pet owners (customers of the clinic)
- Search and find existing owners by name
- Maintain owner contact information
- Associate pets with their owners

## Standards Applied

- Validation: → [validation.md](validation.md)
- Persistence: → [persistence.md](persistence.md)
- Pagination: → [pagination.md](pagination.md)
- Web MVC: → [web-mvc.md](web-mvc.md)

## Business Rules

### BR-OWN-01: Phone Format
Telephone must be exactly 10 digits without formatting.
→ [Owner.java:96](../../main/java/org/springframework/samples/petclinic/owner/Owner.java) (@Pattern annotation)

### BR-OWN-02: Mandatory Contact Info
Address and city are required fields.
→ [Owner.java:78-88](../../main/java/org/springframework/samples/petclinic/owner/Owner.java) (@NotBlank annotations)

### BR-OWN-03: Unique Pet Names
Pet names must be unique within an owner's pets.
→ [Owner.java:146-159](../../main/java/org/springframework/samples/petclinic/owner/Owner.java) (addPet method)

### BR-OWN-04: Cascade Delete
Deleting an owner cascades to their pets and visits.
→ [Owner.java:109-112](../../main/java/org/springframework/samples/petclinic/owner/Owner.java) (CascadeType.ALL)

## Use Cases

### UC-OWN-01: Register New Owner
Create a new owner account with contact information.
→ [OwnerController.java:133](../../main/java/org/springframework/samples/petclinic/owner/OwnerController.java) (processCreationForm)

### UC-OWN-02: Search Owners
Find owners by last name prefix with smart navigation.
→ [OwnerController.java:171](../../main/java/org/springframework/samples/petclinic/owner/OwnerController.java) (processFindForm)

### UC-OWN-03: Update Owner
Modify owner contact details (address, city, phone).
→ [OwnerController.java:241](../../main/java/org/springframework/samples/petclinic/owner/OwnerController.java) (processUpdateOwnerForm)

### UC-OWN-04: View Owner Details
Display owner profile with all pets and their visit history.
→ [OwnerController.java:261](../../main/java/org/springframework/samples/petclinic/owner/OwnerController.java) (showOwner)

## Tests

→ [OwnerControllerTests.java](../../test/java/org/springframework/samples/petclinic/owner/OwnerControllerTests.java)

| Test Method | Validates |
|-------------|-----------|
| testProcessCreationFormSuccess | UC-OWN-01 happy path |
| testProcessCreationFormHasErrors | UC-OWN-01, BR-OWN-01/02 validation |
| testProcessFindFormSuccess | UC-OWN-02 all owners |
| testProcessFindFormByLastName | UC-OWN-02 filtered search |
| testProcessFindFormNoOwnersFound | UC-OWN-02 empty result |
| testProcessUpdateOwnerFormSuccess | UC-OWN-03 happy path |
| testProcessUpdateOwnerFormHasErrors | UC-OWN-03 validation |
| testShowOwner | UC-OWN-04 detail view |
