# Spring PetClinic - Development Commands
# Use 'just --list' to see all available commands
# Requires: Java 17+, Docker (for database/container commands)

# Default command - show help
default:
    @just --list

# =============================================================================
# BUILD & RUN
# =============================================================================

# Build the application (compile + test + package)
build:
    ./gradlew build

# Build without running tests
build-skip-tests:
    ./gradlew build -x test

# Clean build artifacts
clean:
    ./gradlew clean

# Full clean and rebuild
rebuild: clean build

# Run the application (with hot reload support)
run:
    ./gradlew bootRun

# Run the application with a specific profile
run-profile profile:
    ./gradlew bootRun --args='--spring.profiles.active={{profile}}'

# Run with MySQL profile
run-mysql:
    ./gradlew bootRun --args='--spring.profiles.active=mysql'

# Run with PostgreSQL profile
run-postgres:
    ./gradlew bootRun --args='--spring.profiles.active=postgres'

# Package as JAR and run
run-jar: build
    java -jar build/libs/*.jar

# =============================================================================
# TESTING
# =============================================================================

# Run all tests
test:
    ./gradlew test

# Run tests with verbose output
test-verbose:
    ./gradlew test --info

# Run a specific test class
test-class class:
    ./gradlew test --tests '{{class}}'

# Run integration tests only
test-integration:
    ./gradlew test --tests '*IntegrationTests'

# Generate test report and open it
test-report: test
    open build/reports/tests/test/index.html

# =============================================================================
# CONTAINER & DEPLOYMENT
# =============================================================================

# Build Docker image using Spring Boot plugin
build-image:
    ./gradlew bootBuildImage

# Build Docker image with custom name
build-image-named name:
    ./gradlew bootBuildImage --imageName={{name}}

# =============================================================================
# DATABASE (Docker)
# =============================================================================

# Start MySQL database container
db-mysql:
    docker compose up mysql -d

# Start PostgreSQL database container
db-postgres:
    docker compose up postgres -d

# Stop all database containers
db-stop:
    docker compose down

# Start MySQL and run app with mysql profile
start-mysql: db-mysql
    sleep 5
    just run-mysql

# Start PostgreSQL and run app with postgres profile
start-postgres: db-postgres
    sleep 5
    just run-postgres

# =============================================================================
# CODE QUALITY
# =============================================================================

# Check code style and run static analysis
check:
    ./gradlew check

# Format code (if configured)
format:
    ./gradlew spotlessApply || echo "Spotless not configured"

# =============================================================================
# DEPENDENCIES
# =============================================================================

# Show dependency tree
deps:
    ./gradlew dependencies

# Check for dependency updates
deps-updates:
    ./gradlew dependencyUpdates || echo "Plugin not configured"

# =============================================================================
# DEVELOPMENT UTILITIES
# =============================================================================

# Open H2 console URL info
h2-info:
    @echo "H2 Console: http://localhost:8080/h2-console"
    @echo "JDBC URL printed at startup (jdbc:h2:mem:<uuid>)"

# Show application URL
url:
    @echo "Application: http://localhost:8080/"

# Watch for changes and rebuild (requires continuous build)
watch:
    ./gradlew build --continuous

# Generate Gradle wrapper (update to latest)
wrapper-update:
    ./gradlew wrapper --gradle-version=latest
