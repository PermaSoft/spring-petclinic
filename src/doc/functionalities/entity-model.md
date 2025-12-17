# Entity Model Architecture

> **Partial Disclosure Pattern:** See linked documentation for implementation details.

## Purpose

Define domain model with inheritance hierarchy for consistent
identity management and code reuse across entities.

## Standards & Best Practices

- [JPA Entity Inheritance](https://jakarta.ee/specifications/persistence/3.1/jakarta-persistence-spec-3.1#a12461)
- [Spring Data JPA Entities](https://docs.spring.io/spring-data/jpa/reference/jpa/entity-persistence.html)

## Project Guidelines

### Inheritance Hierarchy
```
BaseEntity (id, isNew)
├── NamedEntity (name)
│   ├── PetType
│   ├── Specialty
│   └── Pet
└── Person (firstName, lastName)
    ├── Owner
    └── Vet
```

### Base Classes
| Class | Purpose | Mapped |
|-------|---------|--------|
| BaseEntity | ID management | @MappedSuperclass |
| NamedEntity | Adds name field | @MappedSuperclass |
| Person | Adds firstName/lastName | @MappedSuperclass |

### ID Strategy
- Type: Integer (nullable for isNew check)
- Generation: IDENTITY (database auto-increment)
- Portable across H2, MySQL, PostgreSQL

### Serialization
Entities implement `Serializable` for:
- HTTP session storage
- Cache serialization
- Cluster replication

## Implementation

### Base Classes
→ [BaseEntity.java](../../main/java/org/springframework/samples/petclinic/model/BaseEntity.java)
→ [NamedEntity.java](../../main/java/org/springframework/samples/petclinic/model/NamedEntity.java)
→ [Person.java](../../main/java/org/springframework/samples/petclinic/model/Person.java)

### Domain Entities
→ [Owner.java](../../main/java/org/springframework/samples/petclinic/owner/Owner.java)
→ [Pet.java](../../main/java/org/springframework/samples/petclinic/owner/Pet.java)
→ [Visit.java](../../main/java/org/springframework/samples/petclinic/owner/Visit.java)
→ [Vet.java](../../main/java/org/springframework/samples/petclinic/vet/Vet.java)
→ [Specialty.java](../../main/java/org/springframework/samples/petclinic/vet/Specialty.java)
→ [PetType.java](../../main/java/org/springframework/samples/petclinic/owner/PetType.java)

### Package Info
→ [model/package-info.java](../../main/java/org/springframework/samples/petclinic/model/package-info.java)

## Tests

### Entity Serialization Tests
→ [VetTests.java](../../test/java/org/springframework/samples/petclinic/vet/VetTests.java)

| Test Method | Validates |
|-------------|-----------|
| testSerialization | Vet entity serialization/deserialization |

### Bean Validation Tests
→ [ValidatorTests.java](../../test/java/org/springframework/samples/petclinic/model/ValidatorTests.java)

| Test Method | Validates |
|-------------|-----------|
| shouldNotValidateWhenFirstNameEmpty | Person @NotBlank on firstName |
