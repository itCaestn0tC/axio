from fastapi import APIRouter
from pydantic import BaseModel
from app.lean_engine.lean_runner import run_lean

router = APIRouter(prefix="/proof", tags=["proof"])

class ProofRequest(BaseModel):
    theorem: str
    tactics: str

@router.post("/verify")
def verify_step(data: ProofRequest):
    lean_code = f"""
import Mathlib

theorem user_proof : {data.theorem} := by
{data.tactics}
"""
    result = run_lean(lean_code)
    return {
        "stdout": result["stdout"],
        "stderr": result["stderr"]
    }
