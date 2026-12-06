# Porting Record (`26.1.2`)

WorldEdit candidate `v7.2.16-26.1.2-modporter.1` was generated with ModPorter `0.5.0` along `neoforge@1.21.1 -> neoforge@26.1.2` from the NeoForge `1.21.1` Forge-input baseline (`EngineHub/WorldEdit@b04ab0e267285e51bcc064a25cf429f10f9b4aba`).

## Provenance

| Field | Recorded Value |
| --- | --- |
| Upstream repository | https://github.com/EngineHub/WorldEdit.git |
| Upstream commit | `b04ab0e267285e51bcc064a25cf429f10f9b4aba` (prepared Forge input tree `781261ac5a63f3f15d79d83bb487bb3e2972d46d`) |
| Upstream license | GNU GPL v3.0 (`LICENSE.txt`) |
| Generator | [ModPorter v0.5.0 Developer Preview](https://github.com/CrabMods/modporter/releases/tag/v0.5.0) |
| Generator source commit | `e21c7233c1e607dc48a1f534fae3248b3d86113e` |
| Producer JAR | `modporter-0.5.0-all.jar` (`sha256: 0e032289249f1246c31a2c723b74ed24b136bf23559c771280d79bbade16ea94`) |
| Candidate JAR | `worldedit-forge-mc26.1.2-7.2.16-SNAPSHOT-dist.jar` (`4,563,426` bytes) |
| Candidate JAR SHA-256 | `64bc68e6aefaa3f69a88cb771368edb877dbd8868196c71765634dbc0869a3a2` |
| Acceptance receipt SHA-256 | `30bfbdde660c8e47bdce94536e6167d0f45353bf4da30103f41df99cd5693454` |
| Source module & task | `:worldedit-forge` / `:worldedit-forge:shadowJar` |
| Route & stack | `neoforge@1.21.1 -> neoforge@26.1.2` (`NeoForge 26.1.2.126`, Java `25`, Gradle `9.2.1`, ModDevGradle `2.0.148`) |

## Recorded Validation (`we-fe21c723`)

| Lane | Process Starts | World Loads | Scenarios | Unknown Log Findings | Run Receipt SHA-256 |
| --- | --- | --- | --- | --- | --- |
| `server` | 1 | 1 | 2 | 0 | `c06146997a67f901e52851e8c5a9b0bf5069719bd88a31e204a022ee1dbf1c5e` |
| `gametest` | 1 | 1 | 2 | 0 | `d1fadb9d534ad6e93707398f155059c28574ca14a8b799151ba6faa8c2ea5280` |
| `client` | 1 | 1 | 4 | 0 | `690d88a976261e272dde518794f3db96571002a23f2d176cfba24af4418865d1` |

- `upstreamJavaFilesUnchanged`: `36`, `compiledClassEntries`: `134`, `packagedResourceEntries`: `24`.
- ShadowJar accounting: `2,224` entries (`1,949` identical, `274` relocated classes from `org.antlr.v4` -> `com.sk89q.worldedit.antlr4`, `1` manifest); relocated-class check `sha256: 660d34ced210ec676e21bbf4d5255356e5b178f72a5bb8780b3d8af80b078888`.

## Reproduce Generation

```sh
java -jar modporter-0.5.0-all.jar port \
  --src ./worldedit-1.21.1 \
  --out ./worldedit-26.1.2 \
  --from neoforge@1.21.1 \
  --to neoforge@26.1.2 \
  --experimental \
  --add-tool-credit
```

Repository sanitization removed only the benchmark-runner `clientWorld` run configuration in `worldedit-forge/build.gradle.kts`, internal `.modporter/` caches, and upstream EngineHub `.github/` CI files before publishing this branch.
