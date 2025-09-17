# ![RealWorld Example App using Spring](example-logo.png)

> ### Micronaut Framework codebase containing real world examples (CRUD, auth, advanced patterns, etc) that adheres to the [RealWorld](https://github.com/gothinkster/realworld) spec and API

This codebase was created to demonstrate a fully fledged fullstack application built with
**[Micronaut](https://micronaut.io/)** including CRUD operations, authentication, routing, pagination, and more.

We've gone to great lengths to adhere to the Micronaut community styleguides & best practices.

For more information on how this works with other frontends/backends, head over to the
[RealWorld](https://github.com/gothinkster/realworld) repo.

## Tech stack

### App

- [Micronaut Framework](https://docs.micronaut.io/latest/guide/)
- [Micronaut Data JPA](https://micronaut-projects.github.io/micronaut-data/latest/guide/#hibernate) with Hibernate
- [Micronaut Liquibase](https://micronaut-projects.github.io/micronaut-liquibase/latest/guide/)
  for the database changes management
- [Micronaut Declarative HTTP Clients](https://docs.micronaut.io/latest/guide/#clientAnnotation)
  for integration tests
- [Micronaut Security JWT](https://micronaut-projects.github.io/micronaut-security/latest/guide/#jwt)
  for authentication and authorization
- [Micronaut Management](https://docs.micronaut.io/latest/guide/#management) built-in endpoints
- [Micronaut OpenAPI/Swagger](https://micronaut-projects.github.io/micronaut-openapi/latest/guide/)
- H2 in memory database
- GraalVM support

### CI

- [Github Actions]()
- Building jar
- Building GraalVM native image for Linux, macOS, and Windows
- Building Docker image with the native executable and pushing it to
  [GitHub Container Registry]()
- Execution of
  [Realworld Postman collection]()
  with newman for all the builds
- Code coverage with [Codecov]()
- Publishing [GitHub release]() with the artifacts
- Triggering deployment on [Render](https://realworld-backend-micronaut.onrender.com/swagger-ui)

## Getting started

Note that Java 17 or above is required to build the project with Gradle.

### JVM

Run the application with Gradle:

    ./gradlew run

Or download the latest artifact from
the [releases]() page,
and run:

    java -jar realworld-backend-micronaut-*.jar

### Native Image

Run the application with Gradle:

    ./gradlew nativeRun


### Docker

Run the application with Docker:

    docker run -p 8080:8080 ghcr.io/NamSellsFish/realworld-backend-micronaut:latest

## Try it out with a RealWorld frontend

The entry point address of the backend API is at http://localhost:8080/api

## Run test

The repository contains a lot of test cases to cover both api test and repository test.

    ./gradlew test
