# lms-backend

Learning Management System (LMS) backend — Java 17, Spring Boot 3, Spring Data JPA, MySQL, JWT, Flyway, MapStruct, Testcontainers.

## Quick start
1) Start DB:
```bash
docker compose up -d
```
2) Run the app:
```bash
./mvnw spring-boot:run
```
3) Swagger UI: http://localhost:8080/swagger-ui.html

### Default env
Create `.env` (optional) or edit `application.yml`:
```properties
APP_JWT_SECRET=change_me_please_very_secret_key
DB_URL=jdbc:mysql://localhost:3306/lms?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Seoul
DB_USERNAME=root
DB_PASSWORD=root
```

### Test with MySQL from docker
- user: root / root
- db: lms

### Migrations
Flyway will auto-run SQL in `src/main/resources/db/migration`.

### Build
```bash
./mvnw clean verify
```
