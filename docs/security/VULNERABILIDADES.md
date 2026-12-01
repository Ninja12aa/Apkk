# Hallazgos de seguridad — Pakar Zapaterías v1.2.20

Basado en ingeniería inversa de `base.apk` (jadx). Todo lo aquí descrito se obtuvo
leyendo el código decompilado; no se hicieron peticiones contra el servidor de
producción.

---

## 1. [Crítico] Autorización rota — el servidor no puede distinguir usuarios por el JWT

**Dónde:** todos los `*Service.java` (`AccessService`, `UserService`, `BagService`,
`ProductService`, `ListProductsService`, `CollectionService`,
`PurchaseRegistrationService`, `NotificationService`, `StoresService`).

Cada uno define:
```java
private final String authHeader() {
    return "Bearer " + Util.INSTANCE.createJwt(Strings.user_logo);
}
```
`Strings.user_logo` es una **constante fija**, igual en todas las instalaciones de
la app, no el id del usuario que inició sesión. Es decir: el `Authorization: Bearer`
que manda la app **no identifica a la persona**, solo demuestra "soy una copia de
la app" (y ni eso, porque la clave para firmarlo está expuesta, ver #2).

**Consecuencia:** si el backend usa el `idCliente` / `idOrden` que manda el propio
cliente en la query string para decidir de quién son los datos (patrón típico en
web services con este estilo de URLs), entonces el control de acceso real es
"¿conoces el ID?", no "¿eres tú ese usuario?". Con el mismo JWT fijo cualquiera
podría, cambiando solo el parámetro:

| Endpoint | Lo que permitiría a otra persona |
|---|---|
| `cliente/eliminaCliente?idCliente=X` (**DELETE**) | Borrar la cuenta de cualquier `idCliente` |
| `cliente/obtieneDirecciones` / `cliente/obtieneFavoritos` | Leer direcciones/favoritos de otro cliente |
| `pedido/historial` / `pedido/historialDetalle` | Ver el historial de compras de otro cliente |
| `registroVenta/detalleVentaApp` / `actualizaValoracion` | Ver o modificar el detalle/valoración de pedidos ajenos |
| `cliente/generales` | Leer datos personales de otro cliente |
| `loyalty/clientesGenerales`, `historialPuntos` | Ver puntos de lealtad de otro cliente |

**Hay que confirmar en el backend** si realmente no valida que el `idCliente`/`idOrden`
de la URL corresponda al usuario autenticado. Si es así, esto es un **IDOR /
Broken Object Level Authorization** de alcance total sobre datos de clientes y
pedidos. Es la causa raíz que hace explotable el hallazgo #2.

**Recomendación:** el JWT debe emitirlo el servidor tras un login real, con el
`sub` = id real del usuario autenticado, y **cada endpoint debe verificar en el
backend** que el recurso solicitado (`idCliente`, `idOrden`, etc.) pertenece al
`sub` del token — nunca confiar en el id que manda el cliente.

---

## 2. [Crítico] Clave de firma del JWT embebida en el cliente

Ya reportado antes (ver `docs/API_ENDPOINTS.md` y el PoC enviado por archivo).
`Util.createJwt()` firma con una clave HMAC-SHA256 hardcodeada en el APK. Combinado
con el hallazgo #1, cualquiera puede generar un token "válido" sin pasar por
`acceso/login`, porque ese token nunca prueba identidad real de todas formas.

---

## 3. [Alto] Contraseñas y tokens de recuperación viajan en la URL (query string), no en el body

**Dónde:** `UserService.java`

```java
// cambio de contraseña: passOld y passNew van como parámetros de la URL
public final Object changeUserPassword(...) {
    endPoint(httpRequestBuilder, EndpointsURL.CAMBIO_PASS);
    UtilsKt.parameter(httpRequestBuilder, "passOld", str);
    UtilsKt.parameter(httpRequestBuilder, "passNew", str2);
    UtilsKt.parameter(httpRequestBuilder, "idSocio", str3);
    httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());   // GET
}

// recuperación: el correo va como parámetro "c"
public final Object recoverPassword(...) {
    UtilsKt.parameter(httpRequestBuilder, "c", str);
    httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
}

// validación de recuperación: token + correo van en la URL
public final Object validateRecoveryPass(...) {
    UtilsKt.parameter(httpRequestBuilder, "token", str);
    UtilsKt.parameter(httpRequestBuilder, "correo", str2);
    httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
}
```

También `devolucion/correo` (`sendEmailDev`) manda correo, teléfono e id de
pedido como parámetros de URL.

**Riesgo:** aunque viaje por HTTPS, una URL completa (con query string) suele
quedar registrada en logs de acceso del servidor, de proxies/CDN intermedios,
en el historial de algunos clientes HTTP, y se filtra vía la cabecera `Referer`
si en algún punto esa página carga un recurso externo. Contraseñas y tokens de
recuperación de contraseña no deberían ir nunca en la URL.

**Recomendación:** mover `CAMBIO_PASS`, `RECUPERA_PASS` y `VALIDATE_RECUPERA_PASS`
a `POST` con el valor en el body JSON, y rotar cualquier token de recuperación
que haya quedado en logs.

---

## 4. [Alto] Tráfico en texto plano permitido a nivel de toda la app

**Dónde:** `AndroidManifest.xml`
```xml
<application ... android:usesCleartextTraffic="true" ...>
```
No hay `network_security_config.xml` que restrinja esto a dominios concretos.
Todos los endpoints de la app usan `https://`, pero esta bandera deja la puerta
abierta a que **cualquier** librería (SDKs de terceros, WebView, trackers) pueda
hacer peticiones HTTP sin que el sistema las bloquee, y facilita ataques de
downgrade si algo fuerza una conexión HTTP.

**Recomendación:** quitar `usesCleartextTraffic` (o ponerlo en `false`) y, si
algo específico lo necesita, permitirlo solo para ese dominio vía
`network_security_config.xml`.

---

## 5. [Medio] Sin certificate pinning

**Dónde:** `utils/KtorClient.java` — el cliente Ktor solo instala `HttpTimeout`
y `ContentNegotiation`; no hay configuración de pinning de certificado/clave
pública para `apps.grupopakar.com.mx` ni para `app.scpakarmx.com` (Santander).

**Riesgo:** en un dispositivo con una CA maliciosa instalada (perfil de MDM
corporativo comprometido, proxy intermedio, usuario que instaló un certificado
root no confiable), el tráfico —incluyendo login y datos de pago— podría ser
interceptado sin que la app lo detecte.

**Recomendación:** agregar pinning (Ktor soporta certificate pinning vía el
engine OkHttp) especialmente para el endpoint de pagos Santander.

---

## 6. [Medio] WebView de pagos con JavaScript + acceso a archivos locales habilitado

**Dónde:** `ui/components/PaymentWebViewKt.java`
```java
webSettings.setJavaScriptEnabled(true);
androidWebSettings.setDomStorageEnabled(true);
androidWebSettings.setAllowFileAccess(true);   // acceso a file:// desde JS
```
Se usa para cargar las pasarelas de pago (Santander, MercadoPago, PayPal,
Aplazo, Kueski). Si por el hallazgo #4 (cleartext permitido) o cualquier otro
vector llegara a cargarse una página no confiable dentro de este WebView, la
combinación JS + `allowFileAccess` amplía el daño posible (lectura de archivos
locales vía JavaScript).

**Recomendación:** desactivar `setAllowFileAccess` si no se usa para nada
(normalmente no se necesita en un flujo de pago), y restringir la navegación
del WebView solo a los dominios esperados de cada pasarela.

---

## 7. [Bajo-Medio] `allowBackup="true"`

**Dónde:** `AndroidManifest.xml`
```xml
android:allowBackup="true"
```
Permite extraer los datos privados de la app (incluido el DataStore con
información de sesión/carrito, `DataStoreManager.java`) vía `adb backup` en
dispositivos con depuración USB habilitada, o backups en la nube del
fabricante, sin necesidad de root.

**Recomendación:** `android:allowBackup="false"`, o usar
`android:fullBackupContent` para excluir explícitamente el DataStore.

---

## 8. [Bajo] Código de pruebas (androidx.test) embebido y exportado en el build de release

**Dónde:** `AndroidManifest.xml`
```xml
<activity android:name="androidx.test.core.app.InstrumentationActivityInvoker$BootstrapActivity" android:exported="true"/>
<activity android:name="androidx.test.core.app.InstrumentationActivityInvoker$EmptyActivity" android:exported="true"/>
<activity android:name="androidx.test.core.app.InstrumentationActivityInvoker$EmptyFloatingActivity" android:exported="true"/>
```
Son clases de la librería de testing de Android, no deberían llegar al APK de
producción. No son explotables por sí solas, pero amplían la superficie de
ataque innecesariamente y revelan que el build de release incluye
dependencias de test (probablemente por una configuración de Gradle que no
separa `androidTestImplementation` correctamente).

**Recomendación:** revisar el `build.gradle` para que las dependencias de test
no terminen en el artefacto de `release`.

---

## 9. [Informativo] PII en parámetros de URL

Varios endpoints mandan correo, teléfono, CP o nombre como query params en
`GET` (`getColony?cp=`, `devolucion/correo?correo=&telefono=`, etc.). No es tan
grave como las contraseñas (#3), pero súmalo al mismo esfuerzo de mover datos
sensibles del query string al body cuando el método lo permita.

---

## Resumen priorizado

| # | Severidad | Hallazgo | Esfuerzo de arreglo |
|---|---|---|---|
| 1 | Crítico | JWT no identifica al usuario real → posible IDOR total (requiere confirmar en backend) | Alto (rediseño de auth) |
| 2 | Crítico | Clave HMAC del JWT hardcodeada en el cliente | Medio (mover emisión al backend + rotar clave) |
| 3 | Alto | Password/tokens de recuperación en query string | Bajo (cambiar GET→POST) |
| 4 | Alto | Cleartext traffic permitido globalmente | Bajo (quitar flag / NSC) |
| 5 | Medio | Sin certificate pinning | Medio |
| 6 | Medio | WebView de pago con JS + file access | Bajo |
| 7 | Bajo-Medio | `allowBackup=true` | Trivial |
| 8 | Bajo | Clases de test en release | Bajo |
| 9 | Info | PII en query strings | Bajo |

Los hallazgos 1 y 2 están relacionados y son los más urgentes: juntos sugieren
que el control de acceso de la API depende de información que el propio
cliente controla, no de una autenticación real verificada en servidor.
