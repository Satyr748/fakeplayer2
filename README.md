# FakePlayers (Fabric / Minecraft 1.21.11)

GitHub-ready source project scaffold for the server-side FakePlayers addon.

## Important status
This repository contains the build setup and uploaded VexBot dependency. The passive fake-player feature (up to 200 stationary player entities, no PvP AI) is **not implemented yet**. VexBot's public API spawns combat bots; simply calling it would not satisfy the requested stationary-NPC behavior. This project intentionally does not claim that feature is finished.

## Build
Requires Java 21.

```bash
./gradlew build
```

The output JAR will be in `build/libs/`.

## GitHub
Create a repository named `FakePlayers`, upload these files, then use **Actions** to run the build workflow. Once it succeeds, download the build artifact from the workflow run.

## VexBot dependency
The supplied VexBot JAR is stored in `libs/` and used as a compile dependency. Keep the matching VexBot version installed on the server.

## Target
- Minecraft 1.21.11
- Fabric Loader 0.19.3+
- Fabric API
- Java 21
