# Gooodforge

A Fabric mod project scaffold configured for **Minecraft 1.21.11** and **Java 21**.

The repository was initially empty. This commit adds the Gradle/Fabric build configuration and a tiny initializer so the project can be built immediately. Replace the placeholder initializer with the actual Gooodforge source when you are ready.

## Build requirements

- JDK 21
- Gradle 9.9.4 (the GitHub Actions workflow provisions this automatically)

## Build the mod

From the repository root, run:

```bash
gradle build
```

On Windows, run:

```powershell
gradle build
```

The production/remapped mod JAR is written to `build/libs/`. Use the JAR without the `-dev` suffix.

## Automatic GitHub build

Every push, pull request, or manual workflow run triggers the **Build Gooodforge** workflow. Open the repository's **Actions** tab, select the latest successful run, and download the **Gooodforge-Fabric-JAR** artifact.

## Where to put the source

- Java source: `src/main/java/`
- Fabric metadata and other resources: `src/main/resources/`
- Mixin configuration (if the mod uses mixins): `src/main/resources/`

The current entrypoint is `com.azoolotl.gooodforge.Gooodforge`, declared in `fabric.mod.json`. Keep that class or update the entrypoint metadata to match the real source.

## Build versions

Versions are centralized in `gradle.properties`. Update them there when changing Minecraft, Loader, Yarn mappings, Fabric API, Loom, or the mod version.
