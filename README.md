# Student Management System
Full-stack practice project in three connected learning stages.

| Assignment | Folder | Technologies |
|---|---|---|
| 1 | [01-angular](01-angular/) | Angular, TypeScript, in-memory data |
| 2 | [02-spring-framework](02-spring-framework/) | Java 11, Spring Context, ArrayList |
| 3 | [03-full-stack](03-full-stack/) | Angular, Spring Boot 3, JPA, PostgreSQL |

## Start here
Follow the per-folder README in order. Each project has source code and setup steps. The frontend validates and displays records, supports search, update and confirmed delete. Assignment 2 shows constructor injection with Spring-managed Beans. Assignment 3 connects Angular to a REST controller, service, JPA repository and PostgreSQL.

```
Angular -> HTTP/JSON -> Spring Boot Controller -> Service -> Repository -> PostgreSQL
```

Study each stage, type or review the code yourself, run it, and check the test plan before submitting. Do not present untested code or invented screenshots as working results. Keep database credentials private.

## Submission checklist
- [ ] Run the independent Angular frontend and capture list, add/edit, search.
- [ ] Run the plain Spring sample and capture console output.
- [ ] Run the Spring Boot backend with PostgreSQL, verify each API in Postman.
- [ ] Run the full-stack frontend, verify persistence and capture actual screenshots.
- [ ] Explain the model, component, service, repository, dependency injection, REST and database flow.

All example student details are fictional. This is a local learning application, not an authenticated production system. No database password is included.
