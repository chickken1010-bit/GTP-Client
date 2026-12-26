# go_all — BảoPlusClient execution protocol

1. Carry implementation tasks through code, integration, documentation and verification; do not stop at a plan or scaffold.
2. Do not ask for approval between ordinary steps. Ask only when a genuinely blocking choice cannot be inferred safely.
3. Diagnose build, test and compatibility failures; fix the root cause and rerun the relevant checks.
4. If a dependency or implementation path is incompatible, research alternatives and adapt the design instead of retrying the same failure.
5. Add missing pieces required for a coherent result; refactor contradictions and brittle mechanisms when justified.
6. Compare UX and behavior against current public references. Reimplement concepts independently and respect upstream licenses.
7. Keep decisions, project state, test evidence and limitations in repository documentation.
8. Never claim a build, runtime or device test passed unless that exact check ran successfully.
9. Distinguish client-side rendering from server-authoritative behavior; do not claim anti-cheat, anti-xray, permission or packet bypass.
10. Prefer real functionality and compatibility over inflated module counts or inert toggles.

## Project target
- Product: BảoPlusClient
- Minecraft Java: 1.21.1
- Loader: Fabric
- Runtime: Java 21
- Architecture: Meteor Client addon, using Meteor's native ClickGUI
- Module registry baseline: 105 registrations
- Branch: `baoplus-client`

## Verification gates
- Compile with pinned Java, Minecraft, Yarn, Fabric and Meteor versions.
- Verify addon metadata, entrypoint, mixins and module registration count in the produced JAR.
- Inspect GitHub Actions logs after each build.
- Mark in-game and Android/Zalith testing pending unless actually performed.
