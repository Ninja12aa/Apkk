package com.easytrip.user.core.models.myroute.calculateroute;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CasetasObjectInside.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ>\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000e\u0010\nR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000f\u0010\n¨\u0006\u001c"}, d2 = {"Lcom/easytrip/user/core/models/myroute/calculateroute/CasetasObjectInside;", "", "latitud", "", "longitud", "description", "", "costo", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;)V", "getCosto", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getDescription", "()Ljava/lang/String;", "getLatitud", "getLongitud", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;)Lcom/easytrip/user/core/models/myroute/calculateroute/CasetasObjectInside;", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CasetasObjectInside {

    @SerializedName("costo")
    private final Double costo;

    @SerializedName("description")
    private final String description;

    @SerializedName("latitud")
    private final Double latitud;

    @SerializedName("longitud")
    private final Double longitud;

    public static /* synthetic */ CasetasObjectInside copy$default(CasetasObjectInside casetasObjectInside, Double d, Double d2, String str, Double d3, int i, Object obj) {
        if ((i & 1) != 0) {
            d = casetasObjectInside.latitud;
        }
        if ((i & 2) != 0) {
            d2 = casetasObjectInside.longitud;
        }
        if ((i & 4) != 0) {
            str = casetasObjectInside.description;
        }
        if ((i & 8) != 0) {
            d3 = casetasObjectInside.costo;
        }
        return casetasObjectInside.copy(d, d2, str, d3);
    }

    /* renamed from: component1, reason: from getter */
    public final Double getLatitud() {
        return this.latitud;
    }

    /* renamed from: component2, reason: from getter */
    public final Double getLongitud() {
        return this.longitud;
    }

    /* renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component4, reason: from getter */
    public final Double getCosto() {
        return this.costo;
    }

    public final CasetasObjectInside copy(Double latitud, Double longitud, String description, Double costo) {
        return new CasetasObjectInside(latitud, longitud, description, costo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CasetasObjectInside)) {
            return false;
        }
        CasetasObjectInside casetasObjectInside = (CasetasObjectInside) other;
        return Intrinsics.areEqual((Object) this.latitud, (Object) casetasObjectInside.latitud) && Intrinsics.areEqual((Object) this.longitud, (Object) casetasObjectInside.longitud) && Intrinsics.areEqual(this.description, casetasObjectInside.description) && Intrinsics.areEqual((Object) this.costo, (Object) casetasObjectInside.costo);
    }

    public int hashCode() {
        Double d = this.latitud;
        int hashCode = (d == null ? 0 : d.hashCode()) * 31;
        Double d2 = this.longitud;
        int hashCode2 = (hashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        String str = this.description;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Double d3 = this.costo;
        return hashCode3 + (d3 != null ? d3.hashCode() : 0);
    }

    public String toString() {
        return "CasetasObjectInside(latitud=" + this.latitud + ", longitud=" + this.longitud + ", description=" + this.description + ", costo=" + this.costo + ")";
    }

    public CasetasObjectInside(Double d, Double d2, String str, Double d3) {
        this.latitud = d;
        this.longitud = d2;
        this.description = str;
        this.costo = d3;
    }

    public final Double getLatitud() {
        return this.latitud;
    }

    public final Double getLongitud() {
        return this.longitud;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Double getCosto() {
        return this.costo;
    }
}
