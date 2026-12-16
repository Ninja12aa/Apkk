# Notas de seguridad (análisis estático)

Observaciones de la decompilación, no hallazgos verificados. No se incluyen en esta documentación claves ni tokens que pudieran estar embebidos.

- **Protección Google Play (Pairip)**: presente (`com/pairip`, `CHECK_LICENSE`). Puede verificar licencia/firma al iniciar y cifrar parte del bytecode; una app reempaquetada puede fallar.
- **Detección de root / entorno**: `com.scottyab` (RootBeer) y `libtoolChecker.so`. `PetcoApplication` lee firmas del paquete (`Signature`, `MessageDigest`), lo que sugiere verificación de integridad.
- **Entornos de QA/dev dentro del binario de producción**: URLs de `ecqa`, `-dev` y `sandbox` de PayPal/Adyen están en la app release, controladas por un flag.
- **Datos sensibles que maneja**: tarjetas (`users/current/card`, `paymentdetails`), datos fiscales (RFC), direcciones, ubicación. Revisar que el tráfico use TLS y si hay *certificate pinning* (pendiente de analizar).
- **Pendiente de revisar**: secretos hardcodeados (client id/secret OAuth, claves de terceros), `android:exported` de componentes, `allowBackup`, configuración de red (`network_security_config`), uso de WebViews con JS habilitado.
- 126 clases no se decompilaron limpiamente; su lógica puede faltar en el código fuente generado.
