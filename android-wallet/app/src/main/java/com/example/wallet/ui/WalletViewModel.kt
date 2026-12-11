package com.example.wallet.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.wallet.data.ApiConfig
import com.example.wallet.data.Card
import com.example.wallet.data.PassToken
import com.example.wallet.data.Promo
import com.example.wallet.data.WalletApi
import kotlinx.coroutines.launch

class WalletViewModel(private val api: WalletApi = ApiConfig.createApi()) : ViewModel() {
    var cards by mutableStateOf<List<Card>>(emptyList()); private set
    var promos by mutableStateOf<List<Promo>>(emptyList()); private set
    var refreshing by mutableStateOf(false); private set
    var error by mutableStateOf<String?>(null); private set
    var tab by mutableStateOf(0)

    var showPass by mutableStateOf(false); private set
    var pass by mutableStateOf<PassToken?>(null); private set
    var passLoading by mutableStateOf(false); private set
    var passError by mutableStateOf<String?>(null); private set

    init { refresh() }

    fun refresh() = viewModelScope.launch {
        refreshing = true
        error = null
        try {
            cards = api.getCards()
            promos = api.getPromos()
        } catch (e: Exception) {
            error = "No se pudo conectar: ${e.message}"
        }
        refreshing = false
    }

    fun openPass() { showPass = true; newPass() }
    fun closePass() { showPass = false; pass = null }

    fun newPass() = viewModelScope.launch {
        passLoading = true
        passError = null
        try {
            pass = api.createPassToken()
        } catch (e: Exception) {
            pass = null
            passError = "No se pudo generar el código"
        }
        passLoading = false
    }
}
