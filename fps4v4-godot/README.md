# Zombie Squad (Godot 4.4)

Versión del juego sobre el motor **Godot 4** (renderer Compatibility/OpenGL: luces y sombras dinámicas, ACES, niebla, glow, materiales PBR con normal map, CharacterBody3D, física y raycast del motor).
4 supervivientes (tú + 3 aliados IA) contra oleadas de zombis. Cámara en 3ª persona (V alterna 1ª), 5 armas libres, tienda entre oleadas, mapa Industrial District.

## Ejecutar / exportar
- Godot 4.4.1 (`--path fps4v4-godot`). El mapa y las armas salen de `data/*.json` (generados con `node tools/export_map.mjs` desde el simulador JS anterior).
- APK: `godot --headless --path . --export-debug Android dist/zombie-squad-debug.apk` (plantillas 4.4.1 + Android SDK/JDK 21; ver `export_presets.cfg`).

## Controles
PC: WASD, ratón, clic der. mira, 1-5/Q/rueda armas, R, V cámara, B tienda, Shift/Ctrl, Esc.
Móvil: joystick izquierdo, arrastrar a la derecha para girar, botones en pantalla (disparar activa la mira + asistencia de puntería).

## Estado real
Probado (headless con xvfb + render por software): carga, mapa con texturas/sombras, aliados, zombis de los 4 tipos, oleadas hasta la 20, fin de partida, HUD, capas táctiles dibujadas, exportación e firma del APK.
NO probado: dispositivo Android real (rendimiento, controles táctiles reales), audio real.
NO incluido respecto a la versión web: multijugador online (el servidor Node usa otro protocolo), modo Bomba 4v4, texturas 4K, modelos riggeados.
