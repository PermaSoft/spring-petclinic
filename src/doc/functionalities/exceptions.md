# Exception Handling

> **Partial Disclosure Pattern:** See linked documentation for implementation details.

## Purpose

Provide consistent, user-friendly error handling with custom
error pages and descriptive exception messages.

## Standards & Best Practices

- [Spring Boot Error Handling](https://docs.spring.io/spring-boot/reference/web/servlet.html#web.servlet.spring-mvc.error-handling)
- [Spring MVC Exception Handling](https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller/ann-exceptionhandler.html)

## Project Guidelines

### Error Page
Custom error.html template for all unhandled exceptions.
Spring Boot's default error handler renders this view.

### Exception Types
| Exception | Usage | HTTP Status |
|-----------|-------|-------------|
| IllegalArgumentException | Invalid entity ID | 400/500 |
| RuntimeException | General errors | 500 |
| BindException | Validation errors | 400 |

### Descriptive Messages
Exception messages include context for debugging:
- Entity type and ID
- Suggestions for resolution
- What operation failed

### Demo Endpoint
`/oups` endpoint demonstrates exception handling behavior.

## Implementation

### Error Template
→ [error.html](../../main/resources/templates/error.html)

### Crash Controller (Demo)
→ [CrashController.java](../../main/java/org/springframework/samples/petclinic/system/CrashController.java)

### Entity Not Found
→ [OwnerController.java:106-109](../../main/java/org/springframework/samples/petclinic/owner/OwnerController.java) (findOwner IllegalArgumentException)
→ [PetController.java:83-85](../../main/java/org/springframework/samples/petclinic/owner/PetController.java) (findOwner IllegalArgumentException)

### Validation Errors
Handled via BindingResult, displayed on form:
→ [OwnerController.java:134-138](../../main/java/org/springframework/samples/petclinic/owner/OwnerController.java) (result.hasErrors)

## Tests

### Unit Tests
→ [CrashControllerTests.java](../../test/java/org/springframework/samples/petclinic/system/CrashControllerTests.java)

| Test Method | Validates |
|-------------|-----------|
| testTriggerException | RuntimeException thrown with expected message |

### Integration Tests
→ [CrashControllerIntegrationTests.java](../../test/java/org/springframework/samples/petclinic/system/CrashControllerIntegrationTests.java)

| Test Method | Validates |
|-------------|-----------|
| testTriggerExceptionJson | JSON error response (500, message, path) |
| testTriggerExceptionHtml | Custom error.html rendered (not Whitelabel) |
