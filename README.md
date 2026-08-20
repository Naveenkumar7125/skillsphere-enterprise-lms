# SkillSphere – Foundation

Shared modular-monolith foundation for the SkillSphere project.

- One Spring Boot application
- One Maven project
- One MySQL database
- Root package: `com.skillsphere`
- JPA entities mapped to the supplied SQL schema
- `spring.jpa.hibernate.ddl-auto=validate`
- No business CRUD/API/authentication/payment/examination implementation

Database environment variables:
- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`

The supplied SQL schema is stored at:
`src/main/resources/db/schema.sql`
