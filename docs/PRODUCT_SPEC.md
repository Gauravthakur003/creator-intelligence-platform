# Product specification

## Product
A multi-tenant-ready creator campaign intelligence workspace for influencer agencies.

## Primary workflow
1. Agency creates a creator record with Instagram username and profile URL.
2. Agency uploads a story screenshot or authorized story media.
3. OCR extracts visible copy; extraction service identifies candidate offers, CTAs, URLs and broad category.
4. Results are persisted and linked to a creator.
5. Analyst reviews and corrects fields before treating them as campaign facts.

## Roadmap
### Phase 1 — MVP foundation (included)
Creator registry, image upload, OCR, extraction candidates, analysis history, SQL persistence.

### Phase 2 — Agency operations
Organizations/workspaces, user roles, campaign records, creator tagging, bulk CSV import/export,
review queue, duplicate detection, audit events and saved filters.

### Phase 3 — Intelligence
Vision-language model integration, confidence scores, brand/product entity resolution,
language detection, campaign matching, creator-level reporting and trend dashboards.

### Phase 4 — Authorized Instagram integration
Meta developer app, supported OAuth flow and approved permissions. Only fetch data the
connected account is authorized to access. Store provenance, retrieval time and permission scope.

## Data quality rules
- Never label a story as paid/sponsored unless the source provides evidence or a reviewer confirms it.
- Preserve raw OCR text and source media provenance.
- Distinguish detected text from inferred entities.
- Show unknown when evidence is missing; do not hallucinate brand, product, reach or engagement.
