# Assignment 3 — Spring Boot REST API
Use JDK 17+, Maven and PostgreSQL. In pgAdmin Query Tool connected to the postgres database, run:
```sql
CREATE DATABASE student_management;
```
Set your PostgreSQL password as an environment variable (do not commit it):
Windows PowerShell:
```powershell
$env:DB_USER = "postgres"
$env:DB_PASSWORD = "your-local-password"
mvn spring-boot:run
```
macOS/Linux:
```bash
export DB_USER=postgres
read -rs DB_PASSWORD
export DB_PASSWORD
mvn spring-boot:run
```
In Eclipse/STS import this as Existing Maven Project, set DB_PASSWORD in Run Configurations > Environment and run StudentManagementApplication as a Java or Spring Boot app.
JPA creates the student table in your dedicated development database. Schema update is not intended for production.
Run `mvn test` for mocked MVC tests that do not need PostgreSQL.
See the full-stack README for API tests and frontend.
