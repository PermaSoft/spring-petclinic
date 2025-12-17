# Pet Management

> **Partial Disclosure Pattern:** See code documentation for implementation details.

## Responsibilities

- Register pets for existing owners
- Track pet species/type and birth date
- Maintain pet visit history
- Support veterinary record keeping

## Standards Applied

- Validation: → `src/doc/functionalities/validation.md`
- Persistence: → `src/doc/functionalities/persistence.md`
- Formatting: → `src/doc/functionalities/formatting.md`
- Web MVC: → `src/doc/functionalities/web-mvc.md`

## Business Rules

### BR-PET-01: Unique Name per Owner
Pet names must be unique within an owner's collection.
→ `PetController.java:109-110` (duplicate check)
→ `PetValidator.java` (validation logic)

### BR-PET-02: No Future Birth Date
Birth date cannot be in the future.
→ `PetController.java:112-115` (date validation)
→ `PetValidator.java` (validation logic)

### BR-PET-03: Required Pet Type
Every pet must have a type (cat, dog, etc.).
→ `PetValidator.java` (type required check)
→ `Pet.java:82-84` (@ManyToOne type field)

### BR-PET-04: Cascade Delete
Deleting a pet removes all its visits.
→ `Pet.java:94-97` (CascadeType.ALL on visits)

## Use Cases

### UC-PET-01: Add Pet to Owner
Register a new pet with name, type, and birth date.
→ `PetController.java:105` (processCreationForm)

### UC-PET-02: Edit Pet Details
Update pet name, type, or birth date.
→ `PetController.java:132` (processUpdateForm)

## Supported Pet Types

Defined in database, default types:
- cat, dog, lizard, snake, bird, hamster
→ `data.sql` (pet type seed data)
→ `PetTypeRepository.java` (findPetTypes query)
