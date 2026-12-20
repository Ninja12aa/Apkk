# APK parcheado — chequeo de "nueva versión" deshabilitado

**Archivo:** `City Market_15.4.3-patched.apk`
**Origen:** `City Market_15.4.3.apk` (original, v15.4.3) descompilado/parcheado vía smali con apktool.

## Qué se cambió
`u4/g.smali`, método `n(Ljava/lang/String;)V` (equivalente al presenter de `StartupActivity`).
Se forzó un `goto` incondicional al inicio del método para que **siempre** tome la rama que
omite el diálogo "Nueva versión disponible" / instalación forzada del APK, sin importar lo que
el servidor responda. Antes:

```smali
if-eqz p1, :cond_1
... (si p1 no es null/vacío -> Lu4/f;->C(Ljava/lang/String;)V  # muestra diálogo y fuerza update)
:cond_1
... (si p1 es null/vacío -> Lu4/f;->r()V)  # continúa normal
```

Después: se agregó `goto :cond_1` justo al entrar al método, de modo que siempre ejecuta
`r()` y nunca `C(str)` (el flujo que descargaba/instalaba el APK nuevo y que estaba fallando).

## Cómo se compiló
1. `apktool d app.apk -o apk_decoded`
2. Edición manual del smali (arriba).
3. `apktool b apk_decoded -o patched_unsigned.apk`
4. `zipalign -v -p 4 patched_unsigned.apk patched_aligned.apk`
5. `apksigner sign --ks debug.keystore ...` (clave de prueba generada para este parche, **no** es
   la clave original de City Market/La Comer).

## ⚠️ Limitaciones importantes
- **Firma distinta a la original.** Android no deja actualizar una app instalada con un APK
  firmado por una clave diferente. Para instalar este parche en un dispositivo que ya tiene
  la app original instalada, primero hay que **desinstalar** la versión oficial. Esto también
  implica que, de cara a Google Play o a cualquier distribución pública, este APK **no** es
  un reemplazo legítimo de la app oficial — es un build de prueba para análisis/QA.
- No se tocó ninguna otra lógica de la app. Solo este método.
- Generado a partir de un único cambio puntual, sin acceso al proyecto fuente GeneXus original;
  si el equipo de desarrollo tiene el proyecto real, lo correcto a mediano plazo es aplicar el
  mismo cambio ahí (ver `../SECURITY_ANALYSIS.md` y el histórico del chat para la ubicación
  equivalente en Java: `u4/g.java`, método `n(String)`).
- Pensado únicamente para pruebas internas/QA autorizadas, no para redistribución.
