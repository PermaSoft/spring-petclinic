# Transaction Management

> **Partial Disclosure Pattern:** See linked documentation for implementation details.

## Purpose

Ensure data consistency through declarative transaction management
with Spring's `@Transactional` annotation.

## Standards & Best Practices

- [Spring Transaction Management](https://docs.spring.io/spring-framework/reference/data-access/transaction.html)
- [Spring Data JPA Transactions](https://docs.spring.io/spring-data/jpa/reference/jpa/transactions.html)

## Project Guidelines

### Default Behavior
Spring Data JPA repositories are transactional by default.
Read operations use read-only transactions for optimization.

### Read-Only Optimization
Mark queries as `@Transactional(readOnly = true)` to:
- Disable dirty checking (performance boost)
- Signal to connection pool for read replicas
- Enable Hibernate flush mode optimization

### Cascade Persistence
Entity relationships use `CascadeType.ALL` for automatic
save/update propagation through object graph.

## Implementation

### Read-Only Transactions
→ [VetRepository.java:60-62](../../main/java/org/springframework/samples/petclinic/vet/VetRepository.java) (@Transactional readOnly)

### Cascade Save
Saving Owner cascades to Pets, saving Pet cascades to Visits.
→ [Owner.java:109-112](../../main/java/org/springframework/samples/petclinic/owner/Owner.java) (CascadeType.ALL)
→ [Pet.java:94-97](../../main/java/org/springframework/samples/petclinic/owner/Pet.java) (CascadeType.ALL)

### Controller Transactions
Controller methods implicitly participate in transactions
when calling repository methods.
→ [OwnerController.java:140](../../main/java/org/springframework/samples/petclinic/owner/OwnerController.java) (owners.save)

## Tests

→ [ClinicServiceTests.java](../../test/java/org/springframework/samples/petclinic/service/ClinicServiceTests.java)

| Test Method | Validates |
|-------------|-----------|
| shouldInsertOwner | @Transactional insert with auto-rollback |
| shouldUpdateOwner | @Transactional update with auto-rollback |
| shouldInsertPetIntoDatabaseAndGenerateId | Cascade transaction through Owner→Pet |
| shouldUpdatePetName | @Transactional pet update |
| shouldAddNewVisitForPet | Cascade transaction through Owner→Pet→Visit |

All `@Transactional` test methods benefit from automatic rollback,
ensuring test isolation without cleanup scripts.
