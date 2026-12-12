# LO Seed Ore ESP — Fabric 1.21.11 project starter

Target: Minecraft Java 1.21.11, Fabric, Java 21.

Seed configured in the starter: `6608149111735331168`

## Important status

This ZIP is a **buildable Fabric mod starter**, not a finished seed-prediction ESP.
It currently registers a client initializer but does **not** calculate ore coordinates,
draw ore outlines, or draw tracers. A genuine seed-based predictor must reproduce
Minecraft 1.21.11's exact placed-feature/random-generation behavior and account for
dimension, chunk coordinates, world-generation settings, and version-specific changes.
I am not labeling a placeholder as a working ESP.

## Build it on GitHub (no Codespaces)

1. Sign in to GitHub and create a new repository, e.g. `LO-Seed-Ore-ESP`.
2. Upload the **contents** of this ZIP (not the ZIP file itself) to the repository.
   Keep `.github/workflows/gradle.yml` in that exact folder path.
3. Open the repository's **Actions** tab.
4. Select **Build LO Seed Ore ESP** and click **Run workflow** (or push a commit).
5. Wait for the workflow to finish successfully.
6. Open the completed workflow run, scroll to **Artifacts**, and download `lo-seed-ore-esp`.
7. Extract the downloaded artifact ZIP. The `.jar` inside `build/libs` is the mod file.
8. Put that JAR in your Minecraft `mods` folder alongside Fabric API, then launch
   Minecraft 1.21.11 with Fabric.

## Build locally on Windows

Install a Java 21 JDK. Open PowerShell in this project folder and run:

```powershell
gradle build
```

The output JAR will be in `build\libs`.

## Next implementation work

- Exact 1.21.11 seed-based ore placement predictor.
- World/dimension and chunk-aware prediction.
- Ore-specific outline rendering and per-ore enable switches.
- Matching colored tracer rendering, distance limit, and independent toggle.
- GUI/keybinds and configuration persistence.
