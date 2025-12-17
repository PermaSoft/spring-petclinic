# AOT/Native Image Support

> **Partial Disclosure Pattern:** See linked documentation for implementation details.

## Purpose

Enable GraalVM native image compilation for faster startup
and reduced memory footprint in containerized deployments.

## Standards & Best Practices

- [Spring Boot Native Image](https://docs.spring.io/spring-boot/reference/packaging/native-image/index.html)
- [GraalVM Native Image](https://www.graalvm.org/latest/reference-manual/native-image/)
- [Spring AOT](https://docs.spring.io/spring-framework/reference/core/aot.html)

## Project Guidelines

### Runtime Hints
Register resources and serialization types that GraalVM
cannot detect through static analysis.

### Registered Resources
| Pattern | Purpose |
|---------|---------|
| `db/*` | Database schema/data scripts |
| `messages/*` | i18n message bundles |
| `mysql-default-conf` | MySQL configuration |

### Serialization Types
Entity classes registered for native serialization:
- BaseEntity
- Person
- Vet

### Building Native Image
```bash
./gradlew nativeCompile
# or
./mvnw -Pnative native:compile
```

## Implementation

### Runtime Hints Registrar
→ [PetClinicRuntimeHints.java](../../main/java/org/springframework/samples/petclinic/PetClinicRuntimeHints.java)

### Application Registration
→ [PetClinicApplication.java](../../main/java/org/springframework/samples/petclinic/PetClinicApplication.java) (@ImportRuntimeHints)

### Resource Patterns
→ [PetClinicRuntimeHints.java:29-31](../../main/java/org/springframework/samples/petclinic/PetClinicRuntimeHints.java) (registerPattern)

### Serialization Hints
→ [PetClinicRuntimeHints.java:32-34](../../main/java/org/springframework/samples/petclinic/PetClinicRuntimeHints.java) (registerType)
