# Documentación – Demo Wallet con QR (`chapur_wallet_demo.html`)

Prototipo visual de una app móvil con pantalla **Wallet**. Al tocar el botón del QR se abre un panel con un código QR y una cuenta regresiva en vivo. Es un solo archivo HTML (CSS + JavaScript incluidos, sin internet).

> Es una demo. El QR contiene un valor de ejemplo (`DEMO-…`) y no es válido en ningún sistema real.

## 1. Cómo funciona

1. **Pantalla Wallet**: encabezado negro con logo y campana, pestañas *Mis Tarjetas* / *Promociones*, mensaje de "sin información" y barra de navegación inferior (Wallet activo).
2. **Botón flotante negro** (abajo a la derecha): al tocarlo se llama a `open()`.
3. `open()` ejecuta `start()`, que:
   - genera un valor nuevo `DEMO-<fecha en base36><aleatorio>` y dibuja el QR (`makeQR()`);
   - fija la hora de fin = ahora + 300 s (5 minutos);
   - arranca un temporizador que refresca cada 250 ms.
4. Se muestra el panel **Chapur Pass** (sube desde abajo) con el fondo oscurecido.
5. **Contador**: `render()` calcula los segundos restantes a partir de la hora real (no acumula errores) y los muestra como `MMm : SSs`. En los últimos 30 s se pone en rojo.
6. Al llegar a `00m : 00s`: el QR se atenúa, aparece "Código expirado" y el botón **Generar nuevo**, que reinicia todo con un QR distinto.
7. **Cerrar**: botón ✕ o tocar el fondo oscuro (`close()` detiene el temporizador).

### Funciones principales (JavaScript)

| Función | Qué hace |
|---|---|
| `makeQR()` | Crea el código y lo inserta como SVG en `#qr` |
| `start()` | Genera QR nuevo y reinicia los 5 minutos |
| `render()` | Actualiza el texto del contador y detecta la expiración |
| `open()` / `close()` | Muestra / oculta el panel |

Para cambiar la duración: constante `DURATION` (en segundos).
Para cambiar el contenido del QR: variable `code` dentro de `makeQR()`.

## 2. Cómo y dónde se coloca el QR

El QR vive dentro de la hoja `.sheet` (panel blanco con esquinas redondeadas), en este orden vertical, todo centrado:

```
┌──────────────────────┐
│     ───── (grab)     │  barra superior de arrastre
│                      │
│     Chapur Pass      │  título (26 px)
│                      │
│    ┌────────────┐    │
│    │    QR      │    │  <div id="qr">  206 × 206 px
│    └────────────┘    │
│                      │
│     04m : 57s        │  <div id="timer"> (24 px)
│                      │
│                  (✕) │  botón cerrar, esquina inferior derecha
└──────────────────────┘
```

Para colocarlo en otro lugar basta con mover el `<div id="qr"></div>` dentro de `.sheet` y ajustar sus márgenes (`#qr{margin:48px auto 28px}`): 48 px de separación con el título, 28 px con el contador, centrado horizontalmente con `auto`.

## 3. Tamaño y dimensiones

### QR
| Elemento | Valor |
|---|---|
| Contenedor `#qr` | **206 × 206 px** (cuadrado) |
| Margen superior / inferior | 48 px / 28 px |
| Módulos (cuadritos) | 25 × 25 (versión 2) con el texto de ejemplo; puede crecer si el texto es más largo |
| Tamaño de cada módulo | ≈ 8.2 px (206 ÷ 25) |
| Corrección de errores | Nivel **M** (~15 %) |
| Formato | SVG escalable, negro sobre blanco |
| Zona de silencio | La hoja blanca rodea el QR (≥ 20 px por lado); para escaneo fiable se recomienda mínimo 4 módulos (~33 px) – puedes aumentarla con `margin` en `createSvgTag` |

Para agrandar o achicar el QR cambia solo `#qr{width:…;height:…}`; el SVG se adapta solo.

### Panel (hoja)
| Propiedad | Valor |
|---|---|
| Izquierda / derecha | 14 px de cada borde |
| Arriba | 80 px |
| Abajo | 90 px (deja visible la barra de navegación) |
| Esquinas | radio 34 px |
| Botón cerrar | 68 × 68 px, círculo negro |

### Pantalla simulada (teléfono)
| Elemento | Valor |
|---|---|
| Ancho máximo | **390 px** |
| Alto en escritorio | 844 px (en móvil ocupa toda la pantalla) |
| Encabezado | 74 px de alto, borde inferior rojo de 2 px |
| Barra de navegación | 74 px de alto |
| Botón flotante del QR | 77 × 77 px, a 20 px del borde derecho y 18 px del inferior |

## 4. Dependencias

- Librería **qrcode-generator** (MIT), incluida dentro del mismo HTML. No requiere conexión.
- Abre el archivo en cualquier navegador moderno; en el celular se ve a pantalla completa.
