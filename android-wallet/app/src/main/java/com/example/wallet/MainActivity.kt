package com.example.wallet

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.example.wallet.ui.WalletScreen
import com.example.wallet.ui.WalletTheme
import com.example.wallet.ui.WalletViewModel

class MainActivity : ComponentActivity() {
    private val vm: WalletViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { WalletTheme { WalletScreen(vm) } }
    }
}
