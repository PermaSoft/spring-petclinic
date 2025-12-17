# Web & MVC Configuration

> **Partial Disclosure Pattern:** See linked documentation for implementation details.

## Purpose

Handle HTTP requests via Spring MVC with Thymeleaf view rendering.

## Standards & Best Practices

- [Spring MVC](https://docs.spring.io/spring-framework/reference/web/webmvc.html)
- [Thymeleaf](https://www.thymeleaf.org/documentation.html)
- [RESTful Design](https://restfulapi.net/)

## Project Guidelines

### URL Patterns
| Pattern | Method | Description |
|---------|--------|-------------|
| `/resource` | GET | List/search |
| `/resource/new` | GET/POST | Create form |
| `/resource/{id}` | GET | View details |
| `/resource/{id}/edit` | GET/POST | Edit form |

### Controller Design
- Use `@Controller` for web pages
- Use `@ResponseBody` for JSON APIs
- `@ModelAttribute` for form pre-population
- `@InitBinder` for data binding security

### View Templates
Thymeleaf templates in `src/main/resources/templates/`
Layout fragments for consistent header/footer.

## Implementation

### Controllers
→ [OwnerController.java](../../main/java/org/springframework/samples/petclinic/owner/OwnerController.java)
→ [PetController.java](../../main/java/org/springframework/samples/petclinic/owner/PetController.java)
→ [VisitController.java](../../main/java/org/springframework/samples/petclinic/owner/VisitController.java)
→ [VetController.java](../../main/java/org/springframework/samples/petclinic/vet/VetController.java)

### Templates
→ [templates/owners/](../../main/resources/templates/owners/) (owner views)
→ [templates/pets/](../../main/resources/templates/pets/) (pet views)
→ [templates/vets/](../../main/resources/templates/vets/) (vet views)

### Configuration
→ [application.properties](../../main/resources/application.properties) (Thymeleaf settings)
