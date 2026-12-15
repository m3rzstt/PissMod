# PissMod — Minecraft 1.21.1 / NeoForge

Java 21 project with a GitHub Actions build workflow.

## Current prototype
- `G` toggles the zipper state (the key can be rebound in Minecraft Controls).
- Opening and closing play different vanilla equip sounds.
- Holding right mouse button while opened emits a stream of water-like client particles in the crosshair direction.

## Build on GitHub
1. Create an empty GitHub repository.
2. Upload the contents of this folder to the repository root.
3. Open **Actions** and run **Build PissMod** (or push a commit).
4. Open the successful workflow run and download the `PissMod-1.21.1` artifact.
5. Put the JAR into `.minecraft/mods`. Install NeoForge for Minecraft 1.21.1 and Java 21.

## Important implementation status
This is the first compilable project foundation, not the finished gameplay implementation. The current spray is client-side cosmetic only: persistent 16-second stains, server-authoritative entity/block hits, Sniffer fear AI, and bonemeal-style crop growth are not implemented in this initial scaffold yet. Those require the next development pass with registered networking and server-side handlers.
