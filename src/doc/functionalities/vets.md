# Veterinarian Directory

> **Partial Disclosure Pattern:** See code documentation for implementation details.

## Responsibilities

- Display clinic veterinarians to customers
- Show veterinarian specialties
- Provide read-only directory (no CRUD operations)
- Support both HTML and JSON formats

## Standards Applied

- Caching: → [caching.md](caching.md)
- Persistence: → [persistence.md](persistence.md)
- Pagination: → [pagination.md](pagination.md)
- Web MVC: → [web-mvc.md](web-mvc.md)

## Business Rules

### BR-VET-01: Multiple Specialties
A veterinarian can have zero or more specialties.
→ [Vet.java:74-77](../../main/java/org/springframework/samples/petclinic/vet/Vet.java) (@ManyToMany relationship)

### BR-VET-02: Alphabetical Specialties
Specialties are displayed sorted alphabetically.
→ [Vet.java:92-96](../../main/java/org/springframework/samples/petclinic/vet/Vet.java) (getSpecialties sorted stream)

### BR-VET-03: Cached Data
Vet list is cached for performance (read-only reference data).
→ [VetRepository.java](../../main/java/org/springframework/samples/petclinic/vet/VetRepository.java) (@Cacheable annotation)
→ [CacheConfiguration.java](../../main/java/org/springframework/samples/petclinic/system/CacheConfiguration.java) (cache setup)

## Use Cases

### UC-VET-01: Browse Veterinarians
View paginated list of clinic vets with specialties.
→ [VetController.java](../../main/java/org/springframework/samples/petclinic/vet/VetController.java) (showVetList)

### UC-VET-02: API - Get Vets JSON
Retrieve vet list via REST API for integrations.
→ [VetController.java](../../main/java/org/springframework/samples/petclinic/vet/VetController.java) (showResourcesVetList)

## Specialties

Defined in database, default specialties:
- radiology, surgery, dentistry
→ [data.sql](../../main/resources/db/h2/data.sql) (specialty seed data)
→ [Specialty.java](../../main/java/org/springframework/samples/petclinic/vet/Specialty.java) (NamedEntity subclass)

## Tests

→ [VetControllerTests.java](../../test/java/org/springframework/samples/petclinic/vet/VetControllerTests.java)

| Test Method | Validates |
|-------------|-----------|
| testShowVetListHtml | UC-VET-01 HTML view |
| testShowResourcesVetList | UC-VET-02 JSON API |
