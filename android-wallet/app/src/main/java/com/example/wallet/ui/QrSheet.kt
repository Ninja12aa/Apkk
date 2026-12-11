package com.example.wallet.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.wallet.data.PassToken
import kotlinx.coroutines.delay
import kotlin.math.ceil
import kotlin.math.max

/** Panel "Pase": QR de 206 dp + contador en vivo hasta que expira el código. */
@Composable
fun QrSheet(
    pass: PassToken?,
    loading: Boolean,
    error: String?,
    onRenew: () -> Unit,
    onClose: () -> Unit,
) {
    var now by remember { mutableLongStateOf(System.currentTimeMillis()) }
    LaunchedEffect(pass) {
        while (true) { now = System.currentTimeMillis(); delay(250) }
    }
    val left = if (pass == null) 0 else max(0, ceil((pass.expiresAtMillis - now) / 1000.0).toInt())
    val expired = pass != null && left == 0

    Box(Modifier.fillMaxSize().background(Color(0xAA000000)).clickable(onClick = onClose)) {
        Box(
            Modifier
                .fillMaxSize()
                .padding(start = 14.dp, end = 14.dp, top = 40.dp, bottom = 90.dp)
                .background(Color.White, RoundedCornerShape(34.dp))
                .clickable(enabled = false) {}
        ) {
            Column(Modifier.fillMaxSize().padding(top = 24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Box(Modifier.width(122.dp).height(5.dp).background(Color(0xFF666666), RoundedCornerShape(3.dp)))
                Spacer(Modifier.height(38.dp))
                Text("Mi Pase", fontSize = 26.sp, color = Color(0xFF222222))
                Spacer(Modifier.height(48.dp))
                Box(Modifier.size(206.dp), contentAlignment = Alignment.Center) {
                    when {
                        loading -> CircularProgressIndicator()
                        pass != null -> Box(Modifier.fillMaxSize().alpha(if (expired) 0.15f else 1f)) { QrCode(pass.token) }
                    }
                }
                Spacer(Modifier.height(28.dp))
                when {
                    error != null -> {
                        Text(error, color = Danger)
                        Spacer(Modifier.height(8.dp))
                        Button(onClick = onRenew) { Text("Reintentar") }
                    }
                    pass != null -> {
                        Text(
                            "%02dm : %02ds".format(left / 60, left % 60),
                            fontSize = 24.sp, fontWeight = FontWeight.Medium,
                            color = if (left <= 30) Danger else Color(0xFF111111),
                        )
                        if (expired) {
                            Spacer(Modifier.height(8.dp))
                            Text("Código expirado", color = Color.Gray)
                            Spacer(Modifier.height(8.dp))
                            Button(onClick = onRenew) { Text("Generar nuevo") }
                        }
                    }
                }
            }
            Box(
                Modifier.align(Alignment.BottomEnd).offset(x = (-4).dp, y = 8.dp).size(68.dp)
                    .background(Color.Black, CircleShape).clickable(onClick = onClose),
                contentAlignment = Alignment.Center,
            ) { Text("✕", color = Color.White, fontSize = 28.sp) }
        }
    }
}
