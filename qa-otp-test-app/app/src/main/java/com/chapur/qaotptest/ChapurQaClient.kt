package com.chapur.qaotptest

import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject
import java.util.concurrent.TimeUnit

/** Ambientes permitidos. A propósito NO existe un valor "PRODUCTION" aquí. */
enum class Environment(val label: String, val newServiceBaseUrl: String, val classicBaseUrl: String) {
    QA(
        label = "QA",
        newServiceBaseUrl = "https://chapur63.chapur.com/WS_WALLET_QA_V2/WS/Servicio/Rest/",
        classicBaseUrl = "https://chapur63.chapur.com/WSRF.PCCRE_QA_V2/",
    ),
    DEV(
        label = "DEV",
        newServiceBaseUrl = "https://chapur63.chapur.com/WS_WALLET_DEV_V2/WS/Servicio/Rest/",
        classicBaseUrl = "https://chapur63.chapur.com/WSRF.PCCRE_DEV_V2/",
    ),
}

data class LoginResult(
    val httpCode: Int,
    val rawBody: String,
    val tokenSpring: String?,
    val sToken: String?,
    val numiden: String?,
    val deviceId: String?,
)

/**
 * Cliente mínimo que replica, fuera de la app original, la llamada de login
 * y un par de endpoints protegidos. Ver REPLICA_LOGIN_SIN_OTP.md para el
 * detalle de cada campo y encabezado.
 *
 * Esta clase NUNCA llama a los endpoints de OTP
 * (Seguridad/CDobleAutentificacionEmail/Sms, CValidaDobleAutentificacionEmail/Sms)
 * — ese es justamente el punto de la prueba: ver si el login ya es suficiente
 * sin pasar por ahí.
 */
class ChapurQaClient(private val environment: Environment) {

    private val http = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(15, TimeUnit.SECONDS)
        .build()

    fun login(username: String, password: String): LoginResult {
        val body = JSONObject().apply {
            put("username", username)
            put("password", password)
            put("sVersionApp", "6.6.58")
            // Ver README: este campo no se pudo confirmar por decompilación
            // estática; si el backend lo exige con otro valor, ajustar aquí
            // tras capturar una petición real con proxy.
            put("stypeApp", "2")
        }

        val request = Request.Builder()
            .url(environment.newServiceBaseUrl + "Auth/Login")
            .post(body.toString().toRequestBody("application/json".toMediaType()))
            .build()

        http.newCall(request).execute().use { response ->
            val raw = response.body?.string().orEmpty()
            val json = runCatching { JSONObject(raw) }.getOrNull()
            val data = json?.optJSONObject("data")
            return LoginResult(
                httpCode = response.code,
                rawBody = raw,
                tokenSpring = json?.optString("tokenSpring")?.takeIf { it.isNotBlank() },
                sToken = json?.optString("sToken")?.takeIf { it.isNotBlank() },
                numiden = data?.opt("numiden")?.toString(),
                deviceId = data?.optString("deviceId"),
            )
        }
    }

    /** Endpoint "nuevo": Authorization: Bearer <tokenSpring>. */
    fun callWalletBalance(tokenSpring: String): Pair<Int, String> {
        val request = Request.Builder()
            .url(environment.newServiceBaseUrl + "Wallet/App/GetBalanceF2")
            .header("Authorization", "Bearer $tokenSpring")
            .get()
            .build()
        http.newCall(request).execute().use { response ->
            return response.code to response.body?.string().orEmpty()
        }
    }

    /**
     * Endpoint "clásico": Authorization: Bearer <sToken>, X-Secret-Key, X-Device-Id.
     * Requiere completar Secrets.X_SECRET_KEY_NO_PROD antes de compilar.
     */
    fun callAccountGetUserData(sToken: String, numiden: String, deviceId: String?): Pair<Int, String> {
        val request = Request.Builder()
            .url(environment.classicBaseUrl + "Account/GetUserData/$numiden")
            .header("Authorization", "Bearer $sToken")
            .header("X-Secret-Key", Secrets.X_SECRET_KEY_NO_PROD)
            .header("X-Device-Id", deviceId.orEmpty())
            .get()
            .build()
        http.newCall(request).execute().use { response ->
            return response.code to response.body?.string().orEmpty()
        }
    }
}
