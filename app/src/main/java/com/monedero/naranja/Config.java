package com.monedero.naranja;

/** Configuración del backend. Cambia BASE_URL y pon USE_MOCK = false cuando tengas tus endpoints. */
public final class Config {
    private Config() {}

    /** URL base de tu API, sin "/" al final. */
    public static final String BASE_URL = "https://tu-servidor.com/api";

    /** true = datos de prueba locales (sin servidor). false = llama a tu backend. */
    public static final boolean USE_MOCK = true;

    // Rutas de tus endpoints
    public static final String PATH_LOGIN   = "/auth/login";   // POST
    public static final String PATH_REGISTER = "/auth/registro"; // POST
    public static final String PATH_CONSULTA_MONEDEROS = "/monedero/consulta-monederos"; // POST -> da el número de monedero a partir del ID
    public static final String PATH_BALANCE = "/monedero/consulta-saldo"; // POST
    public static final String PATH_QR      = "/monedero/generar-qr";    // POST

    /** Nombres de los datos que se envían al backend. */
    public static final String PARAM_ID_USER = "id_user";
    public static final String PARAM_CARD = "numero_monedero";

    public static final int TIMEOUT_MS = 15000;
}
