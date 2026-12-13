# FPS 4v4 — Bomba Táctica (versión vertical)

Shooter táctico 4 vs 4 (atacantes vs defensores) con **servidor autoritativo**, mapa propio, economía, rondas y bots.
Cliente: Three.js (WebGL) · Servidor: Node.js + WebSocket · Empaquetado Android: Capacitor (APK).

> Estado honesto: esto es una **versión vertical jugable** (1 mapa, 5 armas, 1 modo). NO es Unreal Engine 5 ni contenido AAA;
> ver "Lo que NO está hecho" al final.

## Arrancar

```bash
# Servidor dedicado (también sirve el cliente web en http://IP:8080)
cd fps4v4/server && npm i && node server.js 8080

# Cliente web: abrir http://IP:8080  ·  APK: dist/fps4v4-debug.apk (escribe IP:8080 en "Servidor")
# Entrenamiento offline (sin servidor): botón "Entrenamiento" (usa el MISMO código de partida en local)
```

Matchmaking: "Partida online" entra a una sala pública con hueco (si no hay, crea una); con un código en "Sala privada" se crea/une
una sala privada. Los huecos libres los ocupan bots (4 por equipo siempre).

## Reglas (Bomba Táctica)
- 4 atacantes vs 4 defensores. Fase de compra 10 s → ronda 100 s → fin de ronda 5 s.
- Un atacante lleva la bomba: en el sitio **A** o **B** mantén **E** 3,2 s quieto para plantar (explota a los 35 s).
- Defensores: mantén **E** junto a la bomba 5 s para desactivar.
- Gana la ronda: eliminar al rival (si la bomba no está plantada, los atacantes eliminados pierden), explosión, desactivación o fin de tiempo (defensores).
- 12 rondas con cambio de bandos tras la 6ª; primero a 7; si empatan, ronda decisiva.
- Economía: inicio $800, victoria $3000, derrota $1400+$500/racha, plantar $300, kills según arma. Compra: B.

## Arquitectura (por módulos)

| Módulo | Archivo | Contenido |
|---|---|---|
| Simulación compartida | `www/shared/sim.js` | Armas, mapa (Industrial District), movimiento/colisión, raycast, zonas de daño, navegación (rejilla + A*) |
| GameModes / Economy / AI | `www/shared/match.js` | Rondas, fases, bomba, economía, compra, daño por zonas + armadura, asistencias, **bots**, instantáneas con filtro de visibilidad |
| Multiplayer / Matchmaking | `server/server.js` | WebSocket, salas rápidas/privadas, reconexión por token, anti-flood, difusión de snapshots |
| Cliente (Characters, UI, Audio, VFX) | `www/game.js`, `www/assets.js`, `www/index.html` | Render, predicción + reconciliación, interpolación, HUD, minimapa, compra, marcador, audio 3D, efectos |
| Materiales PBR del mapa | `www/pbr.js` | Albedo + normal + rugosidad procedurales (hormigón, ladrillo, madera, contenedores, asfalto) y decal de suelo |
| Personajes / Armas (arte) | `www/assets.js` | Texturas procedurales, soldados animados, 5 modelos de arma, viewmodel, partículas, decals |
| Android | `android/`, `capacitor.config.json` | APK (Capacitor) |

### Red
- 30 Hz de simulación en el servidor; el cliente envía un input por tick (`seq, f, s, yaw, pitch, botones, vt`).
- **Predicción** del movimiento propio con el mismo `stepPlayer` + **reconciliación** al recibir `ack`.
- **Interpolación** de jugadores remotos (100 ms) y **compensación de latencia** en disparos: el servidor rebobina hasta 250 ms las hitboxes con `vt`.
- El servidor es la autoridad de: movimiento, disparo, daño, munición, compra, bomba, rondas. El cliente nunca informa de impactos.
- Anti-wallhack básico: el servidor solo envía enemigos vistos por algún compañero (línea de visión).
- Reconexión: al desconectar, un bot toma el control; con el `token` se recupera el personaje (60 s).

## Cámara y arsenal
- **Tercera persona** (por defecto, tecla V / botón CÁMARA para alternar con primera persona): cámara sobre el hombro que no atraviesa paredes; el disparo sale hacia el punto exacto de la mira. Con el francotirador apuntando pasa a mira en primera persona.
- **Arsenal libre** (por defecto): Rifle, Subfusil, Escopeta, Pistola y Francotirador siempre en el inventario, cambiables al vuelo con 1-5, Q, rueda o tocando la barra de armas (cada una con su propia munición). Alternativa "Con compra" en el menú (economía clásica, con los subfusiles Vortex y PDW).

## Armas
Pistola P9, Fusil AR-7, Subfusiles K-9 / Vortex V-9 (cadencia altísima) / PDW-90 (50 balas, penetra armadura), Escopeta M-12 (9 perdigones), Francotirador V-50 (mira x3.5).
Táctil: al tocar FUEGO se activa la mira (opción). Asistencia de puntería (Off/Baja/Media/Alta): fricción y atracción suave hacia enemigos visibles al disparar; solo mueve tu vista, el servidor valida cada disparo igual.
Dispersión por movimiento/salto/retroceso/ADS, caída de daño por distancia, multiplicadores por zona (cabeza/torso/piernas), penetración de armadura distinta por arma.

## Pruebas realizadas
- Partidas completas de bots en el simulador (decenas de rondas): plantar, desactivar, explosión, cambio de bandos, fin de partida.
- Servidor real con 2 clientes de navegador + 6 bots: compra, movimiento autoritativo, ack, disparos, reconexión por token.
- Cliente en móvil emulado (táctil) y en escritorio; APK compila.
- **No probado**: latencia real de Internet, >2 humanos simultáneos, dispositivos Android reales, rendimiento en gama baja.

## Lo que NO está hecho (no se declara terminado)
Unreal Engine 5/Nanite/Lumen, 5 mapas más, texturas PBR 4K, modelos 3D con rig/LOD (los personajes son bloques texturizados proceduralmente),
animaciones de deslizar/vault/granadas, cobertura, destrucción y físicas, voz y chat (el servidor retransmite `chat` pero no hay UI),
amigos/invitaciones, matchmaking por rango, anticheat real, perfiles/progresión/pase de temporada/skins, modos Dominación y Eliminación,
menú 3D/cinemáticas, HLOD/occlusion, sonidos grabados (los actuales son síntesis simple).


## Modo Zombis por oleadas (por defecto)

4 supervivientes (humanos + bots) contra oleadas de zombis. Menú → *Modo*: «4 contra zombis» o «Bomba táctica 4v4».
- Fase de preparación (20 s / 15 s) con tienda (B): armadura $300, botiquín $200, mejora de daño +15% (hasta nivel 5).
- 4 tipos: Caminante, Corredor, Tanque, Jefe (cada 5ª oleada); cantidad y vida escalan por oleada. Dinero por baja.
- Si todos caen: fin de partida y reinicio. Lógica en `shared/match.js` (servidor y entrenamiento offline).
- Probado: simulación con bots (oleadas 1-4 superadas, caída en la 5), servidor + navegador (zombis, HUD, sin errores de consola).
- No probado: móvil real, >2 humanos en zombis, balance fino, latencia real.
