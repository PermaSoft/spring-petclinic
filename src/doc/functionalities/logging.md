# Logging

> **Partial Disclosure Pattern:** See linked documentation for implementation details.

## Purpose

Provide application logging for debugging, monitoring,
and troubleshooting using Spring Boot's logging infrastructure.

## Standards & Best Practices

- [Spring Boot Logging](https://docs.spring.io/spring-boot/reference/features/logging.html)
- [SLF4J](https://www.slf4j.org/manual.html)
- [Logback](https://logback.qos.ch/documentation.html)

## Project Guidelines

### Default Log Level
| Logger | Level |
|--------|-------|
| Root | INFO |
| Spring Framework | INFO |
| Application | INFO |

### Debug Logging
Enable debug logging via application.properties:
```properties
logging.level.org.springframework.web=DEBUG
logging.level.org.springframework.context.annotation=DEBUG
```

### Log Output
Default output to console (stdout).
Configure file output via `logging.file.name` property.

### Log Format
Spring Boot default format includes:
- Timestamp
- Log level
- Logger name
- Thread name
- Message

## Implementation

### Configuration
→ [application.properties](../../main/resources/application.properties) (logging.level.*)

### Application Logging
Use SLF4J in application code:
```java
private static final Logger log = LoggerFactory.getLogger(MyClass.class);
log.info("Message with {} placeholder", value);
```

### Spring Boot Banner
Application banner displayed at startup.
→ [banner.txt](../../main/resources/banner.txt) (if exists)
