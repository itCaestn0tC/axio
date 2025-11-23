from app.lean_engine.lean_runner import run_lean

class LeanManager:
    """High-level wrapper around Lean execution."""

    def __init__(self):
        pass

    def check_theorem(self, theorem_code: str):
        """
        Accepts a full Lean theorem string, runs it,
        returns stdout + stderr cleanly.
        """

        lean_src = f"""
import Mathlib

{theorem_code}
"""

        result = run_lean(lean_src)

        return {
            "output": result["stdout"],
            "errors": result["stderr"]
        }
