# 02 — Arquitectura

## Tamaño y ofuscación

~30.800 clases en el dex, 45.538 archivos Java generados por jadx (485 con errores
menores). A diferencia de Petco y TopUp, esta app usa **ofuscación/protección mucho más
agresiva**:

- R8 en modo "full mode" renombra una enorme cantidad de clases propias y de librerías de
  terceros a un único paquete `o.*` con nombres que parecen de otras clases (p. ej. una
  clase de lógica de negocio terminó con el nombre `o.CameraCaptureSessionCompatCaptureCallbackExecutorWrapper`,
  tomado de CameraX). Esto hace mucho más lento identificar código por nombre.
- Varias clases (p. ej. `RootAlertDialogFragment`) usan un patrón de **ofuscación de
  strings** (arrays de bytes estáticos `$$a`/`$$c`/`$$g` descifrados en tiempo de
  ejecución con un método `c(byte, int, byte, Object[])`), típico de un protector
  comercial (DexGuard/Promon/Appdome o similar) además del R8 estándar.
- jadx en modo normal (`--decompilation-mode auto`) **se cuelga indefinidamente** en al
  menos una clase de esta app (confirmado: un hilo corrió más de 4 horas de CPU sin
  avanzar). Hubo que reintentar con `--decompilation-mode simple` (ver 08-reproduce.md).

## Capa 1 — `com.globalhitss.claro.pay` (app shell)

Paquetes con más archivos:

| Paquete | Archivos | Propósito |
|---|---|---|
| `claro_core/` | 369 | APIs propias (tarjetas, T1Pagos, Vesta, email/OTP, crédito, cash-out) |
| `home/` | 264 | Pantalla principal / dashboard |
| `funding/` | 141 | Fondeo de cuenta, elementos visuales |
| `physicalcard/` | 107 | Tarjeta física |
| `utilsclaro/` | 98 | Utilidades |
| `wallet/` | 86 | Billetera |
| `onboarding/` | 86 | Alta/registro, biometría |
| `domiciliation/` | 76 | Domiciliación (cargos recurrentes) |
| `credit_onboarding/` | 76 | Alta de crédito |
| `historyclaro/` | 65 | Historial de movimientos |
| `help/` | 57 | Ayuda/soporte |
| `servicespay/` | 40 | Pago de servicios |
| `withdrawal/` | 37 | Retiro de efectivo |
| `claroid/` | 35 | Integración con ClaroID |
| `otp/` | 33 | OTP |
| `msisdn/` | 27 | Cambio de número |
| `notification/` | 25 | Notificaciones |
| `credit/` | 19 | Crédito |

Actividades principales: `SplashScreen` → `MainActivity` / `PartnerMainActivity`,
`WalletActivity`, `PayServicesCategoryActivity`, `PinActivity`, `ChangeMsisdnActivity`,
`GenericScannerActivity` (QR/código de barras), `InvitationCreditActivity`.

Onboarding (`onboarding.ui.claro_partner`, `onboarding.ui.ob_biometrics`):
`OnboardingPartnerActivity`, `ObBiometricsActivity`, `CreateNIPNewActivity` (alta de NIP,
el PIN bancario).

## Capa 2 — `com.transfer.sdk` (SDK bancario white-label)

Un SDK modular mucho más grande en superficie de paquetes que la app misma:
`signin`, `core_banking` (con submódulos `features/{signin,pin,balance,sendmoney,
withdrawal,limits,retentions,history,getOtp,transferToAccount,physicalcard,...}`),
`sendmoney`, `withdrawal`, `pindialog`, `contacts`, `changemsisdn`, `charge`,
`codesanner` (QR), `encryption`, `core` (red, base de datos Room, preferencias).

Este SDK parece ser un producto reutilizable (de ahí el nombre genérico `transfer.sdk` y
clases como `oAuthApi`, `SignInApi`, `PinApi` sin ninguna referencia a "Claro" en el
nombre) que Claro Pay integra y "pinta" con su marca.

## Capa 3 — `com.claropay.sdk.inbursa` (integración directa con el banco)

Paquetes `features/{accountInfo,advancement,balance,createToken,getConsumerDataCPay,
getOtp,history,inbursaOtp,increaseLimit,limits,pin,refreshToken,retentions,sendmoney,
transferToAccount,withdrawal}`. A diferencia de la capa 2 (genérica), esta sí está
nombrada explícitamente para Inbursa y es la que habla directo con
`https://claropay.inbursa.com/` (ver 03-backends.md). Es, con alta probabilidad, el
backend que sostiene el saldo/cuenta real del usuario.

## SDK de identidad — Incode

`com.incode.welcome_sdk.*`: flujo completo de KYC — `TransitionActivity`,
`DynamicFormsActivity`, `BiometricConsentActivity`, `MachineLearningConsentActivity`,
captura y validación de documento (`ProcessIdActivity`, `DocumentValidationActivity`,
`EKYCActivity`/`EKYBActivity`), validación de CURP (México) y Tax ID, subida de video
(`VideoUploadJobService`). Usa un motor nativo de reconocimiento facial/documental
(`libRecogKitAndroid.so`, ver 06).
