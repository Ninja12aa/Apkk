# Visión general

| Campo | Valor |
|---|---|
| Aplicación | Petco México (tienda de mascotas) |
| Paquete | `com.wallia.petco` |
| Versión | 1.43.3 (versionCode 1164) |
| minSdk / targetSdk | 29 (Android 10) / 37 |
| Desarrollador (por paquete) | Wallia (`api-petco.wallia.io`) |
| Formato original | `.apks` (App Bundle): `base.apk` + `split_config.arm64_v8a`, `split_config.xxhdpi`, `split_config.es` |
| Tamaño | ~76 MB comprimido, ~14 000 clases (jadx) |
| Código fuente | Java/Kotlin, ofuscado con R8 |

## Qué hace la app
Por sus actividades, endpoints y SDK es una app de e-commerce y servicios para mascotas:
- **Tienda**: búsqueda y detalle de productos, carrito, checkout, escaneo de código EAN, reseñas, "comprar otra vez".
- **Pagos**: tarjetas (Adyen), PayPal, PayU, Google Pay, Fintoc (transferencia bancaria), efectivo, wallet propio.
- **Easy Buy**: compras recurrentes (suscripción) con pausa, cancelación y cambio de dirección/pago.
- **Club Petco**: programa de lealtad, cupones, tarjeta de puntos.
- **Servicios**: citas de grooming, vacunas, Vital Care (plan de salud), tarjeta de recompensas (Punch Card), placas de identificación.
- **Cuenta**: registro/login (incluye Facebook y biométrico), mascotas, direcciones, datos fiscales y facturación (CFDI), pedidos y rastreo, devoluciones.
- **Extras**: calculadora de alimento, AR (ARCore), mapa de tiendas, notificaciones push, chat y ayuda.
