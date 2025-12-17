# Persistence & Data Access

> **Partial Disclosure Pattern:** See linked documentation for implementation details.

## Purpose

Provide data persistence layer using JPA/Hibernate with Spring Data
repositories for clean, maintainable data access.

## Standards & Best Practices

- [Spring Data JPA](https://docs.spring.io/spring-data/jpa/reference/)
- [Jakarta Persistence (JPA)](https://jakarta.ee/specifications/persistence/)
- [Hibernate ORM](https://hibernate.org/orm/documentation/)

## Project Guidelines

### Repository Pattern
Use Spring Data JPA repositories for all data access.
Method naming conventions generate queries automatically.

### Entity Design
- Extend `BaseEntity` for ID management
- Use `@MappedSuperclass` for inheritance
- Prefer JPA annotations over XML

### Relationship Mapping
| Type | Example | Notes |
|------|---------|-------|
| One-to-Many | Owner → Pets | CascadeType.ALL, EAGER fetch |
| Many-to-Many | Vet ↔ Specialty | Join table |

### Database Support
| Profile | Database | Usage |
|---------|----------|-------|
| (default) | H2 | Development, in-memory |
| mysql | MySQL | Production option |
| postgres | PostgreSQL | Production option |

## Implementation

### Base Entity
→ [BaseEntity.java](../../main/java/org/springframework/samples/petclinic/model/BaseEntity.java)

### Repositories
→ [OwnerRepository.java](../../main/java/org/springframework/samples/petclinic/owner/OwnerRepository.java)
→ [VetRepository.java](../../main/java/org/springframework/samples/petclinic/vet/VetRepository.java)
→ [PetTypeRepository.java](../../main/java/org/springframework/samples/petclinic/owner/PetTypeRepository.java)

### Schema
→ [schema.sql](../../main/resources/db/h2/schema.sql) (H2)
→ [data.sql](../../main/resources/db/h2/data.sql) (seed data)

### Configuration
→ [application.properties](../../main/resources/application.properties)

## Tests

### Repository Integration Tests
→ [ClinicServiceTests.java](../../test/java/org/springframework/samples/petclinic/service/ClinicServiceTests.java)

| Test Method | Validates |
|-------------|-----------|
| shouldFindOwnersByLastName | Owner query by name prefix |
| shouldFindSingleOwnerWithPet | Eager fetch of pets/types |
| shouldInsertOwner | Owner persistence |
| shouldUpdateOwner | Owner update |
| shouldFindAllPetTypes | PetType repository query |
| shouldInsertPetIntoDatabaseAndGenerateId | Pet persistence with ID generation |
| shouldUpdatePetName | Pet update |
| shouldFindVets | Vet with specialties fetch |
| shouldAddNewVisitForPet | Visit cascade persistence |
| shouldFindVisitsByPetId | Visit retrieval via Pet |

### Database Integration Tests
→ [MySqlIntegrationTests.java](../../test/java/org/springframework/samples/petclinic/MySqlIntegrationTests.java) (MySQL with Testcontainers)
→ [PostgresIntegrationTests.java](../../test/java/org/springframework/samples/petclinic/PostgresIntegrationTests.java) (PostgreSQL with Docker Compose)
