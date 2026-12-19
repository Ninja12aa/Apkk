# Arquitectura

## Patrón general
- **Una sola actividad** (`com.keepcalling.mr_app.MainActivityMR`) con **Jetpack Compose + Navigation** — no hay pantallas como `Activity` separadas por feature (a diferencia de Petco).
- **Hilt/Dagger** para inyección de dependencias (`core/di/*Module*`).
- **Room** para base de datos local (catálogos: países, monedas, tarifas, recargas recientes, suscripciones eSIM, etc. — ver `core/di/RoomModule*`).
- **Jetpack DataStore** para preferencias (sesión, idioma, flag de sandbox) — no `SharedPreferences` planas como en Petco.
- **Retrofit + OkHttp + kotlinx.serialization** para red (`KotlinxJsonConverterFactory` en vez de Gson/Moshi).
- **Coil** para carga de imágenes (en vez de Glide).

## Paquetes (`com/keepcalling`)
| Paquete | Archivos | Contenido |
|---|---|---|
| `core/` | ~1100 | Repositorios, fuentes de datos (local/remoto), modelos, DI, utilidades, workers |
| `core_ui/` | 38 | Tema, navegación compartida de UI |
| `mr_app/` | 16 | Funciones específicas de la app "MobileRecharge/MainApp" |
| `common/` | 15 | Caller ID, consentimiento, contactos, país, onboarding ("journey"), menú, notificaciones, settings, webview |
| `library_mobile_sim/`, `topup_library/`, `lib_topup/` | 9 / 6 / 3 | Módulos de eSIM y de recarga, con sus propios ViewModels |
| `workers/` | 4 | Tareas en segundo plano (WorkManager) |

## El patrón de API: un único endpoint genérico
A diferencia de Petco (REST clásico, un recurso por ruta), esta app usa **un solo endpoint físico** para casi todo:

```
{BASE_URL}/{path}/mobile_app_api.php
```

El "endpoint" real no es la URL sino el parámetro `method` (en query string para lecturas, dentro del cuerpo JSON para escrituras). Es un diseño más antiguo, parecido a JSON-RPC. El detalle completo está en [04-endpoints.md](04-endpoints.md).

**Por qué no se ve con una búsqueda normal de `@GET`/`@POST`:** R8 renombró también las propias clases de anotación de Retrofit (ej. `retrofit2.http.GET` → `wf2`, `POST` → `xj4`, `Headers` → `an2`, `Path` → `ln4`, `Query` → `m25`, `QueryMap` → `n25`, `Body` → `n20`). Esto es válido porque Retrofit decide por la *identidad de la clase*, no por su nombre, así que sigue funcionando en tiempo de ejecución aunque el nombre visible en el código decompilado sea otro. La interfaz real es `com.keepcalling.core.datasources.remote.retrofit.InterfaceAPI`.
