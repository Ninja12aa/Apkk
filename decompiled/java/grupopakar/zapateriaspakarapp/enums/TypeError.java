package com.grupopakar.zapateriaspakarapp.enums;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TypeError.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\f\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/enums/TypeError;", "", "descripcion", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "PETICION_ERROR", "NO_AUTORIZADO", "NO_ENCONTRADO", "NO_ACEPTABLE", "NO_DISPONIBLE", "DESCONOCIDO", "getDescripcion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class TypeError {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TypeError[] $VALUES;
    private final String descripcion;
    public static final TypeError PETICION_ERROR = new TypeError("PETICION_ERROR", 0, "La Solicitud contiene errores o es inválida.");
    public static final TypeError NO_AUTORIZADO = new TypeError("NO_AUTORIZADO", 1, "No tienes permiso para realizar esta acción. Por favor, inicia sesión.");
    public static final TypeError NO_ENCONTRADO = new TypeError("NO_ENCONTRADO", 2, "El recurso solicitado no fue encontrado.");
    public static final TypeError NO_ACEPTABLE = new TypeError("NO_ACEPTABLE", 3, "Error en solicitud enviada al servidor.");
    public static final TypeError NO_DISPONIBLE = new TypeError("NO_DISPONIBLE", 4, "El servicio no está disponible en este momento. Inténtalo más tarde.");
    public static final TypeError DESCONOCIDO = new TypeError("DESCONOCIDO", 5, "Ocurrió un error. Inténtalo de nuevo o contacta al soporte.");

    private static final /* synthetic */ TypeError[] $values() {
        return new TypeError[]{PETICION_ERROR, NO_AUTORIZADO, NO_ENCONTRADO, NO_ACEPTABLE, NO_DISPONIBLE, DESCONOCIDO};
    }

    public static EnumEntries<TypeError> getEntries() {
        return $ENTRIES;
    }

    public static TypeError valueOf(String str) {
        return (TypeError) Enum.valueOf(TypeError.class, str);
    }

    public static TypeError[] values() {
        return (TypeError[]) $VALUES.clone();
    }

    private TypeError(String str, int i, String str2) {
        this.descripcion = str2;
    }

    static {
        TypeError[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    public final String getDescripcion() {
        return this.descripcion;
    }
}
