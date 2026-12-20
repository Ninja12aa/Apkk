# 01 — Overview

- **Package:** `com.globalhitss.claro.pay`
- **Versión:** 4.130.105 (versionCode 845)
- **minSdk:** 24 — **targetSdk:** 36 (compileSdk 36)
- **Formato analizado:** Android App Bundle (`.apks`) con `base.apk` +
  `split_config.arm64_v8a.apk` + `split_config.es.apk` + `split_config.xxhdpi.apk`.

## Qué es

Claro Pay es la billetera digital / fintech de **Claro** (marca de telecomunicaciones de
América Móvil) en México, con cuenta respaldada por **Banco Inbursa** (también del grupo
Carlos Slim). Permite, entre otras cosas:

- Onboarding con verificación de identidad biométrica (KYC) vía **Incode**.
- Cuenta de depósito/billetera con saldo, transferencias, retiros (cash-out por QR),
  historial de movimientos.
- Tarjeta física/virtual (gestión de tarjetas, tokenización).
- Pago de servicios (recibos, comercios), código QR.
- Crédito/adelanto de saldo ("advancement", "credit conditions").
- Domiciliación (cargos recurrentes).
- Referidos/invitaciones con crédito.

## Grupo empresarial y marca "GlobalHitss"

El paquete raíz es `com.globalhitss.claro.pay`: **GlobalHitss** es la empresa de TI del
grupo Carso/América Móvil que desarrolla/opera la app. El código confirma además una
relación directa con el ecosistema Claro: ClaroID (SSO/identidad unificada de Claro),
Telcel (operador móvil hermano), y Claroshop.

## Las tres capas de código (resumen, ver 02-architecture.md)

1. `com.globalhitss.claro.pay.*` — la app "piel" de Claro Pay (UI, navegación, onboarding,
   microapps, tarjetas, historial, etc.).
2. `com.transfer.sdk.*` — un SDK bancario de terceros ("Transfer SDK"), de propósito
   blanco (white-label), que implementa gran parte de la lógica bancaria genérica
   (signin, balance, transferencias, contactos, PIN, OTP, retiros).
3. `com.claropay.sdk.inbursa.*` — un SDK específico para la integración directa con el
   backend de **Banco Inbursa** (login, balance, transferencias, límites, retenciones,
   OTP de Inbursa).

A esto se suma el SDK de verificación de identidad de **Incode**
(`com.incode.welcome_sdk`), usado en el onboarding.

Esta es, con mucho, la app más grande y con mayor protección anti-ingeniería-inversa de
las tres analizadas en este repositorio (ver 02 y 07).
