# API Pakar Zapaterías — endpoints extraídos de la app (v1.2.20)

Extraído por ingeniería inversa de `base.apk` (jadx). Fuente: `utils/EndpointsURL.java`, `services/*.java`.

## URLs base

| Base | URL |
|---|---|
| Principal | `https://apps.grupopakar.com.mx:8443/` |
| Santander (pagos) | `https://app.scpakarmx.com:8443/` |

## Autenticación

Todos los endpoints marcados "Auth" envían cabecera `Authorization: Bearer <jwt>`.
El JWT se genera **en el propio cliente** (`utils/Util.kt`, función `createJwt`), no lo entrega el servidor en el login:
- Header: `{alg, typ}` por defecto de la librería.
- Payload: `{sub: <idUsuario>, iat, exp = iat+28800 (8h)}`.
- Firma: HMAC-SHA256 con una clave **fija, embebida en el APK** (hex, decodificada en Base64 dentro del binario).

⚠️ **Hallazgo de seguridad:** la clave de firma del JWT está hardcodeada en el cliente, y además el `sub` es una constante fija igual para toda la app. Ver `docs/security/VULNERABILIDADES.md` para el detalle completo (21 hallazgos).

## Endpoints por categoría, con descripción de uso

### Acceso y cuenta
| Ruta | Método | Params/Body | Para qué sirve |
|---|---|---|---|
| `acceso/login` | POST | `UserRegistrationDTO` | Iniciar sesión |
| `acceso/registro` | POST | `UserRegistrationDTO` | Crear cuenta nueva |
| `acceso/recuperaPassword` | GET | `c` (correo) | Pedir el código de recuperación (el backend lo manda por correo) |
| `password/recuperaPassword` | GET | `token`, `correo`, `password` ⚠️ | Validar el código y fijar la contraseña nueva — ⚠️ la contraseña nueva viaja en la URL (hallazgo #4) |
| `acceso/cambiaPassword` | GET | `passOld`, `passNew`, `idSocio` ⚠️ | Cambiar contraseña ya logueado — ⚠️ ambas contraseñas viajan en la URL (hallazgo #4) |
| `version/valida` | GET | `v`, `origen` (sin auth) | Validar si la versión instalada sigue siendo aceptada |
| `socioToken/guardar` | POST | `NotificationTokenDTO` | Registrar el token del dispositivo para notificaciones push |
| `socioToken/elimina` | GET | `idCliente`, `token` | Dar de baja ese registro |

### Datos del cliente
| Ruta | Método | Params/Body | Para qué sirve |
|---|---|---|---|
| `cliente/generales` | GET | `idCliente` | Obtener datos generales del cliente |
| `cliente/agregaGenerales` | POST | `UserGeneralDTO` | Guardar/actualizar esos datos |
| `cliente/eliminaCliente` | DELETE | `idCliente` | Borrar la cuenta |
| `cliente/configIni` | GET | `idCliente` | Configuración inicial al abrir la app |
| `cliente/actualizaCP` | GET | `idCliente`, `cp` | Guardar el código postal del cliente |
| `cliente/validaBeneficio` | GET | `idCliente` | Validar si tiene algún beneficio (tarjeta de cliente frecuente) |
| `cliente/loyalty` | GET | `idCliente`, `telefono` | Activar/vincular el programa de lealtad |
| `cliente/colonias` | GET | `cp` | Colonias disponibles para un código postal |
| `cliente/obtieneCatePref` | GET | — | Categorías de preferencia del cliente |
| `cliente/guardaPreferencia` | POST | `PreferencesDTO` | Guardar una preferencia |
| `cliente/productosPreferidos` | GET | `idCliente`, `n` | Productos favoritos/preferidos |

### Direcciones
| Ruta | Método | Params/Body | Para qué sirve |
|---|---|---|---|
| `cliente/agregaDireccion` | POST | `UserAddressDTO` | Agregar dirección de envío |
| `cliente/obtieneDirecciones` | GET | `idCliente` | Listar direcciones guardadas |
| `cliente/eliminaDireccion` | GET | `idDireccion` | Borrar una dirección |
| `pedido/actualizaDireccion` | GET | `idOrden`, `idDireccion` | Cambiar la dirección de un pedido ya creado |

### Favoritos
| Ruta | Método | Params/Body | Para qué sirve |
|---|---|---|---|
| `cliente/agregaFavoritos` | POST | `FavoriteDTO` | Agregar producto a favoritos |
| `cliente/eliminaFavoritos` | GET | `llave`, `idCliente` | Quitarlo |
| `cliente/obtieneFavoritos` | GET | `idCliente` | Listar favoritos |
| `cliente/replicaFavoritos` | GET | `idCliente`, `token` | Traspasar favoritos de invitado a cuenta real |
| `cliente/colorFavorito` | GET | `idCliente`, `color` | Guardar color favorito para un producto |

### Catálogo / colecciones
| Ruta | Método | Params/Body | Para qué sirve |
|---|---|---|---|
| `coleccion/listado` | GET | — | Listar colecciones (temporadas/líneas) |
| `coleccion/items` | GET | — | Items del menú principal/categorías |
| `coleccion/marcas` | GET | `idColeccion` | Marcas en una colección |
| `coleccion/listaProductos` | GET | `idCliente`, `idLis` | Productos de una colección |
| `coleccion/listaNProductos` | GET | `idCliente`, `idLis`, `n` | Productos de una colección, paginado |
| `coleccion/tomasExtra` | GET | `llave`, `codigo` | Fotos extra de un producto |

### Productos
| Ruta | Método | Params/Body | Para qué sirve |
|---|---|---|---|
| `producto/generales` | GET | `codigo`, `idCliente` | Datos generales del producto (precio, descripción) |
| `producto/busqueda` | GET | `idCliente`, `tag`, `pagina` | Buscar productos por texto |
| `producto/novedades` | GET | `idCliente` | Productos nuevos |
| `producto/disponible` | GET | `llave` | Tallas disponibles |
| `producto/opcionInventario` | GET | `tipo`, `color`, `idCliente` | Opciones de inventario (color/tipo) |
| `preferencia/ofertas` | GET | `idCliente` | Productos en oferta |
| `preferencia/topProductos` | GET | `idCliente` | Productos top/más vendidos |

### Carrito — compra en línea
| Ruta | Método | Params/Body | Para qué sirve |
|---|---|---|---|
| `pedido/agregaAlCarrito` | POST | `BagDTO` ⚠️ | Agregar producto al carrito — ⚠️ manda `precio`/`prefioOferta` (hallazgo #2b) |
| `pedido/muestraCarrito` | GET | `idCliente` | Ver el carrito |
| `pedido/eliminaProducto` | GET | `codigoVariante`, `idCliente` | Quitar producto del carrito |
| `pedido/vaciaComprometidos` | GET | `idCliente` | Vaciar el carrito |
| `pedido/total` | GET | `idOrden` | Calcular el total del carrito |
| `pedido/carritoTem` | POST | `BagDTO` ⚠️ | Carrito temporal para "comprar ahora" |
| `cliente/replicaCarrito` | GET | `idCliente`, `token` | Traspasar carrito de invitado a cuenta real |

### Carrito — compra en tienda física
| Ruta | Método | Params/Body | Para qué sirve |
|---|---|---|---|
| `pedidosTienda/agregaAlCarrito` | POST | `idAlmacenDestino`, `BagDTO` ⚠️ | Igual que arriba, para recoger en tienda |
| `pedidosTienda/eliminaProducto` | GET | `codigoVariante`, `idCliente`, `linea` | Quitar producto |
| `pedidosTienda/vaciaComprometidos` | GET | `idCliente` | Vaciar |
| `pedidosTienda/carritoTem` | POST | `idAlmacenDestino`, `BagDTO` ⚠️ | Carrito temporal de tienda |

### Compra / pedido
| Ruta | Método | Params/Body | Para qué sirve |
|---|---|---|---|
| `registroVenta/guarda` | POST | `SaleDTO` | Registrar la venta |
| `registroVenta/contraEntrega` | POST | `idOrden` | Confirmar pedido con pago en efectivo al recibir — sin verificación de pago (hallazgo #2b) |
| `registroVenta/detalleVentaApp` | GET | `idOrden` | Ver el detalle de una venta |
| `registroVenta/actualizaValoracion` | POST | `idOrden`, `valoracion` | Calificar un pedido entregado |
| `pedido/validaEstatus` | GET | `idOrden`, `compraUnica`, `pedidoTienda` | Consultar el estatus del pedido |
| `pedido/historial` | GET | `idCliente` | Historial de compras |
| `pedido/historialDetalle` | GET | `idOrden` | Detalle de una compra del historial |
| `formasPago/empresa` | GET | `idAlmacen` | Formas de pago disponibles |
| `correo/correoPedidoNuevo` | POST | `idOrden` | Mandar correo de confirmación de pedido nuevo |

### Pagos (una por pasarela)
| Ruta | Método | Params/Body | Para qué sirve |
|---|---|---|---|
| `mp/itemRequest` | POST | `idOrden`, `idDireccion` | Generar link de pago de Mercado Pago |
| `paypal/createOrder` | POST | `idOrden` | Generar orden de PayPal |
| `apz/solicitarPrestamo` | POST | `cartId`, `nuevo`, `idDireccion` | Solicitar pago a plazos con Aplazo |
| `kueski/solicitaPrestamo` | POST | `idOrden`, `nuevo`, `idDireccion` | Solicitar pago a plazos con Kueski |
| `santander/generaZp` | POST | `PaymentSantanderDTO` (`referencia`, **`importe`**) ⚠️ | Generar cobro con Santander — ⚠️ el monto lo manda el cliente (hallazgo #3) |

### Lealtad / puntos
| Ruta | Método | Params/Body | Para qué sirve |
|---|---|---|---|
| `loyalty/clientesGenerales` | GET | `idCliente` | Datos generales del programa de lealtad |
| `loyalty/historialPuntos` | GET | `strBusqueda`, `n`, `r` | Historial de puntos acumulados |
| `loyalty/vinculaTicket` | GET | `idCliente`, `ticket` | Vincular ticket de compra física para sumar puntos |
| `info/img` | GET | `propiedad` | Imágenes/recursos del programa de lealtad |

### Notificaciones ⚠️ (hallazgo #1c)
| Ruta | Método | Params/Body | Para qué sirve |
|---|---|---|---|
| `notificacion/getAll` | GET | `idCliente`, `p`, `n` | Listar notificaciones de un cliente — sin validar que sea el propio |
| `socioToken/guardar` | POST | `NotificationTokenDTO` | Registrar token de push — sin validar dueño del `idSocio` |
| `socioToken/elimina` | GET | `idCliente`, `token` | Dar de baja un registro |

### Tiendas
| Ruta | Método | Params/Body | Para qué sirve |
|---|---|---|---|
| `sucursal/todo` | GET | — | Listar todas las sucursales (ubicación, horario) |

### Devoluciones / facturación
| Ruta | Método | Params/Body | Para qué sirve |
|---|---|---|---|
| `devolucion/correo` | POST | `correo`, `idOrden`, `telefono`, `nProductos`, `motivos` | Pedir devolución (manda correo al equipo) |
| `devolucion/correoFac` | POST | `InvoiceDTO` | Pedir factura de una compra |

### Otros
| Ruta | Método | Params/Body | Para qué sirve |
|---|---|---|---|
| `questions/ask` | GET | `input` | Preguntas frecuentes / soporte (respuestas locales en el cliente) |
| `MiroWS/eventos/agregaEvento` | POST | `EventDTO` | Registrar evento de analítica/tracking de uso |

## Constantes de negocio (vistas en el cliente, se duplican en el backend)
- Envío gratis desde $500 (`ENVIO_GRATIS`).
- Costo de envío de $70 si no aplica gratis (`ENVIO_COSTO`).

## Tabla técnica completa (clase/función exacta del cliente)

Ver `docs/API_ENDPOINTS.md` (versión anterior de este documento) para la tabla con la clase y el nombre exacto de la función Kotlin que llama a cada endpoint — útil para ubicarlo en el código fuente decompilado (`docs/java/`).

## Hallazgos de seguridad relacionados
Ver `docs/security/VULNERABILIDADES.md` (21 hallazgos) y los PoCs en `docs/security/` para el detalle de cada ⚠️ marcado arriba.
