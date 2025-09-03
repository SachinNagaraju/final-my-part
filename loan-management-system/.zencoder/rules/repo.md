# Repository Overview

## Tech Stack
- **Frontend**: React (MUI, Framer Motion), located in `src/`
- **Backend**: Spring Boot skeleton (Java), located in `backend/`
- **Database**: PostgreSQL (planned) or H2 for local

## Structure (top-level)
- `src/` – React app
- `public/` – static assets for React
- `backend/` – Spring Boot service (src present; build file pending)
- `README.md` – project docs
- `package.json` – frontend dependencies/scripts

## Frontend
- **Dev run**:
  ```bash
  npm install
  npm start
  ```
- Entry: `src/index.js`
- Pages e.g. `src/pages/NewLandingPage.js`

## Backend
- Code root: `backend/src/main/java/com/agastya/loan`
- Resources: `backend/src/main/resources`
- Build tool: **pending** (no `pom.xml`/`build.gradle` found). Choose Maven or Gradle to proceed.
- Planned auth: **Basic Auth only** initially. Endpoints to include:
  - `POST /api/auth/register` (public)
  - `GET /api/auth/me` (authenticated)
  - Optional: `POST /api/auth/forgot-password` and `POST /api/auth/reset-password`

## Database
- Recommended: PostgreSQL for persistence; H2 can be used for quick local dev.

## Next Steps (inputs needed)
- Confirm backend build tool (Maven or Gradle)
- Confirm DB choice and credentials (if PostgreSQL)
- Confirm roles set: CUSTOMER, MAKER, CHECKER, ADMIN
- Confirm auth scope now (minimal vs. full with password reset)

## Notes
- This file helps assistants quickly understand repo layout and planned tasks.