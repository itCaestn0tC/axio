import Lake
open Lake DSL

package axio_lean

require mathlib from git
  "https://github.com/leanprover-community/mathlib4" @ "master"

@[default_target] lean_lib AxioLean where
  srcDir := "AxioLean"
