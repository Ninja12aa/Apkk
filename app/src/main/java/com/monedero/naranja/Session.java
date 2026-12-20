package com.monedero.naranja;

import android.content.Context;
import android.content.SharedPreferences;

/** Guarda el token de sesión devuelto por tu endpoint de login. */
public final class Session {
    private Session() {}
    private static SharedPreferences p(Context c) { return c.getSharedPreferences("session", Context.MODE_PRIVATE); }
    public static String token(Context c) { return p(c).getString("token", null); }
    public static void save(Context c, String token) { p(c).edit().putString("token", token).apply(); }
    public static void clear(Context c) { p(c).edit().remove("token").apply(); }
    public static String idUser(Context c) { return p(c).getString("id_user", ""); }
    public static String card(Context c) { return p(c).getString("card", ""); }
    public static void saveProfile(Context c, String id, String card) { p(c).edit().putString("id_user", id).putString("card", card).apply(); }
    public static boolean hasProfile(Context c) { return !idUser(c).isEmpty() && !card(c).isEmpty(); }
    public static boolean isLogged(Context c) { return token(c) != null; }
}
