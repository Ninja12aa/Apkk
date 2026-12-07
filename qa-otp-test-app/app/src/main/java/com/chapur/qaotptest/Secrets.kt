package com.chapur.qaotptest

/**
 * Plantilla para los secretos usados por el interceptor "clásico" de Chapur
 * (ver SECURITY_REPORT.md, hallazgo 8: ChapurApiInterceptor.java y
 * GlobalKeysExtensionKt.java en el código de la app original).
 *
 * A propósito se deja VACÍA en este repositorio/entrega: son secretos reales
 * extraídos del APK de producción, y no deben copiarse a ningún lugar más
 * amplio de lo necesario (ni a un repositorio git, ni a un chat, ni a un
 * documento que circule más de lo imprescindible).
 *
 * Quien compile esta app debe completar estos valores a mano, localmente,
 * antes de compilar — nunca subir este archivo ya completado a un repo
 * compartido.
 */
object Secrets {
    /** Mismo valor para QA y DEV en el cliente original. */
    const val X_SECRET_KEY_NO_PROD: String = "COMPLETAR_LOCALMENTE"

    /** Token de respaldo que usa la app cuando no hay sesión (ChapurApiInterceptor.DEFAULT_TOKEN). */
    const val DEFAULT_TOKEN: String = "COMPLETAR_LOCALMENTE"
}
