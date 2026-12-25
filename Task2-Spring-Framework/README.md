# Assignment 2 — Spring Framework (without Spring Boot)
Use JDK 11+ and Maven. Import this folder as an existing Maven project in Eclipse/STS.
```bash
mvn test
mvn compile exec:java
```
Or right-click Main.java and select Run As > Java Application. It registers three fictional students, lists them, searches, updates, deletes and demonstrates invalid input.
The Spring configuration registers a repository and service as Beans. Constructor injection provides the service with the repository interface; only InMemoryStudentRepository owns the ArrayList. Missing IDs return Optional.empty() from findById, false from repository update/delete, and clear exceptions from the service.
Spring 5.x is included for the Java 11 classroom exercise, not a production deployment.
Capture your actual console output after running.
