import Mathlib

example : Tendsto (fun n : ℕ => (1 : ℝ) / (n + 1)) atTop (𝓝 0) := by
  simpa using tendsto_one_div_add_atTop_nhds_0_nat
