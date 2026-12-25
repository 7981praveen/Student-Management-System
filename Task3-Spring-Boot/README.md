# Assignment 3 — Full stack
Start PostgreSQL, run backend (see backend/README.md), then frontend (see frontend/README.md).
Use Postman to check the following calls at http://localhost:8080/api/students.

| Method | Path | Expected |
|---|---|---|
| POST | /api/students | 201 with generated id |
| GET | /api/students | 200 list |
| GET | /api/students/{id} | 200 or 404 |
| PUT | /api/students/{id} | 200 updated record or 404 |
| DELETE | /api/students/{id} | 204 or 404 |

For POST/PUT choose Body > raw > JSON:
```json
{"fullName":"Rahul Sharma","email":"rahul@example.com","course":"Java","age":22}
```
Save the returned ID for the other calls. Check duplicate email (409), invalid input (400), missing ID (404).
In pgAdmin, connect to student_management, open Query Tool and run:
```sql
SELECT * FROM student ORDER BY id;
```
Add a fictional student through Angular, check the database, restart backend and reload frontend to confirm persistence. Update and delete the record. Capture real screenshots in the UI, Postman and pgAdmin.
