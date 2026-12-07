# Vulnerabilidad: Validador de Device ID en el login — Chapur Android 6.6.58

**Paquete:** `chapur.imasd.com.chapurandroid`
**Versión analizada:** 6.6.58
**Tipo de análisis:** Estático, sobre el APK público (decompilación con jadx). No se realizaron pruebas dinámicas ni peticiones contra el backend de producción.

---

## Resumen

El mecanismo que Chapur usa para detectar inicios de sesión desde un dispositivo distinto al habitual (y, en consecuencia, cerrar la sesión activa en el otro dispositivo) se apoya en un identificador de dispositivo auto-reportado por el cliente, sin atestación verificable por el servidor, y cuyo estado de decisión se almacena sin cifrar en el propio dispositivo. Esto hace que el control sea débil frente a un atacante con control sobre el cliente (dispositivo rooteado, hooking en tiempo de ejecución, o interceptación/modificación de la petición).

---

## 1. Qué identificador se usa

**Archivo:** `core/presentation/viewmodels/BaseViewModel.java`

```java
public final String getDeviceId$app_googleRelease(Activity activity) {
    ContentResolver contentResolver = activity.getContentResolver();
    return companion.getAndroidId(contentResolver);   // Settings.Secure.ANDROID_ID
}
```

El "device ID" que la app calcula y envía al servidor es, literalmente, `Settings.Secure.ANDROID_ID`:

- Se lee sin necesitar ningún permiso especial.
- No está firmado ni atestado por hardware (no es un resultado de Play Integrity, ni de una clave en el Android Keystore).
- Es el mismo valor que cualquier otra app instalada en el teléfono puede leer, y que en un dispositivo rooteado puede ser falsificado antes de que esta app lo consulte.

---

## 2. Flujo completo del validador

```
1. POST Auth/Login
   → el servidor responde con UserResponse, que incluye result.getDeviceId()
     (el deviceId que el SERVIDOR tiene archivado de la última vez)

2. getDeviceId$app_googleRelease(activity)
   → ANDROID_ID real, calculado en el cliente, en este momento

3. isNewDevice(activity, remoteDeviceId)
   → compara: ANDROID_ID local != deviceId remoto

4. Si son DIFERENTES:
   validateIfRequireForceLogout(result, activity):
     - lee de SharedPreferences (SIN CIFRAR) la clave "STATUS_TWO_FACTOR"
       → AuthTwoFactorDeviceModel.successFactor
     - si successFactor == true (ya se había aprobado 2FA antes):
         → EventBus.post(PushOtherForceLogoutEvent)   (cierra la sesión en el otro dispositivo)
     - además: sendPushNotificationAlertNewSession(...)
         → notificación push avisando "nuevo dispositivo detectado"

5. saveLoginDevice(activity, isNew=true, userID, ...)
   → POST Auth/RegisterDevice
     body: { "numiden": userID, "deviceID": ANDROID_ID, "isNew": true }
   → respuesta: { "success": true/false }

6. Si success == true:
   → se sobrescribe LOCALMENTE (SharedPreferences, clave "UserSession")
     el campo deviceId con el valor que el PROPIO CLIENTE envió
     (el servidor nunca retorna su propio valor confirmado de vuelta)
```

**Clases/archivos involucrados:**
- `BaseViewModel.java` — cálculo del `ANDROID_ID`
- `AuthenticateViewModel.java` — `isNewDevice()`, `validateIfRequireForceLogout()`, `saveLoginDevice()`, `sendPushNotificationAlertNewSession()`
- `AuthenticateViewModel$saveLoginDevice$1.java` — lógica de actualización local tras `RegisterDevice`
- `SaveLoginDeviceRequest.java` / `SaveLoginDeviceResponse.java` — modelos de la petición/respuesta
- `data/remote/endpoint/api/ApiEndPoints.java` — `Auth.REGISTER_DEVICE = "Auth/RegisterDevice"`
- `SharedPreferencesDataSource.java` — almacenamiento de `UserSession` y `STATUS_TWO_FACTOR`

---

## 3. Por qué es una vulnerabilidad

### 3.1 — El servidor confía en un dato que el cliente controla por completo
El campo `deviceID` del `SaveLoginDeviceRequest` es un string libre en el cuerpo JSON de la petición. No hay:
- Firma criptográfica que lo ate al hardware real.
- Token de atestación verificable de forma independiente por el servidor (p. ej. Play Integrity).
- Ningún mecanismo que impida que el valor enviado sea distinto al `ANDROID_ID` real.

Quien controle su propio cliente (su propio dispositivo, con o sin root, usando un proxy para modificar la petición, o mediante hooking en tiempo de ejecución) puede hacer que la app reporte el `deviceID` que elija, no necesariamente el real.

### 3.2 — El estado que decide la alerta vive sin cifrar en el dispositivo
`STATUS_TWO_FACTOR` (el booleano que gatilla el cierre forzado de la otra sesión) y `UserSession.deviceId` (el valor cacheado contra el que se compara) se guardan mediante:

```java
context.getSharedPreferences(context.getPackageName(), 0); // MODE_PRIVATE, SIN cifrado
```

Sin `EncryptedSharedPreferences` ni respaldo de Android Keystore. En un dispositivo rooteado, estos valores son legibles **y editables** directamente desde el archivo XML en `/data/data/chapur.imasd.com.chapurandroid/shared_prefs/`.

### 3.3 — La actualización tras `RegisterDevice` es de un solo sentido
El servidor solo confirma `{"success": true/false}`. El valor que queda persistido localmente como "el deviceId correcto" es el mismo que el cliente mandó — no uno confirmado/derivado por el backend. No hay una segunda verificación cruzada.

---

## 4. Impacto

La combinación de los tres puntos anteriores significa que el control de seguridad "detecta dispositivo nuevo → cierra la sesión del dispositivo legítimo → avisa al usuario" — diseñado para frenar un escenario de robo de credenciales — puede quedar neutralizado desde el propio cliente, sin necesidad de comprometer el servidor:

- Editando `STATUS_TWO_FACTOR` en el archivo de preferencias, la condición para disparar el cierre forzado y la alerta nunca se cumple.
- Reportando un `deviceID` elegido por el atacante en `Auth/RegisterDevice`, el servidor queda con un registro que no corresponde al dispositivo real, afectando comparaciones futuras.

**No se confirmó** (requiere prueba dinámica contra el backend real, fuera del alcance de este análisis estático) si existe alguna validación adicional del lado del servidor que mitigue este riesgo — por ejemplo, limitar cuántas veces se puede re-registrar un dispositivo, o cruzar el `deviceID` reportado con otras señales (IP, huella TLS, headers).

---

## 5. Clasificación

- **CWE-290** — Authentication Bypass by Spoofing (identificador de dispositivo falsificable).
- **CWE-312** — Cleartext Storage of Sensitive Information (el estado del validador en `SharedPreferences` sin cifrar).

## 6. Recomendación de remediación

1. Sustituir el `deviceId` auto-reportado por un mecanismo de atestación verificable server-side (Play Integrity API, o un par de claves generado y resguardado en Android Keystore cuya clave pública se registre una sola vez y cuyas operaciones subsecuentes se firmen con la clave privada no exportable).
2. Migrar `STATUS_TWO_FACTOR` y `UserSession` a `EncryptedSharedPreferences` con clave en Android Keystore.
3. Hacer que el servidor sea la única fuente de verdad sobre si un dispositivo es "conocido" — no depender de un valor cacheado localmente para decidir si se alerta o se cierra una sesión.
4. Considerar invalidar/requerir reautenticación completa (no solo una notificación informativa) cuando se detecte un dispositivo nuevo, en vez de confiar en que el cliente reporte correctamente su propio estado.

---

## Alcance y limitaciones

Hallazgo obtenido exclusivamente por análisis estático del código decompilado. No se interceptó tráfico real ni se probaron peticiones contra el backend de producción de Chapur. Se recomienda que el equipo de seguridad de Chapur verifique con sus propias herramientas si el backend tiene controles adicionales no visibles desde el cliente antes de priorizar la remediación.
