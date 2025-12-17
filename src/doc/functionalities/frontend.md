# Static Resources & Frontend

> **Partial Disclosure Pattern:** See linked documentation for implementation details.

## Purpose

Provide responsive UI styling using Bootstrap framework
with custom CSS and icon fonts.

## Standards & Best Practices

- [Bootstrap 5](https://getbootstrap.com/docs/5.3/)
- [Font Awesome 4](https://fontawesome.com/v4/icons/)
- [WebJars](https://www.webjars.org/)
- [Spring Boot Static Content](https://docs.spring.io/spring-boot/reference/web/servlet.html#web.servlet.spring-mvc.static-content)

## Project Guidelines

### Dependencies (via WebJars)
| Library | Version | Usage |
|---------|---------|-------|
| Bootstrap | 5.3.8 | CSS framework, grid, components |
| Font Awesome | 4.7.0 | Icon fonts |

### Static Resource Location
`src/main/resources/static/resources/`

### Cache Control
Static resources cached for 12 hours (`max-age=12h`).
Configured in application.properties.

### SCSS Compilation
Custom styles in `petclinic.scss`, compiled to `petclinic.css`.
Compile with Maven profile: `./mvnw package -P css`

## Implementation

### CSS Files
→ [petclinic.css](../../main/resources/static/resources/css/petclinic.css)

### Images
→ [static/resources/images/](../../main/resources/static/resources/images/)

### WebJars Configuration
→ [pom.xml](../../../pom.xml) (webjars dependencies)
→ [build.gradle](../../../build.gradle) (webjars dependencies)

### Cache Configuration
→ [application.properties](../../main/resources/application.properties) (spring.web.resources.cache.period)

### Templates Using Bootstrap
→ [layout.html](../../main/resources/templates/fragments/layout.html) (Bootstrap includes)
