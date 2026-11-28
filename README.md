# Student Management System — CODTECH Task 1

## Internship details
- **Intern ID:** [Enter your official Intern ID]
- **Full Name:** [Enter your full name]
- **No. of Weeks:** [Enter the duration shown in your offer letter]
- **Project Name:** Student Management System
- **Project Scope:** A full-stack CRUD application to add, view, update, and delete student records using React, Java Spring Boot, Spring Data JPA, and an H2 database.

## Features
- Add a student with name, email, course, and year of study.
- View all saved student records.
- Edit an existing student.
- Delete a student after confirmation.
- Basic input validation and user feedback.

## Technology stack
- Frontend: React, Vite, CSS
- Backend: Java 17, Spring Boot, Spring Web, Spring Data JPA
- Database: H2 file database

## Run locally
### Backend
1. Install Java 17 and Maven.
2. Open a terminal in the `backend` folder.
3. Run `mvn spring-boot:run`.
4. The API starts at `http://localhost:8080`.

### Frontend
1. Install Node.js 18 or later.
2. Open another terminal in the `frontend` folder.
3. Run `npm install`.
4. Run `npm run dev`.
5. Open the local URL printed by Vite (usually `http://localhost:5173`).

## API endpoints
| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/students` | List students |
| POST | `/api/students` | Add a student |
| PUT | `/api/students/{id}` | Update a student |
| DELETE | `/api/students/{id}` | Delete a student |

## Project structure
- `frontend/` — React user interface
- `backend/` — Spring Boot REST API and H2 database configuration
- `screenshots/` — Add genuine screenshots of the running application here

## Screenshots
Add screenshots of the running application and CRUD operations to the `screenshots/` folder before final submission.

## Submission checklist
- [ ] Replace all internship detail placeholders above with accurate information.
- [ ] Run and test the frontend and backend.
- [ ] Add genuine application screenshots to `screenshots/`.
- [ ] Upload the complete project to a unique GitHub repository.
- [ ] Submit the repository URL on the CODTECH portal.
