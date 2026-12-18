# Tengo by Broxel 1.3.023 — análisis estático

- **Tecnología:** .NET MAUI (ex-Xamarin). Nombre interno del framework de la
  app: **Colibri** (`Colibri.App`, `Colibri.ClientRest`, `Colibri.Models`).
- **Fuente del análisis:** ensamblados .NET extraídos del formato binario
  `XABA` v3 (assembly store de .NET-para-Android, comprimido con LZ4) dentro
  de `libassembly-store.so` del split `arm64_v8a`, descompilados a C# con
  `ilspycmd`. A diferencia de Flutter, esto da **código fuente casi
  original**, no solo cadenas sueltas.

## 1. Backend y dominios reales

| Servicio | Host | Uso |
|---|---|---|
| API principal "Colibri" | `tengo.tengovales.com` | cuentas, saldo, tarjetas, movimientos, transferencias |
| Login/SSO (IdentityServer "Skoruba") | `sso.tengovales.com/InternalIdentity` | `connect/token` (OAuth2), recuperación de contraseña |
| Onboarding/registro | `managerboom.tengovales.com`, `registerboom.*.com`, `boom.broxel.com` | mismo backend blanco-marca para Tengo, "Mujeres Bienestar", "Jóvenes con Bienestar", Broxel Pay |
| Aclaraciones/soporte | `backofficeserv.broxel.com` | ServiceNow (CallLog) |
| Secure components | `rsccrdex.tengovales.com/securecomponents/` | probablemente render aislado de PAN/CVV |
| Status | `status.broxel.net/status` | — |
| SignalR (tiempo real) | `messagingserver.tengovales.com` | notificaciones |
| Push notifications | `fincloud.broxel.io/pushnotifications` | Broxel.Firebase.Api |
| CDN de imágenes | `bo-repositorio.broxel.cloud/images/colibri/cards` | — |

## 2. Endpoints (de `Colibri.ClientRest/ColibriClient.cs`, cliente REST real)

```
Accounts/GetAccountByAccountNumber     Notifications/RegisterTokenDevice
Accounts/GetAccounts                   Notifications/GetCanReceivePushNotification
AppSettings/GetAppSettings             Notifications/GetLogPushNotificationForiOS
AppSettings/UpdateFullAppSettings      Notifications/SendPushNotificationWithAccountNumber
Balance/GetBalance                     Notifications/SendPushNotificationWithCurp
Balance/GetBalanceByPhone              Notifications/SendPushNotificationWithEmail
Balance/GetBalanceSync                 Notifications/SendPushNotificationWithPhoneNumber
Cards/ActivateCardStatus               Notifications/UpdatePushNotification
Cards/GetCardStatus                    PayStudio/GetBalancePaystudio
Cards/GetCurrentDayDataCardForRenomination   PayStudio/GetMethodResolutionBalance
Cards/LockCardStatus                   PayStudio/GoToDatabase
Cards/Register                         PayStudio/GoToServices
Cards/UpdateFolioRenomination          SearchBar/Search
Movements/GetCurrentDayMovements       SearchBar/UpdateClient
Movements/GetMovements                 Transfer/C2C
                                        Transfer/RegisterDestinationAccount
                                        Transfer/GetAccountsDestinationByUserId
health
```

Onboarding (`managerboom.tengovales.com`):
`Onboarding/Services/Generate/OTP`, `Onboarding/Services/Validate/OTP`.

Aclaraciones (`backofficeserv.broxel.com`):
`CallLog/ServiceNow/SaveCall`, `CallLog/ServiceNow/GetClarificationsTipification`.

Login SSO: `InternalIdentity/connect/token` (OAuth2, `grant_type=password` y
`grant_type=refresh_token`), `InternalIdentity/Account/ForgotPassword`.

## 3. Hallazgos de seguridad

### 🔴 Crítico — secretos de producción en texto plano dentro del APK

El recurso embebido `Colibri.App.appsettings.json` (dentro de `Colibri.App.dll`)
contiene, en texto plano:

- Clave y IV de AES usados por `CryptSecurityService` (confirmado en código:
  cifra el "secreto"/password del usuario en `SecretUserPageViewModel.cs` y
  se descifra en `SessionManager.cs` al restaurar sesión cacheada).
- Credenciales completas de una **cuenta de servicio OAuth2** (usuario +
  contraseña) para el scope `CardComponent-Api`, más el `ClientSecret`
  correspondiente.
- Otro `ClientSecret` para el cliente de login normal (`TengoApp`).
- Un JWT estático de larga duración (expira ~2027).

**Los valores reales no se incluyen en este repositorio** (se entregaron por
fuera, como archivo, no commiteados). Impacto: quien descompile el APK —
como se hizo aquí— obtiene credenciales funcionales contra endpoints de
producción, no solo una clave de cifrado local. Esto es más grave que un
simple "hardcoded secret": son credenciales de **cuenta de servicio**
reutilizables fuera del contexto de la app.

**Remediación:** rotar inmediatamente las credenciales de la cuenta de
servicio y los client secrets expuestos; mover cualquier secreto de backend
fuera del cliente (nunca debe viajar en un binario distribuible); si se
necesita un token de "app" para un flujo específico, emitirlo dinámicamente
desde un backend-for-frontend, no compilarlo en el APK.

### 🔴 Alto-Crítico — patrón de IDOR en casi toda la superficie de API

Ver detalle en §4. El diseño de los DTOs de request hace que el identificador
del recurso objetivo (número de cuenta, token de tarjeta, userId, teléfono)
viaje como campo libre del payload, no derivado server-side del Bearer token.

## 4. Candidatos a IDOR (evidencia: DTOs reales en `Colibri.ClientRest`)

| Endpoint | Campo que decide el recurso | Impacto si no hay verificación de ownership |
|---|---|---|
| **`Transfer/C2C`** | `OriginAccountNumber` (string libre, pasado directo desde el parámetro del método `TransferC2CAsync`, no derivado de la sesión) | **transferir dinero desde la cuenta de otra persona** — el de mayor impacto de todo el análisis |
| `Balance/GetBalance` | `AccountNumber` | ver saldo de cuenta ajena |
| `Balance/GetBalanceByPhone` | `PhoneNumber` | ver saldo buscando solo por teléfono ajeno |
| `Movements/GetMovements`, `GetCurrentDayMovements` | `AccountNumber` | ver historial de movimientos ajeno |
| `Cards/LockCardStatus`, `Cards/ActivateCardStatus` | `CardToken` | bloquear/activar tarjeta ajena |
| `Accounts/GetAccountByAccountNumber` | `AccountNumber` | ver datos de cuenta ajena |
| `Accounts/GetAccounts` | `UserId` | listar cuentas de otro usuario |
| `SearchBar/Search` | `Email`/`PhoneNumber`/`FullName`/`AccountNumber`/`TokenCard`/`MaskedCard` | enumerar/buscar PII de clientes ajenos |
| `Transfer/GetAccountsDestinationByUserId` | `userId` como query string (aunque la app lo llena desde el claim `Sub` guardado en `SecureStorage`, viaja modificable) | listar destinatarios de transferencia de otro usuario |

Adicional: el campo `idMaquila` visto en `AccountNumberRequest` sugiere que el
mismo backend separa múltiples marcas/programas (Tengo, Mujeres Bienestar,
Jóvenes con Bienestar, Broxel Pay) por ese identificador — si no se cruza
contra el producto real del usuario autenticado, es un vector de **IDOR
cross-tenant** entre esas marcas.

**No se confirmó ninguno contra el backend real.** Para confirmarlo se
necesitarían dos cuentas de prueba autorizadas y repetir cada llamada con el
Bearer token del Usuario A pero el identificador de recurso del Usuario B.
El candidato de mayor prioridad para esa prueba es `Transfer/C2C`, por el
impacto económico directo.

## 5. Prioridad de remediación sugerida
1. **Rotar ya** la cuenta de servicio y los client secrets expuestos en
   `appsettings.json`.
2. Sacar cualquier secreto de backend del cliente distribuible.
3. En el backend, para cada endpoint de §4: validar que el identificador de
   recurso recibido pertenece al `sub`/claim del Bearer token, no solo que
   exista. Prioridad máxima: `Transfer/C2C`.
4. Revisar si `idMaquila` se valida contra el producto real del usuario.
