# Backends y entornos

| Entorno | URL |
|---|---|
| Producción | `https://mobileapi.keepcalling.net` |
| Sandbox | `https://sandbox.keepcalling.net/` |

## Cómo se elige el entorno
A diferencia de Petco (donde cada entorno tenía su propio `Retrofit.Builder`/`baseUrl`), aquí el cambio lo hace el **interceptor de cabeceras** (`InterceptorForHeaders.b()`, ver [05-headers-auth.md](05-headers-auth.md)) en tiempo de ejecución:

1. Toda petición sale apuntando a `BASE_URL` (producción).
2. El interceptor revisa un flag `isSandboxEnabled` guardado en DataStore.
3. Si está activo, **reescribe la petición completa** (host, esquema, puerto) para que apunte a `SANDBOX_URL` antes de enviarla.

Esto significa que, con solo cambiar ese flag local (una preferencia de la app, no algo que dependa del servidor), cualquier build de producción puede empezar a hablar con el entorno sandbox de KeepCalling.

## Código de error propios
`CoreConstants` define códigos de error de red/cliente que no vienen del servidor sino que la propia app genera cuando la petición falla antes de llegar a él:

| Código | Significado |
|---|---|
| 598 | `INTERNAL_ERROR_CODE` — error interno del cliente (excepción no relacionada con la red) |
| 599 | `NETWORK_ERROR_CODE` — sin conexión / fallo de red |

Estos los arma el propio interceptor cuando atrapa una excepción (ver el `catch` en `InterceptorForHeaders.a()`), simulando una respuesta HTTP para que el resto de la app la trate igual que una respuesta real del servidor.
