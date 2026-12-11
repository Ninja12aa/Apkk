package com.example.wallet.data

/**
 * Único lugar que hay que tocar para conectar el backend.
 *  - USE_MOCK = true  -> datos de prueba, sin red.
 *  - USE_MOCK = false -> usa RemoteWalletApi contra BASE_URL.
 * 10.0.2.2 es el "localhost" de tu PC visto desde el emulador de Android.
 */
object ApiConfig {
    const val USE_MOCK = true
    const val BASE_URL = "http://10.0.2.2:3000/api"

    fun createApi(): WalletApi = if (USE_MOCK) FakeWalletApi() else RemoteWalletApi(BASE_URL)
}
