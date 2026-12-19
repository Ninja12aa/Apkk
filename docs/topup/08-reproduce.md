# Cómo reproducir

1. `TopUp_3.2.16.apks` es un App Bundle normal (no venía partido en `.z01`/`.z02` como el de Petco). Se extrajo directo: `unzip TopUp_3.2.16.apks` → `base.apk` + splits (`arm64_v8a`, `en`, `es`, `xxhdpi`).
2. `jadx -d out --no-res -j 4 base.apk` → ~11 200 `.java`, 43 errores (todos en `kotlin-reflect`, ninguno en código propio de la app).
3. `jadx -d res_out --no-src base.apk` → recursos y `AndroidManifest.xml`.
4. Para confirmar que Retrofit sí se usaba pese a no encontrar anotaciones `@GET`/`@POST` legibles, se verificó a nivel de bytecode (`strings classes.dex | grep -i retrofit`) y se encontró la interfaz real bajo un nombre no ofuscado de paquete: `com/keepcalling/core/datasources/remote/retrofit/InterfaceAPI`.

Los resultados completos (código decompilado, ~70 MB) se quedaron en el scratchpad de la sesión, no se subieron al repositorio; aquí solo vive esta documentación.
