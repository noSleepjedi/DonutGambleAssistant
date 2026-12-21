# Donut Gamble Assistant (Fabric 26.3)

A **client-side tracker and private simulation UI** for the 9-slot gamble layout shown in the supplied screenshot. It does not manipulate Donut SMP, alter packets, bypass server rules, or force wins/losses on the server.

## Current features
- Right Shift opens the assistant.
- F8 records a win; F9 records a loss.
- WIN / LOSE / RESET controls update local statistics.
- Detects container screens whose title contains `gamble`, `coinflip`, `coin flip`, or `bet`, and displays a toast-style chat-bar notice on entry.
- Shows the first 18 slots from a detected container as HOST top row (slots 1–9) and VIEWER bottom row (slots 10–18).

## Important limitation
The server controls the actual gamble and inventory contents. This client-only version cannot read Donut SMP's private gamble outcome or guarantee either player's result. The automatic detector is title-keyword based; if Donut SMP uses a generic chest title, the screen will not be detected until the title matcher is adjusted. Item capture reads the first 18 client-visible menu slots only; verify that Donut SMP uses this exact slot ordering before relying on the display. The assistant does not send gameplay actions.

## Build
Minecraft 26.3 requires Java 25. Install JDK 25 and a recent Gradle 9.x installation, then from this folder run:

```bash
gradle build
```

The built mod will be in `build/libs/`.

## Install
1. Install Fabric Loader for Minecraft 26.3.
2. Install the matching Fabric API for 26.3.
3. Put the built `donut-gamble-assistant-1.0.0.jar` in `.minecraft/mods`.
4. Launch the Fabric 26.3 profile.

## Keybinds
- Right Shift: open assistant
- F8: record win
- F9: record loss

This is an early source project and has not been compiled or runtime-tested in this environment. The build environment available here has Java 21, while Minecraft 26.3 requires Java 25, and Gradle is not installed. The exact 26.3 build versions are set in `gradle.properties`; see Fabric's current version guidance before building.
