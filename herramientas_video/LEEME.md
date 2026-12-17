# Herramientas del vídeo de dinosaurios

Scripts usados para generar `historia_dinosaurios_3D_Jorge.mp4` (Blender/bpy + Pillow + ffmpeg).
- `scene3d.py`, `dinos2.py`, `skin.py`, `scenes3d.py`: escenas 3D y dinosaurios procedurales con texturas (render con `run3d.sh`).
- `build.py`, `overlays.py`, `lib.py`: textos, subtítulos y montaje; `audio2.py`: música y mezcla.
- Voz por defecto: Jorge normal (`es-MX-JorgeNeural`, edge-tts). Ver `../preferencias_video.md`.
- Requiere: `pip install bpy edge-tts gTTS pillow numpy` y ffmpeg. No incluye claves ni fotogramas renderizados.
