# Dragon Visual (Fabric 1.21.11)

Fresh code; nothing is copied from other clients.

## Build
Push the folder to a GitHub repository. Actions runs `.github/workflows/build.yml`
and the jar is under the run's "Artifacts" as `dragon-visual`.

Locally (JDK 21 and Gradle 9.5.0): `gradle build`, output in `build/libs/`.
Run the jar with Fabric Loader and Fabric API.

## Use
Right Shift opens the menu. Click a module to toggle it.

## Add a module
Extend `Module` in `module/impl`, then add it to the list in `ModuleManager`.
