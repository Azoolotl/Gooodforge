# Gooodforge

Fabric mod source/build project for Minecraft 1.21.11 and Java 21.

The uploaded source archive is kept in the repository and the GitHub Actions workflow extracts it, applies the currently defined 1.21.11 compatibility edits, and runs the source project's Gradle build. The production JAR is uploaded as the `Gooodforge-Fabric-JAR` workflow artifact when the build succeeds.

## Build configuration

- Minecraft: 1.21.11
- Java: 21
- Fabric Loader: 0.20.1
- Fabric Loom: 1.20.2
- Gradle on CI: 9.9.4

Open the repository's Actions tab, select the latest **Build Gooodforge** run, and download `Gooodforge-Fabric-JAR` from its Artifacts section after a successful run.

The CI workflow extracts the uploaded ZIP into a temporary directory; it does not build the placeholder scaffold in `src/main/java`.
