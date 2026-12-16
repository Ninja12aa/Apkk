# Arquitectura

## Paquetes propios (`com/wallia/petco`, archivos `.java` entre paréntesis)
| Paquete | Archivos | Función |
|---|---|---|
| `Services` | 344 | Capa de red: interfaces Retrofit (`a`, `b`), clientes (`e`, `f`, `g`), modelos `Hybris`, `Petco` |
| `Models` | 134 | Modelos de datos (Gson) |
| `ItemHome` | 107 | Home, búsqueda, producto, banners, tiendas, EAN, Vital Care, plaquitas, ayuda/webviews |
| `LogIn` | 51 | Splash, login, registro, recuperar contraseña, registro de mascota |
| `ItemCarrito` | 50 | Carrito, checkout, formas de pago (Bancos, Efectivo, PayU, Google Pay), cupones |
| `ItemPerfil` | 49 | Pedidos, citas, direcciones, datos fiscales, Easy Buy, Club Petco, vacunas, preferencias |
| `ItemServicios` | 34 | Flujo de reserva de servicio: mascota → servicio → fecha → hora → pago; Punch Card |
| `ui` | 32 | Pantallas nuevas: AR, Google Pay nativo, localizar dirección, devoluciones, grooming |
| `Tools`, `utils` | 22 / 18 | Utilidades |
| `FoodFinder` | 6 | Buscador/calculadora de alimento |
| `auth` | 2 | Autenticación |

Puntos de entrada: `LogIn.SplashActivity` → `NavigationActivity` (navegación principal). `PetcoApplication` inicializa Emarsys, Firebase Analytics/Crashlytics y Google Analytics. `MyFirebaseMessagingService` y `EmarsysNotification` gestionan push.

## Patrón
Mezcla de arquitectura clásica por actividades (paquetes `Item*`, nomenclatura en español) y pantallas más recientes en `ui/` ("Revamp", Jetpack). Red con Retrofit + OkHttp + Gson; imágenes con Glide (`com/bumptech`).

## Backends
Ver [03-backends.md](03-backends.md). La tienda usa la API OCC de SAP Commerce (Hybris); los servicios (citas, mascotas, CRM) usan un middleware propio.
