# 03 — Backends

## Hosts encontrados (resources + AndroidManifest meta-data)

| Host | Entorno | Rol |
|---|---|---|
| `api.claropay.com` | **Producción** | API general Claro Pay |
| `apiclaroid.claropay.com` | Producción | ClaroID (identidad/SSO de Claro) |
| `api-claropay.t1pagos.com` | Producción | T1Pagos (procesador de pagos/tarjetas — `{T1_URL}`) |
| `apps.claropay.com:11616` | Producción (puerto no estándar) | Gateway T1 (`base_url_pg`) y OTP manager Inbursa |
| `claropay.inbursa.com` | Producción | **Backend del banco Inbursa** (cuenta/saldo real) |
| `qr.claropay.com` | Producción | QR cash-out ("Wokko") |
| `apps-static.claropay.com` | Producción | Config remota de APIs (ver abajo) |
| `logos.claropay.com`, `matelcel.claropay.com`, `miniapps.claropay.com` | Producción | Assets/microapps |
| `vsafe1token.ecustomerpayments.com` | Producción | Tokenización Vesta (`{TOKEN_VESTA_URL}`) |
| `saas-api.incodesmile.com` | Producción | Incode (KYC) |
| `claro-pay-377a6.firebaseio.com` | Producción | Firebase Realtime Database |
| `cpform.transfer.com:35630` | Producción (puerto no estándar, dominio legado) | Formulario de registro legado del SDK `transfer.sdk` |
| `api.sandbox.claropagos.com` | **Sandbox** | — |
| `uatapi.claropay.com` | **UAT** | — |
| `uatminiapps.claropay.com` | **UAT** | — |
| `logosuat.claropay.com` | **UAT** | — |
| `claropayqualityapi.inbursa.com` | **QA** | Backend Inbursa de calidad |
| `claropay-uat-faqs.s3.us-west-2.amazonaws.com` | **UAT** | S3 |
| `claropay-comisiones-claro-socio-uat.s3...` | **UAT** | S3 |
| `claropay-microapps-logos-stage.s3...` | **Stage** | S3 |
| `vsafesandboxtoken.ecustomersupport.com` | **Sandbox** | Vesta sandbox |
| `demo-api.incodesmile.com` | **Demo** | Incode demo |
| `uatqr.wokko.io` | **UAT** | QR |

**Hallazgo:** igual que en Petco, el binario de **producción** trae hosts de sandbox/UAT/QA
de varios proveedores (Claro Pay, Inbursa, Vesta, Incode). No implica por sí solo una
vulnerabilidad explotable, pero expone topología interna y nombres de entornos no
productivos, y aumenta la superficie si alguno de esos hosts quedara mal protegido.

## Endpoint de configuración remota de APIs

En el `AndroidManifest.xml`, meta-data `com.transfer.sdk.core.network.apimanager.url_configuration`:

```
https://apps-static.claropay.com/url_configuration.json
```

El código (`UrlConfigurationDTO`/`UrlConfigurationApi` en
`com.globalhitss.claro.pay.apimanager.model`) espera que esa URL devuelva un JSON con la
forma:

```json
{
  "apis": [
    {
      "url": "...",
      "password": "...",
      "id": "...",
      "idIntegrador": "...",
      "idComponente": "...",
      "secretKey": "...",
      "salt": "...",
      "onDatadog": true,
      "onDatadogSR": true,
      "datadogReplayRate": 0.0,
      "datadogSessionRate": 0.0,
      "datadogTraceRate": 0.0,
      "trackCrashes": true,
      "hostsToTrack": ["..."]
    }
  ]
}
```

Es decir: **un endpoint de configuración remota le entrega al cliente, por cada API
("idIntegrador"/"idComponente"), su URL base y credenciales (`password`, `secretKey`,
`salt`)**, además de flags de Datadog RUM. El resultado se cachea localmente bajo la
preferencia `"URL_CONFIGURATION"`.

No se hizo ninguna petición real a esa URL (es un host de producción de terceros ajeno al
alcance de este análisis estático). Se documenta su existencia y esquema porque es
relevante para entender de dónde salen credenciales que no aparecen como literales fijos
en el código (a diferencia de Petco, donde las secrets sí estaban hardcodeadas en
`strings.xml`).

## API keys hardcodeadas en el AndroidManifest (meta-data)

El propio `AndroidManifest.xml` — legible con `aapt dump xmltree` o cualquier parser de
manifest, **sin necesidad de decompilar nada** — trae, entre otros:

- `com.transfer.sdk.core.network.validate_otp_api_key` — una API key completa (40
  caracteres alfanuméricos). **No se reproduce aquí.**
- `com.transfer.sdk.core.network.claro_id_api_key` — otra API key completa. **No se
  reproduce aquí.**
- `com.transfer.sdk.core.network.app_hash` — un hash corto identificador de la app
  (`"zZgByddp37F"`, usado como campo `hashApp` en el registro — ver 05).

Ver 07-security-notes.md para el análisis de riesgo.
