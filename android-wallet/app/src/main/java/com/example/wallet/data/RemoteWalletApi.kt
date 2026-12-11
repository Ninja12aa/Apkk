package com.example.wallet.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

/**
 * Cliente HTTP del backend (sin librerías extra). Endpoints esperados:
 *   GET  /cards       -> [{"id","title","number","points"}]
 *   GET  /promos      -> [{"id","title","description"}]
 *   POST /pass/token  -> {"token":"...","expires_in":300}   (segundos)
 * Si pones [authToken], se envía como "Authorization: Bearer ...".
 */
class RemoteWalletApi(private val baseUrl: String, var authToken: String? = null) : WalletApi {

    override suspend fun getCards(): List<Card> {
        val arr = JSONArray(request("GET", "/cards"))
        return List(arr.length()) {
            val o = arr.getJSONObject(it)
            Card(o.getString("id"), o.getString("title"), o.optString("number"), o.optInt("points"))
        }
    }

    override suspend fun getPromos(): List<Promo> {
        val arr = JSONArray(request("GET", "/promos"))
        return List(arr.length()) {
            val o = arr.getJSONObject(it)
            Promo(o.getString("id"), o.getString("title"), o.optString("description"))
        }
    }

    override suspend fun createPassToken(): PassToken {
        val o = JSONObject(request("POST", "/pass/token"))
        val expiresIn = o.optLong("expires_in", 300)
        return PassToken(o.getString("token"), System.currentTimeMillis() + expiresIn * 1000)
    }

    private suspend fun request(method: String, path: String): String = withContext(Dispatchers.IO) {
        val conn = URL(baseUrl + path).openConnection() as HttpURLConnection
        try {
            conn.requestMethod = method
            conn.connectTimeout = 10_000
            conn.readTimeout = 10_000
            conn.setRequestProperty("Accept", "application/json")
            authToken?.let { conn.setRequestProperty("Authorization", "Bearer $it") }
            val code = conn.responseCode
            val stream = if (code in 200..299) conn.inputStream else conn.errorStream
            val body = stream?.bufferedReader()?.use { it.readText() }.orEmpty()
            if (code !in 200..299) throw java.io.IOException("HTTP $code $body")
            body
        } finally {
            conn.disconnect()
        }
    }
}
