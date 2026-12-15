# Mi Videoteca (LG webOS)

Reproduce los videos de tu PC o NAS por la red WiFi.

## 1. En el PC (donde estan tus videos)
    python3 servidor/servidor.py /ruta/a/mis/videos
Muestra una direccion como `http://192.168.1.20:8000`. Mantenlo abierto.
Las subcarpetas son las filas del catalogo. Para una caratula, pon un `.jpg` o `.png`
con el mismo nombre que el video (`Pelicula.mp4` + `Pelicula.jpg`).

## 2. Instalar la app en la TV (una vez)
    npm i -g @webos-tools/cli
    ares-setup-device            # IP de la TV, puerto 9922 (app Developer Mode)
    ares-package app
    ares-install com.yo.videoteca_1.0.0_all.ipk -d tv
    ares-launch com.yo.videoteca -d tv

## 3. Usar
Escribe la direccion del servidor, Conectar, elige un video.
Control: flechas, OK = pausa, derecha +30 s, izquierda -10 s, Atras = salir.
Recuerda por donde ibas en cada video.

Formatos: MP4 (H.264) es lo mas seguro; MKV, WebM y MOV dependen del modelo de TV.
