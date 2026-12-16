# Spatial Agent Inspector (PICO OS 6 / Spatial SDK)

An open-source spatial debugging and governance console for multi-agent AI workflows, built natively in **Kotlin** with the **PICO Spatial SDK** for the **Build with AI: PICO Space Program**.

## Problem
Monitoring autonomous multi-agent systems in flat 2D terminal logs makes it difficult to trace parallel tool calls, detect privilege escalation, or review human-in-the-loop approval gates quickly.

## Solution
**Spatial Agent Inspector** renders agent execution graphs as interactive 3D spatial panels inside **PICO OS 6 Shared Space**:
- **Execution Graph Panel:** Visualizes planner, worker, and verifier agent nodes with directional tool-call edges.
- **Tool Payload Inspector:** Displays structured parameters and policy-check status for any selected node.
- **Deterministic Approval Gate:** Lets operators inspect and approve/reject flagged actions in spatial UI before execution continues.

*All traces and payloads in `sample-data/` are 100% synthetic benchmark fixtures.*

## Tech Stack
- **Platform:** PICO OS 6 (targeting the official PICO Emulator)
- **Track:** Android Track — PICO Spatial SDK (Kotlin)
- **Workflow:** Built with AI coding agents + PICO CLI

## Repository Layout
- `docs/architecture.md` — Spatial UI panel topology, interaction model, and trace schema.
- `sample-data/synthetic_trace_01.json` — Synthetic multi-agent execution trace with a flagged approval gate.
- `app/src/main/kotlin/com/ehabkhedr/spatialinspector/` — Kotlin data models, JSON trace loader, approval gate state machine, and spatial entry activity.

## Prerequisites & Build Instructions
1. Install **Android Studio (2026.1.4+ recommended)** on a machine with at least **16 GB RAM** and **40 GB free disk space**.
2. Install the **PICO Spatial Plugin** from JetBrains Marketplace and download the matching **PICO OS 6 Emulator** and **Spatial Editor** (same major.minor version).
3. Clone this repository (`ehabkhedrfathy/spatial-agent-inspector`) and open it in Android Studio.
4. Build the debug APK (`./gradlew assembleDebug`) and deploy to the **PICO OS 6 Emulator**.

## Roadmap
- [x] Architecture blueprint and synthetic trace schema
- [x] Kotlin data models, trace loader, and deterministic approval gate state machine
- [ ] PICO Spatial SDK 3D panel bindings and gaze-pinch selection in Spatial Editor
- [ ] PICO OS 6 Emulator verification, APK release, and <3-min demo video

## License
MIT License — see [LICENSE](LICENSE) for details.
