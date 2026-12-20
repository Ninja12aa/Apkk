# 02 — Arquitectura y ofuscación

## Ofuscación

R8 en modo *full obfuscation*, mucho más agresivo en cantidad de paquetes que
los vistos en TopUp o Claro Pay: el árbol de `out/sources` tiene **cientos**
de paquetes de nombre reducido (`a/`, `aa/`, `a0/`, `ab/`, ... hasta `zz/`,
`z90/`), cada uno con unas pocas clases de utilidades/infraestructura
(interfaces de dominio, implementaciones de red Ktor, modelos internos). A
diferencia de Claro Pay, **no se detectó** un patrón de cifrado de strings en
tiempo de ejecución (no se hallaron arrays `byte[]` + método decodificador al
estilo `$$a`/`$$c`/`$$g`): las cadenas literales (rutas, claves de operación,
nombres de header) están en claro en el bytecode, solo los identificadores de
clase/paquete están minificados.

El código bajo `com.speedymovil.wire.*` (la capa de producto) conserva en su
mayoría nombres de paquete/clase legibles — R8 parece haber excluido ese árbol
de la minificación de nombres (posiblemente por reglas de *keep* para
serialización `kotlinx.serialization`, ya que casi todos los DTOs son
`@Serializable`).

jadx no tuvo problemas para esta app (a diferencia del hang visto en Claro
Pay): decompilación completa en modo por defecto, 13.670 clases procesadas,
78 errores (aceptable a esta escala, sin reintentos necesarios).

## Capas (detalle)

```
com.speedymovil.wire
├── feature/                     # ~30 módulos de producto (UI + casos de uso)
│   ├── auth/login/               # login, CDR tracking de login
│   ├── onboarding/
│   ├── myAccount/, personalInfo/, phoneNip/, security/, deleteAccount/
│   ├── packages/, activePackages/, packageHistory/
│   ├── activeServices/, lineServices/, adminLine/
│   ├── balanceRechargeFrame/, savedCardsFrame/, buildIFrame/, paymentScheme/
│   ├── telcelBilling/, paperless/, receiptDownload/, statementDownload/
│   ├── telcelBot/, technicalServiceStatus/, search/, sideMenu/, notifications/
│   └── darkMode/, experiences/, b2f/, pinkPunk/, updateApp/
├── data/
│   ├── remote/network/                      # cliente HTTP compartido
│   │   ├── repository/HttpApiClient.java     # cliente Ktor (2 instancias)
│   │   └── data/SpeedyRepository.java        # resolución de operación→URL, sesión
│   │   └── data/datasource/ServerRepository.java
│   ├── remote/services/
│   │   ├── sso/                 # OAuth2-like: authorize, token, refresh
│   │   ├── accessToken/
│   │   ├── otp/                 # creación/validación de OTP
│   │   ├── userInfo/, getProfile/
│   │   ├── registryAction/      # tracking CDR de acciones
│   │   ├── notificationAuth/
│   │   ├── mobileFirst/         # alta/registro vía IBM MobileFirst
│   │   └── getStatus/
│   ├── configurations/          # config general + por perfil (remota + local)
│   ├── dataStore/, room/        # persistencia local
├── sdk/b2f/                     # SDK interno "business to field"?
├── v2/                          # segunda generación de arquitectura (Clean/MVP)
│   ├── domain/{login,banner,servicesOffer,updatePassword}/
│   ├── data/{local,network,repository}/
│   └── presenter/{appModules,component,features}/
├── appModules/                  # tarjetas/módulos configurables del home
│   ├── definedModules/{balance,consumption,consumptionDetails,store,suspendedLine}/
│   └── genericModules/{accessCard,textLinks}/
├── downloader/, notification/, services/, permission/, dma/
└── theme/, utils/
```

## Cliente HTTP

No usa Retrofit (se verificó: cero anotaciones `@GET/@POST/@PUT/@DELETE` en
todo el proyecto). Usa **Ktor Client** (`io.ktor.client.*`), configurado en
`HttpApiClient` con **dos instancias** (`httpClient` y `telcelHttpClient`),
cada una con:

- Timeouts: conexión 15 s, socket 60 s, request total 30 s.
- Headers fijos inyectados en cada petición del cliente principal:
  `App-Version`, `Code-Version`, `Device-Id`, `Os`, `Os-Version`,
  `X-Channel`, `tipoRequest: 1`.
- Serialización JSON vía `kotlinx.serialization` (`ignoreUnknownKeys=true`,
  `encodeDefaults=true`).

Las peticiones de negocio se modelan como subclases de
`ServiceParams` (ej. `TelcelBotApiRequest`, `PackageOfferingRequest`,
`ChangeSchemeApiRequest`, `BillingPaymentRequest`, `BuildIframeRequest`,
`TelmexBillingApiRequest`, `RegisterMFRequest`, `AuthorizeRequest`,
`TokenRequest`, `RefreshTokenRequest`), cada una serializándose a sí misma
como el *body* JSON (o como query string, en los casos basados en pares
`Params{key, value}`) de la petición. El *routing* real
(método HTTP + URL) no vive en estas clases: se resuelve centralizadamente en
`SpeedyRepository`/`ServerRepository` a partir de una **clave de operación**
de tipo `String` (ver `03-backends.md`).
