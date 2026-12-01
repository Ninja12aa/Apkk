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

⚠️ **Hallazgo de seguridad:** la clave de firma del JWT está hardcodeada en el cliente. Cualquiera que descompile la app puede forjar tokens válidos para cualquier `idUsuario`, sin necesidad de login. Debe moverse la emisión del JWT al backend.

## Endpoints

| Clase | Función | Método | Ruta | Query params | Body (DTO) | Auth |
|---|---|---|---|---|---|---|

| AccessService | `login` | POST | `ZapateriasPakarWS/acceso/login` | — | UserRegistrationDTO | ✅ |
| AccessService | `registerUser` | POST | `ZapateriasPakarWS/acceso/registro` | — | UserRegistrationDTO | ✅ |
| AccessService | `setTokenNotification` | POST | `ZapateriasPakarWS/socioToken/guardar` | — | NotificationTokenDTO | ✅ |
| BagService | `addBag` | POST | `ZapateriasPakarWS/pedido/agregaAlCarrito` | — | BagDTO | ✅ |
| BagService | `addBagStore` | POST | `ZapateriasPakarWS/pedidosTienda/agregaAlCarrito` | idAlmacenDestino | BagDTO | ✅ |
| BagService | `addEvent` | POST | `MiroWS/eventos/agregaEvento` | — | EventDTO | ✅ |
| BagService | `confirmOrder` | POST | `ZapateriasPakarWS/registroVenta/contraEntrega` | idOrden | — | ✅ |
| BagService | `deleteProductBag` | GET | `ZapateriasPakarWS/pedido/eliminaProducto` | codigoVariante, idCliente | — | ✅ |
| BagService | `deleteProductBagStore` | GET | `ZapateriasPakarWS/pedidosTienda/eliminaProducto` | codigoVariante, idCliente, linea | — | ✅ |
| BagService | `emptyBag` | GET | `ZapateriasPakarWS/pedido/vaciaComprometidos` | idCliente | — | ✅ |
| BagService | `emptyBagStore` | GET | `ZapateriasPakarWS/pedidosTienda/vaciaComprometidos` | idCliente | — | ✅ |
| BagService | `getLinkAplazo` | POST | `ZapateriasPakarWS/apz/solicitarPrestamo` | cartId, nuevo, idDireccion | — | ✅ |
| BagService | `getLinkKueski` | POST | `ZapateriasPakarWS/kueski/solicitaPrestamo` | idOrden, nuevo, idDireccion | — | ✅ |
| BagService | `getLinkMercadoPago` | POST | `ZapateriasPakarWS/mp/itemRequest` | idOrden, idDireccion | — | ✅ |
| BagService | `getLinkPayPal` | POST | `ZapateriasPakarWS/paypal/createOrder` | idOrden | — | ✅ |
| BagService | `getLinkSantander` | POST | `PaymentsWS/santander/generaZp` (Santander) | — | PaymentSantanderDTO | ✅ |
| BagService | `getPaymentMethod` | GET | `ZapateriasPakarWS/formasPago/empresa` | idAlmacen | — | ✅ |
| BagService | `getPurchaseDetail` | GET | `ZapateriasPakarWS/pedido/historialDetalle` | idOrden | — | ✅ |
| BagService | `getPurchaseHistorial` | GET | `ZapateriasPakarWS/pedido/historial` | idCliente | — | ✅ |
| BagService | `getTotalBag` | GET | `ZapateriasPakarWS/pedido/total` | idOrden | — | ✅ |
| BagService | `payNow` | POST | `ZapateriasPakarWS/pedido/carritoTem` | — | BagDTO | ✅ |
| BagService | `payNowStore` | POST | `ZapateriasPakarWS/pedidosTienda/carritoTem` | idAlmacenDestino | BagDTO | ✅ |
| BagService | `registerSale` | POST | `ZapateriasPakarWS/registroVenta/guarda` | — | SaleDTO | ✅ |
| BagService | `sendEmailEcommers` | POST | `ZapateriasPakarWS/correo/correoPedidoNuevo` | idOrden | — | ✅ |
| BagService | `showBag` | GET | `ZapateriasPakarWS/pedido/muestraCarrito` | idCliente | — | ✅ |
| BagService | `updateAddress` | GET | `ZapateriasPakarWS/pedido/actualizaDireccion` | idOrden, idDireccion | — | ✅ |
| BagService | `validateStatusOrder` | GET | `ZapateriasPakarWS/pedido/validaEstatus` | idOrden, compraUnica, pedidoTienda | — | ✅ |
| CollectionService | `getCategoriesMenu` | GET | `ZapateriasPakarWS/coleccion/items` | — | — | ✅ |
| CollectionService | `getCollections` | GET | `ZapateriasPakarWS/coleccion/listado` | — | — | ✅ |
| CollectionService | `getMarcas` | GET | `ZapateriasPakarWS/coleccion/marcas` | idColeccion | — | ✅ |
| ListProductsService | `addFavorites` | POST | `ZapateriasPakarWS/cliente/agregaFavoritos` | — | FavoriteDTO | ✅ |
| ListProductsService | `deleteFavorite` | GET | `ZapateriasPakarWS/cliente/eliminaFavoritos` | llave, idCliente | — | ✅ |
| ListProductsService | `deleteTokenNotification` | GET | `ZapateriasPakarWS/socioToken/elimina` | idCliente, token | — | ✅ |
| ListProductsService | `getConfigInit` | GET | `ZapateriasPakarWS/cliente/configIni` | idCliente | — | ✅ |
| ListProductsService | `getNProducts` | GET | `ZapateriasPakarWS/coleccion/listaNProductos` | idCliente, idLis, n | — | ✅ |
| ListProductsService | `getProductOptions` | GET | `ZapateriasPakarWS/producto/opcionInventario` | tipo, color, idCliente | — | ✅ |
| ListProductsService | `getProducts` | GET | `ZapateriasPakarWS/coleccion/listaProductos` | idCliente, idLis | — | ✅ |
| ListProductsService | `getProductsNews` | GET | `ZapateriasPakarWS/producto/novedades` | idCliente | — | ✅ |
| ListProductsService | `getProductsOffer` | GET | `ZapateriasPakarWS/preferencia/ofertas` | idCliente | — | ✅ |
| ListProductsService | `getProductsPreferences` | GET | `ZapateriasPakarWS/cliente/productosPreferidos` | idCliente, n | — | ✅ |
| ListProductsService | `getProductsSearch` | GET | `ZapateriasPakarWS/producto/busqueda` | idCliente, tag, pagina | — | ✅ |
| ListProductsService | `getProductsTop` | GET | `ZapateriasPakarWS/preferencia/topProductos` | idCliente | — | ✅ |
| ListProductsService | `getValidaVersion` | GET | `ZapateriasPakarWS/version/valida` | v, origen | — | ❌ |
| NotificationService | `getListNotificationByUser` | GET | `ZapateriasPakarWS/notificacion/getAll` | idCliente, p, n | — | ✅ |
| ProductService | `addFavorites` | POST | `ZapateriasPakarWS/cliente/agregaFavoritos` | — | FavoriteDTO | ✅ |
| ProductService | `deleteFavorites` | GET | `ZapateriasPakarWS/cliente/eliminaFavoritos` | llave, idCliente | — | ✅ |
| ProductService | `getProductGeneral` | GET | `ZapateriasPakarWS/producto/generales` | codigo, idCliente | — | ✅ |
| ProductService | `getProductShots` | GET | `ZapateriasPakarWS/coleccion/tomasExtra` | llave, codigo | — | ✅ |
| ProductService | `getProductSizes` | GET | `ZapateriasPakarWS/producto/disponible` | llave | — | ✅ |
| ProductService | `savePreferences` | POST | `ZapateriasPakarWS/cliente/guardaPreferencia` | — | PreferencesDTO | ✅ |
| PurchaseRegistrationService | `addAppreciation` | POST | `ZapateriasPakarWS/registroVenta/actualizaValoracion` | idOrden, valoracion | — | ✅ |
| PurchaseRegistrationService | `recoveryPurchaseData` | GET | `ZapateriasPakarWS/registroVenta/detalleVentaApp` | idOrden | — | ✅ |
| StoresService | `getStores` | GET | `ZapateriasPakarWS/sucursal/todo` | — | — | ✅ |
| UserService | `activeScheme` | GET | `ZapateriasPakarWS/cliente/loyalty` | idCliente, telefono | — | ✅ |
| UserService | `addAddress` | POST | `ZapateriasPakarWS/cliente/agregaDireccion` | — | UserAddressDTO | ✅ |
| UserService | `addFavorite` | POST | `ZapateriasPakarWS/cliente/agregaFavoritos` | — | FavoriteDTO | ✅ |
| UserService | `addUserGeneral` | POST | `ZapateriasPakarWS/cliente/agregaGenerales` | — | UserGeneralDTO | ✅ |
| UserService | `changeUserPassword` | GET | `ZapateriasPakarWS/acceso/cambiaPassword` | passOld, passNew, idSocio | — | ✅ |
| UserService | `delAddress` | GET | `ZapateriasPakarWS/cliente/eliminaDireccion` | idDireccion | — | ✅ |
| UserService | `delFavorite` | GET | `ZapateriasPakarWS/cliente/eliminaFavoritos` | llave, idCliente | — | ✅ |
| UserService | `delUser` | DELETE | `ZapateriasPakarWS/cliente/eliminaCliente` | idCliente | — | ✅ |
| UserService | `getAddresses` | GET | `ZapateriasPakarWS/cliente/obtieneDirecciones` | idCliente | — | ✅ |
| UserService | `getBases` | GET | `ZapateriasPakarWS/info/img` | propiedad | — | ✅ |
| UserService | `getColony` | GET | `ZapateriasPakarWS/cliente/colonias` | cp | — | ✅ |
| UserService | `getFavorites` | GET | `ZapateriasPakarWS/cliente/obtieneFavoritos` | idCliente | — | ✅ |
| UserService | `getHistoryPoints` | GET | `ZapateriasPakarWS/loyalty/historialPuntos` | strBusqueda, n, r | — | ✅ |
| UserService | `getLoyaltyClient` | GET | `ZapateriasPakarWS/loyalty/clientesGenerales` | idCliente | — | ✅ |
| UserService | `getPreferencesCategories` | GET | `ZapateriasPakarWS/cliente/obtieneCatePref` | — | — | ✅ |
| UserService | `getUserGeneral` | GET | `ZapateriasPakarWS/cliente/generales` | idCliente | — | ✅ |
| UserService | `inputText` | GET | `ZapateriasPakarWS/questions/ask` | input | — | ✅ |
| UserService | `linkTicketLoyalty` | GET | `ZapateriasPakarWS/loyalty/vinculaTicket` | idCliente, ticket | — | ✅ |
| UserService | `recoverPassword` | GET | `ZapateriasPakarWS/acceso/recuperaPassword` | c | — | ✅ |
| UserService | `replicaBag` | GET | `ZapateriasPakarWS/cliente/replicaCarrito` | idCliente, token | — | ✅ |
| UserService | `replicaFavorites` | GET | `ZapateriasPakarWS/cliente/replicaFavoritos` | idCliente, token | — | ✅ |
| UserService | `saveCP` | GET | `ZapateriasPakarWS/cliente/actualizaCP` | idCliente, cp | — | ✅ |
| UserService | `sendEmailDev` | POST | `ZapateriasPakarWS/devolucion/correo` | correo, idOrden, telefono, nProductos, motivos | List | ✅ |
| UserService | `sendEmailInvoice` | POST | `ZapateriasPakarWS/devolucion/correoFac` | — | InvoiceDTO | ✅ |
| UserService | `setColorFavorite` | GET | `ZapateriasPakarWS/cliente/colorFavorito` | idCliente, color | — | ✅ |
| UserService | `validateMember` | GET | `ZapateriasPakarWS/cliente/validaBeneficio` | idCliente | — | ✅ |
| UserService | `validateRecoveryPass` | GET | `ZapateriasPakarWS/password/recuperaPassword` | token, correo | — | ✅ |
