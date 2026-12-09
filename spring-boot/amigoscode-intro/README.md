# Spring Boot intro (Amigoscode)

Following Amigoscode's *Spring Boot Tutorial for Beginners* (2025) on YouTube.

Generated from [start.spring.io](https://start.spring.io): Maven, Java 17, Spring Boot 4.2.0, Spring Web.

## Run

Open **this folder** (not the TIL repo root) in your IDE so it finds `pom.xml`.

```bash
./mvnw spring-boot:run   # starts the app on http://localhost:8080
./mvnw test              # runs the tests
```

No Maven install needed: `./mvnw` downloads the right version on first run.

## Differences from the video

The video uses Spring Boot 3.x; start.spring.io now only offers 4.x. The beginner material works the same, but a few names differ:

- The web starter is `spring-boot-starter-webmvc` (the video's `spring-boot-starter-web`).
- When adding dependencies the video adds (e.g. Spring Data JPA, PostgreSQL), add them through
  start.spring.io's "Explore" button or copy the `<dependency>` blocks it shows, rather than from the video.
- If an import from the video doesn't resolve, the package may have moved in Boot 4 (e.g. Jackson is now `tools.jackson`).
