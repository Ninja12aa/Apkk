# Cómo subir Grabar Pantalla a Google Play

Archivo a subir: **`GrabarPantalla-release.aab`** (ya firmado con tu *clave de subida*).

## 0. Guarda tu clave de subida (MUY IMPORTANTE)
`signing/upload-keystore.jks` + contraseña (en `keystore.properties`). Guárdalas en un gestor de contraseñas / copia privada.
Nunca las subas a GitHub (ya están en `.gitignore`). Con Play App Signing, si pierdes la clave puedes pedir a Google un reseteo, pero es un trámite lento.

## 1. Cuenta de desarrollador
1. Entra en https://play.google.com/console y crea la cuenta (pago único de **25 USD**).
2. Verifica tu identidad (documento) y tu dispositivo Android si te lo piden.
3. **Cuentas personales nuevas:** Google exige una **prueba cerrada con al menos 12 testers durante 14 días seguidos** antes de poder publicar en producción. Comprueba el requisito vigente en la consola. Consigue los 12 correos (amigos/familia) y añádelos a una lista de testers.

## 2. Política de privacidad pública
Necesitas una **URL pública**. Opción gratuita: GitHub Pages
1. Sube `docs/privacy-policy.md` (con tu correo real en lugar de `[TU_CORREO_DE_CONTACTO]`) a un repositorio público, o activa Settings → Pages sobre la carpeta `docs`.
2. La URL tendrá la forma `https://TU_USUARIO.github.io/REPO/privacy-policy`.

## 3. Crear la app
Play Console → *Crear aplicación*: nombre «Grabar Pantalla», idioma español, tipo *Aplicación*, *Gratuita*. Acepta las declaraciones.
> El ID de paquete `com.apkk.screenrec` queda fijado para siempre en cuanto subas el primer AAB. Si quieres otro (p. ej. `com.tunombre.grabarpantalla`), cámbialo en `app/build.gradle.kts` (`applicationId`) **antes** de subir.

## 4. Ficha de la tienda (*Presencia en Google Play → Ficha principal*)
- Textos: copia de `docs/play-listing.md`.
- Icono 512×512: `store/icon-512.png`
- Gráfico de funciones 1024×500: `store/feature-graphic-1024x500.png`
- **Capturas de pantalla:** mínimo 2 de teléfono (PNG/JPG, lado corto ≥ 320 px, proporción máx. 2:1). Hazlas tú en tu móvil con la app instalada (Inicio, Galería, Ajustes). *No las he podido generar porque no tengo un dispositivo aquí.*

## 5. Contenido de la app (*Política → Contenido de la app*)
Rellena en este orden con las respuestas de `docs/play-listing.md`:
1. Política de privacidad (URL del paso 2)
2. Anuncios → No
3. Acceso a la app → todo accesible sin cuenta
4. Clasificación de contenido (cuestionario IARC)
5. Público objetivo → 18+
6. Seguridad de los datos → no recopila ni comparte nada
7. **Tipos de servicio en primer plano** → mediaProjection y microphone, con descripción y **vídeo de demostración** (guion en `docs/play-listing.md`)
8. Declaración del permiso SYSTEM_ALERT_WINDOW / RECORD_AUDIO si te la pide (texto en el mismo archivo)
9. Aplicación de noticias / COVID / gubernamental → No

## 6. Subir el AAB
1. *Pruebas → Pruebas cerradas → Crear pista → Crear versión*.
2. Acepta **Play App Signing** (recomendado) y sube `GrabarPantalla-release.aab`.
3. Nombre de versión: `1.0.0 (1)`. Guarda y *Revisar versión* → *Iniciar lanzamiento en prueba cerrada*.
4. Añade tu lista de 12+ testers y comparte el enlace de participación; deben aceptarlo e instalar la app.
5. Pasados los 14 días: *Producción → Solicitar acceso* y publica.

Cada actualización futura: sube `versionCode` (+1) y `versionName` en `app/build.gradle.kts` y vuelve a generar el AAB.

## 7. Generar el AAB tú mismo
```
cd screen_recorder
echo "sdk.dir=$ANDROID_HOME" > local.properties
./gradlew bundleRelease        # app/build/outputs/bundle/release/app-release.aab
```
El workflow de GitHub Actions (`.github/workflows/screen-recorder-apk.yml`) también lo genera si defines los *secrets* `UPLOAD_KEYSTORE_BASE64`, `UPLOAD_STORE_PASSWORD`, `UPLOAD_KEY_ALIAS` y `UPLOAD_KEY_PASSWORD`.

## Riesgos de rechazo a tener en cuenta
- Las grabadoras de pantalla son una categoría vigilada: la **declaración de servicios en primer plano + vídeo** debe ser clara y coincidir con lo que hace la app.
- No uses en la ficha palabras como «espiar» u «oculto». Se muestra siempre notificación y la captura requiere consentimiento del sistema.
- No prometas «120 fps» sin matices: en la descripción ya indico que depende de una pantalla de 120 Hz.
