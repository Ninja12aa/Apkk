package com.example.wallet.data

/** Contrato entre la app y el backend. Las implementaciones lanzan excepción si falla. */
interface WalletApi {
    suspend fun getCards(): List<Card>
    suspend fun getPromos(): List<Promo>
    /** Pide al servidor un código nuevo para mostrar en el QR. */
    suspend fun createPassToken(): PassToken
}
