# Task Manager (minimal)
This is a minimal Spring Boot project used for CI/CD demo and integration testing exercises.

## Run locally
mvn spring-boot:run

## Run tests
mvn test

## CI
A GitHub Actions workflow is included at `.github/workflows/ci.yml` which runs `mvn -B package` and `mvn test`.
