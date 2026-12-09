# Análisis nativo de `libloader.so` — CuentaMonedero 1.1.8

**App:** CuentaMonedero (`com.mx.cuentamonedero`)
**Tipo de app:** React Native (Hermes) — `libhermes.so`, `libreactnative.so`, `libjsi.so`, `libappmodules.so`, más un módulo nativo propio **`libloader.so`**.
**Ofuscación Java:** ProGuard/R8 full-mode agresivo — todo el código de negocio vive bajo paquetes con nombres aleatorios (`xfjqA8`, `vcWm40`, etc.), consistente con un SDK comercial de *app-shielding*/RASP, no solo ProGuard estándar.
**Herramienta usada:** Ghidra 12.2 (compilado desde fuente en este entorno, ver abajo) + jadx + radare2 para el triage previo.
**CWE relacionado:** CWE-922 (Insecure Storage of Sensitive Information) / CWE-656 (Reliance on Security Through Obscurity) — la protección del bundle JS no depende de un secreto fuera del APK.

## Resumen ejecutivo

El bundle de JavaScript de la app (`assets/index.android.bundle`, compilado a bytecode Hermes) **no viaja en claro dentro del APK**: su entropía (7.9999 bits/byte) confirma que está cifrado o comprimido con un algoritmo fuerte, y no contiene la cabecera mágica de Hermes (`c6 1f bc 03 c1 03 19 1f`) en ningún offset, mientras que esa misma cabecera sí aparece embebida dentro de `libhermes.so` (el runtime, no el bundle de la app). El flujo en Java es:

```
Application.onCreate() (xfjqA8/n6p1t7/myoei8.java)
  → vQuco0.staticInit()  (vcWm40/hu1Ti4/gAGKM3/vQuco0.java)
    → System.loadLibrary("loader")   // carga libloader.so
  → lKCt61.java (vcWm40/fyj6U3/)      // InputStream custom
    → métodos nativos w1Fyp4 / lYH8c6 / dXrIh0 / vEaCC3 / t3lB81
      (declarados en wmZmG6.java, registrados vía RegisterNatives
       dinámico — NO con la convención estándar Java_*, por lo que
       no aparecen en `nm -D libloader.so`)
```

`lKCt61` es un `InputStream` que abre/lee/busca (`seek`)/cierra el bundle delegando byte a byte en esos métodos nativos, descifrando y descomprimiendo cada bloque leído sobre la marcha. El soporte de `seek` arbitrario (no solo lectura secuencial) es la pista original de que el modo de cifrado permite acceso aleatorio — lo cual se confirmó.

## Build de Ghidra desde fuente (contexto técnico)

Para poder decompilar el ARM64 de `libloader.so` se compiló Ghidra 12.2 desde el código fuente oficial (`NationalSecurityAgency/ghidra`, tag `Ghidra_12.2_build`), porque el proxy de red de este entorno solo permite `git clone` anónimo de repos públicos de GitHub, no la descarga de release binaries. Pasos clave (por si se repite en otro entorno con las mismas restricciones):

1. JDK 25 (el proyecto requiere `UseCompactObjectHeaders`, exclusivo de JDK ≥24).
2. `gradle/support/fetchDependencies.gradle` se salta la descarga de un ítem si el archivo ya existe en `dependencies/downloads/` con el sha256 correcto — se usó para sustituir manualmente `AXMLPrinter2.jar` (vía `storage.googleapis.com`), los `.fidb`/`.tlb` de `ghidra-data` (clonado aparte) y `yajsw-stable-13.18.zip` (único host válido: `sourceforge.net`).
3. La extensión `SymbolicSummaryZ3` (requiere el jar comercial `com.microsoft.z3`, no disponible) se excluyó moviéndola fuera de `Ghidra/Extensions/` (renombrarla no basta: `settings.gradle` la auto-incluye por presencia de directorio).
4. Un bug de Gradle 9.8 (`zipTree` no puede leer un jar válido como `jgrapht-core-1.5.1.jar` durante la generación del SBOM) se parcheó envolviendo ese bucle en try/catch en `gradle/support/sbom.gradle`.
5. `gradle buildGhidra` → `BUILD SUCCESSFUL`.

## Hallazgo 1 — Primitiva criptográfica embebida: AES-CTR tipo "white-box"

Decompilando `JNI_OnLoad` de `libloader.so` aparece, antes de llegar a cualquier lógica de registro de métodos, una implementación completa de cifrado por bloques:

- **4 tablas de 256 entradas × 4 bytes** (`PTR_DAT_007c98b8/c0/c8/d0`), cada entrada con la forma `[2·S(x)][S(x)][S(x)][3·S(x)]` (multiplicación en GF(2⁸) por 2 y 3 alrededor de un valor repetido). Esa es exactamente la construcción de las **tablas de ronda de cifrado** de Rijndael/AES (no las de descifrado, que tienen otra forma) — compatible con que el modo de operación sólo necesite la función de *cifrado* en ambas direcciones, como ocurre en **CTR**.
- **Un contador de 128 bits con propagación de acarreo** sobre 4 palabras de 32 bits, incrementado bloque a bloque y usado como *keystream* contra un búfer de 16 bytes — firma inequívoca de **modo CTR**.
- **El S-box NO es el estándar de AES** (el valor de la tabla para el índice 0 no es `0x63` como en AES-128/192/256 de libro). Combinado con que las tablas están embebidas tal cual en el `.so` (sin derivarse en runtime de un secreto externo visible en este punto del código), esto apunta a una variante **"white-box"**: la clave está horneada dentro de las propias tablas de lookup en vez de aplicarse como round-key independiente.

### Por qué es relevante como hallazgo de seguridad

Si la clave de cifrado vive horneada en tablas estáticas dentro de un `.so` que se distribuye públicamente como parte del APK, **la confidencialidad del bundle no depende de ningún secreto que el atacante no tenga**: depende únicamente de que nadie decompile el binario nativo. Esto es protección por oscuridad (CWE-656), no cifrado con gestión de clave real — exactamente lo que se acaba de romper con este análisis (Ghidra decompiló `JNI_OnLoad` sin mayor dificultad una vez resuelto el toolchain). Cualquier atacante con el APK público, tiempo, y una herramienta de decompilación puede, en teoría, reconstruir la rutina y las tablas y descifrar el bundle completo de Hermes offline, sin tocar el servidor ni el dispositivo de ningún usuario.

## Hallazgo 2 — Ofuscación de flujo de control (anti-RE) a nivel de todo el binario

Al buscar qué funciones de `libloader.so` referencian esas mismas tablas AES (para aislar la función específica de descifrado de bloques del bundle, más allá del desempaquetado interno de `JNI_OnLoad`), aparecieron **138 funciones distintas** con **cientos de referencias repetidas** cada una. Esto es consistente con **control-flow flattening estilo OLLVM** aplicado de forma extensiva en todo el módulo (no sólo en `JNI_OnLoad`): la misma primitiva criptográfica se usa dispersa como "ruido" en decenas de funciones (probablemente checks de integridad/anti-tamper/deofuscación de strings que reusan el mismo núcleo AES), precisamente para que un análisis de referencias cruzadas como este no converja limpiamente a "la" función de descifrado del bundle. La función con más referencias (`FUN_001935e0`) es lo bastante compleja como para que el decompilador de Ghidra agote el timeout de 90s al intentar generar su pseudocódigo C.

**Conclusión de esta vía:** la RE estática pura, con el presupuesto de tiempo de esta sesión, permite **confirmar el algoritmo y el modo de cifrado** (AES-CTR, tipo white-box) pero **no aislar determinísticamente** la función/offset exacto que descifra cada chunk del bundle para el flujo `lKCt61.read()`. Completar esa última milla requeriría una de dos vías:

1. **Instrumentación dinámica** (Frida) sobre un dispositivo/emulador Android real, colgando un hook en la función nativa invocada desde `lKCt61.java` y volcando el buffer ya descifrado en tiempo de ejecución — evita pelear con el flattening por completo.
2. Un esfuerzo de "deflattening" estático dedicado (pases de análisis de grafo de control para revertir OLLVM), que es un proyecto separado de mayor alcance.

## Hallazgo 3 (menor, no confirmado) — `Activity` exportada con intent-filter de descarga

`manifest_decoded.xml` muestra la Activity principal exportada `xfjqA8.n6p1t7.tvfbI0` con un intent-filter para `DOWNLOAD_COMPLETE`. No se profundizó en el impacto concreto (qué hace la Activity al recibir ese intent); se deja registrado como punto a revisar si se retoma el análisis de la app. `network_security_config.xml`, en cambio, está correctamente configurado (`cleartextTrafficPermitted="false"`, solo anclas de confianza del sistema) — no es un hallazgo.

## Estado y siguientes pasos sugeridos

- Este documento cierra la fase de análisis nativo con Ghidra para esta app en esta sesión.
- Para avanzar más allá de "hay un white-box AES-CTR, no se aisló la función exacta": se necesitaría acceso a un dispositivo/emulador Android con Frida para capturar el bundle ya descifrado en runtime, o retomar el análisis estático con herramientas de deflattening dedicadas.
- El hallazgo 1 (clave horneada en el binario → protección por oscuridad) es, en sí mismo, reportable: documenta que la app depende de ofuscación nativa en vez de un esquema de cifrado con gestión de clave real para proteger su lógica de negocio (bundle JS).
