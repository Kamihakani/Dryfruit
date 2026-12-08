# Kashmir Dry Fruits E-Commerce

## Structure
- `frontend/` — React 19, Vite, Tailwind, React Router, Axios, Lucide
- `backend/` — Java 21, Spring Boot 3, Spring Security, JPA/Hibernate, Maven
- `database/schema.sql` — MySQL tables and seed products

## Run MySQL
1. Install/start MySQL 8.
2. Run `mysql -u root -p < database/schema.sql`.
3. Configure `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD` for the backend.

## Run backend
```powershell
cd backend
mvn spring-boot:run
```

Backend runs on `http://localhost:8080`.
Admin basic-auth demo credentials: `admin` / `change-me`.
Change this in `SecurityConfig` or replace with persisted/JWT authentication before production.

## Run frontend
```powershell
cd frontend
npm install
npm run dev
```

Frontend runs on `http://localhost:5173`. Copy `.env.example` to `.env` if the API URL differs.

## WhatsApp
The configured click-to-chat number is `+91 7006601277` (`917006601277`). Messages are URL-encoded and do not send automatically.

## Security and production
- Replace the demo admin credentials with database-backed password hashes and role records.
- Set strong environment variables: `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, and production CORS origins.
- Use HTTPS and a real reverse proxy/TLS certificate.
- The app contains no payment gateway or payment SDK. Payment status is always `NOT_APPLICABLE`.
