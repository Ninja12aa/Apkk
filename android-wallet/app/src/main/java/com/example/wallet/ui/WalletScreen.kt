package com.example.wallet.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private data class NavItem(val label: String, val icon: ImageVector)

private val navItems = listOf(
    NavItem("Tienda", Icons.Default.Home),
    NavItem("Perfil", Icons.Default.Person),
    NavItem("Crédito", Icons.Default.ShoppingCart),
    NavItem("Wallet", Icons.Default.Favorite),
    NavItem("Servicios", Icons.AutoMirrored.Filled.List),
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WalletScreen(vm: WalletViewModel) {
    var section by androidx.compose.runtime.remember { androidx.compose.runtime.mutableIntStateOf(3) }

    Box(Modifier.fillMaxSize()) {
        Scaffold(
            topBar = {
                Box(Modifier.fillMaxWidth().background(Color.Black).statusBarsPadding().height(64.dp), contentAlignment = Alignment.Center) {
                    Text("MI WALLET", color = Color.White, fontSize = 24.sp, fontFamily = FontFamily.Serif, letterSpacing = 2.sp)
                }
            },
            bottomBar = {
                NavigationBar(containerColor = Color.White) {
                    navItems.forEachIndexed { i, item ->
                        NavigationBarItem(
                            selected = section == i,
                            onClick = { section = i },
                            icon = { Icon(item.icon, item.label) },
                            label = { Text(item.label, fontSize = 12.sp) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Accent, selectedTextColor = Accent, indicatorColor = Color.Transparent,
                            ),
                        )
                    }
                }
            },
        ) { pad ->
            Box(Modifier.padding(pad).fillMaxSize().background(Color.White)) {
                if (section != 3) {
                    Text("Próximamente", Modifier.align(Alignment.Center), color = Color.Gray)
                } else {
                    Column(Modifier.fillMaxSize().padding(horizontal = 18.dp, vertical = 24.dp)) {
                        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                            listOf("Mis Tarjetas", "Promociones").forEachIndexed { i, t ->
                                Surface(
                                    Modifier.weight(1f).clickable { vm.tab = i },
                                    color = if (vm.tab == i) Color(0xFFDCDEDD) else Color(0xFFF3F3F3),
                                    shadowElevation = 2.dp,
                                ) { Text(t, Modifier.padding(vertical = 14.dp), textAlign = TextAlign.Center, letterSpacing = 1.sp) }
                            }
                        }
                        PullToRefreshBox(isRefreshing = vm.refreshing, onRefresh = { vm.refresh() }, modifier = Modifier.fillMaxSize()) {
                            val empty = if (vm.tab == 0) vm.cards.isEmpty() else vm.promos.isEmpty()
                            Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(top = 24.dp)) {
                                if (empty) {
                                    Spacer(Modifier.height(120.dp))
                                    Text(
                                        vm.error ?: "No encontramos información para mostrar. Desliza hacia abajo para actualizar.",
                                        Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                                        color = if (vm.error != null) Danger else Color.Gray,
                                        fontSize = 19.sp, textAlign = TextAlign.Center,
                                    )
                                } else if (vm.tab == 0) {
                                    vm.cards.forEach {
                                        ItemBox(it.title, "${it.number} · ${it.points} pts")
                                    }
                                } else {
                                    vm.promos.forEach { ItemBox(it.title, it.description) }
                                }
                            }
                        }
                    }
                    if (!vm.showPass) {
                        Box(
                            Modifier.align(Alignment.BottomEnd).padding(20.dp).size(77.dp)
                                .background(Color.Black, CircleShape).clickable { vm.openPass() },
                            contentAlignment = Alignment.Center,
                        ) { QrGlyph() }
                    }
                }
            }
        }
        AnimatedVisibility(vm.showPass, enter = slideInVertically { it }, exit = slideOutVertically { it }) {
            QrSheet(vm.pass, vm.passLoading, vm.passError, onRenew = { vm.newPass() }, onClose = { vm.closePass() })
        }
    }
}

@Composable
private fun ItemBox(title: String, subtitle: String) {
    Surface(Modifier.fillMaxWidth().padding(bottom = 12.dp), color = Color(0xFFF3F3F3), shadowElevation = 2.dp) {
        Column(Modifier.padding(20.dp)) {
            Text(title, fontSize = 17.sp)
            Text(subtitle, color = Color.Gray, fontSize = 14.sp)
        }
    }
}

/** Ícono de QR dibujado a mano (3 esquinas + puntos). */
@Composable
private fun QrGlyph() {
    Canvas(Modifier.size(40.dp)) {
        val u = size.width / 11f
        fun finder(x: Int, y: Int) {
            drawRect(Color.White, Offset(x * u, y * u), Size(4 * u, 4 * u))
            drawRect(Color.Black, Offset((x + 1) * u, (y + 1) * u), Size(2 * u, 2 * u))
        }
        finder(0, 0); finder(7, 0); finder(0, 7)
        listOf(5 to 5, 7 to 5, 9 to 5, 5 to 7, 8 to 7, 6 to 9, 9 to 9, 10 to 10).forEach { (x, y) ->
            drawRect(Color.White, Offset(x * u, y * u), Size(u, u))
        }
    }
}
