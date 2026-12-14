# Triple Iron Drops — Forge

Forge mod source and CI build matrix for Minecraft 1.18.2 through 1.21.11.

## Intended behavior
- Iron ore and deepslate iron ore raw-iron output is multiplied by 3.
- Fortune is calculated by vanilla first, then the resulting raw-iron stack is multiplied by 3.
- Silk Touch is unchanged because it drops the ore block, not raw iron.
- Other ores are untouched.

## Build
GitHub Actions builds each target in `.github/workflows/build.yml` and uploads one artifact per Minecraft version. When all matrix builds succeed, a GitHub Release is created containing the JAR files.

The workflow does not run Minecraft gameplay tests. Test the generated JAR in the matching Forge profile.

## Current targets
1.18.2, 1.19.2, 1.19.4, 1.20.1, 1.20.4, 1.20.6, 1.21.1, 1.21.4, 1.21.5, 1.21.8, 1.21.11.

Minecraft 26.4 is intentionally not included in this classic ForgeGradle matrix yet because its current Forge development tooling has moved to the ForgeGradle 7 generation and needs a separate port/build configuration. It must not be represented as a completed target until that port compiles.
