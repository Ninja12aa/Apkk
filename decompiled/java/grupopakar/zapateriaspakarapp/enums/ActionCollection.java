package com.grupopakar.zapateriaspakarapp.enums;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ActionCollection.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/enums/ActionCollection;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "PRODUCTOS", "BANNER", "PANTALLA", "URL", "PRODUCTOS_DESTACADOS", "BLOQUE", "CINTILLO", "LISTA_MARCAS", "INSPITADO_EN_TI", "MAS_VENDIDO", "SIN_ACCION", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ActionCollection {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ActionCollection[] $VALUES;
    private final int value;
    public static final ActionCollection PRODUCTOS = new ActionCollection("PRODUCTOS", 0, 1);
    public static final ActionCollection BANNER = new ActionCollection("BANNER", 1, 2);
    public static final ActionCollection PANTALLA = new ActionCollection("PANTALLA", 2, 3);
    public static final ActionCollection URL = new ActionCollection("URL", 3, 4);
    public static final ActionCollection PRODUCTOS_DESTACADOS = new ActionCollection("PRODUCTOS_DESTACADOS", 4, 6);
    public static final ActionCollection BLOQUE = new ActionCollection("BLOQUE", 5, 8);
    public static final ActionCollection CINTILLO = new ActionCollection("CINTILLO", 6, 9);
    public static final ActionCollection LISTA_MARCAS = new ActionCollection("LISTA_MARCAS", 7, 10);
    public static final ActionCollection INSPITADO_EN_TI = new ActionCollection("INSPITADO_EN_TI", 8, 11);
    public static final ActionCollection MAS_VENDIDO = new ActionCollection("MAS_VENDIDO", 9, 12);
    public static final ActionCollection SIN_ACCION = new ActionCollection("SIN_ACCION", 10, 13);

    private static final /* synthetic */ ActionCollection[] $values() {
        return new ActionCollection[]{PRODUCTOS, BANNER, PANTALLA, URL, PRODUCTOS_DESTACADOS, BLOQUE, CINTILLO, LISTA_MARCAS, INSPITADO_EN_TI, MAS_VENDIDO, SIN_ACCION};
    }

    public static EnumEntries<ActionCollection> getEntries() {
        return $ENTRIES;
    }

    public static ActionCollection valueOf(String str) {
        return (ActionCollection) Enum.valueOf(ActionCollection.class, str);
    }

    public static ActionCollection[] values() {
        return (ActionCollection[]) $VALUES.clone();
    }

    private ActionCollection(String str, int i, int i2) {
        this.value = i2;
    }

    public final int getValue() {
        return this.value;
    }

    static {
        ActionCollection[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
