# Estado del proyecto: videos cortos para TikTok / Facebook

Última actualización: 2026-12-17. Rama: `claude/fervent-cray-9lcjl5`.

## Preferencias del usuario (ver también `preferencias_video.md`)
- Voz de narración: **Jorge normal** (`es-MX-JorgeNeural`, edge-tts) en todos los videos.
- Formato: vertical 1080×1920, 24 fps, subtítulos palabra por palabra (palabra actual en amarillo), música animada, 3D estilizado con texturas.
- No se imita la voz de ninguna persona real.

## Videos terminados (en la raíz del repo)
| Archivo | Tema | Duración |
|---|---|---|
| `historia_dinosaurios_3D_Jorge.mp4` | Historia de los dinosaurios (versión final) | 73,8 s |
| `vida_de_un_mosquito.mp4` | ¿Cómo sería tu vida si nacieras siendo un mosquito? | 56,5 s |
| `rana_dardo.mp4` | Cómo usan la rana dardo los cazadores | 73,4 s |
(Hay además versiones anteriores de los dinosaurios: 2D, voz A, 3D, 3D con texturas.)

## Scripts (cada carpeta es un pipeline completo)
- `herramientas_video/` — dinosaurios (`LEEME.md` explica el flujo).
- `herramientas_video/mosquito/` — mosquito.
- `herramientas_video/rana_dardo/` — rana dardo.
Los scripts de render (`scene3d.py`, `skin.py`, `lib.py`) están en `herramientas_video/`; las carpetas mosquito y rana_dardo
solo tienen lo específico de cada video y reutilizan esos tres.

### Flujo
1. `scenes.py` (guion por escenas) -> `voice.py` (voz Jorge + `timeline.json`).
2. `*scenes3d.py` renderiza los frames con Blender (`pip install bpy`, solo Cycles CPU): `python3 fscenes3d.py <escena> <worker> <n_workers> <escala%>`; 4 workers en paralelo.
3. `audio2.py` (música sintetizada + ducking de la voz) -> `audio.wav`.
4. `build.py render salida.mp4` compone subtítulos/textos/barra y une con ffmpeg.
- Nota: edge-tts necesita el certificado del entorno si hay proxy (ver `preferencias_video.md`).
- Los frames PNG NO están en el repo (pesan mucho); hay que re-renderizar para regenerar.

## Pendiente / decisiones abiertas
1. **Nombre e icono de la cuenta de TikTok**: el usuario aún no elige. Nombres propuestos: @MinutoJurásico, @DinoHistorias, @RexEnUnMinuto, @ElDatoSaurio, @PrehistoriaExpress, @Gallinosaurio. Iconos en `cuenta_tiktok/` (A, B, C).
2. **Más realismo en animales y objetos.** Opciones: (A) modelos de IA 3D o descargados, (B) mejorar los modelos procedurales, (C) combinación (recomendada). Tripo es la plataforma más barata (~US$0,30 por modelo); los 200 créditos gratis del usuario suelen valer solo en la web, no en la API. Los modelos gratis de Tripo son públicos y no comerciales. Preguntar si quiere la lista de prompts para generar en la web (rana dorada, cazador, mono, cerbatana).
3. Decidir si re-renderizar rana dardo y/o mosquito tras mejorar el realismo.
4. Estilo opcional del guion: tono tipo Deadpool (humor) en vez del educativo.

## Seguridad
- Las claves de Tripo y Kling se pegaron en el chat en su momento: **regenerarlas** y no guardarlas en el repo.
- Si se retoman las APIs, usar variables de entorno (por ejemplo `KLING_ACCESS_KEY`, `KLING_SECRET_KEY`), nunca pegarlas en el chat ni en archivos.
