# Assignment 3 — Angular frontend
Start PostgreSQL and the backend first, then use Node.js 22 LTS:
```bash
npm install
npm start
```
Open http://localhost:4200. This version calls the Spring Boot API at http://localhost:8080/api/students using HttpClient. Refreshing the page reloads persisted records.
 
## Visual Studio Code
Open this project folder in VS Code. The .vscode directory includes the Angular Language Service extension recommendation, development/build tasks, and Chrome/Edge debugging configurations.

1. Use Terminal > Run Task > Install dependencies.
2. Use Terminal > Run Task > Start Angular development server.
3. Open http://localhost:4200, or select a browser configuration in Run and Debug after the server starts.
4. Use Terminal > Run Build Task to compile the application.

The favicon is in src/favicon.ico. Sample fictional records for manual testing are in src/assets/sample-students.json. They are not automatically inserted into the application/database.
