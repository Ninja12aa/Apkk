# BT Control

App Android (Kotlin + Jetpack Compose) para controlar auriculares Bluetooth.

## Funciones
- **Equipos**: lista de auriculares emparejados, estado conectado/desconectado, batería (API del sistema, HFP/Apple `+IPHONEACCEV`, o servicio BLE 0x180F), conectar/desconectar, renombrar, olvidar, emparejar.
- **Sonido**: ecualizador de 5 bandas, 13 presets, refuerzo de graves, virtualizer, loudness. Perfiles por auricular o global.
- **Control**: botones multimedia, volumen, limitador de volumen, temporizador de sueño con fundido, tonos de prueba L/R y barrido.
- **Auto**: al conectar → volumen fijo, reproducir, aplicar perfil EQ, notificar; al desconectar → pausar. Aviso de batería baja y de volumen alto prolongado. Inicio al arrancar.
- **Gestos**: doble y triple toque en el cuerpo del teléfono (acelerómetro) → siguiente/anterior/pausa/volumen, con sensibilidad ajustable.
- **Más**: estadísticas de uso, última ubicación donde se desconectaron (para encontrarlos), atajos a ajustes del sistema.
- Notificación persistente con ⏮ ⏯ ⏭ y batería.

## Límites (por Android, no por la app)
- Conectar/desconectar/olvidar usan API ocultas; si el sistema las bloquea se abre Bluetooth.
- Los efectos solo afectan a apps que anuncian su sesión de audio (o a la mezcla global si el fabricante lo permite).
- ANC, modos ambiente y códec dependen de cada marca; usa su app oficial.

## Compilar
```
export ANDROID_HOME=/opt/android-sdk   # SDK 34 + build-tools 34
gradle assembleDebug                   # → app/build/outputs/apk/debug/app-debug.apk
```
APK ya compilado: `dist/BTControl-debug.apk` (firmado con clave debug).
