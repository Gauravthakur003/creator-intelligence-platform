# Creator Intelligence Platform

An advanced starter system for influencer/creator campaign intelligence.

## Architecture
- `frontend/`: React + TypeScript + Vite dashboard
- `backend/`: Java 21 + Spring Boot REST API + Spring Data JPA + SQL Server
- `ai-service/`: Python FastAPI image-analysis service with OCR extraction
- `infra/`: Docker Compose for SQL Server and local services

## Important Instagram access boundary
This project does **not** scrape Instagram, bypass login, or access private/expired stories.
Use it with story images/videos supplied by an agency/creator, or connect an authorized
Meta/Instagram API integration where the account, permissions, and API product allow it.
A profile URL is stored as a reference; it does not grant access to profile insights or stories.

## Quick start
1. Install Java 21+, Maven, Node.js 20+, Python 3.11+, and Docker Desktop.
2. Copy `.env.example` to `.env` and set a strong SQL Server password.
3. Start SQL Server: `docker compose --env-file .env -f infra/docker-compose.yml up -d sqlserver`
4. Start backend:
   ```bash
   cd backend
   mvn spring-boot:run
   ```
5. Start AI service:
   ```bash
   cd ai-service
   python -m venv .venv
   # Windows: .venv\Scripts\activate
   # macOS/Linux: source .venv/bin/activate
   pip install -r requirements.txt
   uvicorn app.main:app --reload --port 8001
   ```
6. Start frontend:
   ```bash
   cd frontend
   npm install
   npm run dev
   ```

Frontend: http://localhost:5173
Backend API: http://localhost:8080/api
AI service: http://localhost:8001/docs

## Current capabilities
- Creator registry: add/list creator profiles and niches.
- Story image upload to AI service.
- OCR text extraction (requires local Tesseract installation); graceful fallback when OCR is unavailable.
- Rule-based extraction of brand/product/offer/CTA/URL candidates.
- Analysis history and structured JSON response.
- SQL Server persistence for creators and story analyses.
- CORS configured for local frontend development.

## Production work still required
- Implement Meta app review/authorized Instagram Graph API adapter.
- Add authentication/authorization (JWT or enterprise SSO), tenant isolation, audit logs and role permissions.
- Store uploaded media in private object storage (S3/Azure Blob), not local disk.
- Add malware scanning, rate limiting, queue-based processing, retention/deletion policies and monitoring.
- Replace heuristic extraction with a selected vision-language model and evaluate it against a labeled dataset.
- Add consent, copyright, privacy and platform-terms review before processing creator content.

## API outline
- `GET /api/creators`
- `POST /api/creators`
- `GET /api/analyses`
- `POST /api/analyses` (JSON result persistence)
- `POST /api/analyses/upload` (multipart image upload; backend forwards to AI service)
- `GET /api/health`

See `docs/PRODUCT_SPEC.md` and `docs/API_CONTRACT.md`.
