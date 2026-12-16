# Backends y entornos

El código selecciona entre **producción**, **QA (`ecqa`)** y **desarrollo** con un flag; las URLs aparecen en `Services/e.java` y `Services/f.java`.

| Función | Producción | Dev / QA |
|---|---|---|
| Sitio web | `https://petco.com.mx` | `https://ecqa.petco.com.mx` |
| OAuth token (Hybris) | `https://www.petco.com.mx/authorizationserver/oauth/token` | `https://ecqa.petco.com.mx/authorizationserver/oauth/token` |
| API Hybris | `https://api-hybris.petco.com.mx/` | `https://api-hybris-dev.petco.com.mx/` |
| OCC `petcows/v2/petco/` | `https://api-p1.y.petco.com.mx/` | `https://api-s1.y.petco.com.mx/` |
| Grooming middleware | `https://grooming-mdw.petco.com.mx/` | `https://grooming-mdw-dev.petco.com.mx/` |
| CDP (historial de tickets) | `https://cdp.petco.com.mx/petcoAPP/` | `https://cdpdev.petco.com.mx/petcoAPP/` |
| App services | `https://app.petco.com.mx/` | `https://app-dev.petco.com.mx/` |
| Facturación / timbrado | `https://timbrado.petco.com.mx` | `https://facturacion-dev-srv.petco.com.mx/` |

## Otros servicios (fijos)
- `https://cms.petco.com.mx/` — CMS: banners (`api/wallia/banners/...`, `api/service/banners/vigentes`) y `app/petco_crm/`
- `https://api-wallet.petco.com.mx/` — wallet
- `https://api.petco.com.mx/`, `https://detz-prd.petco.com.mx/`, `https://static.petco.com.mx`
- `https://api-petco.wallia.io/` — emarsys / lista negra de usuarios (proveedor Wallia)
- `https://chat.petco.com.mx`, `https://resources-addon.petco.com.mx` — chat y recursos web
- Terceros: `api.topsort.com/v2/` (anuncios patrocinados), Adyen (checkout, hay URLs `-test`), PayPal (producción y sandbox), `webview.fintoc.com`, Correos de México (descarga de códigos postales), Huawei OAuth (certs).

## Autenticación (inferida)
OAuth2 de SAP Commerce (`authorizationserver/oauth/token`) con token de usuario; los endpoints `users/{userId}/...` operan sobre el usuario autenticado. El detalle de grant types y credenciales de cliente no se analizó (ver [06-security-notes.md](06-security-notes.md)).
