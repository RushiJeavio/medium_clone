# Project: Blogpost Application
## Stack: Java 21, Spring Boot 2.7.18, SQLite DB, GraphQL, Mybatus
## Build: `mvn test` (unit)
## Architecture:  Domain Driven Design. MyBatis to implement the Data Mapper pattern for persistence. CQRS pattern.
Code is organized as this:
api is the web layer implemented by Spring MVC
core is the business model including entities and services
application is the high-level services for querying the data transfer objects
infrastructure contains all the implementation classes as the technique details
## Rules: Use Lombok.
## Skills: See .claude/skills/ — use java-review.md before any commit
## Specs: See docs/specs/ — always check for existing spec before implementing