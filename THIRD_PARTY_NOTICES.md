# Upstream research and license boundaries

No source files from third-party hacked clients or anti-cheat plugins are copied into this branch. No Matrix JAR, license key, or private server configuration is included. The following public projects were reviewed as architectural/performance references only; they are not shaded, bundled, or redistributed by this project.

| Project | Relevant published information | License / handling |
|---|---|---|
| Matrix AntiCheat docs | Server-side checks and supported server versions | Proprietary plugin; documentation only, no code or JAR reused |
| Sodium | Client rendering optimization; a 1.21.1 Fabric build exists | PolyForm Shield 1.0.0; not copied or bundled |
| Lithium | General game-logic optimizations; 1.21.1 Fabric releases exist | LGPL-3.0-only; not copied or bundled |
| ImmediatelyFast | Client immediate-mode rendering optimization; 1.21.1 Fabric builds exist | LGPL-3.0-or-later; not copied or bundled |
| FerriteCore | Memory optimizations; 1.21.1 Fabric release exists | MIT; not copied or bundled |
| Entity Culling | Client-side visibility culling; 1.21.1 Fabric releases exist | tr7zw Protective License; not copied or bundled |

Reference pages:
- Matrix 8: https://matrix.rip/blog/introducing-matrix-8
- Matrix checks: https://docs.matrix.rip/modern/en/checks
- Sodium: https://modrinth.com/mod/sodium/version/mc1.21.1-0.8.12-fabric
- Lithium: https://modrinth.com/mod/lithium/version/mc1.21.1-0.15.4-fabric
- ImmediatelyFast: https://modrinth.com/mod/immediatelyfast/version/1.6.14+1.21.1-fabric
- FerriteCore: https://modrinth.com/version/sOzRw3CG
- Entity Culling: https://modrinth.com/mod/entityculling/version/yllJFBpU

These are optional separate mods, not dependencies of the GTP Matrix Safe JAR. Check each project's current compatibility notes before adding it to a launcher profile. In particular, Sodium's official compatibility notes warn that Android devices using OpenGL translation layers such as GL4ES or ANGLE are unsupported; do not assume that a desktop Sodium setup will work in Zalith/Pojav-style Android environments.

If source code from any of these projects is copied into GTP later, the exact source revision, file-level notices, license obligations, and redistribution terms must be reviewed before merging.
