package com.chapur.qaotptest

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.concurrent.Executors

/**
 * Pantalla única de diagnóstico. Ver README.md y REPLICA_LOGIN_SIN_OTP.md
 * para el alcance y las limitaciones de uso de esta herramienta.
 */
class MainActivity : AppCompatActivity() {

    private val executor = Executors.newSingleThreadExecutor()
    private val mainHandler = Handler(Looper.getMainLooper())

    private var lastLoginResult: LoginResult? = null

    private lateinit var spinnerEnvironment: Spinner
    private lateinit var editUsername: EditText
    private lateinit var editPassword: EditText
    private lateinit var buttonLogin: Button
    private lateinit var buttonWallet: Button
    private lateinit var buttonAccount: Button
    private lateinit var textResult: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        spinnerEnvironment = findViewById(R.id.spinnerEnvironment)
        editUsername = findViewById(R.id.editUsername)
        editPassword = findViewById(R.id.editPassword)
        buttonLogin = findViewById(R.id.buttonLogin)
        buttonWallet = findViewById(R.id.buttonWallet)
        buttonAccount = findViewById(R.id.buttonAccount)
        textResult = findViewById(R.id.textResult)

        // Solo QA y DEV disponibles. No hay "PRODUCTION" en Environment.
        spinnerEnvironment.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            Environment.entries.map { it.label },
        )

        buttonLogin.setOnClickListener { onClickLogin() }
        buttonWallet.setOnClickListener { onClickWallet() }
        buttonAccount.setOnClickListener { onClickAccount() }
    }

    private fun currentEnvironment(): Environment =
        Environment.entries[spinnerEnvironment.selectedItemPosition]

    private fun onClickLogin() {
        val username = editUsername.text.toString().trim()
        val password = editPassword.text.toString()
        if (username.isEmpty() || password.isEmpty()) {
            textResult.text = "Ingresa usuario y contraseña de prueba."
            return
        }

        textResult.text = "Llamando a Auth/Login en ${currentEnvironment().label}..."
        buttonLogin.isEnabled = false
        buttonWallet.isEnabled = false
        buttonAccount.isEnabled = false

        val environment = currentEnvironment()
        executor.execute {
            val client = ChapurQaClient(environment)
            val result = runCatching { client.login(username, password) }
            mainHandler.post {
                buttonLogin.isEnabled = true
                result.onSuccess { loginResult ->
                    lastLoginResult = loginResult
                    val tieneToken = loginResult.tokenSpring != null || loginResult.sToken != null
                    buttonWallet.isEnabled = loginResult.tokenSpring != null
                    buttonAccount.isEnabled = loginResult.sToken != null && loginResult.numiden != null
                    textResult.text = buildString {
                        append("HTTP ${loginResult.httpCode}\n\n")
                        append("tokenSpring: ${loginResult.tokenSpring?.take(24) ?: "(no vino)"}...\n")
                        append("sToken: ${loginResult.sToken?.take(24) ?: "(no vino)"}...\n\n")
                        if (tieneToken) {
                            append("=> Se obtuvo un token USABLE sin llamar nunca a un endpoint de OTP.\n")
                            append("   Prueba ahora los botones de abajo contra un endpoint protegido.\n\n")
                        } else {
                            append("=> No se obtuvo ningún token (revisar usuario/contraseña/ambiente).\n\n")
                        }
                        append("--- Respuesta completa ---\n")
                        append(loginResult.rawBody)
                    }
                }
                result.onFailure { error ->
                    textResult.text = "Error llamando a Auth/Login: ${error.message}"
                }
            }
        }
    }

    private fun onClickWallet() {
        val login = lastLoginResult ?: return
        val token = login.tokenSpring ?: return
        val environment = currentEnvironment()
        textResult.text = "Llamando a Wallet/App/GetBalanceF2..."
        executor.execute {
            val client = ChapurQaClient(environment)
            val result = runCatching { client.callWalletBalance(token) }
            mainHandler.post {
                result.onSuccess { (code, body) ->
                    textResult.text = "Wallet/App/GetBalanceF2 -> HTTP $code\n\n$body"
                }
                result.onFailure { error ->
                    textResult.text = "Error llamando a Wallet/App/GetBalanceF2: ${error.message}"
                }
            }
        }
    }

    private fun onClickAccount() {
        val login = lastLoginResult ?: return
        val token = login.sToken ?: return
        val numiden = login.numiden ?: return
        val environment = currentEnvironment()
        textResult.text = "Llamando a Account/GetUserData/$numiden..."
        executor.execute {
            val client = ChapurQaClient(environment)
            val result = runCatching { client.callAccountGetUserData(token, numiden, login.deviceId) }
            mainHandler.post {
                result.onSuccess { (code, body) ->
                    textResult.text = "Account/GetUserData/$numiden -> HTTP $code\n\n$body"
                }
                result.onFailure { error ->
                    textResult.text = "Error llamando a Account/GetUserData: ${error.message}"
                }
            }
        }
    }
}
