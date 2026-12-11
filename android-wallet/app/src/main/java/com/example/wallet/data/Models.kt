package com.example.wallet.data

data class Card(val id: String, val title: String, val number: String, val points: Int)

data class Promo(val id: String, val title: String, val description: String)

/** Código dinámico del pase. [expiresAtMillis] es hora local del teléfono. */
data class PassToken(val token: String, val expiresAtMillis: Long)
