# Spring Boot Expert - Course Projects

Hands-on projects from the Udemy course **"Spring Boot Expert: JPA, REST, JWT, OAuth2 com Docker e AWS"**, rebuilt on a current stack.

This repository is part of my path to becoming a backend engineer for **banking and payments systems**.
Alongside the course I build [Kumbu Core](TODO-link) <!-- add when the repo exists -->, a mini core banking system where I apply these concepts to the banking domain.

## Tech stack

| | Course (original) | This repo |
|---|-------------------|---|
| Java | 21                | **21 (LTS)** |
| Spring Boot | 3.2.5             | **4.1.x** |
| Build | Maven             | Maven (wrapper included) |
| Database | H2 (in-memory)    | H2 (in-memory) |

## Deviations from the course

I upgraded the projects to Spring Boot 4 because the 3.x line is no longer covered by open-source support. Changes I had to make:

- `spring-boot-starter-web` → `spring-boot-starter-webmvc`
- Modular test starters (`spring-boot-starter-webmvc-test`, `spring-boot-starter-data-jpa-test`)
- `spring-boot-h2console` module for the H2 console
<!-- Keep adding as the course goes: @MockBean → @MockitoBean, Jackson 3, SpringDoc 3.x... -->

Improvements over the course code:

- `BigDecimal` instead of `Double` for monetary values
- SLF4J logging instead of `System.out`
<!-- Add each improvement here with a short "why" -->

## Projects

| Module | Project | Topics | Status |
|---|---|---|---|
| 1–2 | [`produtosapi`](./produtosapi) | Spring Boot basics, REST CRUD, Spring Data JPA, H2 | ✅ Done |
| 3 | TODO | Spring Data JPA: relationships, JPQL, transactions | ⏳ |
| 4 | TODO | REST API design, DTOs, validation, error handling | ⏳ |
<!-- Update one row per module -->

## Running locally

Requirements: **JDK 21** (e.g. Eclipse Temurin or Amazon Corretto).

```bash
cd produtosapi
./mvnw spring-boot:run        # Windows: mvnw.cmd spring-boot:run
```

- API: `http://localhost:8080/produtos`
- H2 console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:produtos`)

### Example requests

```bash
# Create a product
curl -X POST http://localhost:8080/produtos \
  -H "Content-Type: application/json" \
  -d '{"nome": "Notebook", "descricao": "16GB RAM", "preco": 450000.00}'

# Get by id
curl http://localhost:8080/produtos/{id}

# Search by name
curl "http://localhost:8080/produtos?nome=Notebook"
```

## What I learned

<!-- 3–5 bullets per module, in your own words. This is the section recruiters actually read. -->

### Module 1–2: Spring Boot fundamentals
- TODO: e.g. how Spring Boot auto-configuration picks defaults (and how `ddl-auto` silently overrode my `data.sql`)
- TODO: e.g. why money should never be a floating-point type
- TODO

## Commit convention

[Conventional Commits](https://www.conventionalcommits.org/) with the module and lesson:
`feat(m2): add product search endpoint [lesson 18]`

## Author

**Linus Manuel**, backend developer (Java / Spring Boot), focused on banking and payments.
[LinkedIn](TODO) · [GitHub](https://github.com/linusmanuel)