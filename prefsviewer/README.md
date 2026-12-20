# Prefs Viewer

App Android que lista tus apps instaladas, muestra sus `shared_preferences` y (modo PROVIDER) permite editar o eliminar valores.

Android aísla los datos de cada app, así que hay dos formas de acceso:

| Modo | Requisito |
|------|-----------|
| **PROVIDER** | Tu app (build debug) incluye `snippets/PrefsDebugProvider.kt` y su entrada en el manifest |
| **ROOT** | Dispositivo con root (`su`); lee `/data/data/<pkg>/shared_prefs` |
| **SELF** | Las prefs de la propia app visor |

Sin ninguno de los dos, la app muestra "Sin acceso". No incluyas el provider en builds release.

## Compilar
CI: el workflow `prefsviewer-apk.yml` genera el APK (artefacto `PrefsViewer-debug`).
Local: `cd prefsviewer && gradle :app:assembleDebug` (necesita Android SDK).
