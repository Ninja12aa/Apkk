package com.monedero.naranja;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;

import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Cliente de tu backend. Contrato esperado (JSON):
 *
 * POST /auth/login                     body {"usuario":"..","password":".."}                 -> {"token":".."}
 * POST /auth/registro                  body {"correo":"..","password":".."}                   -> {"token":".."}
 * POST /monedero/consulta-monederos    body {"id_user":".."}                     + Bearer      -> {"numero_monedero":".."}
 * POST /monedero/consulta-saldo        body {"id_user":"..","numero_monedero":".."} + Bearer   -> {"saldo":0.0,"timbres":0,"tarjeta":"9500001016904975 - Digital"}
 * POST /monedero/generar-qr            body {"id_user":"..","numero_monedero":".."} + Bearer   -> {"qr":"<texto que se dibuja como QR>","expira_en":25}
 *
 * Si algún endpoint responde 401, la app cierra sesión y vuelve al login.
 */
public final class ApiClient {
    private ApiClient() {}

    public interface Callback<T> { void ok(T result); void error(String message, boolean unauthorized); }

    public static class Balance { public double saldo; public int timbres; public String tarjeta; }
    public static class Qr { public String texto; public int expiraEn; }

    private static final ExecutorService io = Executors.newCachedThreadPool();
    private static final Handler main = new Handler(Looper.getMainLooper());
    private static Context app;

    public static void init(Context c) { app = c.getApplicationContext(); }

    // ---------- Endpoints ----------

    public static void login(final String usuario, final String password, Callback<String> cb) {
        run(cb, () -> {
            if (Config.USE_MOCK) {
                Thread.sleep(600);
                if (usuario.isEmpty() || password.isEmpty()) throw new ApiException("Datos incompletos", false);
                return "mock-token";
            }
            JSONObject body = new JSONObject().put("usuario", usuario).put("password", password);
            JSONObject r = request("POST", Config.PATH_LOGIN, body, null);
            return r.getString("token");
        });
    }

    public static void registrar(final String correo, final String password, Callback<String> cb) {
        run(cb, () -> {
            if (Config.USE_MOCK) { Thread.sleep(600); return "mock-token"; }
            JSONObject body = new JSONObject().put("correo", correo).put("password", password);
            JSONObject r = request("POST", Config.PATH_REGISTER, body, null);
            return r.getString("token");
        });
    }

    /** 1) Manda el ID de cliente y obtiene el número de monedero asociado. */
    public static void consultaMonederos(final String idUser, Callback<String> cb) {
        run(cb, () -> {
            if (Config.USE_MOCK) {
                Thread.sleep(400);
                if (idUser.isEmpty()) throw new ApiException("Escribe tu ID de usuario", false);
                return "9500001016904975";
            }
            JSONObject body = new JSONObject().put(Config.PARAM_ID_USER, idUser);
            JSONObject r = request("POST", Config.PATH_CONSULTA_MONEDEROS, body, Session.token(app));
            return r.getString(Config.PARAM_CARD);
        });
    }

    /** 2) Manda ID + número de monedero y obtiene el saldo. */
    public static void balance(final String idUser, final String card, Callback<Balance> cb) {
        run(cb, () -> {
            Balance b = new Balance();
            if (Config.USE_MOCK) {
                Thread.sleep(500);
                b.saldo = 0; b.timbres = 0; b.tarjeta = card + " - Digital";
                return b;
            }
            JSONObject body = new JSONObject().put(Config.PARAM_ID_USER, idUser).put(Config.PARAM_CARD, card);
            JSONObject r = request("POST", Config.PATH_BALANCE, body, Session.token(app));
            b.saldo = r.getDouble("saldo");
            b.timbres = r.optInt("timbres", 0);
            b.tarjeta = r.optString("tarjeta", card + " - Digital");
            return b;
        });
    }

    public static void generarQr(final String idUser, final String card, Callback<Qr> cb) {
        run(cb, () -> {
            Qr q = new Qr();
            if (Config.USE_MOCK) {
                Thread.sleep(300);
                q.texto = "MOCK|" + idUser + "|" + card + "|" + System.currentTimeMillis();
                q.expiraEn = 25;
                return q;
            }
            JSONObject body = new JSONObject().put(Config.PARAM_ID_USER, idUser).put(Config.PARAM_CARD, card);
            JSONObject r = request("POST", Config.PATH_QR, body, Session.token(app));
            q.texto = r.getString("qr");
            q.expiraEn = r.optInt("expira_en", 25);
            return q;
        });
    }

    // ---------- Infraestructura ----------

    private interface Job<T> { T call() throws Exception; }

    private static class ApiException extends Exception {
        final boolean unauthorized;
        ApiException(String m, boolean u) { super(m); unauthorized = u; }
    }

    private static <T> void run(final Callback<T> cb, final Job<T> job) {
        io.execute(() -> {
            try {
                final T r = job.call();
                main.post(() -> cb.ok(r));
            } catch (final ApiException e) {
                main.post(() -> cb.error(e.getMessage(), e.unauthorized));
            } catch (final Exception e) {
                main.post(() -> cb.error("No se pudo conectar con el servidor", false));
            }
        });
    }

    private static JSONObject request(String method, String path, JSONObject body, String token) throws Exception {
        HttpURLConnection c = (HttpURLConnection) new URL(Config.BASE_URL + path).openConnection();
        c.setRequestMethod(method);
        c.setConnectTimeout(Config.TIMEOUT_MS);
        c.setReadTimeout(Config.TIMEOUT_MS);
        c.setRequestProperty("Accept", "application/json");
        if (token != null) c.setRequestProperty("Authorization", "Bearer " + token);
        if (body != null) {
            c.setDoOutput(true);
            c.setRequestProperty("Content-Type", "application/json");
            try (OutputStream os = c.getOutputStream()) { os.write(body.toString().getBytes("UTF-8")); }
        }
        int code = c.getResponseCode();
        InputStream is = code >= 400 ? c.getErrorStream() : c.getInputStream();
        String text = is == null ? "" : read(is);
        if (code == 401) throw new ApiException("Sesión no válida", true);
        if (code >= 400) {
            String msg = "Error " + code;
            try { msg = new JSONObject(text).optString("mensaje", msg); } catch (Exception ignored) {}
            throw new ApiException(msg, false);
        }
        return text.isEmpty() ? new JSONObject() : new JSONObject(text);
    }

    private static String read(InputStream is) throws Exception {
        ByteArrayOutputStream o = new ByteArrayOutputStream();
        byte[] b = new byte[4096]; int n;
        while ((n = is.read(b)) > 0) o.write(b, 0, n);
        return o.toString("UTF-8");
    }
}
