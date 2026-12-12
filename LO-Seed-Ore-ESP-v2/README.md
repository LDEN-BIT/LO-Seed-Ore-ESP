# LO Seed Ore ESP — Minecraft Java 1.21.11

Fabric client mod project using Java 21 and Mojang mappings.

Seed configured: `6608149111735331168`

## Keybinds
- `-`: Toggle Ore ESP state
- `=`: Toggle tracer state
- `[`: Previous ore type
- `]`: Next ore type

The HUD appears in the upper-left while in a world and displays version, seed, toggle states, and selected ore.

## Important feature status
This build adds a visible HUD and working keybind state toggles. **It does not yet calculate seed-based ore coordinates, draw ore outlines, or draw tracer lines.** The HUD explicitly shows this status. A real predictor must reproduce Minecraft 1.21.11's exact ore placement algorithms for the correct dimension, chunk positions, and world-generation settings; toggles alone cannot create that functionality.

## GitHub build
Upload the contents of this project to the repository root (do not place them inside another `LO-Seed-Ore-ESP` folder). The workflow is at `.github/workflows/gradle.yml`. Open Actions and run `Build LO Seed Ore ESP`; download the `LO-Seed-Ore-ESP` artifact from a successful run.

Use Fabric Loader for 1.21.11 and install Fabric API in the same instance. The mod JAR goes in `%appdata%\.minecraft\mods`.
