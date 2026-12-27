# VEXORA 0.0.2 — PATCH 5 STATUS

## Source implementation
- [x] Watermark + FPS + Ping as one configurable line
- [x] Coordinates HUD
- [x] Armor HUD using equipped Minecraft ItemStacks
- [x] Pearl and Combat cooldown HUD using vanilla-exposed progress
- [x] Potion effects with remaining duration
- [x] Read-only inventory item grid
- [x] Enabled-module ArrayList
- [x] Keybinds list for modules with assigned keybinds
- [x] Independent saved positions for HUD blocks
- [x] Chat-screen drag editing via Screen Mixin (needs GitHub build validation)
- [x] Target HUD module: crosshair player detection
- [x] Sigma / Modern first-pass layouts
- [x] Modern hand and armor ItemStacks
- [x] Health smoothing / show-hide interpolation

## Verification
- [x] Core test harness: 51 checks passed
- [ ] Gradle build on Java 21
- [ ] GitHub Actions artifact verification
- [ ] Launch in Minecraft 1.21.11
- [ ] Verify chat drag behavior in-game
- [ ] Verify HUD positions persist after restart
- [ ] Verify target HUD for real players and different server conditions

## Deferred
- Ambiance / Fog Editor
- Full ClickGUI layout repair and comprehensive animation polish
- Advanced cooldown tracking beyond vanilla-exposed item cooldowns
