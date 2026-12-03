# Student Assignment Tracker

A three-tier college cloud-computing project: React (frontend), Spring Boot Java 21 (REST API), and PostgreSQL (database).

## Prerequisites
- Windows 11, Java JDK 21, Maven 3.9+, Node.js 22+, npm, PostgreSQL 16+.
- A PostgreSQL database named `assignment_tracker`, created using pgAdmin 4.

## 1. Run the backend (VS Code PowerShell terminal)
Open the extracted project folder, then:

```powershell
cd backend
$env:DB_PASSWORD = Read-Host "Enter PostgreSQL password"
mvn spring-boot:run
```

**Important:** If your password is displayed while typing, keep your screen private. The variable lives in this terminal only; do not commit it to Git. If your PostgreSQL username differs from `postgres`, set `$env:DB_USERNAME = 'your_database_user'` before running Maven.

Verify:
- http://localhost:8080/actuator/health should show `{"status":"UP"}`.
- http://localhost:8080/api/assignments should show `[]` initially.

If you want the password prompt to hide typing, use:

```powershell
$securePassword = Read-Host "PostgreSQL password" -AsSecureString
$env:DB_PASSWORD = [System.Net.NetworkCredential]::new('', $securePassword).Password
```

## 2. Run the frontend (second VS Code PowerShell terminal)
From the project root:

```powershell
cd frontend
npm.cmd install
npm.cmd run dev
```

Open http://localhost:5173. On some Windows systems `npm` is blocked by PowerShell policy; `npm.cmd` avoids the blocked `.ps1` shim.

## 3. Test the app
Create an assignment, edit it, mark it completed, filter, delete. Reload the browser: items should persist in PostgreSQL. Data is stored in the database, not in browser storage.

## Troubleshooting
- `mvn` not recognized: Maven `bin` is not on your PATH; restart VS Code after adding it.
- Database connection refused: ensure PostgreSQL service is running on localhost port 5432.
- Authentication failed: verify the PostgreSQL username/password. Do not paste passwords into chat.
- React cannot connect: backend must be running on port 8080; see backend terminal for errors.
- Port already in use: stop the conflicting program before retrying.

## API routes
- `GET /api/assignments`
- `GET /api/assignments/{id}`
- `POST /api/assignments`
- `PUT /api/assignments/{id}`
- `DELETE /api/assignments/{id}`
- `GET /api/assignments?status=COMPLETED`

Sample POST payload:
```json
{"title":"Cloud project report","course":"Cloud Computing","description":"Add screenshots","dueDate":"2026-12-15","status":"PENDING"}
```

## Free-cloud deployment plan (optional, after local testing)
- GitHub: host the source code (do not commit credentials or `.env` files).
- Neon Free: hosted PostgreSQL. Configure `DATABASE_URL`, `DB_USERNAME`, and `DB_PASSWORD` in hosting environment settings; use a Java JDBC-style URL and the provider's required SSL settings.
- Render Free: deploy `backend` Dockerfile. Configure DB env vars and `ALLOWED_ORIGINS` to your deployed frontend origin. Free instances may sleep while idle.
- Cloudflare Pages Free: deploy `frontend` with build command `npm run build` and output directory `dist`. Set `VITE_API_URL` to the public Render HTTPS base URL at build time.

Free plans have limitations and can change. Verify current terms before enabling any service. Do not enter billing details or upgrade unless you choose to.

## Notes
- This is a learning starter, not a hardened production service. For a classroom demo, it has no login; do not store personal or sensitive information in it. If deployed publicly, anyone knowing the URL may access and modify assignments.
- Hibernate uses `ddl-auto=update` for teaching convenience. For production, prefer versioned migrations.
