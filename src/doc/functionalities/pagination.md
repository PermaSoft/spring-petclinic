# Pagination

> **Partial Disclosure Pattern:** See linked documentation for implementation details.

## Purpose

Display large datasets in manageable pages for better UX and performance.

## Standards & Best Practices

- [Spring Data Pagination](https://docs.spring.io/spring-data/jpa/reference/repositories/query-methods-details.html#repositories.special-parameters)

## Project Guidelines

### Page Size
Standard page size: **5 items per page**
Consistent across all paginated views (owners, vets).

### Implementation Pattern
1. Accept `page` parameter (1-based, default 1)
2. Create `PageRequest.of(page - 1, pageSize)` (0-based)
3. Query repository with `Pageable` parameter
4. Add pagination model attributes for view

### View Attributes
| Attribute | Description |
|-----------|-------------|
| `currentPage` | Current page number (1-based) |
| `totalPages` | Total number of pages |
| `totalItems` | Total item count |
| `list*` | Page content (listOwners, listVets) |

## Implementation

### Owner Search Pagination
→ [OwnerController.java:210-221](../../main/java/org/springframework/samples/petclinic/owner/OwnerController.java) (findPaginatedForOwnersLastName)

### Vet List Pagination
→ [VetController.java:99-103](../../main/java/org/springframework/samples/petclinic/vet/VetController.java) (findPaginated)

### Repository Query
→ [OwnerRepository.java:45](../../main/java/org/springframework/samples/petclinic/owner/OwnerRepository.java) (findByLastNameStartingWith with Pageable)

## Tests

### Repository Pagination Tests
→ [ClinicServiceTests.java](../../test/java/org/springframework/samples/petclinic/service/ClinicServiceTests.java)

| Test Method | Validates |
|-------------|-----------|
| shouldFindOwnersByLastName | Pageable query returns Page<Owner> |
| shouldInsertOwner | TotalElements count verification |

### Controller Pagination Tests
→ [OwnerControllerTests.java](../../test/java/org/springframework/samples/petclinic/owner/OwnerControllerTests.java) (testProcessFindFormByLastName - pagination model attributes)
