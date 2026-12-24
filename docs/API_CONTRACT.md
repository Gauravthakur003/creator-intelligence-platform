# API contract

Base URL: `http://localhost:8080/api`

## Creators
`GET /creators` — list creators.
`POST /creators` — create `{ "username":"creator", "profileUrl":"https://instagram.com/creator", "niche":"Beauty" }`.
`DELETE /creators/{id}` — delete creator.

## Analyses
`GET /analyses` — list saved story analyses.
`POST /analyses/upload` — multipart fields:
- `file`: image file (required)
- `creatorUsername`: optional creator username
- `sourceUrl`: optional URL reference

Response includes `analysis_id`, `extracted_text`, `offer`, `call_to_action`,
`detected_url`, `category`, `ocr_status`, and evidence/quality note.

## AI service
`POST http://localhost:8001/analyze` — multipart image field named `file`.
`GET http://localhost:8001/health` — health and OCR availability.
