# Veterinarian Directory

> **Partial Disclosure Pattern:** See code documentation for implementation details.

## Responsibilities

- Display clinic veterinarians to customers
- Show veterinarian specialties
- Provide read-only directory (no CRUD operations)
- Support both HTML and JSON formats

## Standards Applied

- Caching: → `src/doc/functionalities/caching.md`
- Persistence: → `src/doc/functionalities/persistence.md`
- Pagination: → `src/doc/functionalities/pagination.md`
- Web MVC: → `src/doc/functionalities/web-mvc.md`

## Business Rules

### BR-VET-01: Multiple Specialties
A veterinarian can have zero or more specialties.
→ `Vet.java:74-77` (@ManyToMany relationship)

### BR-VET-02: Alphabetical Specialties
Specialties are displayed sorted alphabetically.
→ `Vet.java:92-96` (getSpecialties sorted stream)

### BR-VET-03: Cached Data
Vet list is cached for performance (read-only reference data).
→ `VetRepository.java` (@Cacheable annotation)
→ `CacheConfiguration.java` (cache setup)

## Use Cases

### UC-VET-01: Browse Veterinarians
View paginated list of clinic vets with specialties.
→ `VetController.java` (showVetList)

### UC-VET-02: API - Get Vets JSON
Retrieve vet list via REST API for integrations.
→ `VetController.java` (showResourcesVetList)

## Specialties

Defined in database, default specialties:
- radiology, surgery, dentistry
→ `data.sql` (specialty seed data)
→ `Specialty.java` (NamedEntity subclass)
