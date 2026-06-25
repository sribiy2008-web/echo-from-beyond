# EchoFromBeyond (Forge 1.16.5)

Safe ARG horror mod. Computer-like events are simulated inside Minecraft only. Screenshots use the Minecraft framebuffer and save to `.minecraft/echo_screenshots`. Fake crashes use GUI screens and fake text reports in `.minecraft/echo_reports`.

## Build
1. Install JDK 8.
2. Open this folder in terminal.
3. If Gradle wrapper is absent, use a Forge MDK 1.16.5 wrapper or install Gradle 7.6 and run `gradle wrapper --gradle-version 7.6`.
4. Run `./gradlew build` or `gradlew.bat build`.
5. Put `build/libs/EchoFromBeyond-1.16.5-1.0.0.jar` into `.minecraft/mods` with Forge 1.16.5.

## Commands
`/echo start`, `/echo reset`, `/echo stage <number>`, `/echo summon`, `/echo anomaly`, `/echo final_crash`, `/echo debug_crash` (disabled by config).
