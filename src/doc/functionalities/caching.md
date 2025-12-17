# Caching

> **Partial Disclosure Pattern:** See linked documentation for implementation details.

## Purpose

Reduce database load and improve response times by caching
frequently accessed, rarely changing reference data.

## Standards & Best Practices

- [Spring Boot Caching](https://docs.spring.io/spring-boot/reference/io/caching.html)
- [JCache (JSR-107)](https://jcp.org/en/jsr/detail?id=107)
- [Caffeine Cache](https://github.com/ben-manes/caffeine)

## Project Guidelines

### Cache Provider
Uses Caffeine as JCache implementation (high-performance, in-memory).
Configured via Spring Boot auto-configuration.

### Cache Regions
| Cache Name | Content | Eviction |
|------------|---------|----------|
| `vets` | Veterinarian list | Manual/restart |

### Caching Strategy
- Cache read-only reference data only
- Vet data ideal: rarely changes, frequently read
- Enable statistics for JMX monitoring

## Implementation

### Configuration
→ [CacheConfiguration.java](../../main/java/org/springframework/samples/petclinic/system/CacheConfiguration.java)

### Cached Methods
→ [VetRepository.java](../../main/java/org/springframework/samples/petclinic/vet/VetRepository.java) (@Cacheable annotations)

### Monitoring
JMX statistics enabled for cache monitoring via JConsole/VisualVM.
→ [CacheConfiguration.java:49-50](../../main/java/org/springframework/samples/petclinic/system/CacheConfiguration.java) (setStatisticsEnabled)

## Tests

→ [PetClinicIntegrationTests.java](../../test/java/org/springframework/samples/petclinic/PetClinicIntegrationTests.java)

| Test Method | Validates |
|-------------|-----------|
| testFindAll | Cache hit on second call (vets.findAll) |

### Database-Specific Cache Tests
→ [MySqlIntegrationTests.java](../../test/java/org/springframework/samples/petclinic/MySqlIntegrationTests.java) (testFindAll)
→ [PostgresIntegrationTests.java](../../test/java/org/springframework/samples/petclinic/PostgresIntegrationTests.java) (testFindAll)
