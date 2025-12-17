# Data Formatting & Type Conversion

> **Partial Disclosure Pattern:** See linked documentation for implementation details.

## Purpose

Convert between form string values and domain objects (dates, entities).

## Standards & Best Practices

- [Spring Type Conversion](https://docs.spring.io/spring-framework/reference/core/validation/format.html)
- [DateTimeFormat Annotation](https://docs.spring.io/spring-framework/reference/core/validation/format.html#format-CustomFormatAnnotations)

## Project Guidelines

### Date Format
Standard date format: `yyyy-MM-dd` (ISO 8601)
Used for birth dates and visit dates.

### Custom Formatters
Implement `Formatter<T>` for domain object conversion.
Register via Spring auto-configuration.

## Implementation

### Date Formatting
→ [Pet.java:74-76](../../main/java/org/springframework/samples/petclinic/owner/Pet.java) (@DateTimeFormat on birthDate)
→ [Visit.java:61-63](../../main/java/org/springframework/samples/petclinic/owner/Visit.java) (@DateTimeFormat on date)

### PetType Formatter
Converts between PetType name (String) and PetType entity.
→ [PetTypeFormatter.java](../../main/java/org/springframework/samples/petclinic/owner/PetTypeFormatter.java)

## Tests

→ [PetTypeFormatterTests.java](../../test/java/org/springframework/samples/petclinic/owner/PetTypeFormatterTests.java)

| Test Method | Validates |
|-------------|-----------|
| testPrint | PetType → String conversion |
| shouldParse | String → PetType lookup |
| shouldThrowParseException | Unknown type handling |
