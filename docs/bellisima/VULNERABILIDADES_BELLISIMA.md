# Hallazgos de seguridad — Bellisima monedero electrónico v2.1.3.3

App: `com.sistemasenpunto.monederobellisimav2`, construida sobre la plataforma
de lealtad de terceros "Kuiss" (paquete interno `com.app.kuiss`). Basado en
ingeniería inversa de `base.apk` con jadx. No se hicieron peticiones contra el
servidor de producción.

---

## 1. [Crítico] El código de recuperación de contraseña se verifica solo en el teléfono — toma de cuenta total

**Dónde:** `fragments/frag_olvido_contrasena.java`, `fragments/frag_codepass.java`.

**El flujo completo:**

```java
// Paso 1 — pedir recuperación, solo con el correo
jSONObject.put("email", correo);
api_conexion.Request(jSONObject, "Clientes/RecuperarCuentaCode", handler);
```

El servidor responde con el objeto del cliente **incluyendo el propio código
de verificación** (`SmsCode`), que la app guarda tal cual en
`SharedPreferences` y además imprime en Logcat:

```java
// frag_codepass.onCreate()
viewmodels.ClienteViewModel[] clienteViewModelArr = (ClienteViewModel[]) gson.fromJson(string, ClienteViewModel[].class);
this.clienteViewModel = clienteViewModelArr;
Log.d("SMSCODE", clienteViewModelArr[0].getSmsCode());   // el código, en el log del sistema
```

La comparación del código de 4 dígitos que el usuario escribe es **100% local**:

```java
if (this.clienteViewModel[0].getSmsCode().equals(str)) {
    // "correcto" -> pasa a la pantalla de nueva contraseña
}
```

Y al fijar la contraseña nueva, la petición al servidor **no manda el código
para nada**:

```java
jSONObject.put("clienteid", clienteid);
jSONObject.put("password", nuevaPassword);
jSONObject.put("tokenpush", ...);
api_conexion.Request(jSONObject, "Clientes/UpdatePassp", handler);
```

**Por qué es un bypass total:**
1. El código de verificación **se filtra en la propia respuesta** de
   `Clientes/RecuperarCuentaCode` a cualquiera que la llame con un correo
   ajeno — ni siquiera hace falta tener acceso a ese correo o teléfono.
2. Pero incluso sin ver esa respuesta: como `Clientes/UpdatePassp` **solo
   pide `clienteid` + contraseña nueva**, y el servidor nunca vuelve a pedir
   el código en ese paso, **cualquiera que sepa o adivine el `clienteid` de
   otra persona puede cambiarle la contraseña directamente**, sin pasar por
   ninguna verificación real. El código de 4 dígitos es decoración de UI.
3. Fuga adicional: el código queda en Logcat (`Log.d("SMSCODE", ...)`),
   visible con `adb logcat` o cualquier app con permisos de depuración.

**Recomendación:** el servidor debe generar un token de un solo uso al
pedir la recuperación, nunca devolver el código en la respuesta de la API,
y **exigir ese token/código en la llamada que realmente cambia la
contraseña** (`UpdatePassp`), no solo en una pantalla intermedia de la app.
Quitar también el `Log.d` que imprime el código.

---

## 2. [Crítico] Toda la API corre sobre HTTP sin cifrar, hacia una IP cruda

**Dónde:** `settings/global_settings.java`.

```java
public static final String URL = "http://187.157.175.146:7080/Connection/api/";
```

No es un dominio, es una IP directa, y es `http://`, no `https://`. El login
manda usuario y contraseña en el body JSON tal cual:

```java
// frag_iniciar_sesion.java
jSONObject.put("usuario", ...);
jSONObject.put("password", ...);
api_conexion.Request(jSONObject, "Clientes/Login", handler);
```

Y cada petición autenticada manda el token de sesión en un header:
```java
// api_conexion.java
hashMap.put("Token", global_settings.getuser().getToken());
```

**Riesgo:** sin cifrado, cualquiera en la misma red (Wi-Fi pública, router
comprometido, un proveedor de internet malicioso) puede ver **en texto
plano, de forma pasiva, sin ningún truco**: usuario, contraseña, el token de
sesión de cada petición, saldo del monedero, cupones, todo. No hace falta
MITM activo — solo escuchar.

Consistente con esto, el manifiesto declara:
```xml
android:usesCleartextTraffic="true"
```
```xml
<!-- network_security_config.xml -->
<base-config cleartextTrafficPermitted="true">
```

**Recomendación:** mover toda la API a HTTPS con un dominio propio y un
certificado válido, y quitar `cleartextTrafficPermitted="true"` /
`usesCleartextTraffic`.

---

## 3. [Alto] Vincular una tarjeta física al número, sin PIN ni código de activación

**Dónde:** `fragments/frag_perfil.java`, método `asociartarjeta()`.

```java
jSONObject.put("TarjetaNumero", str);         // el número de la tarjeta física
jSONObject.put("clienteid", this.list.get(0).getClienteid());
api_conexion.Request(jSONObject, "Monederos/BonificarTarjetaCliente", handler_tarjeta);
```

Solo manda el número de tarjeta y el `clienteid` propio — no hay PIN, CVV ni
código de activación de por medio. Si los números de tarjeta física que
vende la tienda son secuenciales o predecibles (algo común en tarjetas de
regalo/monedero impresas), cualquiera podría **probar números de tarjeta al
azar y vincular el saldo de una tarjeta ajena (ya activada o aún sin
reclamar) a su propia cuenta**, robando ese saldo.

**Recomendación:** exigir también un PIN/código de activación impreso en la
tarjeta (no derivable del número visible), y limitar los intentos por
cuenta/IP para frenar el barrido de números.

**Ampliación:** el mismo campo `TarjetaNumero` también se manda en
`Clientes/Registro` (el formulario de registro de cuenta nueva), así que ni
siquiera hace falta tener ya una cuenta — se puede crear una cuenta nueva
reclamando directamente el número de una tarjeta ajena en el mismo paso de
registro:
```java
// frag_registro.java
jSONObject.put("TarjetaNumero", txtinput_tarjeta.getText());
...
api_conexion.Request(jSONObject, "Clientes/Registro", handlermain);
```

---

## 4. [Alto] Canjear premios con IDs controlados por el cliente, sin atarlos al usuario real

**Dónde:** `views/act_get_premio.java`.

```java
jSONObject.put("premioid", this.premioid);
jSONObject.put("clienteid", this.clienteid);
if (this.type.equals("usar")) {
    jSONObject.put("cliente_premioid", this.cliente_premioid);
    jSONObject.put("sucursalid", this.sucursalid);
    api_conexion.Request(jSONObject, "Premios/UsarPremio", handler_obtener);
} else {
    api_conexion.Request(jSONObject, "Premios/ObtenerPremio", handler_obtener);
}
```

`clienteid`, `premioid` y `cliente_premioid` son enteros simples que manda el
cliente. Si el backend no verifica que el `Token` de la sesión corresponda
exactamente a ese `clienteid` (la misma familia de problema que en las apps
de Pakar), alguien podría reclamar u "usar" premios a nombre de otro
cliente, o reutilizar un `cliente_premioid` ya canjeado.

**Recomendación:** el backend debe derivar el `clienteid` del token de
sesión autenticado, nunca confiar en el que manda el body, y marcar cada
`cliente_premioid` como de un solo uso de forma atómica.

---

## 5. [Alto] El "check-in" en tienda (step-in) se valida por GPS calculado en el propio teléfono

**Dónde:** `fragments/frag_stepin.java`.

```java
// la distancia a la sucursal se calcula EN EL TELÉFONO
this.distance = orderLists.distanceBetween(sucursalLat, sucursalLon, this.lat, this.lon);
this.distance *= 1000.0d;
...
if (frag_stepin.this.distance <= radio_sucursal) {
    StepInApi(sucursal, distance);   // solo si "ya estoy cerca" se llama a la API
}

// y se manda al servidor:
jSONObject.put("distanciastepin", d);     // la distancia YA CALCULADA, no las coordenadas crudas para verificar
jSONObject.put("sucursalid", sucursalid);
jSONObject.put("clienteid", clienteid);
jSONObject.put("latitud", this.lat);
jSONObject.put("longitud", this.lon);
api_conexion.Request(jSONObject, "MovimientosCliente/StepIn", handler);
```

El "check-in" (que presumiblemente otorga puntos/beneficios por visitar una
sucursal física) se valida comparando la distancia **calculada en el
cliente** contra el radio permitido, y lo que se manda al servidor incluye
esa distancia ya calculada. Esto es vulnerable a:
- **GPS falsificado** (apps de ubicación simulada, disponibles sin root con
  las Opciones de Desarrollador activadas) — reportar estar en la tienda sin
  estarlo.
- **Manipulación directa de la petición** — mandar `distanciastepin: 0`
  junto con cualquier `sucursalid`, sin necesidad siquiera de falsificar GPS,
  si el backend confía en ese campo en vez de recalcular la distancia él
  mismo a partir de `latitud`/`longitud`.

**Recomendación:** el backend debe recalcular la distancia real usando las
coordenadas recibidas contra la ubicación registrada de la sucursal, nunca
confiar en `distanciastepin`; y considerar una señal adicional no
falsificable (Wi-Fi/beacon de la tienda, código QR físico) para el check-in,
ya que el GPS por sí solo siempre es falsificable del lado del cliente.

---

## 5b. [Crítico] El login con Google no manda ninguna prueba firmada — solo un ID plano

**Dónde:** `views/act_inicio.java`, método `handleSignInResult()`.

```java
private void handleSignInResult(GoogleSignInAccount googleSignInAccount) {
    String email = googleSignInAccount.getEmail();
    JSONObject jSONObject = new JSONObject();
    jSONObject.put("usuario", email);
    jSONObject.put("email", email);
    jSONObject.put("tokenfacebook", googleSignInAccount.getId());  // <- NO es un ID token firmado
    jSONObject.put("loginfacebook", "2");
    ...
    Log.e("jsonsend", jSONObject.toString());   // además lo imprime en Logcat
    api_conexion.Request(jSONObject, "Clientes/LoginRedSocial", handler);
}
```

`googleSignInAccount.getId()` es el identificador numérico plano de la
cuenta — **no** el ID token (JWT) que Google firma y que sí se puede
verificar criptográficamente contra los servidores de Google
(`getIdToken()`). Busqué `getIdToken` en todo el código de la app:
**no se usa en ningún lado**. La app nunca obtiene ni manda un token
verificable de Google.

**Por qué es crítico:** si `Clientes/LoginRedSocial` en el backend confía
en el `email` + `tokenfacebook` tal cual, sin validar un ID token real
contra la API de Google, entonces no hay ninguna prueba de que quien llama
a ese endpoint controla de verdad esa cuenta de Google. Es la misma
familia de problema que el bypass `apiLogin` encontrado en la app de Pakar
Zapaterías (hallazgo #1b de ese informe): un "login social" donde el
servidor confía en una afirmación de identidad sin verificación
criptográfica real.

**Recomendación:** mandar el ID token de Google (`getIdToken()`) en vez del
`id` plano, y que el backend lo verifique contra los endpoints oficiales de
verificación de tokens de Google (`https://oauth2.googleapis.com/tokeninfo`
o la librería de verificación server-side de Google) antes de autenticar a
nadie. Quitar también el `Log.e("jsonsend", ...)`.

---

## 6. [Medio] Base de datos local sin cifrar

**Dónde:** `db/DaoMaster.java` (GreenDAO).

```java
return new DaoMaster(new DevOpenHelper(context, str).getWritableDb()).newSession();
```

Usa el `DevOpenHelper` estándar de GreenDAO — SQLite **sin cifrar** (no
SQLCipher) — para guardar localmente `cliente`, `clienteperfil`, `cupon`,
`mispremios`, etc. Con acceso al dispositivo (root, backup, debugging USB)
esos datos son legibles directamente.

**Recomendación:** usar SQLCipher (GreenDAO lo soporta) para la base local,
al menos para las tablas con datos personales/de cuenta.

---

## 7. [Bajo] Clase `UnsafeOkHttpClient` presente pero sin uso (código muerto)

**Dónde:** `glide/UnsafeOkHttpClient.java` — clase vacía, sin ninguna
referencia desde el resto del código (confirmado por búsqueda global). No es
una vulnerabilidad activa; probablemente sobrante de una plantilla/tutorial
de Glide copiada y nunca conectada. Se menciona solo porque el nombre es
una señal de alerta que vale la pena limpiar del código fuente.

---

## Resumen priorizado

| # | Severidad | Hallazgo | Esfuerzo de arreglo |
|---|---|---|---|
| 1 | Crítico | Código de recuperación verificado solo en el cliente → cambiar la contraseña de cualquiera sabiendo su `clienteid` | Medio (exigir el token en `UpdatePassp`, no devolver el código en la respuesta) |
| 5b | Crítico (requiere confirmar) | Login con Google manda el ID plano, no un ID token firmado → posible bypass total de ese login | Medio (usar `getIdToken()` y verificarlo en el backend) |
| 2 | Crítico | Toda la API en HTTP sin cifrar, a una IP cruda | Medio (migrar a HTTPS con dominio propio) |
| 3 | Alto | Vincular tarjeta física solo con el número, sin PIN | Bajo (exigir código de activación) |
| 4 | Alto | Canje de premios con IDs sin atar al usuario autenticado | Medio (derivar `clienteid` del token en el backend) |
| 5 | Alto | Check-in por GPS calculado y reportado por el cliente | Medio (recalcular distancia en servidor) |
| 6 | Medio | Base de datos local sin cifrar (GreenDAO plano) | Medio (SQLCipher) |
| 7 | Bajo | Clase `UnsafeOkHttpClient` sin usar (código muerto) | Trivial (borrarla) |

Los hallazgos 1 y 2 son los más urgentes: el 2 expone todo lo demás en
tránsito (incluido el código del hallazgo 1), y el 1 por sí solo ya permite
tomar cualquier cuenta sin necesidad de interceptar nada.
