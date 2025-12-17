# Feature: Unique Pet Type per Owner (BR-PET-05)

## Business Rule

**BR-PET-05: One Pet Per Type**
By law, owners cannot have multiple pets of the same type. Existing duplicates are grandfathered (legal), but no new pet of an already-owned type can be added.

## Acceptance Criteria

- When adding a new pet, if the owner already has a pet of the selected type, reject with error
- When editing an existing pet, changing type to one the owner already has is rejected (e.g., can't change "cat" to "dog" if owner already has a dog)
- Editing other fields (name, birth date) of an existing pet with a duplicate type is allowed (grandfather clause)
- Existing pets with duplicate types remain valid (grandfather clause)
- Error message: "You already have a {type}. By law, only one pet per type is allowed."

## Files to Modify

### Implementation

| File | Lines | Changes |
|------|-------|---------|
| [PetController.java](../../main/java/org/springframework/samples/petclinic/owner/PetController.java) | 126-146 | Add type uniqueness check in `processCreationForm()` |
| [PetController.java](../../main/java/org/springframework/samples/petclinic/owner/PetController.java) | 153-179 | Add type uniqueness check in `processUpdateForm()` |
| [PetValidator.java](../../main/java/org/springframework/samples/petclinic/owner/PetValidator.java) | 67-84 | Add validation method for duplicate type (optional, if owner context available) |

### Entities (Reference Only - No Changes)

| File | Lines | Purpose |
|------|-------|---------|
| [Owner.java](../../main/java/org/springframework/samples/petclinic/owner/Owner.java) | 151-153 | `getPets()` - Get owner's pet collection |
| [Pet.java](../../main/java/org/springframework/samples/petclinic/owner/Pet.java) | 111-117 | `getType()` - Get pet's type |
| [PetType.java](../../main/java/org/springframework/samples/petclinic/owner/PetType.java) | 28 | Entity with `name` property |

### Documentation to Update

| File | Section | Changes |
|------|---------|---------|
| [pets.md](../functionalities/pets.md) | Business Rules | Add BR-PET-05 section |
| [Pet.java](../../main/java/org/springframework/samples/petclinic/owner/Pet.java) | Javadoc L36-49 | Add BR-PET-05 reference |
| [PetController.java](../../main/java/org/springframework/samples/petclinic/owner/PetController.java) | Javadoc L40-65 | Add BR-PET-05 reference |
| [PetValidator.java](../../main/java/org/springframework/samples/petclinic/owner/PetValidator.java) | Javadoc L22-46 | Add BR-PET-05 reference |

### Tests to Add

| File | Test Method | Purpose |
|------|-------------|---------|
| [PetControllerTests.java](../../test/java/org/springframework/samples/petclinic/owner/PetControllerTests.java) | `testProcessCreationFormWithDuplicateType()` | Reject new pet with existing type |
| [PetControllerTests.java](../../test/java/org/springframework/samples/petclinic/owner/PetControllerTests.java) | `testProcessUpdateFormWithDuplicateType()` | Reject type change to existing type |
| [PetValidatorTests.java](../../test/java/org/springframework/samples/petclinic/owner/PetValidatorTests.java) | `testValidateWithDuplicateType()` | Unit test for type validation |

### i18n Messages

| File | Key | Value |
|------|-----|-------|
| [messages.properties](../../main/resources/messages/messages.properties) | `duplicateType` | You already have a {0}. By law, only one pet per type is allowed. |

## Implementation Pattern

Follow existing BR-PET-01 (duplicate name) pattern in PetController.java:130-131:

```java
// BR-PET-01: Check duplicate name
if (owner.getPet(pet.getName(), true) != null) {
    result.rejectValue("name", "duplicate", "already exists");
}

// BR-PET-05: Check duplicate type (new rule)
if (pet.getType() != null && owner.getPets().stream()
        .filter(p -> !p.isNew()) // ignore unsaved pets
        .filter(p -> !p.getId().equals(pet.getId())) // ignore current pet on edit
        .anyMatch(p -> p.getType() != null && p.getType().getId().equals(pet.getType().getId()))) {
    result.rejectValue("type", "duplicateType", new Object[]{pet.getType().getName()},
        "You already have this type of pet");
}
```

## Related Business Rules

- [BR-PET-01](../functionalities/pets.md): Unique name per owner
- [BR-PET-02](../functionalities/pets.md): No future birth date
- [BR-PET-03](../functionalities/pets.md): Required pet type
- [BR-PET-04](../functionalities/pets.md): Cascade delete
