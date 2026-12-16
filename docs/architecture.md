# Spatial Agent Inspector — Architecture Blueprint

## 1. Spatial Workspace Layout (PICO OS 6 Shared Space)

Rather than collapsing multi-agent execution traces into a scrolling text log, **Spatial Agent Inspector** arranges three ergonomic spatial panels in an arc around the operator inside PICO OS 6 Shared Space:

1. **Center Panel — Execution Graph Canvas (1.2m × 0.75m, depth 1.5m):**
   - Renders `AgentNode` entities (`PLANNER`, `WORKER`, `VERIFIER`, `TOOL_GATE`) arranged by execution step and branch.
   - Displays directional `ToolEdge` links color-coded by risk tier (`LOW`, `MEDIUM`, `HIGH`).
   - Gaze-pinch on any node focuses it and populates the right-hand inspector panel.

2. **Right Panel — Tool Payload Inspector (0.65m × 0.75m, angled 20° inward):**
   - Shows the selected node's role, model/runtime label, tool name, arguments, and policy verdict.
   - Highlights any detected invariant violation (e.g., an agent attempting to self-approve a production mutation).

3. **Left Panel — Deterministic Approval Gate Queue (0.65m × 0.75m, angled 20° inward):**
   - Lists all `PENDING` high-risk gates extracted from the active `AgentTraceSession`.
   - Provides explicit **Approve** and **Reject** spatial actions backed by `ApprovalGateController`, recording an immutable decision timestamp and operator note in memory.

## 2. Data Flow & Synthetic Isolation

```text
sample-data/synthetic_trace_01.json
        │
        ▼
  TraceLoader (org.json parser + graph integrity check)
        │
        ▼
  AgentTraceSession (immutable nodes, edges, initial gates)
        │
        ▼
  ApprovalGateController (deterministic state transitions)
        │
        ▼
  MainSpatialActivity (PICO OS 6 Spatial UI surface)
```

All sample traces are 100% synthetic benchmark fixtures containing no real credentials, endpoints, or personal data.

## 3. Interaction & Accessibility Design
- **Gaze + Pinch Primary Input:** Every interactive gate button enforces a minimum angular target size suitable for PICO OS 6 eye-tracking + pinch comfort.
- **Zero-Clutter Hierarchy:** Only one node payload is expanded at a time to preserve legibility on dual-eye MicroOLED / Emulator viewports.
- **Emulator-First Verification:** All layouts and state transitions are verified on the official PICO OS 6 Emulator with keyboard/mouse simulation before APK packaging.
