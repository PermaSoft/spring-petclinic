# Spring PetClinic - Functionalities

> **Partial Disclosure Pattern:** Each section provides a brief description. Only read linked files when relevant to the current task.

---

## Documentation Structure

### Product Functionality Files
Each product functionality file should contain:
- **Responsibilities**: What this functionality is accountable for
- **Standards Applied**: Which supporting functionalities it must comply with (links)
- **Use Cases**: User scenarios and acceptance criteria
- **Business Rules**: Domain rules and constraints
- **Implementation**: Pointers to code (code holds its own documentation for what/why)

### Supporting Functionality Files
Each supporting functionality file should contain:
- **Purpose**: What cross-cutting concern it addresses
- **Standards & Best Practices**: Links to Java/Spring/tool official documentation
- **Project Guidelines**: How this standard is applied in this project
- **Implementation**: Pointers to configuration and code

---

## Product Functionalities

### Owner Management
CRUD operations for pet owners: create, search by name, view details, update contact information. Includes validation (10-digit phone, mandatory fields) and paginated search results.
→ `src/doc/functionalities/owners.md`

### Pet Management
Manage pets linked to owners: add, edit, view. Supports multiple pet types (cat, dog, lizard, snake, bird, hamster). Validates name uniqueness per owner, birth date constraints.
→ `src/doc/functionalities/pets.md`

### Visit Management
Schedule and track veterinary visits for pets. Each visit records date and description. Displays visit history on pet/owner views.
→ `src/doc/functionalities/visits.md`

### Veterinarian Directory
Browse veterinarians with their specialties (radiology, surgery, dentistry). Paginated list view and JSON REST API endpoint.
→ `src/doc/functionalities/vets.md`

---

## Supporting Functionalities

### Internationalization (i18n)
Multi-language support: EN, DE, ES, PT, RU, TR, KO, FA. Language switching via URL parameter, session-based locale persistence.
→ `src/doc/functionalities/i18n.md`

### Validation & Error Handling
Jakarta Bean Validation with custom validators. Field-level error display, data binding protection, user-friendly messages.
→ `src/doc/functionalities/validation.md`

### Caching
JCache/Caffeine implementation. Veterinarian list caching with JMX statistics for monitoring.
→ `src/doc/functionalities/caching.md`

### Persistence & Data Access
Spring Data JPA with Hibernate. Repository pattern, entity relationships (One-to-Many, Many-to-Many), cascade operations. Supports H2, MySQL, PostgreSQL.
→ `src/doc/functionalities/persistence.md`

### Web & MVC Configuration
Spring MVC with Thymeleaf templates. RESTful URL patterns, model-view-controller architecture.
→ `src/doc/functionalities/web-mvc.md`

### Data Formatting & Type Conversion
Custom formatters for PetType conversion. LocalDate formatting (yyyy-MM-dd) for dates.
→ `src/doc/functionalities/formatting.md`

### Pagination
Configurable page size (default 5). Spring Data Page abstraction for owner and vet listings.
→ `src/doc/functionalities/pagination.md`

### Transaction Management
Declarative transactions with @Transactional. Read-only optimization for queries, cascade persistence.
→ `src/doc/functionalities/transactions.md`

### Actuator & Monitoring
Spring Boot Actuator endpoints exposed. JMX metrics for cache statistics, health checks.
→ `src/doc/functionalities/monitoring.md`

### Static Resources & Frontend
Bootstrap 5.3.8, Font Awesome 4.7.0 via WebJars. SCSS compilation, 12h cache control.
→ `src/doc/functionalities/frontend.md`

### Logging
Spring framework INFO level logging. Configurable debug levels for troubleshooting.
→ `src/doc/functionalities/logging.md`

### Entity Model Architecture
Inheritance hierarchy: BaseEntity → NamedEntity/Person → concrete entities. XML/JSON serialization support.
→ `src/doc/functionalities/entity-model.md`

### Exception Handling
Custom error views, demonstration crash endpoint (/oups), descriptive exception messages.
→ `src/doc/functionalities/exceptions.md`

### AOT/Native Image Support
GraalVM native image configuration. Runtime hints for resources and serialization.
→ `src/doc/functionalities/native-image.md`

### Database Schema
Tables: owners, pets, types, vets, specialties, vet_specialties, visits. Foreign keys, indexes on search columns, IDENTITY auto-increment.
→ `src/doc/functionalities/database-schema.md`
