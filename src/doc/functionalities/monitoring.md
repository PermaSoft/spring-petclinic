# Actuator & Monitoring

> **Partial Disclosure Pattern:** See linked documentation for implementation details.

## Purpose

Expose operational endpoints for monitoring, health checks,
and runtime metrics via Spring Boot Actuator.

## Standards & Best Practices

- [Spring Boot Actuator](https://docs.spring.io/spring-boot/reference/actuator/index.html)
- [Actuator Endpoints](https://docs.spring.io/spring-boot/reference/actuator/endpoints.html)
- [JMX Monitoring](https://docs.oracle.com/javase/tutorial/jmx/)

## Project Guidelines

### Exposed Endpoints
All actuator endpoints exposed (development configuration).

| Endpoint | Description |
|----------|-------------|
| `/actuator/health` | Application health status |
| `/actuator/info` | Application information |
| `/actuator/metrics` | Application metrics |
| `/actuator/caches` | Cache statistics |

### JMX Metrics
Cache statistics accessible via JMX for tools like:
- JConsole
- VisualVM
- JMC (Java Mission Control)

### Security Note
Production deployments should restrict actuator endpoints.

## Implementation

### Configuration
→ [application.properties](../../main/resources/application.properties) (management.endpoints.web.exposure.include=*)

### Cache Statistics
→ [CacheConfiguration.java:49-50](../../main/java/org/springframework/samples/petclinic/system/CacheConfiguration.java) (setStatisticsEnabled)

### Health Indicators
Spring Boot auto-configures health indicators for:
- Database connectivity
- Disk space
- JVM metrics
