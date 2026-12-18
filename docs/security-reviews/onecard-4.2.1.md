# One Card 4.2.1 (`com.oc.onecard`) — análisis estático

- **Tecnología:** Flutter (Dart AOT, `libapp.so`), Android nativo alrededor.
- **Nombre interno del proyecto Dart:** `saldos` (paquete `package:saldos/...`),
  probablemente un white-label compartido.
- **Fuente del análisis:** `strings` sobre `libapp.so` del split `arm64_v8a`,
  recursos y manifest del `base.apk`, y las clases Java de librerías de
  terceros (jadx) incluidas en el bundle.

## 1. Backend y dominios

| Servicio | Host | Notas |
|---|---|---|
| API propio | `https://www.onecardservicios.mx/Extranet/Services/App_OneCard/` | backend tipo ASP.NET ("Extranet/Services") |
| Páginas públicas | `onecard.mx/aviso-de-privacidad/`, `onecard.mx/eliminar-cuenta/` | — |
| OCR de tickets/recibos | `api.veryfi.com` (prod), `devapi.veryfi.com` (debug) | SDK Veryfi Lens |
| WhatsApp bot (Veryfi) | `whatsapp-bot.veryfi.com`, `whatsapp-bot-qa.veryfi.com`, `veryfi.ngrok.dev` | — |
| Crash reporting | Sentry (DSN visible en el binario) | — |

## 2. Endpoints propios (`api/...`)

Rutas REST reales encontradas como cadenas literales en `libapp.so`:

```
api/Account/Registration/Code/Validate      api/Card/AddCard/Physical
api/Account/Registration/Code/Send          api/Card/AddCard/Virtual
api/Account/ChangePassword                  api/Card/Chart
api/Account/ForgotPassword/ResetPassword    api/Card/CheckCard
api/Account/ForgotPassword/SendCode         api/Card/DynamicCVV
api/Account/Register                        api/Card/Ecommerce
api/Account/Verification/Email              api/Card/Limit
api/Account/Verification/Cellphone          api/Card/NIP/Reset
api/Admin/AdminPermission                    api/Card/Status
api/Admin/Assignation                        api/Card/Transactions
api/Admin/CardStatus                         api/Card/Transactions/Date
api/Admin/Clabe                              api/Card/Visa/NIP
api/Admin/DownloadInvoiceFile                api/Dock/Cards/Change/NIP
api/Admin/InactiveCards                      api/Gasoline/GasolineCardInfo
api/Admin/InfoEmployees                      api/Gasoline/OdometerVehicle
api/Admin/Invoice                            api/Gasoline/Ticket
api/Admin/Movs                               api/Gasoline/TicketTransaction
api/Admin/OperationRefill                    api/Gasoline/TransactionsToRelate
api/Announcements/Announcement(s)            api/InvoiceRecovery/AgreementEmail
api/Announcements/PushMessages               api/InvoiceRecovery/All-Cards-Status
api/MasterAccount/Agreements                 api/InvoiceRecovery/CFDIS
api/MasterAccount/Cards                      api/InvoiceRecovery/Card-Status
api/MasterAccount/MasterAccount(Detail)      api/InvoiceRecovery/Payment-Methods
api/MasterAccount/Products                   api/InvoiceRecovery/Ticket(s)
api/OXXO/Reference(s)                        /Token  (OAuth2 "password"/"refresh_token")
```

Headers/campos de auth vistos: `AUTHORIZATION`, `Bearer `, `grant_type`,
`refresh_token`, `clientId`, `deviceId`.

## 3. Arquitectura del login (reconstruida del paquete `saldos/features/auth`)

```
auth_page.dart → login_usecase.dart → auth_repository_impl.dart
    → auth_remote_data_source.dart → POST /Token (grant_type=password)
    → respuesta: access_token + refreshToken
    → auth_local_data_source.dart (persistencia local, ver §4)
    → login biométrico opcional vía biometric_auth_service.dart
```

## 4. Hallazgos de seguridad

### 🔴 Crítico — clave y IV de AES embebidos en el APK
Archivo `assets/flutter_assets/.env`, leído por `flutter_dotenv` y usado en
`package:saldos/core/helpers/encrypt_helper.dart` (AES, vía `encrypt` +
`pointycastle`). **Valor real omitido de este documento.** Cualquiera que
descompile el APK obtiene esta clave; si protege password/tokens cacheados,
esa protección es solo "seguridad por oscuridad".

### 🟠 Alto — `android:usesCleartextTraffic="true"`
Permite HTTP sin cifrar hacia cualquier host, no solo los propios.

### 🟠 Alto — sin certificate pinning
No se encontró TrustKit, `ssl_pinning_plugin`, `http_certificate_pinning` ni
un `network_security_config.xml` con `pin-set`.

### 🟠 Alto — sin detección de root/jailbreak
No hay RootBeer, Play Integrity ni verificación equivalente antes de
operaciones sensibles (`DynamicCVV`, `NIP`, `AddCard`).

### 🟡 Medio — posible caché local sin cifrar (ObjectBox)
La app usa ObjectBox (`libobjectbox-jni.so`) para caché local. No se encontró
referencia a `encryptionKey` en las cadenas del binario — no se puede
confirmar que la base local esté cifrada.

### 🟡 Medio — `requestLegacyExternalStorage="true"`
En Android ≤10 permite que archivos descargados (PDFs/XMLs de CFDI) queden en
almacenamiento compartido.

### 🟢 Correcto
- `android:allowBackup="false"`.
- Sin `android:debuggable`.
- Usa `flutter_secure_storage` (Android Keystore) para al menos parte de la
  persistencia de sesión.
- Sin `addJavascriptInterface` ni manejo que ignore errores SSL en WebView.
- Sin esquema de deep link personalizado expuesto en `MainActivity`.

## 5. Datos que exponen los endpoints (por los nombres de DTO/modelo)

- **Cuenta:** `username`, `password`, `email`, `phone`/`cellphone`.
- **Tarjeta:** `cardNumber`, `cardId`, `status`, `limit`, `balance`,
  movimientos (`amount`, `date`, `merchant`), **CVV dinámico**
  (`cardCVV`/`cvv2`, `DynamicCVVParams`), **NIP** (`ChangeNipParams`,
  `ResetNipUsecase`).
- **MasterAccount/Admin:** info de empleados, **CLABE interbancaria**,
  movimientos administrativos, permisos, descarga de facturas.
- **Gasolina:** odómetro, litros, placa del vehículo.
- **InvoiceRecovery (CFDI):** XML/PDF de factura, folio fiscal (UUID), **RFC**.
- **OXXO:** referencia/QR de pago con fecha de expiración.

## 6. Candidatos a IDOR

Identificadores controlados por el cliente sin evidencia de que el backend
los ate al usuario autenticado del token:

| Campo | Endpoints afectados | Riesgo si no hay verificación de ownership |
|---|---|---|
| `cardId` | `Card/Status`, `Card/Limit`, `Card/Transactions`, `Card/DynamicCVV`, `Card/Visa/NIP`, `Card/NIP/Reset`, `Dock/Cards/Change/NIP` | ver CVV dinámico o resetear NIP de tarjeta ajena |
| `accountId` | `Admin/AdminPermission`, `Admin/Assignation`, `Admin/Movs`, `MasterAccount/*` | admin de una empresa viendo/modificando datos de otra (IDOR cross-tenant) |
| `ticketId` | `InvoiceRecovery/Ticket(s)`, `Gasoline/Ticket*` | ver tickets/facturas de otro usuario |

**No se confirmó ninguno contra el backend real.** Requiere pruebas
autorizadas con dos cuentas de prueba distintas.

## 7. Prioridad de remediación sugerida
1. Sacar la clave AES del cliente; si se necesita cifrado cliente-servidor,
   usar intercambio de claves real, no una constante compilada.
2. Desactivar cleartext traffic + agregar pinning a los dominios propios.
3. Verificación de integridad del dispositivo antes de `DynamicCVV`/`NIP`.
4. Confirmar/activar cifrado en la base ObjectBox local.
5. Auditar en el backend que cada endpoint de §6 valide ownership del
   identificador contra el token, no solo su existencia.
