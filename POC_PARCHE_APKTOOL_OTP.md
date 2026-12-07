# Parche con apktool para el bypass de OTP — Chapur 6.6.58 (versión corregida)

**Esta versión reemplaza a `POC_PARCHE_APKTOOL_OTP.md`.** La anterior solo editaba dos llamadas a `preInitTwoFactor()` dentro de `addLogicalProcessStartValidationLogin()`. Eso es **incompleto**: hay otros tres puntos del código, en archivos distintos, que también llaman a `preInitTwoFactor()` por otros caminos (el flujo de "esperar aprobación" vía notificación push). Si la prueba pasó por cualquiera de esos tres, la app sigue pidiendo OTP aunque el parche original esté bien aplicado — eso explica por qué "no funcionó".

**Uso exclusivo:** ambiente de pruebas propio (QA/DEV), con cuentas de prueba. No usar contra producción ni cuentas reales.

---

## 1. Qué estaba incompleto en la versión anterior

Busqué **todas** las invocaciones reales a `preInitTwoFactor(...)` en el código fuente reconstruido, no solo las de un método:

```
LoginFragment.java:266   → dentro de addLogicalProcessStartValidationLogin()
LoginFragment.java:287   → dentro de addLogicalProcessStartValidationLogin()   (las 2 que sí se patcharon antes)
LoginFragment.java:1116  → dentro de validateWaitingApprove()
LoginFragment$redirectWaitingApprove$fragment$1.java:34  → callback del flujo "esperar aprobación"
LoginFragment$setupViewModel$2.java:36                   → observador de notificaciones push (caso IGNORED)
```

Son **5 puntos de llamada**, repartidos en **3 archivos `.smali` distintos** (`LoginFragment.smali` y dos clases internas que apktool genera como archivos separados: `LoginFragment$redirectWaitingApprove$fragment$1.smali` y `LoginFragment$setupViewModel$2.smali`). Parchar solo 2 de los 5 deja activos los otros 3 caminos — ese es, casi con certeza, el motivo de que el comportamiento no cambiara.

## 2. La corrección: un solo punto de parche

En lugar de perseguir los 5 lugares donde algo *llama* a `preInitTwoFactor`, conviene editar **la propia definición** del método — ese sí existe en un único lugar, y los 5 llamadores pasan automáticamente por ahí.

Extraje con un disassembler el bytecode real (confirmado contra el DEX del APK, no una aproximación) de `preInitTwoFactor`:

```smali
.method private final preInitTwoFactor(Lchapur/imasd/com/chapurandroid/data/remote/models/response/auth/UserResponse;Z)V
    .locals 2
    # p0 = this            (registro v2 en notación "todo v")
    # p1 = UserResponse     (registro v3)
    # p2 = boolean          (registro v4)

    new-instance v0, Lchapur/imasd/com/chapurandroid/view/fragment/secureauth/twofactor/method/data/SecurityMethodData;

    invoke-virtual {p1}, Lchapur/imasd/com/chapurandroid/data/remote/models/response/auth/UserResponse;->getEmail()Ljava/lang/String;
    move-result-object v1

    invoke-virtual {p1}, Lchapur/imasd/com/chapurandroid/data/remote/models/response/auth/UserResponse;->getPhone()Ljava/lang/String;
    move-result-object p1

    if-nez p1, :cond_0
    const-string p1, ""

    :cond_0
    invoke-direct {v0, v1, p1}, Lchapur/imasd/com/chapurandroid/view/fragment/secureauth/twofactor/method/data/SecurityMethodData;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-direct {p0, v0, p2}, Lchapur/imasd/com/chapurandroid/view/fragment/login/LoginFragment;->startTwoFactorProcess(Lchapur/imasd/com/chapurandroid/view/fragment/secureauth/twofactor/method/data/SecurityMethodData;Z)V

    return-void
.end method
```

(Nota: el DEX usa registros `v2,v3,v4` para `this`/`UserResponse`/`boolean` sin importar qué tool se use para desensamblar — los números de registro vienen del propio bytecode, no los invent each herramienta. Si `apktool`/`baksmali` te los muestra en notación `p0`/`p1`/`p2`, es el mismo dato, solo con otro nombre de etiqueta; usar la notación `p` de arriba simplifica el parche porque no depende de cuántos locales use el método.)

### El parche

Reemplazar **todo el cuerpo** del método por una sola llamada a `continueFlowLogin(false)` — el método que la propia app ya usa cuando decide que no hace falta OTP, y que internamente vuelve a leer `UserSession`/`RequestLogin` desde `SharedPreferences` (confirmado: su primera instrucción es `invoke-direct {p0}, ...->resetAndInitializeInfoScreen()V`, que repuebla esos datos por su cuenta, así que no depende de que el llamador le haya pasado nada):

```smali
.method private final preInitTwoFactor(Lchapur/imasd/com/chapurandroid/data/remote/models/response/auth/UserResponse;Z)V
    .locals 2

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lchapur/imasd/com/chapurandroid/view/fragment/login/LoginFragment;->continueFlowLogin(Z)V

    return-void
.end method
```

Con esto, **sin importar cuál de los 5 llamadores** invoque a `preInitTwoFactor`, el método ya no muestra la pantalla de OTP: redirige directo al flujo "sin OTP". Un solo archivo (`LoginFragment.smali`), un solo método, ningún registro ambiguo que depender de los otros 4 call-sites.

---

## 3. Herramientas

| Herramienta | Para qué | Cómo obtenerla |
|---|---|---|
| **apktool** (≥ 2.9) | Desensamblar/reensamblar | `https://apktool.org/` |
| **Android SDK Build-Tools** | `zipalign`, `apksigner` | Android Studio → SDK Manager |
| **JDK 11+** | Correr todo lo anterior | — |
| **adb** | Instalar/depurar | Android SDK Platform-Tools |
| Proxy (Burp/mitmproxy) | Confirmar en red qué llama la app ya parchada | recomendado |

---

## 4. Paso a paso

### 4.1. Desensamblar
```bash
apktool d Chapur_6.6.58.apk -o chapur_mod
```

### 4.2. Ubicar el archivo correcto
`LoginFragment` puede caer en cualquiera de los `smali_classes2` … `smali_classes7` (la app trae 7 dex):
```bash
find chapur_mod -path "*view/fragment/login/LoginFragment.smali"
```

### 4.3. Verificar que estás en el método correcto
```bash
grep -n "\.method.*preInitTwoFactor" <ruta_encontrada>/LoginFragment.smali
```
Debe aparecer:
```
.method private final preInitTwoFactor(Lchapur/imasd/com/chapurandroid/data/remote/models/response/auth/UserResponse;Z)V
```
Contar las instrucciones hasta `.end method`: deben ser las ~9-10 de la sección 2 (un `new-instance`, dos `invoke-virtual` con sus `move-result-object`, un `if-nez`, un `const-string`, un `invoke-direct` al constructor de `SecurityMethodData`, un `invoke-direct` a `startTwoFactorProcess`, y `return-void`). Si lo que ves no se parece a esto, no es el método correcto — revisa que no haya otro `preInitTwoFactor` con distinta firma en otra clase (no debería, pero conviene confirmarlo con `grep -rn "preInitTwoFactor" chapur_mod/smali*/ | grep "\.method"`).

### 4.4. Aplicar el parche
Borrar todo el cuerpo entre `.method ... preInitTwoFactor(...)V` y `.end method`, y poner en su lugar exactamente:
```smali
.method private final preInitTwoFactor(Lchapur/imasd/com/chapurandroid/data/remote/models/response/auth/UserResponse;Z)V
    .locals 2

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lchapur/imasd/com/chapurandroid/view/fragment/login/LoginFragment;->continueFlowLogin(Z)V

    return-void
.end method
```
**Importante:** mantener la línea `.locals N` que ya trae el método original (puede no ser exactamente `.locals 2` en el smali real que te genere apktool — usa el número que ya esté ahí; el parche solo necesita `v0`, que siempre entra sin importar cuántos locales se declaren, mientras `.locals` sea ≥ 1).

### 4.5. Verificar que no quedó un segundo `preInitTwoFactor` activo en otra parte
Esto ya no debería ser necesario (el punto 2 explica por qué editar solo este método basta), pero para estar seguro de que no hay una segunda definición del método en otra clase (por ejemplo, si `ForgotPasswordFragment` tuviera su propia copia del mismo nombre, cosa que no vimos en el análisis pero conviene descartar):
```bash
grep -rn "\.method.*preInitTwoFactor" chapur_mod/smali*/
```
Debe aparecer **una sola vez**, en `LoginFragment.smali`.

### 4.6. Reempaquetar, alinear y firmar
```bash
apktool b chapur_mod -o chapur_mod_unsigned.apk

zipalign -p -f 4 chapur_mod_unsigned.apk chapur_mod_aligned.apk

keytool -genkeypair -v -keystore test-release.jks -keyalg RSA -keysize 2048 -validity 3650 -alias chapur-test-key   # una sola vez

apksigner sign --ks test-release.jks --ks-key-alias chapur-test-key --out chapur_mod_signed.apk chapur_mod_aligned.apk
apksigner verify chapur_mod_signed.apk
```

### 4.7. Instalar
```bash
adb uninstall chapur.imasd.com.chapurandroid
adb install chapur_mod_signed.apk
```

### 4.8. Probar
1. Login con cuenta de prueba (2FA activo, idealmente "dispositivo nuevo" para esa cuenta) apuntando a QA/DEV.
2. Con el proxy corriendo: no debe aparecer la pantalla de OTP, ni llamadas a `Seguridad/CDobleAutentificacionEmail/Sms` ni `CValidaDobleAutentificacionEmail/Sms`.
3. Confirmar `Auth/Login` con `sToken`/`tokenSpring` no vacíos.
4. Probar un endpoint protegido (`Wallet/App/GetBalanceF2`, `Account/GetUserData/{user_id}`) y ver si responde con datos reales.
   - Responde con datos → hallazgo 1 de `SECURITY_REPORT.md` confirmado: el servidor no exige el OTP para aceptar el token.
   - Responde 401/403 → el servidor sí valida por otra vía; documentarlo igual.

---

## 5. Si sigue sin funcionar

Si tras este parche (único punto, los 5 llamadores cubiertos) la app **todavía** muestra la pantalla de OTP, las causas más probables, en orden de probabilidad:

1. **El `apktool b` no reempaquetó lo editado.** Verificar abriendo el APK final (`unzip -p chapur_mod_signed.apk classes2.dex | ... ` o simplemente repitiendo `apktool d` sobre el APK ya reempaquetado y mirando si el método quedó parchado). Un error de sintaxis silencioso o un `.smali` guardado en la carpeta equivocada (recordar que hay 7 `smali_classesN`, y si por error se edita una copia que quedó en otra carpeta sin querer, o si hay más de un checkout de `chapur_mod` y se reempaquetó el que no se editó) es la causa más común de "no pasó nada".
2. **Se instaló la build equivocada** (el dispositivo seguía con la app original porque `adb install` falló silenciosamente, o no se hizo `adb uninstall` antes y Android ignoró el update por la firma distinta). Confirmar versión/firma instalada con `adb shell dumpsys package chapur.imasd.com.chapurandroid | grep -i version`.
3. **El bypass sí funciona a nivel cliente, pero el servidor realmente exige el OTP de otra forma** (por ejemplo, revisa el estado de la sesión del lado del backend antes de aceptar las llamadas siguientes, no solo si el token existe). Esto en realidad sería una **buena noticia**: significaría que, contrario al hallazgo 1 de `SECURITY_REPORT.md`, el servidor sí está protegido, y el hallazgo pasaría de "crítico, confirmado" a "mitigado en servidor, diseño de cliente sigue siendo frágil". Para distinguir este caso del caso 1 o 2, hay que confirmar con el proxy que la pantalla de OTP **efectivamente no apareció** (si no apareció, el parche sí funcionó a nivel cliente, y lo que falla después es el servidor rechazando el token — sería la prueba definitiva del punto 5.3, no un fallo del parche).

Documentar cuál de estos tres ocurrió es en sí mismo el resultado más importante de esta prueba.
