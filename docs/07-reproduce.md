# Cómo reproducir

1. Las partes `.z01`, `.z02` y `.zip` forman un zip dividido. `zip -s 0` no lo unió bien (sale truncado), así que se concatenaron las tres partes y se extrajo el único archivo (almacenado, sin compresión real) con Python/`zlib`, obteniendo `Petco_1.43.3.apks` (76 174 296 bytes, CRC verificado por zlib).
2. `unzip Petco_1.43.3.apks` → `base.apk` + 3 splits.
3. `jadx -d out --no-res -j 4 base.apk` → ~22 000 `.java`, 126 errores.
4. `jadx -d res_out --no-src base.apk` → recursos y `AndroidManifest.xml`.

Los resultados completos se dejaron en el scratchpad de la sesión (no versionados, ~250 MB); solo esta documentación vive en el repositorio.
