from fastapi import APIRouter
from app.templates.generator import limit_linear_template

router = APIRouter(prefix="/generate", tags=["problems"])

@router.get("/limit-linear")
def generate_limit_problem():
    return limit_linear_template()
