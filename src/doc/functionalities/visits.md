# Visit Management

> **Partial Disclosure Pattern:** See code documentation for implementation details.

## Responsibilities

- Schedule veterinary appointments for pets
- Record visit descriptions (reason/treatment)
- Track visit history for each pet
- Support chronological visit timeline

## Standards Applied

- Validation: → [validation.md](validation.md)
- Persistence: → [persistence.md](persistence.md)
- Formatting: → [formatting.md](formatting.md)
- Web MVC: → [web-mvc.md](web-mvc.md)

## Business Rules

### BR-VIS-01: Required Description
Every visit must have a description (reason for visit).
→ [Visit.java:69-70](../../main/java/org/springframework/samples/petclinic/owner/Visit.java) (@NotBlank annotation)

### BR-VIS-02: Default Today
New visits default to current date for convenience.
→ [Visit.java:76-78](../../main/java/org/springframework/samples/petclinic/owner/Visit.java) (constructor sets LocalDate.now())

### BR-VIS-03: Adjustable Date
Visit date can be changed for past or future appointments.
→ [Visit.java:57-63](../../main/java/org/springframework/samples/petclinic/owner/Visit.java) (date field with setter)

## Use Cases

### UC-VIS-01: Schedule New Visit
Create a visit record with date and description.
→ [VisitController.java](../../main/java/org/springframework/samples/petclinic/owner/VisitController.java) (processNewVisitForm)

## Data Model

Visits are ordered chronologically (oldest first) for timeline display.
→ [Pet.java:94-97](../../main/java/org/springframework/samples/petclinic/owner/Pet.java) (@OrderBy "date ASC")

Visits are owned by pets, not directly by owners.
→ [Owner.java:164-174](../../main/java/org/springframework/samples/petclinic/owner/Owner.java) (addVisit delegates to Pet)

## Tests

→ [VisitControllerTests.java](../../test/java/org/springframework/samples/petclinic/owner/VisitControllerTests.java)

| Test Method | Validates |
|-------------|-----------|
| testInitNewVisitForm | UC-VIS-01 form initialization |
| testProcessNewVisitFormSuccess | UC-VIS-01 happy path |
| testProcessNewVisitFormHasErrors | UC-VIS-01, BR-VIS-01 validation |
