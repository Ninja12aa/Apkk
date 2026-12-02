package com.easytrip.user.core.models;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ActionKPI.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/easytrip/user/core/models/ActionKPI;", "", "action", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getAction", "()Ljava/lang/String;", "MiCuenta", "MisTags", "MisTagsActivate", "MisViajes", "ComprasYRecargas", "AtencionAClientes", "Recargar", "TiendaEnLinea", "openURL", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ActionKPI {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ActionKPI[] $VALUES;
    private final String action;

    @SerializedName("account")
    public static final ActionKPI MiCuenta = new ActionKPI("MiCuenta", 0, "account");

    @SerializedName("tags")
    public static final ActionKPI MisTags = new ActionKPI("MisTags", 1, "tags");

    @SerializedName("tags.activate")
    public static final ActionKPI MisTagsActivate = new ActionKPI("MisTagsActivate", 2, "tags.activate");

    @SerializedName("trips")
    public static final ActionKPI MisViajes = new ActionKPI("MisViajes", 3, "trips");

    @SerializedName("recharges")
    public static final ActionKPI ComprasYRecargas = new ActionKPI("ComprasYRecargas", 4, "recharges");

    @SerializedName("customer_service")
    public static final ActionKPI AtencionAClientes = new ActionKPI("AtencionAClientes", 5, "customer_service");

    @SerializedName("recharge")
    public static final ActionKPI Recargar = new ActionKPI("Recargar", 6, "recharge");

    @SerializedName("online_store")
    public static final ActionKPI TiendaEnLinea = new ActionKPI("TiendaEnLinea", 7, "online_store");

    @SerializedName("url")
    public static final ActionKPI openURL = new ActionKPI("openURL", 8, "url");

    private static final /* synthetic */ ActionKPI[] $values() {
        return new ActionKPI[]{MiCuenta, MisTags, MisTagsActivate, MisViajes, ComprasYRecargas, AtencionAClientes, Recargar, TiendaEnLinea, openURL};
    }

    public static EnumEntries<ActionKPI> getEntries() {
        return $ENTRIES;
    }

    public static ActionKPI valueOf(String str) {
        return (ActionKPI) Enum.valueOf(ActionKPI.class, str);
    }

    public static ActionKPI[] values() {
        return (ActionKPI[]) $VALUES.clone();
    }

    private ActionKPI(String str, int i, String str2) {
        this.action = str2;
    }

    public final String getAction() {
        return this.action;
    }

    static {
        ActionKPI[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
