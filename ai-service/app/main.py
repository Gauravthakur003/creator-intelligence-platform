from fastapi import FastAPI, UploadFile, File, HTTPException
from PIL import Image
import io, re
try:
    import pytesseract
except Exception:
    pytesseract = None

app = FastAPI(title="Creator Intelligence AI Service", version="1.0.0",
              description="OCR and structured extraction for agency-provided story media.")
URL_RE = re.compile(r"(https?://[\\w.-]+(?:/[\\w/?=&%.-]*)?)", re.I)
OFFER_RE = re.compile(r"\\b(\\d{1,2}%\\s*(?:off|discount)|buy\\s*1\\s*get\\s*1|flat\\s*₹?\\s*\\d+)\\b", re.I)
CTA_WORDS = ["shop now", "buy now", "swipe up", "learn more", "use code", "get yours", "download now"]

@app.get("/health")
def health():
    return {"status": "UP", "ocr_available": pytesseract is not None}

@app.post("/analyze")
async def analyze(file: UploadFile = File(...)):
    if not file.content_type or not file.content_type.startswith("image/"):
        raise HTTPException(400, "Upload an image file.")
    data = await file.read()
    if len(data) > 15 * 1024 * 1024:
        raise HTTPException(413, "Maximum image size is 15 MB.")
    try:
        image = Image.open(io.BytesIO(data)).convert("RGB")
    except Exception:
        raise HTTPException(400, "Image could not be decoded.")
    extracted = ""
    ocr_status = "unavailable"
    if pytesseract is not None:
        try:
            extracted = pytesseract.image_to_string(image).strip()
            ocr_status = "completed"
        except Exception:
            ocr_status = "failed"
    lines = [x.strip() for x in extracted.splitlines() if x.strip()]
    upper = extracted.upper()
    offer = next(iter(OFFER_RE.findall(extracted)), None)
    url_match = URL_RE.search(extracted)
    cta = next((word for word in CTA_WORDS if word in extracted.lower()), None)
    # Conservative extraction: do not hallucinate a brand or product if OCR has no evidence.
    brand = None
    product = None
    category = infer_category(upper)
    return {
        "extracted_text": extracted,
        "text_lines": lines,
        "brand": brand,
        "product": product,
        "offer": offer,
        "call_to_action": cta.title() if cta else None,
        "detected_url": url_match.group(1) if url_match else None,
        "category": category,
        "ocr_status": ocr_status,
        "image_width": image.width,
        "image_height": image.height,
        "confidence_note": "OCR output is evidence for review, not verified campaign truth. Brand/product identification needs a vision model or human confirmation."
    }

def infer_category(text: str):
    mapping = {
        "Beauty & Skincare": ["SERUM", "SKINCARE", "FACE WASH", "MOISTURIZER", "MAKEUP"],
        "Fashion": ["CLOTHING", "FASHION", "OUTFIT", "SHOES", "SNEAKERS"],
        "Food & Beverage": ["CAFE", "FOOD", "RESTAURANT", "SNACK", "DRINK"],
        "Technology": ["PHONE", "LAPTOP", "GADGET", "APP", "SOFTWARE"],
        "Fitness": ["GYM", "FITNESS", "PROTEIN", "WORKOUT"]
    }
    for category, words in mapping.items():
        if any(word in text for word in words):
            return category
    return "Unclassified"
