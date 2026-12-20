# 04 — Endpoints

Extraídos de las interfaces Retrofit (`@GET`/`@POST`/`@PUT`/`@DELETE`) encontradas en las
tres capas de código. Las rutas son relativas a los hosts documentados en 03-backends.md
(salvo que se indique lo contrario). `{...}` = placeholder resuelto en tiempo de
ejecución.

## Capa 1 — `com.globalhitss.claro.pay` (host: `api.claropay.com`, salvo T1/Vesta)

| Verbo | Ruta | Método Kotlin | Archivo |
|---|---|---|---|
| POST | `appinfo/v1/getClarifications` | `getClarifications` | `ClarificationApi` |
| POST | `appinfo/v1/explanation` | `sendClarification` | `ClarificationApi` |
| POST | `appinfo/v1/getSystemDate` | `getSystemDate` | `UtilsApi` |
| POST | `cardmanagement/v1/createCard` | `createCard` | `CardApi` |
| POST | `cardmanagement/v1/deleteCard` | `deleteCard` | `CardApi` |
| POST | `cardmanagement/v1/searchCard` | `searchCards` | `CardApi` |
| POST | `cardmanagement/v1/updateCard` | `updateCard` | `CardApi` |
| GET | `card/validateCards` | `verifyHasCards` | `VerifyCardsApi` |
| POST | `cashOutQR/comissionStore` | `getCommissionByStore` | `CommissionsApi` |
| POST | `TransferPayment/v1/create/otp` | `saveOtp` | `SaveOtpApi` |
| GET | `findOpmActivation` | `findOpmActivation` | `ActivationOpmApi` |
| GET | `credit/creditConditions` | `creditConditions` | `CreditConditionsApi` |
| GET | `credit/creditContract` | `creditContract` | `CreditConditionsApi` |
| GET | `notification-credit/getPaymentNotificacionBar` | `paymentNotification` | `CreditConditionsApi` |
| POST | `notification-credit/updatePaymentNotificacionDate` | `updatePaymentNotification` | `CreditConditionsApi` |
| POST | `otp/validate` | `otpValidateEmail(Suspend)` | `ValidateEmailApi` |
| POST | `otp/send` | `sendEmailValidate(Suspend)` | `ValidateEmailApi` |
| GET | `sprite/checksum` | `getChecksum` | `SpriteApiService` |
| POST | `t1pagos/v1/payments/merchantpayment` | `payCommerce` | `PaymentsApi` |
| POST | `t1pagos/{version}/payments/servicepayment` | `payService` | `PaymentsApi` |
| POST | `TransferPayment/v1/payments/commerce` | `getCommercePayment` | `TransferPaymentApi` |
| POST | `TransferPayment/v2/payments/service` | `getServicePayment` | `TransferPaymentApi` |
| DELETE | `{T1_URL}tarjeta/{token_card}` | `deleteCard` | `T1CardsApi` |
| GET | `{T1_URL}cliente/{cliente_id}/tarjeta` | `getAllCards` | `T1CardsApi` |
| POST | `{T1_URL}tarjeta` | `saveCard` | `T1CardsApi` |
| PUT | `{T1_URL}tarjeta/{token_card}` | `updateCard(Suspend)` | `T1CardsApi` |
| POST | `{T1_URL}cliente` | `createClient(Suspend)` | `T1ClientsApi` |
| GET | `{T1_URL}cliente/id_externo/{id_externo}` | `searchClient(Suspend)` | `T1ClientsApi` |
| PUT | `{T1_URL}cliente/{cliente_id}` | `updateClient` | `T1ClientsApi` |
| POST | `cardmanagement/v1/getSessionTags` | `getSessionTags(Suspend)` | `CardManagementApi` |
| POST | `cardmanagement/v1/validateAccountNumber` | `permanentToken` | `CardManagementApi` |
| POST | `{TOKEN_VESTA_URL}{TOKEN_VESTA_API}ChargeAccountToTemporaryToken` | `temporaryToken(Suspend)` | `TokenizationApi` |
| GET | `screen/getVisualElements` | `getVisualElements` | `VisualElementApi` |
| POST | `movements/v2/payments/history` | `getHistoryCards` | `HistoryCardsApi` |
| POST | `movements/v1/payments/history` | `getHistoryT1` | `HistoryT1Api` |
| POST | `movements/v3/payments/history/detail` | `getDetailHistory` | `HistoryDetailsApi` |
| POST | `movements/payments/mps/transaction` | `getHistoryWithConcept` | `HistoryDetailsApi` |
| POST | `app/getCEPSpei` | `getInfoLigaCEP` | `HistoryDetailsApi` |

`T1Pagos` es un procesador/emisor de tarjetas mexicano real; `Vesta` es un proveedor de
tokenización/antifraude. `getCEPSpei` = consulta de CEP (Comprobante Electrónico de Pago)
de SPEI, el sistema de transferencias interbancarias de México (Banxico).

## Capa 2 — `com.transfer.sdk` (SDK bancario white-label)

| Verbo | Ruta | Método | Archivo |
|---|---|---|---|
| POST | `oauth/token` | `getOAuthToken` | `oAuthApi` / `SignInApi` |
| POST | `register/getConsumerData` | `getConsumerData` | `SignInApi` |
| POST | `register/getTC` | `getTC` | `SignInApi` |
| POST | `register/updateTC` | `updateTC` | `SignInApi` |
| POST | `register/newPin` | `newPin` | `SignInApi` |
| POST | `register/setDeviceInfo` | `setDeviceInfo` | `SignInApi` |
| POST | `register/getTimestamp` | `getTimeStamp` | `PinApi` |
| POST | `customerIndexRest/VerifyAccountN2` | `getCustomerIndex(Suspend)` | `SignInApi` / `TncApi` |
| POST | `saveTermsInbursa` | `setTermsInbursa` | `SignInApi` |
| POST | `app/getCustomerLight` | `getCustomerLite` | `SignInApi` (opm) |
| POST | `register/v2/validateOtp` | `validateOtp` | `SignInApi` (opm) |
| POST | `otp/validate` | `validateOtp` | `ValidateOtpApi` |
| POST | `app/validateMsisdnArray` | `validateMsisdnArray` | `ContactsApi` |
| GET | `appsync/init` | `appSync(Suspend)` | `CPAwsApi` |
| GET | `customer/checkSDN` | `checkSDN(Suspend)` | `CheckSDNApi` |
| GET | `/certificados/transfer-com.pem` | `downloadFileStreaming` | `FileDownloadApi` |
| POST | `app/changeServiceStatus` | `lockAccount` | `PinApi` |
| POST | `app/validatePin` | `validatePin(Suspend)` | `PinApi` |
| GET | `notification/getBellNotification` | `getPushCoreNotification` | `PushCoreNotificationApi` |
| POST | `t1pagos/v1/tnc/get` | `getTncClaro` | `TncApi` |
| POST | `t1pagos/v1/tnc/set` | `setTncClaro(Suspend)` | `TncApi` |
| GET | `certsslp/certSSL` | `certSSL` | `CertsSSLP` |
| POST | `invitations/send` | `invitationSend` | `AccountInfoApi` |
| GET | `invitations/check` | `invitationsCheck` | `AccountInfoApi` |
| POST | `paymentReminder/saveSuscription` | `saveSuscription` | `LowBalanceApi` |
| GET | `telcel/showAlert` | `showAlertCheck` | `LowBalanceApi` |
| GET | `contacts/getContacts` | `getContacts` | `ContactApi` |
| POST | `contacts/save` | `saveContact` | `ContactApi` |
| GET | `storeId/{storeId}` | `getStoreData` | `TransferApi` |
| POST | `app/getCash` | `getCash` | `WithdrawalApi` |
| GET | `documentDB/screen` | `getScreen` | `GetScreenService` |

**`customer/checkSDN`** verifica al cliente contra la lista **SDN (Specially Designated
Nationals)** de OFAC (Tesoro de EE.UU.) — control de sanciones/AML estándar en fintech.

## Capa 3 — `com.claropay.sdk.inbursa` (host: `claropay.inbursa.com`)

| Verbo | Ruta | Método | Archivo |
|---|---|---|---|
| POST | `inbursa/login` | `getToken(Suspend)` | `CreateTokenApi` / `RefreshTokenApi` |
| POST | `inbursa/token/register` | `registerToken` | `CreateTokenApi` |
| POST | `app/validatePin` | `validatePin(Suspend)` | `CreateTokenApi` |
| POST | `app/changePin` | `changePin` | `PinApi` |
| POST | `register/newPin` | `newPin` | `PinApi` |
| POST | `register/setPin` | `setPin` | `PinApi` |
| POST | `app/getBalance` | `getBalance(Suspend)` | `BalanceApi` |
| POST | `app/getAccountInfo` | `getAccountInfo(Suspend)` | `AccountInfoApi` |
| POST | `app/getHistory` | `getInbursaHistory` | `HistoryApi` |
| POST | `app/transfer` | `sendMoney` | `SendMoneyApi` |
| POST | `app/transferToAccount` | `funding` | `TransferToAccountApi` |
| POST | `otp/commercePay/generarOTP` | `getOtp(Suspend)` / `getCash(Suspend)` | `GetOtpApi` / `WithdrawalApi` |
| POST | `inbursa/v1.0/mf2/claropay/usuarios/claves` | `sendInbursaOtp` | `InbursaOtpApi` |
| POST | `inbursa/v1.0/mf2/claropay/cuentas/limites/get` | `getLimits` | `LimitApi` |
| POST | `inbursa/v1.0/mf2/claropay/cuentas/limites/put` | `incrementLimitMtu` | `IncreaseLimitApi` |
| POST | `inbursa/v1.0/mf2/claropay/cuentas/productos/put` | `requestIncreaseLimit` | `IncreaseLimitApi` |
| POST | `inbursa/v1.0/mf2/claropay/retenciones/get` | `requestRetentions` | `RetentionsApi` |
| POST | `register/getConsumerDataCpay` | `getConsumerDataCPay(Suspend)` | `GetConsumerDataCPayApi` |
| GET | `credit/creditConditions` | `getAdvancementCondition` | `AdvancementApi` |
| GET | `credit/creditContract` | `getAdvancementContract` | `AdvancementApi` |

Esta capa es, con alta probabilidad, la que sostiene **el saldo/cuenta real de dinero**
del usuario (balance, transferencias, retiros, límites). `mf2` sugiere "middleware
financiero 2" o una versión de API interna de Inbursa.
