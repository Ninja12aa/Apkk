package com.ninja.btcontrol

import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

val Bg0 = Color(0xFF080B1E)
val Bg1 = Color(0xFF1B1048)
val Cyan = Color(0xFF3DE0FF)
val Violet = Color(0xFF8B5CFF)
val Pink = Color(0xFFFF4FD8)

/** Fondo: foto difuminada + velo oscuro con degradado y luces suaves que se mueven. */
@Composable
fun Backdrop(content: @Composable BoxScope.() -> Unit) {
    val t = rememberInfiniteTransition(label = "bg")
    val a by t.animateFloat(0f, 1f, infiniteRepeatable(tween(9000, easing = LinearEasing), RepeatMode.Reverse), label = "a")
    Box(Modifier.fillMaxSize().background(Bg0)) {
        Image(painterResource(R.drawable.bg_blur), null, Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
        Box(Modifier.fillMaxSize().drawBehind {
            drawRect(Brush.verticalGradient(listOf(Bg0.copy(.55f), Bg1.copy(.35f), Bg0.copy(.80f))))
            val r = size.width * 0.9f
            val c1 = Offset(size.width * (0.1f + 0.4f * a), size.height * 0.15f)
            val c2 = Offset(size.width * (0.9f - 0.4f * a), size.height * 0.75f)
            drawCircle(Brush.radialGradient(listOf(Violet.copy(alpha = 0.22f), Color.Transparent), c1, r), r, c1)
            drawCircle(Brush.radialGradient(listOf(Cyan.copy(alpha = 0.12f), Color.Transparent), c2, r), r, c2)
        }, content = content)
    }
}

/** Inclina el elemento hacia donde lo tocas (efecto 3D con perspectiva); no consume el toque. */
fun Modifier.tilt3d(max: Float = 7f): Modifier = composed {
    val rx = remember { Animatable(0f) }
    val ry = remember { Animatable(0f) }
    val scope = rememberCoroutineScope()
    var size by remember { mutableStateOf(IntSize.Zero) }
    this
        .onSizeChanged { size = it }
        .pointerInput(Unit) {
            awaitPointerEventScope {
                while (true) {
                    val p = awaitPointerEvent(PointerEventPass.Initial).changes.firstOrNull()
                    if (p != null && p.pressed && size.width > 0 && size.height > 0) {
                        val nx = ((p.position.x / size.width - 0.5f) * 2).coerceIn(-1f, 1f)
                        val ny = ((p.position.y / size.height - 0.5f) * 2).coerceIn(-1f, 1f)
                        scope.launch { ry.snapTo(nx * max); rx.snapTo(-ny * max) }
                    } else if (rx.value != 0f || ry.value != 0f) {
                        scope.launch { rx.animateTo(0f, spring(0.4f, 200f)) }
                        scope.launch { ry.animateTo(0f, spring(0.4f, 200f)) }
                    }
                }
            }
        }
        .graphicsLayer { rotationX = rx.value; rotationY = ry.value; cameraDistance = 14f * density }
}

@Composable
fun GlassCard(modifier: Modifier = Modifier, glow: Color = Violet, pad: Dp = 16.dp, content: @Composable ColumnScope.() -> Unit) {
    val shape = RoundedCornerShape(26.dp)
    Column(
        modifier.tilt3d()
            .shadow(16.dp, shape, ambientColor = glow, spotColor = glow)
            .clip(shape)
            .background(Brush.linearGradient(listOf(Color(0xFF2B3270), Color(0xFF151A3C))))
            .border(1.dp, Brush.linearGradient(listOf(Color.White.copy(.5f), glow.copy(.25f), Color.Transparent)), shape)
            .drawBehind { // brillo superior, como luz cenital
                drawRect(Brush.verticalGradient(listOf(Color.White.copy(.10f), Color.Transparent), endY = size.height * .45f))
            }
            .padding(pad),
        verticalArrangement = Arrangement.spacedBy(8.dp), content = content,
    )
}

/** Botón con grosor: la cara superior se hunde al pulsarlo. */
@Composable
fun Btn3D(text: String, modifier: Modifier = Modifier, color: Color = Cyan, dark: Boolean = true, onClick: () -> Unit) {
    val src = remember { MutableInteractionSource() }
    val pressed by src.collectIsPressedAsState()
    val depth = 6.dp
    val off by animateDpAsState(if (pressed) depth - 1.dp else 0.dp, label = "press")
    val shape = RoundedCornerShape(16.dp)
    Box(modifier.clickable(src, null, onClick = onClick).padding(bottom = depth)) {
        Box(Modifier.matchParentSize().offset(y = depth).background(lerp(color, Color.Black, .55f), shape))
        Box(
            Modifier.offset(y = off).background(Brush.verticalGradient(listOf(lerp(color, Color.White, .3f), color)), shape)
                .border(1.dp, Color.White.copy(.35f), shape).padding(horizontal = 14.dp, vertical = 10.dp)
                .then(if (modifier == Modifier) Modifier else Modifier.fillMaxWidth()),
            contentAlignment = Alignment.Center,
        ) { Text(text, color = if (dark) Color(0xFF04121A) else Color.White, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center) }
    }
}

@Composable
fun SectionTitle(title: String) = Row(verticalAlignment = Alignment.CenterVertically) {
    Box(Modifier.size(width = 5.dp, height = 20.dp).clip(CircleShape).background(Brush.verticalGradient(listOf(Cyan, Pink))))
    Spacer(Modifier.width(8.dp))
    Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Color.White)
}

/** Barra de navegación flotante con "píldora" que se desliza sobre la pestaña activa. */
@Composable
fun FloatingNav(tabs: List<Pair<String, String>>, selected: Int, onSelect: (Int) -> Unit) {
    val shape = RoundedCornerShape(30.dp)
    Row(
        Modifier.padding(horizontal = 14.dp, vertical = 10.dp).fillMaxWidth()
            .shadow(20.dp, shape, ambientColor = Violet, spotColor = Violet)
            .clip(shape).background(Brush.verticalGradient(listOf(Color(0xFF262C66), Color(0xFF12163A))))
            .border(1.dp, Brush.verticalGradient(listOf(Color.White.copy(.4f), Color.Transparent)), shape)
            .padding(6.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
    ) {
        tabs.forEachIndexed { i, (icon, label) ->
            val sel = i == selected
            val sc by animateFloatAsState(if (sel) 1.15f else 0.9f, spring(0.5f), label = "sc")
            Column(
                Modifier.weight(1f).clip(RoundedCornerShape(24.dp))
                    .then(if (sel) Modifier.background(Brush.linearGradient(listOf(Violet.copy(.8f), Cyan.copy(.55f)))) else Modifier)
                    .clickable { onSelect(i) }.padding(vertical = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(icon, fontSize = 20.sp, modifier = Modifier.graphicsLayer { scaleX = sc; scaleY = sc })
                Text(label, fontSize = 10.sp, color = if (sel) Color.White else Color(0xFF9AA3D6), maxLines = 1)
            }
        }
    }
}

// ----------------------------------------------------------------- auriculares 3D

@Composable
fun Headphones3D(battery: Int?, connected: Boolean, modifier: Modifier = Modifier) {
    val tr = rememberInfiniteTransition(label = "hp")
    val rot by tr.animateFloat(-30f, 30f, infiniteRepeatable(tween(4500, easing = FastOutSlowInEasing), RepeatMode.Reverse), label = "r")
    val glow by tr.animateFloat(0.45f, 1f, infiniteRepeatable(tween(1600), RepeatMode.Reverse), label = "g")
    Box(modifier.size(230.dp), contentAlignment = Alignment.Center) {
        Canvas(Modifier.fillMaxSize()) {
            val st = 10.dp.toPx(); val inset = st
            val tl = Offset(inset, inset); val sz = Size(size.width - 2 * inset, size.height - 2 * inset)
            drawArc(Color.White.copy(.08f), 135f, 270f, false, tl, sz, style = Stroke(st, cap = StrokeCap.Round))
            if (battery != null) drawArc(Brush.linearGradient(listOf(Violet, Cyan, Pink)), 135f, 270f * battery / 100f, false, tl, sz,
                style = Stroke(st, cap = StrokeCap.Round))
        }
        Canvas(Modifier.fillMaxSize(0.66f).graphicsLayer { rotationY = rot; cameraDistance = 12f * density }) {
            drawHeadphones(if (connected) Cyan else Color(0xFF7A82B0), glow, connected)
        }
        Text(if (battery != null) "$battery%" else "—", Modifier.align(Alignment.BottomCenter),
            fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color.White)
    }
}

private fun DrawScope.drawHeadphones(accent: Color, glow: Float, on: Boolean) {
    val w = size.width; val h = size.height
    // sombra en el suelo
    drawOval(Color.Black.copy(.4f), Offset(w * .15f, h * .93f), Size(w * .7f, h * .07f))
    // diadema: arco con grosor y brillo
    val tl = Offset(w * .17f, h * .06f); val sz = Size(w * .66f, h * .8f)
    drawArc(Color(0xFF0B0E26), 180f, 180f, false, tl + Offset(0f, 10f), sz, style = Stroke(w * .075f, cap = StrokeCap.Round))
    drawArc(Brush.horizontalGradient(listOf(Color(0xFF5A63B8), Color(0xFFD9DEFF), Color(0xFF5A63B8))), 180f, 180f, false, tl, sz,
        style = Stroke(w * .07f, cap = StrokeCap.Round))
    drawArc(Color.White.copy(.5f), 200f, 110f, false, tl + Offset(0f, -w * .02f), sz, style = Stroke(w * .012f, cap = StrokeCap.Round))
    // auriculares (izq/der) con grosor lateral
    for (side in listOf(0, 1)) {
        val x = if (side == 0) w * .02f else w * .70f
        val cw = w * .28f; val ch = h * .46f; val y = h * .46f
        val depthX = if (side == 0) w * .035f else -w * .035f
        drawRoundRect(Color(0xFF1A1E4A), Offset(x + depthX, y + 6f), Size(cw, ch), CornerRadius(cw * .45f))
        drawRoundRect(Brush.verticalGradient(listOf(Color(0xFF7E6BFF), Color(0xFF2E2A88)), startY = y, endY = y + ch),
            Offset(x, y), Size(cw, ch), CornerRadius(cw * .45f))
        drawRoundRect(Color.White.copy(.35f), Offset(x + cw * .1f, y + ch * .06f), Size(cw * .25f, ch * .5f), CornerRadius(cw * .2f))
        // almohadilla + anillo luminoso
        val c = Offset(x + cw / 2, y + ch / 2)
        drawCircle(Color(0xFF0B0E26), cw * .3f, c)
        drawCircle(accent.copy(alpha = if (on) glow else .35f), cw * .3f, c, style = Stroke(3f))
        drawCircle(Brush.radialGradient(listOf(accent.copy(alpha = if (on) glow * .55f else .15f), Color.Transparent), c, cw * .3f), cw * .3f, c)
    }
}

// ----------------------------------------------------------------- ecualizador 3D

@Composable
fun EqBars3D(bands: List<Float>, enabled: Boolean, modifier: Modifier = Modifier) {
    val hs = bands.map { animateFloatAsState(((it + 12f) / 24f).coerceIn(0.03f, 1f), spring(0.6f), label = "b").value }
    Column(modifier.fillMaxWidth()) {
        Canvas(Modifier.fillMaxWidth().height(150.dp)) {
            val n = hs.size; val gap = size.width / n
            val bw = gap * .42f; val dx = gap * .16f; val dy = -dx * .8f
            val base = size.height - 14.dp.toPx(); val maxH = base - 24.dp.toPx()
            // suelo con perspectiva
            drawRect(Brush.verticalGradient(listOf(Color.White.copy(.10f), Color.Transparent)), Offset(0f, base), Size(size.width, 12.dp.toPx()))
            hs.forEachIndexed { i, v ->
                val x = gap * i + gap * .2f; val top = base - maxH * v
                val c = lerp(Cyan, Pink, i / (n - 1f)).let { if (enabled) it else lerp(it, Color.Gray, .6f) }
                drawRect(Brush.verticalGradient(listOf(lerp(c, Color.White, .2f), lerp(c, Color.Black, .35f)), top, base), Offset(x, top), Size(bw, base - top))
                drawPath(Path().apply { // cara lateral
                    moveTo(x + bw, top); lineTo(x + bw + dx, top + dy); lineTo(x + bw + dx, base + dy); lineTo(x + bw, base); close()
                }, lerp(c, Color.Black, .6f))
                drawPath(Path().apply { // cara superior
                    moveTo(x, top); lineTo(x + bw, top); lineTo(x + bw + dx, top + dy); lineTo(x + dx, top + dy); close()
                }, lerp(c, Color.White, .55f))
            }
        }
        Row(Modifier.fillMaxWidth()) {
            Presets.bandLabels.forEach { Text(it, Modifier.weight(1f), textAlign = TextAlign.Center, fontSize = 10.sp, color = Color(0xFF9AA3D6)) }
        }
    }
}

// ----------------------------------------------------------------- perilla de volumen 3D

@Composable
fun Knob3D(value: Float, onChange: (Float) -> Unit, label: String, modifier: Modifier = Modifier) {
    val cur by rememberUpdatedState(onChange)
    val v by animateFloatAsState(value.coerceIn(0f, 1f), tween(120), label = "knob")
    Box(modifier.size(210.dp).pointerInput(Unit) {
        fun set(p: Offset) {
            val c = Offset(size.width / 2f, size.height / 2f)
            var deg = Math.toDegrees(atan2((p.x - c.x).toDouble(), -(p.y - c.y).toDouble())).toFloat() // 0° arriba, horario +
            if (deg > 135f && deg <= 180f) deg = 135f else if (deg < -135f) deg = -135f
            cur(((deg + 135f) / 270f).coerceIn(0f, 1f))
        }
        detectDragGestures(onDragStart = { set(it) }) { c, _ -> set(c.position) }
    }.pointerInput(Unit) {
        detectTapGestures { p ->
            val c = Offset(size.width / 2f, size.height / 2f)
            val deg = Math.toDegrees(atan2((p.x - c.x).toDouble(), -(p.y - c.y).toDouble())).toFloat()
            if (deg in -135f..135f) cur((deg + 135f) / 270f)
        }
    }, contentAlignment = Alignment.Center) {
        Canvas(Modifier.fillMaxSize()) {
            val c = center; val r = size.minDimension / 2f
            // marcas: encendidas hasta el valor
            for (i in 0..26) {
                val f = i / 26f; val a = (-135f + 270f * f) * PI.toFloat() / 180f
                val on = f <= v
                val p1 = Offset(c.x + sin(a) * r * .86f, c.y - cos(a) * r * .86f)
                val p2 = Offset(c.x + sin(a) * r * .98f, c.y - cos(a) * r * .98f)
                drawLine(if (on) lerp(Cyan, Pink, f) else Color.White.copy(.15f), p1, p2, 5f, StrokeCap.Round)
            }
            val br = r * .68f
            drawCircle(Color.Black.copy(.5f), br * 1.06f, c + Offset(0f, br * .1f)) // sombra proyectada
            drawCircle(Brush.linearGradient(listOf(Color(0xFF5A63B8), Color(0xFF14183F)), Offset(c.x - br, c.y - br), Offset(c.x + br, c.y + br)), br, c)
            drawCircle(Brush.radialGradient(listOf(Color(0xFF3A4194), Color(0xFF1B2050)), Offset(c.x - br * .3f, c.y - br * .35f), br), br * .86f, c)
            drawCircle(Color.White.copy(.35f), br * .93f, c, style = Stroke(2f))
            drawArc(Color.White.copy(.25f), 200f, 70f, false, Offset(c.x - br * .8f, c.y - br * .8f), Size(br * 1.6f, br * 1.6f), style = Stroke(6f, cap = StrokeCap.Round))
            rotate(-135f + 270f * v, c) { // indicador
                drawRoundRect(Brush.verticalGradient(listOf(Cyan, Pink), c.y - br * .8f, c.y - br * .35f),
                    Offset(c.x - 4.dp.toPx(), c.y - br * .8f), Size(8.dp.toPx(), br * .42f), CornerRadius(8f))
            }
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("${(v * 100).roundToInt()}%", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Text(label, fontSize = 11.sp, color = Color(0xFF9AA3D6))
        }
    }
}
