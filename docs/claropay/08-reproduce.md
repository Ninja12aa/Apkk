# 08 — Cómo se reconstruyó y decompiló

## 1. Reconstrucción del `.apks` a partir de los split zip

Igual que con Petco, `zip -s 0 archivo.zip --out joined.zip` produjo un archivo cuyo
tamaño no coincidía con el esperado (truncado). Se reconstruyó manualmente:

```python
# concatenar las 3 partes en orden
cat Claro_Pay_4.130.105.z01 Claro_Pay_4.130.105.z02 Claro_Pay_4.130.105.zip > concat.bin

# localizar el primer local file header PK\x03\x04, leer sus campos
# (compressed size, uncompressed size, crc32, nombre, offset de datos)
# e inflar el stream deflate directamente con zlib, sin pasar por el
# parser de zip central-directory de la librería estándar:
import zlib
d = zlib.decompressobj(-15)
out = d.decompress(chunk) + d.flush()
# crc32(out) coincidió exactamente con el crc32 del header -> reconstrucción íntegra
```

Tamaño reconstruido: 71.247.191 bytes, CRC verificado. El `.apks` resultante se extrajo
con `unzip` normal (contiene `base.apk` + 3 splits).

## 2. Decompilación con jadx

jadx 1.5.1 en modo normal (`-d out --no-res -j 4 apks/base.apk`) **se colgó
indefinidamente**: avanzó hasta ~39% (12.078 de 30.842 clases) y no progresó más en
varias horas de CPU real (confirmado reiniciando la espera varias veces y viendo el
contador de archivos de salida estancado mientras el proceso seguía consumiendo CPU). Se
mató el proceso y se reintentó con:

```
jadx -d out --no-res --decompilation-mode simple -j 4 apks/base.apk
```

`--decompilation-mode simple` evita las pasadas de reconstrucción de control de flujo más
costosas (las que típicamente cuelgan jadx en código muy ofuscado/con switches
sintéticos grandes). Esta vez terminó en un tiempo razonable: 45.538 archivos Java, 485
con errores (clases con bytecode no decompilable, normal a esta escala).

Recursos y manifest se extrajeron aparte con `--no-src` (sin colgarse, mucho más rápido:
~3.558 archivos).

## 3. Búsqueda de endpoints

A diferencia de TopUp, aquí los nombres de las interfaces Retrofit (`SignInApi`,
`PinApi`, `CardApi`, etc.) y de las anotaciones (`@GET`/`@POST`/`@Header`/`@Body`) **no
estaban renombrados** por R8 — solo las clases que las implementan/usan. Esto permitió
extraer el catálogo completo de endpoints con un grep simple sobre
`@(GET|POST|PUT|DELETE|PATCH)\(` en los tres paquetes raíz identificados
(`com.globalhitss`, `com.transfer`, `com.claropay`).
