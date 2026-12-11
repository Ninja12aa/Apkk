package com.example.wallet.data

import kotlinx.coroutines.delay
import java.util.UUID

/** Datos de prueba para trabajar sin backend. */
class FakeWalletApi : WalletApi {
    override suspend fun getCards(): List<Card> {
        delay(600)
        return listOf(Card("1", "Tarjeta Oro", "**** 4821", 1250))
    }

    override suspend fun getPromos(): List<Promo> {
        delay(600)
        return listOf(
            Promo("1", "10% de descuento", "En tu próxima compra"),
            Promo("2", "3 meses sin intereses", "En compras mayores a \$1,000"),
            Promo("3", "Puntos dobles", "Todo el fin de semana"),
        )
    }

    override suspend fun createPassToken(): PassToken {
        delay(400)
        return PassToken("DEMO-" + UUID.randomUUID(), System.currentTimeMillis() + 300_000L)
    }
}
