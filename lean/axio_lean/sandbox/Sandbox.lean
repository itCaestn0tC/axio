import Mathlib

/--
  This module provides a simple Lean sandbox that:
  • receives Lean code (from backend)
  • checks if it compiles
  • outputs goals + errors
  • is stateless (safe for Docker execution)

  The backend will dynamically inject user tactics into
  the placeholder:  `-- INSERT_TACTICS_HERE`
-/

def axioProofSkeleton : String :=
"import Mathlib

theorem axio_temp_theorem : True := by
  -- INSERT_TACTICS_HERE
  trivial
"

#eval axioProofSkeleton
