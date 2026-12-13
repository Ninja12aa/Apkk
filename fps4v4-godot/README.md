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

## Créditos
Personaje jugable/aliados: **«Rochelle - L4D2»** de xXarchiXx — https://sketchfab.com/3d-models/rochelle-l4d2-ec3e562b5cb24f368d3029122cebc4b0 — licencia CC BY 4.0 (se debe mantener esta atribución). El personaje original pertenece a Valve; revisa si te sirve para un uso público/comercial.
El .glb no trae animaciones: caminar, apuntar, agacharse y morir se animan por código sobre los huesos (`scripts/gfx.gd`, clase `Surv`).

## Animaciones
Pack «Pistol Starter 27A» (MocapOnline / Motus Digital, esqueleto MotusMan_v55): idle, caminar, trotar, agachado, salto. Se retargetearon al esqueleto Valve de Rochelle con `tools/bake_anims.gd` (método de dirección de huesos + deltas) y se guardaron en `assets/survivor_anims.res`. Los FBX originales NO se incluyen en el repo (`src_anims/` está ignorado); revisa la licencia del pack antes de publicar. Mirar arriba/abajo, retroceso y marcha lateral se resuelven por código encima de las animaciones.

## Armas 3D (créditos y licencias)
- **M16 Green Scratches** y **Machete Blue Flames (Glowing)** — jance (https://sketchfab.com/spyfire01) — **CC BY-SA 4.0** (atribución + compartir igual: las adaptaciones de esos modelos deben quedar bajo la misma licencia).
- **w_shotgun_spas** — ~Drift~ (https://sketchfab.com/QuickDriftVR) — CC BY 4.0.
Uso: Fusil = M16, Escopeta = SPAS, nueva arma cuerpo a cuerpo (tecla 6) = Machete (120 de daño, golpea hasta 3 zombis delante). Subfusil, pistola y francotirador siguen con modelos de cajas.

## Mapa: «Calle Muerta» (propio, estilo apocalipsis zombi)
Diseño original generado con `node tools/gen_map.mjs` → `data/map.json` (116×92 m, ~280 cajas con colisión): calle principal con coches abandonados y barreras, edificios con interior (apartamentos, tienda, oficina, diner, almacén) con puertas y ventanas, gasolinera, parque con autobús volcado, callejones y patios traseros, y la **casa segura** al este donde empieza el equipo (zombis llegan desde cualquier punto lejano y fuera de vista, incluidos interiores). El script comprueba la conectividad de la rejilla de navegación (8660 de 8680 celdas alcanzables desde la casa segura). El mapa anterior quedó en `data/map_industrial.json`. Sin material de terceros.

## Fase 2 – combate y IA (estado honesto)

Hecho y probado en render headless (no probado en dispositivo Android real):
- 8 armas (fusil M16, fusil de ráfaga de 3, subfusil, escopeta, pistola, francotirador, ametralladora ligera, machete). Recarga táctica (más rápida con cargador no vacío).
- Granadas (G / botón GRANADA, 3 por oleada, fuse 2,2 s, daño en área con falloff y línea de visión).
- IA de zombis con máquina de estados: Idle, Patrol, Detect, Chase, Attack, Search, Investigate, Stagger, Dead; percepción por cono de visión + línea de visión + oído (el ruido de disparos/explosiones atrae zombis).
- Tipos: normal, rápido, tanque, jefe y **explosivo** (detona al morir/atacar).
- Zombis con esqueleto real (mismo rig de 117 huesos que los supervivientes, animaciones walk/jog/idle + postura de zombi por código: brazos al frente, torso encorvado, tambaleo, caída).

NO hecho todavía (la especificación pedía Unity; se decidió continuar en Godot): multijugador online 4v4 autoritativo, progresión/backend, mapas "Fábrica" y "Operación", miras holográfica/punto rojo/telescópica, animaciones en primera persona, reposicionado de botones táctiles y persistencia de ajustes, perfiles de calidad/LOD.
