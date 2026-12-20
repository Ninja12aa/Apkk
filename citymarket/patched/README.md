# APK parcheado — pantalla "Para tener una mejor experiencia... ACTUALIZAR AHORA" deshabilitada

**Archivo actual:** `City Market_15.4.3-patched-v2.apk`
**SHA-256:** `cfc00f480d0fa7df40ad2c259140a9707f873342bcd4118ccf61964e4def5685`
**Tamaño:** 38,681,116 bytes
**Origen:** `City Market_15.4.3.apk` (original, v15.4.3) descompilado/parcheado vía apktool (smali + recursos).

## Historial de este parche

### v1 (descartada)
Primer intento: se neutralizó `u4/g.smali` (el chequeo de versión "a nivel de APK" que
dispara el diálogo nativo `GXM_NewVersionAvailable`/`GXM_NewVersionInstallQuestion`,
"Nueva versión" / "Hay una nueva versión disponible."). Este parche sigue incluido (es
inofensivo y legítimo), **pero no era la causa real del bloqueo que reportó el usuario**:
la pantalla que realmente aparecía ("Para tener una mejor experiencia en la app debes
actualizar a nuestra última versión" + botón "ACTUALIZAR AHORA") es un **panel de
GeneXus** (`sdactualizarapp`), no un `AlertDialog` nativo de Android.

### v2 (actual) — fix real
La app de GeneXus está construida de forma *data-driven*: cada pantalla (panel) y su
lógica de eventos vive como JSON en `res/raw/<nombre>_panel`, interpretado en runtime
por un motor genérico. El panel **Home** (`res/raw/sdplantillahomecity_panel`) invoca al
panel `SDActualizarApp` desde **3 puntos distintos** dentro de su evento `ClientStart`,
bajo distintas condiciones:

1. `JumpIfNot [&Tipoactualizacion = 3] → Skip 2` → si es verdadero, llama a
   `SDActualizarApp('N','Home')`.
2. Rama alterna (cuando la condición anterior es falsa): llama a
   `SDActualizarApp('SW', ...)` sin más condición.
3. `JumpIfNot [&Sdthome.ErrId = 2] → Skip 2` → si es verdadero, llama a
   `SDActualizarApp('SW', ...)`.

Es decir: casi cualquier valor que el servidor devuelva en `Tipoactualizacion`/`ErrId`
termina invocando ese panel, y la lógica interna del panel (bastante extensa, basada en
más saltos condicionales tipo bytecode) decide si bloquea con "ACTUALIZAR AHORA" o deja
pasar. Reescribir esos saltos a mano es frágil (un conteo de `Skip` mal hecho puede
romper el intérprete en tiempo de ejecución).

**Fix aplicado:** en vez de tocar la lógica de saltos, se reemplazaron las **3 llamadas**
a `SDActualizarApp` por un no-op ya usado en el mismo archivo:

```json
{"@androidPackage":"com.genexuscore","@call":"c163e562-...-GeneXus.SD.Interop","@exoMethod":"Jump","parameters":{"parameter":{"@name":"Skip","@value":"0"}}}
```

Esto preserva exactamente la "forma" de 1 statement por 1 statement, así que **todos los
`Skip` que ya existían en el archivo siguen apuntando a los lugares correctos** — no se
tocó ningún conteo de salto, solo se sustituyó qué hace cada una de esas 3 instrucciones
puntuales. Resultado: el panel Home nunca vuelve a invocar la pantalla de actualización
forzada, sin importar lo que responda el servidor.

Archivo modificado: `res/raw/sdplantillahomecity_panel` (dentro del APK).

## Cómo se compiló
1. `apktool d app.apk -o apk_decoded`
2. Edición de `smali/u4/g.smali` (parche v1, se mantiene).
3. Edición de `res/raw/sdplantillahomecity_panel` vía script Python (reemplazo de las 3
   llamadas a `SDActualizarApp`, ver arriba).
4. `apktool b apk_decoded -o patched_unsigned_v2.apk`
5. `zipalign -v -p 4 patched_unsigned_v2.apk patched_aligned_v2.apk`
6. `apksigner sign --ks debug.keystore ...` (clave de prueba generada para este parche,
   **no** es la clave original de City Market/La Comer).

## ⚠️ Limitaciones importantes
- **Firma distinta a la original.** Para instalar este APK hay que **desinstalar primero**
  la app oficial (ya lo hiciste en la v1; aplica igual para esta v2).
- Verifica el archivo que instalas contra el SHA-256 de arriba antes de abrirlo, para
  descartar que tu dispositivo/gestor de descargas te sirva una copia vieja en caché.
- Esto **no corrige** la causa raíz en el servidor (lo que sea que esté devolviendo en
  `Tipoactualizacion`/`&Sdthome.ErrId` desde el backend de GeneXus) — solo hace que el
  cliente ignore esa señal. Si el objetivo final es quitar esto de verdad para todos los
  usuarios, el cambio correcto es en el proyecto GeneXus original (el panel
  `SDPlantillaHomeCity`, evento `ClientStart`) y/o revisar por qué el backend está
  marcando la app como desactualizada.
- Pensado únicamente para pruebas internas/QA autorizadas, no para redistribución.
