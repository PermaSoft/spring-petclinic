# Static Resources & Frontend

> **Partial Disclosure Pattern:** See linked documentation for implementation details.

## Purpose

Provide responsive UI styling for a server-rendered Thymeleaf application
using Bootstrap framework with custom SCSS theming.

## Architecture Overview

**Type:** Traditional server-side rendering (NOT a SPA)
**Template Engine:** Thymeleaf
**CSS Framework:** Bootstrap 5.3.8
**Build:** Maven SCSS compilation (no npm/Webpack)

## Standards & Best Practices

- [Bootstrap 5](https://getbootstrap.com/docs/5.3/)
- [Font Awesome 4](https://fontawesome.com/v4/icons/)
- [WebJars](https://www.webjars.org/)
- [Thymeleaf](https://www.thymeleaf.org/documentation.html)
- [SCSS/Sass](https://sass-lang.com/documentation/)

## What This Project Has

### CSS Framework
Bootstrap 5.3.8 via WebJars (Java dependency, not npm).
→ [pom.xml](../../../pom.xml) (webjars-bootstrap dependency)

### Icon Library
Font Awesome 4.7.0 via WebJars.
→ [pom.xml](../../../pom.xml) (webjars-font-awesome dependency)

### Custom Theming (SCSS)
Spring-branded color palette:
| Variable | Color | Usage |
|----------|-------|-------|
| Spring Green | #6db33f | Primary actions |
| Spring Dark Green | #5fa134 | Hover states |
| Spring Brown | #34302D | Text, headers |
| Spring Grey | #838789 | Secondary text |
| Spring Light Grey | #f1f1f1 | Backgrounds |

→ [petclinic.scss](../../main/scss/petclinic.scss)
→ [header.scss](../../main/scss/header.scss)
→ [typography.scss](../../main/scss/typography.scss)
→ [responsive.scss](../../main/scss/responsive.scss)

### Thymeleaf Component Fragments
Reusable UI components via Thymeleaf fragments:

| Fragment | Purpose |
|----------|---------|
| layout.html | Master layout, navbar |
| inputField.html | Text/date form inputs |
| selectField.html | Dropdown selects |

→ [fragments/layout.html](../../main/resources/templates/fragments/layout.html)
→ [fragments/inputField.html](../../main/resources/templates/fragments/inputField.html)
→ [fragments/selectField.html](../../main/resources/templates/fragments/selectField.html)

### Custom Fonts
- Varela Round
- Montserrat

→ [static/resources/fonts/](../../main/resources/static/resources/fonts/)

## What This Project Does NOT Have

| Feature | Status | Reason |
|---------|--------|--------|
| Design System | None | Simple educational project |
| Storybook | None | Server-rendered, no JS components |
| npm/package.json | None | Uses WebJars instead |
| JavaScript Framework | None | Minimal JS, Bootstrap only |
| Webpack/Vite | None | Maven SCSS compilation |
| Frontend Tests | None | Server-side MockMvc tests |
| CSS-in-JS | None | Traditional SCSS |
| Tailwind CSS | None | Bootstrap-based |

## SCSS Build Process

Compile SCSS to CSS with Maven profile:
```bash
./mvnw package -P css
```

Build flow:
1. Unpack Bootstrap SCSS from WebJars
2. Compile custom SCSS with libsass-maven-plugin
3. Output to `static/resources/css/petclinic.css`

→ [pom.xml](../../../pom.xml) (libsass-maven-plugin configuration)

## Static Resources

### Location
`src/main/resources/static/resources/`

### Structure
```
static/resources/
├── css/
│   └── petclinic.css    (compiled from SCSS)
├── images/
│   ├── pets.png
│   ├── favicon.png
│   └── spring-logo.svg
└── fonts/
    ├── montserrat-webfont.*
    └── varela_round-webfont.*
```

### Cache Control
12-hour cache for static resources.
→ [application.properties](../../main/resources/application.properties) (spring.web.resources.cache)

## JavaScript

**Minimal usage** - only Bootstrap's bundle for UI interactions:
- Dropdowns
- Modals (if any)
- Collapse/expand

Custom JS limited to inline scripts (e.g., message auto-hide).
→ [ownerDetails.html](../../main/resources/templates/owners/ownerDetails.html) (hideMessages function)

## Template Structure

```
templates/
├── fragments/           (reusable components)
├── owners/              (owner CRUD views)
├── pets/                (pet/visit forms)
├── vets/                (vet list)
├── welcome.html         (home page)
└── error.html           (error page)
```

→ [templates/](../../main/resources/templates/)
