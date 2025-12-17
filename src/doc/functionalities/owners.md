# Owner Management

> **Partial Disclosure Pattern:** See code documentation for implementation details.

## Responsibilities

- Register new pet owners (customers of the clinic)
- Search and find existing owners by name
- Maintain owner contact information
- Associate pets with their owners

## Standards Applied

- Validation: → `src/doc/functionalities/validation.md`
- Persistence: → `src/doc/functionalities/persistence.md`
- Pagination: → `src/doc/functionalities/pagination.md`
- Web MVC: → `src/doc/functionalities/web-mvc.md`

## Business Rules

### BR-OWN-01: Phone Format
Telephone must be exactly 10 digits without formatting.
→ `Owner.java:96` (@Pattern annotation)

### BR-OWN-02: Mandatory Contact Info
Address and city are required fields.
→ `Owner.java:78-88` (@NotBlank annotations)

### BR-OWN-03: Unique Pet Names
Pet names must be unique within an owner's pets.
→ `Owner.java:146-159` (addPet method)

### BR-OWN-04: Cascade Delete
Deleting an owner cascades to their pets and visits.
→ `Owner.java:109-112` (CascadeType.ALL)

## Use Cases

### UC-OWN-01: Register New Owner
Create a new owner account with contact information.
→ `OwnerController.java:133` (processCreationForm)

### UC-OWN-02: Search Owners
Find owners by last name prefix with smart navigation.
→ `OwnerController.java:171` (processFindForm)

### UC-OWN-03: Update Owner
Modify owner contact details (address, city, phone).
→ `OwnerController.java:241` (processUpdateOwnerForm)

### UC-OWN-04: View Owner Details
Display owner profile with all pets and their visit history.
→ `OwnerController.java:261` (showOwner)
