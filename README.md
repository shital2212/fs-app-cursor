# Full-Stack To-Do Task Tracker

Production-style full-stack task tracker using Java 21 + Spring Boot on backend and React + Vite on frontend.

## Tech Stack

- Backend: Java 21, Spring Boot, Spring Data JPA, H2, Lombok, Validation, Swagger/OpenAPI, Maven
- Frontend: React, Vite, Axios, React Hooks, React Toastify
- DevOps: Docker, Docker Compose

## Project Structure

```text
fs-app-cursor/
  backend/
    src/main/java/com/todo/tracker/
      config/
      controller/
      dto/
      entity/
      exception/
      repository/
      service/
    src/main/resources/application.yml
    src/test/java/com/todo/tracker/service/TaskServiceImplTest.java
    Dockerfile
    api-tests.http
    pom.xml
  frontend/
    src/
      api/
      components/
      pages/
      styles/
      types/
    Dockerfile
    package.json
    vite.config.ts
  docker-compose.yml
  .gitignore
```

## File-by-File Explanation (Brief)

- `backend/pom.xml`: Maven dependencies and Java 21 project setup.
- `backend/src/main/java/com/todo/tracker/TaskTrackerApplication.java`: Spring Boot entry point.
- `backend/entity/Task.java`: JPA entity for task table with audit timestamps.
- `backend/entity/Priority.java`: Priority enum (`LOW`, `MEDIUM`, `HIGH`).
- `backend/dto/TaskRequestDto.java`: Input DTO with validation constraints.
- `backend/dto/TaskResponseDto.java`: Output DTO returned to clients.
- `backend/repository/TaskRepository.java`: Spring Data repository and filter/search queries.
- `backend/service/TaskService.java`: Service contract for task use cases.
- `backend/service/TaskServiceImpl.java`: Business logic, mapping, logging.
- `backend/controller/TaskController.java`: REST APIs with HTTP status handling and CORS.
- `backend/exception/*`: Global exception handling and API error response model.
- `backend/config/OpenApiConfig.java`: Swagger/OpenAPI metadata.
- `backend/config/DataSeeder.java`: Sample startup data seeding.
- `backend/src/main/resources/application.yml`: H2, JPA, logging, CORS, Swagger, server config.
- `backend/src/test/.../TaskServiceImplTest.java`: Sample JUnit + Mockito tests.
- `backend/api-tests.http`: API request examples for manual testing.
- `backend/Dockerfile`: Multi-stage backend container build.
- `frontend/src/api/taskApi.ts`: Centralized Axios API client.
- `frontend/src/types/task.ts`: TypeScript task models.
- `frontend/src/components/*`: Reusable UI building blocks (form, list, filter, badge, modal).
- `frontend/src/pages/Dashboard.tsx`: Dashboard container with hooks and orchestration.
- `frontend/src/App.tsx`: Main app shell + toast setup.
- `frontend/src/main.tsx`: React mount entry.
- `frontend/src/styles/global.css`: Responsive modern styling.
- `frontend/src/components/__tests__/README.md`: Future frontend testing structure guidance.
- `frontend/Dockerfile`: Frontend build + Nginx runtime image.
- `docker-compose.yml`: Runs backend and frontend together.
- `.gitignore`: Excludes build outputs and local artifacts.

## Backend Run Commands

```bash
cd backend
mvn clean test
mvn spring-boot:run
```

Backend URLs:
- API: [http://localhost:8080/api/tasks](http://localhost:8080/api/tasks)
- Swagger UI: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)
- H2 Console: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)
  - JDBC URL: `jdbc:h2:mem:taskdb`
  - User: `sa`
  - Password: *(empty)*

## Frontend Run Commands

```bash
cd frontend
npm install
npm run dev
```

Frontend URL:
- [http://localhost:5173](http://localhost:5173)

## Docker Commands

```bash
# From project root
docker compose up --build

# Stop containers
docker compose down
```

Containers:
- Frontend: [http://localhost:5173](http://localhost:5173)
- Backend: [http://localhost:8080](http://localhost:8080)

## API Endpoints Summary

- `POST /api/tasks` -> create task (`201 Created`)
- `GET /api/tasks` -> fetch all tasks
- `GET /api/tasks?completed=true|false` -> filter by status
- `GET /api/tasks?search=keyword` -> search by title
- `GET /api/tasks?completed=false&search=abc` -> combined filter + search
- `GET /api/tasks/{id}` -> get single task
- `PUT /api/tasks/{id}` -> update task
- `PATCH /api/tasks/{id}/complete` -> mark completed
- `DELETE /api/tasks/{id}` -> delete task (`204 No Content`)

## Full Application Flow

1. User interacts with React UI components (`TaskForm`, `TaskFilters`, `TaskList`).
2. Dashboard triggers API calls via `taskApi.ts` using Axios.
3. Spring REST controller receives request, validates payload (`@Valid`).
4. Service layer runs business logic and maps DTO <-> entity.
5. Repository layer executes JPA operations on H2 database.
6. Entity lifecycle updates `createdAt`/`updatedAt`.
7. Response DTO is returned through controller with proper HTTP status.
8. Frontend state updates and shows toast notifications.
9. If errors occur, global exception handler returns structured JSON error payload.

## Notes

- Backend is configured for Java 21. Ensure `JAVA_HOME` points to JDK 21 before running Maven.
- CORS is enabled for frontend origin `http://localhost:5173`.
