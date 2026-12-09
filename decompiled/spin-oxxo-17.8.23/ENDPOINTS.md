# Lista de Endpoints — Spin by OXXO 17.8.23 (`com.pagopopmobile`)

Extraídos como literales de string del bundle Hermes (`assets/index.android.bundle` → `index.decompiled.js`). Todos son rutas relativas a un `apiRoot` (dominio base no localizado como literal — se resuelve en runtime vía configuración remota, probablemente ConfigCat). La arquitectura es de microservicios: cada prefijo (`-service`) es un backend independiente.

> Nota: esta es la superficie de API completa encontrada por grep de patrones de ruta en el bundle. No todos los endpoints fueron verificados con su payload exacto — eso se hizo solo para login, tarjetas físicas/virtuales y money-requests (ver documentos de vulnerabilidades e hilos anteriores de esta conversación).

## security-service (autenticación, sesión, dispositivos)
- `POST /mobile/security-service/v2/log-in` — login principal
- `POST /mobile/security-service/logout`
- `POST /mobile/security-service/refresh` — refresh de tokens
- `POST /mobile/security-service/otp`
- `POST /mobile/security-service/v1/authenticated/otp/delivery`
- `/mobile/security-service/password`
- `/mobile/security-service/v2/password`
- `/mobile/security-service/password-reset`
- `/mobile/security-service/biometrics`
- `/mobile/security-service/digitals-token`
- `/mobile/security-service/identity-verifications`
- `/mobile/security-service/authorized-devices`
- `/mobile/security-service/unlocks`
- `/mobile/security-service/v1/accounts/locks`
- `/mobile/security-service/logs/previous-login/me`
- `/mobile/security-service/v1/partners/authorizations`
- `/mobile/security-service/v1/signatures`

## onboarding-service (registro, KYC, altas)
- `POST /mobile/onboarding-service/login` — login de onboarding (con `otpSessionToken`)
- `POST /mobile/onboarding-service/signup`
- `/mobile/onboarding-service/password`
- `/mobile/onboarding-service/onboarding` (+ `/v2/start`, `/v2/verify`, `/v2/finalize`, `/v2/reset`, `/v2/address`, `/v2/personal-info`, `/v2/sign-ups`, `/v2/emails`, `/v2/curp`, `/v3`, `/v3/resume`)
- `/mobile/onboarding-service/accounts` (+ `/check`, `/credentials`, `/identity-documents`, `/identity-documents/tokens`, `/debit-accounts`)
- `/mobile/onboarding-service/v1/accounts`
- `/mobile/onboarding-service/address/search`
- `/mobile/onboarding-service/agreements`
- `/mobile/onboarding-service/policies`
- `/mobile/onboarding-service/pending-account/address`
- `/mobile/onboarding-service/n3`, `/n3/requirements`
- `POST /mobile/onboarding-service/onboarding-reset` (ruta `/onboarding-reset`, requiere `otpSessionToken`)

## profile-service (perfil, biometría, preferencias)
- `/mobile/profile-service/profile` (+ `/status`, `/avatar`, `/address`, `/email`, `/email/verification`, `/curp`, `/username`, `/v3/phone`, `/documents/v2`, `/speis/limits`)
- `/mobile/profile-service/personal-information` (+ `/phone`)
- `/mobile/profile-service/profiles/v1`, `/profiles/sellers`, `/profiles/availability`
- `/mobile/profile-service/other-profiles/public-info` — **lookup de otro usuario por teléfono/username (ver hallazgo IDOR relacionado)**
- `/mobile/profile-service/biometrics/identification-face-match`, `/v2/biometrics`, `/v3/biometrics`
- `/mobile/profile-service/account/qr/v2`
- `/mobile/profile-service/notifications`, `/notifications-engine/settings/whitelist`, `/notifications-engine/settings/whitelist-providers`
- `/mobile/profile-service/subscriptions/me`
- `/mobile/profile-service/favorites`
- `/mobile/profile-service/coupons`
- `/mobile/profile-service/forms`
- `/mobile/profile-service/information-request`, `/information-request-send`
- `/mobile/profile-service/qualification/upgrade`, `/upgrades/n2`
- `/mobile/profile-service/v1/credits`
- `/mobile/profile-service/user-assets/external-integrations`
- `/mobile/profile-service/agreements`, `/policies`, `/benefits`
- `/mobile/profile-service/teens/v1` — **sub-cuentas "Spin Junior" (ver hallazgo IDOR relacionado)**

## card-service (tarjeta física OXXO)
- `/mobile/card-service/oxxo-card` (alta/consulta)
- `/mobile/card-service/oxxo-card/status`
- `/mobile/card-service/oxxo-card/blocking`
- `/mobile/card-service/oxxo-card/unblocking`
- `/mobile/card-service/oxxo-card/pin`, `/pin/status`
- `/mobile/card-service/stop-instruction`

## Tarjetas virtuales/físicas (prefijo distinto, `/v1/` y `/v2/` directos, sin `/mobile/`)
- `POST /v1/cards/phisycs/{cardNumber}` — vincular tarjeta física **(ver hallazgo IDOR alto)**
- `POST /v2/cards/virtuals` — crear/regenerar tarjeta virtual
- `GET /v1/cards/virtuals/{userId}/checks` — **(ver hallazgo IDOR medio-alto)**
- `GET /v2/cards/virtuals/checks`
- `POST /v1/cards/virtuals/replacements`

## transaction-service / transaction-inquiry-service (movimientos, pagos, transferencias)
- `/mobile/transaction-service/cards`
- `/mobile/transaction-service/charges`, `/charges/verify`
- `/mobile/transaction-service/transference`, `/transfers/p2p-transfers`
- `/mobile/transaction-service/spei-transference`
- `/mobile/transaction-service/deposit-from-card`, `/deposit-qr`
- `/mobile/transaction-service/disputes`
- `/mobile/transaction-service/loyalty/enrollment`
- `/mobile/transaction-service/remittance-balance-freeze`, `/remittance-multiple-qr`
- `/mobile/transaction-service/accounts/saving-accounts`
- `/mobile/transaction-service/refunds/spei/in`
- `/mobile/transaction-service/payments/` (+ `/loan-payments`, `/third-party-payments`, `/spei/out`)
- `/mobile/transaction-service/v1/payments/codi`, `/v1/payments/online-payments`
- `/mobile/transaction-service/v1/customers/codi`, `/v1/customers/dimo`
- `/mobile/transaction-service/v1/codi/transactions/notifications-proc`
- `/mobile/transaction-service/v1/spei-in/spei-transaction/refund`
- `/mobile/transaction-service/visa/payment-instruments`
- `/mobile/transaction-inquiry-service/transactions`
- `/mobile/transaction-inquiry-service/account-balance`, `/account-limits/status`
- `/mobile/transaction-inquiry-service/statements`
- `/mobile/transaction-inquiry-service/disputes`
- `/mobile/transaction-inquiry-service/cards`, `/cards/bank`
- `/mobile/transaction-inquiry-service/loyalty/details`, `/loyalty/pwa`, `/loyalty/rates`
- `/mobile/transaction-inquiry-service/v1/codi/transactions`
- `/mobile/transaction-inquiry-service/v2/coupons`
- `/mobile/transaction-inquiry-service/payments/`, `/payments/loan-payments`, `/payments/third-party-payments`
- `/mobile/transaction-inquiry-service/payments/spei/banks`, `/spei/bank`
- `/mobile/transaction-inquiry-service/v1/payments/online-payments/requests`
- `/mobile/transaction-inquiry-service/pricing`
- `/mobile/transaction-inquiry-service/visa/payment-instruments`
- `/mobile/transaction-inquiry-service/teens/v1`, `/teens/v1/statements`, `/teens/v1/statements/summary`, `/teens/v1/transactions`, `/teens/v1/transactions/summary`

## money-requests-service (solicitar dinero a terceros)
- `/mobile/money-requests-service/requests` — crear/listar/detalle **(ver hallazgo IDOR)**
- `.../requests/{requestId}/decline`, `/remind`, `/payments` **(ver hallazgo IDOR)**
- `/mobile/money-requests-service/media` + `/media/{mediaId}` **(ver hallazgo IDOR)**

## remittance-service (remesas)
- `/mobile/remittance-service/remittance` (CRUD) + `/providers`, `/providerName/`, `/rejection`, `/amount-available`, `/extra-fields`, `/relationship`, `/purpose-of-transaction`, `/felix-pago/transactions`
- `/mobile/remittance-service/remittances/available`, `/last-sent`, `/collected-accounting`, `/check-on-hold`
- `/mobile/remittance-service/preconditions`, `/preconditions/remittance-form`, `/preconditions/remittance/count/flexible-profile`
- `/mobile/remittance-service/collect`
- `/mobile/remittance-service/ares/payment-link`
- `/mobile/remittance-service/user/ine`
- `/mobile/remittance-service/agreements`, `/agreements/policies`

## third-customer-service (contactos, beneficiarios, referidos)
- `/mobile/third-customer-service/beneficiaries` + `/{contactId}` (DELETE) **(ver hallazgo IDOR bajo)**
- `/mobile/third-customer-service/contacts`, `/v1/contacts`, `/v2/contacts`
- `/mobile/third-customer-service/accounts/counterparties`
- `/mobile/third-customer-service/referrals`, `/referrals/invite/me`, `/referral/mobile/fulfillment-status/description`
- `/mobile/third-customer-service/rewards/config`, `/rewards/oauth/config`

## online-payments-service (pago de servicios/recargas — "TAE")
- `/mobile/online-payments-service/balance`, `/categories`, `/providers`, `/invoices`, `/calendar`
- `/mobile/online-payments-service/billpays` (+ `/reminders`, `/punchcard`)
- `/mobile/online-payments-service/billing`
- `/mobile/online-payments-service/payments/bill-payments/autopays`, `/highlights`, `/suggested-providers`
- `/mobile/online-payments-service/references/bill-payments/scanner`
- `/mobile/online-payments-service/bills/providers/references`
- `/mobile/online-payments-service/tae` (+ `/favorites`, `/help-cards`, `/loyalty`, `/operator-package`, `/operators`, `/packages`, `/topups`, `/v1/summary`)
- `/mobile/online-payments-service/topups`, `/topups/usage`
- `/mobile/online-payments-service/users/references`, `/users/topups`
- `/mobile/online-payments-service/v1/companies`, `/v1/user/providers`
- `/mobile/online-payments-service/promotions`
- `/mobile/online-payments-service/tax-regimes`
- `/mobile/online-payments-service/recurrent-billpays`
- `/mobile/online-payments-service/partners/enrollments/portability`
- `/mobile/online-payments-service/payments/online-payments/esims`

## withdrawal-service / giftcard-service / qr-payment-service / rosca-frontend-service
- `/mobile/withdrawal-service/requests`, `/multiple-withdrawal-qr`
- `/mobile/giftcard-service/providers`, `/giftcards/transactions`, `/users/favorite-providers`
- `/mobile/qr-payment-service/payments/v1`
- `/mobile/rosca-frontend-service/rotation-savings` ("tandas")
- `/mobile/request-money-service/payments/payment-links`
- `/mobile/plaas-service/payments/payment-links`, `/payment-links/metrics`
- `/mobile/soc-comm-service/payments/payment-links`

## misc-service / customer-service / notification-stream-service
- `/mobile/misc-service/app/config`, `/app/version`, `/configuration`, `/catalogue`
- `/mobile/misc-service/accounts/qr`
- `/mobile/misc-service/allowed-operations`, `/amount-limits`
- `/mobile/misc-service/blocked-actions/me`, `/blocked-operations/me`
- `/mobile/misc-service/date-time-server`
- `/mobile/misc-service/v1/feature-rollouts`
- `/mobile/misc-service/stores/nearest`
- `/mobile/misc-service/curp-calculations`
- `/mobile/customer-service/customers`
- `/mobile/notification-stream-service/v1/notifications/streams`

## Servicios de terceros (fuera del backend propio de Spin, confirmados por dominio)
- `https://api.conekta.io/tokens` — tokenización de tarjetas (SDK Conekta, cliente→Conekta directo)
- `https://cdn-global.configcat.com` / `cdn-eu.configcat.com` — feature flags / config remota
- `https://api.mixpanel.com` — analítica
- `https://*.prismic.io` — CMS de contenido
- `https://statics-assets.mioxxo.io`, `https://mioxxo.imgix.net` — CDN de assets OXXO
- `https://spinbyoxxo.com.mx`, `https://spinbyoxxo.cdn.prismic.io`, `https://cdn.spincredit.com.mx` — sitios/documentos legales propios

---

**Total de rutas únicas de backend propio identificadas: ~160**, repartidas en 15 microservicios. No se intentó enumerar payloads exactos de cada uno; los documentados a detalle con request/response son los de login, tarjetas física/virtual y money-requests, cubiertos en los hallazgos de vulnerabilidades ya entregados.
