import subprocess
import uuid
import os
from pathlib import Path

LEAN_PROJECT = Path("C:/Users/Kohaku/Axio/lean/axio_lean")

TEMP_DIR = LEAN_PROJECT / ".axio_temp"

def run_lean(code: str):
    """Runs dynamic Lean code in a tempfile inside Lean project."""

    TEMP_DIR.mkdir(exist_ok=True)

    file_id = uuid.uuid4().hex
    lean_file = TEMP_DIR / f"temp_{file_id}.lean"

    lean_file.write_text(code, encoding="utf-8")

    result = subprocess.run(
        [
            "lake", "env", "lean",
            lean_file
        ],
        cwd=str(LEAN_PROJECT),
        stdout=subprocess.PIPE,
        stderr=subprocess.PIPE,
        text=True
    )

    return {
        "stdout": result.stdout,
        "stderr": result.stderr
    }
