package com.monedero.naranja;

import android.content.Context;
import android.content.SharedPreferences;

/** Guarda el token de sesión devuelto por tu endpoint de login. */
public final class Session {
    private Session() {}
    private static SharedPreferences p(Context c) { return c.getSharedPreferences("session", Context.MODE_PRIVATE); }
    public static String token(Context c) { return p(c).getString("token", null); }
    public static void save(Context c, String token) { p(c).edit().putString("token", token).apply(); }
    public static void clear(Context c) { p(c).edit().clear().apply(); }
    public static boolean isLogged(Context c) { return token(c) != null; }
}
