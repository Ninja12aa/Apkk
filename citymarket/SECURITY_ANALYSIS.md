# Análisis de seguridad — City Market Android (v15.4.3)

**Paquete:** `com.CityMarket`
**Versión analizada:** 15.4.3
**Framework:** GeneXus (cliente móvil generado, backend GeneXus Server)
**Método:** Ingeniería inversa estática del APK con `jadx 1.5.1` (sin pruebas dinámicas contra el backend)
**Fecha:** 2026-12-20

> Este documento es resultado de **análisis estático** únicamente. Los hallazgos marcados como "candidato" requieren confirmación mediante pruebas dinámicas (interceptación de tráfico) contra un entorno autorizado para considerarse una vulnerabilidad explotable.

---

## 1. Alcance y metodología

1. Se unieron las partes del ZIP dividido (`.zip` + `.z01`) para reconstruir el APK original (37 MB).
2. Se descompiló con `jadx` (`--show-bad-code`), generando:
   - `decompiled/resources/` — `AndroidManifest.xml`, recursos, `assets/`, DEX sin tocar.
   - `decompiled/sources/` — código Java reconstruido (~14,000 clases).
3. Revisión manual + búsquedas dirigidas (`grep`/patrones) sobre:
   - Manifiesto de la app (permisos, componentes exportados, `network_security_config`).
   - Configuración de red y TLS.
   - Manejo de WebView.
   - Credenciales/secretos embebidos.
   - Criptografía utilizada.
   - Flujos de negocio con identificadores de cliente/pedido (candidatos a IDOR).

**Limitación explícita:** no se tuvo acceso al código del backend ni se realizaron peticiones reales contra `www.lacomer.com.mx` ni dominios relacionados. Todo lo que depende de lógica de autorización server-side se reporta como *candidato a validar*, no como vulnerabilidad confirmada.

---

## 2. Resumen ejecutivo

| # | Hallazgo | Severidad | Confirmado estáticamente | Requiere prueba dinámica |
|---|---|---|---|---|
| 1 | App Link de producción apunta a dominio de pruebas (`pruebas.lacomer.com.mx`) | Media-Alta | ✅ | — |
| 2 | Tráfico cleartext (HTTP) permitido globalmente y en 4 dominios | Media | ✅ | — |
| 3 | IDs de negocio secuenciales (`ClienteId`, `PedidoId`) enviados como parámetros — candidato a IDOR | Alta (si se confirma) | Parcial | ✅ |
| 4 | `minSdkVersion` 21 (Android 5.0, EOL) | Baja-Media | ✅ | — |
| 5 | Componentes exportados sin permiso fuerte | Baja | ✅ | — |
| 6 | API key de Google en texto plano | Informativo | ✅ | Verificar restricciones en Google Cloud Console |
| 7 | WebViews con JS + `addJavascriptInterface` en SDKs de terceros | Informativo | ✅ | — |

### Controles correctos observados
- `android:allowBackup="false"`
- `FileProvider` con `exported="false"` y `grantUriPermissions` acotado
- Sin `TrustManager`/`HostnameVerifier` que acepten todos los certificados (no hay bypass de SSL)
- Ofuscación activa (ProGuard/R8) en clases propias
- Autenticación biométrica delega cifrado/descifrado a una API dedicada (no manipula claves a mano en el código de la Activity)
- No se encontraron claves privadas, secretos de backend ni credenciales hardcodeadas en `strings.xml` ni `assets/`

---

## 3. Hallazgos detallados

### 3.1 App Link de producción apuntando a dominio de pruebas

`AndroidManifest.xml`, actividad `com.genexus.android.core.activities.StartupActivity`:

```xml
<intent-filter android:autoVerify="true">
    <action android:name="android.intent.action.VIEW"/>
    <category android:name="android.intent.category.DEFAULT"/>
    <category android:name="android.intent.category.BROWSABLE"/>
    <data
        android:scheme="https"
        android:host="pruebas.lacomer.com.mx"
        android:pathPrefix="/AppMovilCM/"/>
</intent-filter>
```

**Riesgo:** el enlace verificado de la app de producción apunta a un host de *staging* ("pruebas"). Indica que la configuración de un entorno no productivo llegó a la build publicada. Si ese entorno tiene controles de seguridad más débiles que producción (WAF, rate limiting, monitoreo, versiones de API distintas), se convierte en una vía de ataque indirecta hacia la app real.

**Recomendación:** apuntar el App Link verificado únicamente al dominio de producción; eliminar referencias a hosts de prueba de builds de release.

---

### 3.2 Tráfico cleartext (HTTP) permitido

`res/xml/network_security_config.xml`:

```xml
<network-security-config>
    <base-config cleartextTrafficPermitted="true">
        <trust-anchors><certificates src="system"/></trust-anchors>
    </base-config>
    <domain-config cleartextTrafficPermitted="true">
        <domain includeSubdomains="false">www.lacomer.com.mx</domain>
    </domain-config>
    <domain-config cleartextTrafficPermitted="true">
        <domain includeSubdomains="false">maps.googleapis.com</domain>
    </domain-config>
    <domain-config cleartextTrafficPermitted="true">
        <domain includeSubdomains="false">lacomer.buscador.amarello.com.mx</domain>
    </domain-config>
    <domain-config cleartextTrafficPermitted="true">
        <domain includeSubdomains="false">pruebas.lacomer.com.mx</domain>
    </domain-config>
</network-security-config>
```

También en `AndroidManifest.xml`: `android:usesCleartextTraffic="true"`.

**Riesgo:** habilita ataques MITM (interceptación/modificación) en redes no confiables para estos hosts, incluyendo el dominio productivo principal. Si algún endpoint cae por error a HTTP (redirect mal configurado, recurso mixto), credenciales, tokens de sesión o datos de pedido/monedero podrían viajar sin cifrar.

**Recomendación:** quitar `cleartextTrafficPermitted="true"` de todos los `domain-config` y del `base-config`; forzar HTTPS estricto. Considerar certificate pinning para `www.lacomer.com.mx`.

---

### 3.3 IDs de negocio secuenciales — candidato a IDOR

El cliente envía al servidor identificadores numéricos simples (`long`) en varias estructuras de datos (SDT) generadas por GeneXus en el paquete `com.lacomerapp`:

| Campo | Tipo | Clases donde aparece |
|---|---|---|
| `ClienteId` | `long` secuencial | `SdtsdtObtieneTokenMonedero`, `SdtPagoParametros`, `SdtsdtCierrePedidoPaypal`, `SdtsdtPrGenerarQR`, `SdtsdtTokenDevice`, `SdtsdtStoreLCC`, `Sdtsdt_DatosClienteSuccPedi`, `checkcarrito_level_detail`, `checkcarrito_v2_level_detail` |
| `PedidoId` | numérico | `SdtInfoEdicionPedido`, `SdtSDTCarritoTotal`, `SdtsdtListaPedidos_Item`, `SdtsdtStoreLCC`, `Sdtsdt_CtrlArticulo`, `actualizacarritototal` |
| `Anterior_PedidoId` | numérico | `SdtInfoEdicionPedido` |

**Por qué es relevante:**
- Son valores `long` simples, no UUID/token opaco → enumerables.
- Tocan datos sensibles: saldo y token de monedero, historial/detalle de pedidos, generación de QR de cliente, cierre de pedido con PayPal.
- Viajan hacia `www.lacomer.com.mx`, dominio que permite cleartext (ver 3.2) — combinando ambos hallazgos, interceptar y alterar estos IDs en tránsito es trivial con un proxy, sin necesidad de bypass de certificate pinning.

**Lo que NO se pudo confirmar estáticamente:** si el backend valida que `ClienteId`/`PedidoId` recibido coincide con el usuario autenticado en la sesión/token, o si simplemente confía en el valor enviado por el cliente. Esa lógica vive en el servidor GeneXus, fuera del alcance de este APK.

**Metodología de prueba recomendada (requiere autorización explícita sobre el entorno a probar):**
1. Interceptar la app con Burp Suite / mitmproxy (cleartext ya permitido en varios hosts, no se requiere bypass de pinning para esos).
2. Autenticar dos cuentas de prueba distintas: Cliente A y Cliente B.
3. Capturar una petición de Cliente A que incluya `ClienteId` o `PedidoId` (consulta de monedero, listado de pedidos, generación de QR, cierre de pedido).
4. Repetir la petición sustituyendo el ID por el de Cliente B (o un valor adyacente), conservando el token/sesión de Cliente A.
5. Si el servidor responde con datos de Cliente B, el IDOR queda confirmado.

**Objetos/flujos prioritarios a probar:**
- Monedero / saldo: `SdtsdtObtieneTokenMonedero`, `Sdtsd_MonederoAbonoSaldo_Level_DetailSdt`, `SdtsdtEnrollMonedero`, `listamonederoscliente`
- Pedidos: `SdtsdtListaPedidos_Item`, `SdtInfoEdicionPedido`, `actualizacarritototal`
- QR de cliente: `SdtsdtPrGenerarQR` (si el QR solo codifica `ClienteId`, enumerarlo permitiría generar un QR válido de otra cuenta)
- Checkout: `SdtsdtCierrePedidoPaypal`, `SdtPagoParametros`

---

### 3.4 `minSdkVersion` 21

```xml
<uses-sdk android:minSdkVersion="21" android:targetSdkVersion="34"/>
```

**Riesgo:** Android 5.0 (API 21, 2014) dejó de recibir parches de seguridad hace años. El `WebView` del sistema y las versiones de TLS disponibles en esos dispositivos son obsoletos, ampliando la superficie de ataque heredada de la plataforma.

**Recomendación:** evaluar subir `minSdkVersion` según la base de usuarios real (telemetría de Play Console) para reducir el soporte a dispositivos sin mantenimiento de seguridad.

---

### 3.5 Componentes exportados sin permiso fuerte

```xml
<receiver android:name="com.genexus.android.location.geolocation.geofence.GeofenceBroadcastReceiver"
          android:enabled="true" android:exported="true"/>
```

Además, varios componentes de OneSignal (`NotificationOpenedReceiver`, `BootUpReceiver`, `UpgradeReceiver`, `NotificationDismissReceiver`) están `exported="true"` — comportamiento estándar del SDK, riesgo bajo si la librería valida internamente los extras del `Intent` recibido.

**Riesgo:** cualquier app en el dispositivo puede enviar un `Intent` directo a `GeofenceBroadcastReceiver` sin necesitar un permiso declarado, pudiendo simular una transición de geocerca falsa si el receiver no valida el origen/contenido del `Intent`.

**Recomendación:** restringir con `android:permission` propio donde sea posible, o validar explícitamente el contenido del `Intent` antes de procesar la transición de geocerca.

---

### 3.6 API key de Google en texto plano

`res/values/strings.xml`:
```xml
<string name="google_api_key">AIzaSyD5zWwSmFq6qoR90IjEQUOzeLG7fDCS_x0</string>
<string name="google_crash_reporting_api_key">AIzaSyD5zWwSmFq6qoR90IjEQUOzeLG7fDCS_x0</string>
```

**Riesgo:** normal en apps Android (la key va embebida en el cliente por diseño de la API de Google), pero si no está restringida por *package name* + huella SHA-1 en Google Cloud Console, puede ser extraída y reutilizada para abusar de la cuota/facturación del proyecto.

**Recomendación:** confirmar en Google Cloud Console que la key tiene restricciones de aplicación (Android, package + SHA-1) y de API (solo Maps/Places/Crashlytics necesarias).

---

### 3.7 WebViews con JavaScript y `addJavascriptInterface`

Presentes en SDKs de terceros integrados (Medallia *feedback* — `MedalliaWebView`, OneSignal — puente `OSAndroid`, reproductor de YouTube — `YouTubePlayerBridge`) y en el WebView propio de GeneXus (`WebViewActivity`, `v0.java`).

**Puntos positivos verificados:**
- No se encontró ningún `onReceivedSslError` sobreescrito que acepte certificados inválidos (no hay bypass de SSL en WebView).
- `setAllowFileAccess(false)` está correctamente configurado en los WebViews del núcleo de GeneXus.

**Riesgo residual:** si cualquiera de estos WebViews llega a cargar contenido no controlado por la app (URL externa, parámetro manipulable), un XSS en esa página podría invocar los puentes JS nativos expuestos.

**Recomendación:** confirmar que estos WebViews solo cargan URLs de dominios propios/confiables y que no aceptan URLs arbitrarias vía deep link o parámro de Intent.

---

## 4. Controles de seguridad correctos (para no perder de vista)

- `allowBackup="false"` — evita extracción de datos vía `adb backup`.
- `FileProvider` no exportado, con `file_paths.xml` acotado.
- Sin TrustManager/HostnameVerifier inseguro — no hay bypass de validación de certificados.
- Ofuscación (ProGuard/R8) activa en el código propio (nombres de clase de una/dos letras).
- Biometría: el flujo de cifrado/descifrado de credenciales se delega a una API dedicada (`DeviceAuthenticationAPI` vía `y3.l`), no se manipulan claves directamente en la Activity.
- No se hallaron secretos de backend, claves privadas ni credenciales de servicio hardcodeadas en recursos o código.

---

## 5. Recomendaciones priorizadas

1. **Alta:** Validar en el backend que toda operación sobre `ClienteId`/`PedidoId` compara el ID recibido contra el usuario autenticado de la sesión/token — no confiar en el valor enviado por el cliente (mitiga IDOR).
2. **Alta:** Eliminar el host de pruebas (`pruebas.lacomer.com.mx`) del App Link verificado y del `network_security_config` de la build de producción.
3. **Media:** Retirar `cleartextTrafficPermitted="true"` de todos los dominios y del `base-config`; forzar HTTPS en toda la app.
4. **Media:** Evaluar certificate pinning para el dominio principal de API.
5. **Baja:** Revisar permisos de los componentes exportados (`GeofenceBroadcastReceiver`) y añadir validación de origen del `Intent`.
6. **Baja:** Confirmar restricciones de la API key de Google en Google Cloud Console.
7. **Informativo:** Revisar periódicamente `minSdkVersion` conforme a telemetría real de dispositivos activos.

---

## 6. Artefactos de este análisis

- Código descompilado: `citymarket/decompiled/sources/`
- Recursos y manifiesto: `citymarket/decompiled/resources/`
- Este informe: `citymarket/SECURITY_ANALYSIS.md`

**Nota de alcance:** este análisis fue realizado sobre el APK con fines de evaluación de seguridad. No se realizaron pruebas contra el backend en producción. Cualquier prueba dinámica debe ejecutarse únicamente con autorización explícita del propietario del sistema, idealmente contra un entorno de pruebas dedicado.
