# Ficha de Google Play (copiar y pegar)

**Nombre (máx. 30):** Grabar Pantalla

**Descripción breve (máx. 80):**
Graba tu pantalla a 120 fps en máxima calidad con controles flotantes.

**Descripción completa (máx. 4000):**
Grabar Pantalla es una grabadora de pantalla rápida y sin complicaciones, pensada para quien quiere la máxima fluidez.

⚡ 120 FPS FORZADOS
La grabación se mantiene siempre a 120 fotogramas por segundo. Para movimiento 120 fps real, la pantalla de tu teléfono debe funcionar a 120 Hz.

🎬 MÁXIMA CALIDAD
Resolución nativa, códec HEVC (H.265) o H.264 con codificación por hardware y bitrate alto.

🫧 CONTROLES FLOTANTES
Una burbuja sobre cualquier app con contador de duración, pausa/reanudar y detener. Grabas cualquier app o juego sin volver a Grabar Pantalla.

🎧 AUDIO
Sin audio, micrófono o audio interno (apps y juegos, Android 10+).

🖼️ GALERÍA INTEGRADA
Reproduce, comparte o elimina tus grabaciones desde la app.

🔒 PRIVACIDAD
Sin Internet, sin cuentas, sin anuncios. Tus vídeos nunca salen de tu dispositivo.

Notas: algunas apps (banca, contenido protegido por DRM) bloquean la captura de pantalla por diseño de Android. En Android 14 o superior, elige «Toda la pantalla» para poder grabar cualquier app.

**Categoría:** Herramientas (o Fotografía/Vídeo). **Etiquetas:** Herramientas.

# Declaraciones que pedirá Play Console

## Seguridad de los datos (Data safety)
- ¿Recopila o comparte datos de usuario? **No.**
- ¿Cifrado en tránsito? No aplica (sin red). ¿Puede el usuario pedir borrar datos? Los datos solo existen en el dispositivo y los borra el usuario.
- Política de privacidad: URL de `docs/privacy-policy.md` publicada (ver guía).

## Clasificación de contenido
Cuestionario IARC: categoría «Utilidad/Herramienta»; sin violencia, sin contenido sexual, sin compras, sin contenido generado por usuarios compartido dentro de la app. Resultado esperado: PEGI 3 / Todos.

## Público objetivo
18 años o más (o 13+). No marcar «niños».

## Anuncios
No contiene anuncios.

## Servicios en primer plano (Foreground service types)
Play pedirá una descripción y un **vídeo** (≈30-60 s, subido a YouTube como «no listado») para cada tipo:
- **mediaProjection** — «La app graba la pantalla a petición del usuario mediante la API MediaProjection. La grabación se muestra con una notificación persistente y una burbuja con contador; el usuario la inicia y la detiene. Si el servicio se interrumpiera, la grabación se perdería.»
- **microphone** — «Se usa únicamente si el usuario elige grabar con micrófono; incluye audio en el vídeo guardado.»
Vídeo de demostración: abrir la app → tocar el botón → aceptar el aviso del sistema → ir a otra app → mostrar la burbuja y la notificación → pausar → detener → abrir la grabación en la galería.

## Permiso «Mostrar sobre otras apps» (SYSTEM_ALERT_WINDOW)
Justificación: «Se usa para mostrar la burbuja flotante de control (contador, pausa, detener) sobre otras aplicaciones durante una grabación iniciada por el usuario. Sin ella el usuario no podría controlar la grabación mientras usa otra app.»

## Permiso de audio (RECORD_AUDIO)
«Función opcional elegida por el usuario para incluir micrófono o audio interno en la grabación.»
