package com.easytrip.user.core.models;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BussinessTypesData.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003Jm\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f¨\u0006*"}, d2 = {"Lcom/easytrip/user/core/models/BussinessTypesData;", "", "automotriz", "", "energetico", "financiero", "telecomunicaciones", "comercial", "turismo", "educacion", "gobierno", "transporte", "tecnologia", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAutomotriz", "()Ljava/lang/String;", "getComercial", "getEducacion", "getEnergetico", "getFinanciero", "getGobierno", "getTecnologia", "getTelecomunicaciones", "getTransporte", "getTurismo", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class BussinessTypesData {

    @SerializedName("Automotriz")
    private final String automotriz;

    @SerializedName("Comercial")
    private final String comercial;

    @SerializedName("Educación")
    private final String educacion;

    @SerializedName("Energético")
    private final String energetico;

    @SerializedName("Financiero")
    private final String financiero;

    @SerializedName("Gobierno")
    private final String gobierno;

    @SerializedName("Tecnología")
    private final String tecnologia;

    @SerializedName("Telecomunicaciones")
    private final String telecomunicaciones;

    @SerializedName("Transporte")
    private final String transporte;

    @SerializedName("Turismo")
    private final String turismo;

    /* renamed from: component1, reason: from getter */
    public final String getAutomotriz() {
        return this.automotriz;
    }

    /* renamed from: component10, reason: from getter */
    public final String getTecnologia() {
        return this.tecnologia;
    }

    /* renamed from: component2, reason: from getter */
    public final String getEnergetico() {
        return this.energetico;
    }

    /* renamed from: component3, reason: from getter */
    public final String getFinanciero() {
        return this.financiero;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTelecomunicaciones() {
        return this.telecomunicaciones;
    }

    /* renamed from: component5, reason: from getter */
    public final String getComercial() {
        return this.comercial;
    }

    /* renamed from: component6, reason: from getter */
    public final String getTurismo() {
        return this.turismo;
    }

    /* renamed from: component7, reason: from getter */
    public final String getEducacion() {
        return this.educacion;
    }

    /* renamed from: component8, reason: from getter */
    public final String getGobierno() {
        return this.gobierno;
    }

    /* renamed from: component9, reason: from getter */
    public final String getTransporte() {
        return this.transporte;
    }

    public final BussinessTypesData copy(String automotriz, String energetico, String financiero, String telecomunicaciones, String comercial, String turismo, String educacion, String gobierno, String transporte, String tecnologia) {
        Intrinsics.checkNotNullParameter(automotriz, "automotriz");
        Intrinsics.checkNotNullParameter(energetico, "energetico");
        Intrinsics.checkNotNullParameter(financiero, "financiero");
        Intrinsics.checkNotNullParameter(telecomunicaciones, "telecomunicaciones");
        Intrinsics.checkNotNullParameter(comercial, "comercial");
        Intrinsics.checkNotNullParameter(turismo, "turismo");
        Intrinsics.checkNotNullParameter(educacion, "educacion");
        Intrinsics.checkNotNullParameter(gobierno, "gobierno");
        Intrinsics.checkNotNullParameter(transporte, "transporte");
        Intrinsics.checkNotNullParameter(tecnologia, "tecnologia");
        return new BussinessTypesData(automotriz, energetico, financiero, telecomunicaciones, comercial, turismo, educacion, gobierno, transporte, tecnologia);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BussinessTypesData)) {
            return false;
        }
        BussinessTypesData bussinessTypesData = (BussinessTypesData) other;
        return Intrinsics.areEqual(this.automotriz, bussinessTypesData.automotriz) && Intrinsics.areEqual(this.energetico, bussinessTypesData.energetico) && Intrinsics.areEqual(this.financiero, bussinessTypesData.financiero) && Intrinsics.areEqual(this.telecomunicaciones, bussinessTypesData.telecomunicaciones) && Intrinsics.areEqual(this.comercial, bussinessTypesData.comercial) && Intrinsics.areEqual(this.turismo, bussinessTypesData.turismo) && Intrinsics.areEqual(this.educacion, bussinessTypesData.educacion) && Intrinsics.areEqual(this.gobierno, bussinessTypesData.gobierno) && Intrinsics.areEqual(this.transporte, bussinessTypesData.transporte) && Intrinsics.areEqual(this.tecnologia, bussinessTypesData.tecnologia);
    }

    public int hashCode() {
        return (((((((((((((((((this.automotriz.hashCode() * 31) + this.energetico.hashCode()) * 31) + this.financiero.hashCode()) * 31) + this.telecomunicaciones.hashCode()) * 31) + this.comercial.hashCode()) * 31) + this.turismo.hashCode()) * 31) + this.educacion.hashCode()) * 31) + this.gobierno.hashCode()) * 31) + this.transporte.hashCode()) * 31) + this.tecnologia.hashCode();
    }

    public String toString() {
        return "BussinessTypesData(automotriz=" + this.automotriz + ", energetico=" + this.energetico + ", financiero=" + this.financiero + ", telecomunicaciones=" + this.telecomunicaciones + ", comercial=" + this.comercial + ", turismo=" + this.turismo + ", educacion=" + this.educacion + ", gobierno=" + this.gobierno + ", transporte=" + this.transporte + ", tecnologia=" + this.tecnologia + ")";
    }

    public BussinessTypesData(String automotriz, String energetico, String financiero, String telecomunicaciones, String comercial, String turismo, String educacion, String gobierno, String transporte, String tecnologia) {
        Intrinsics.checkNotNullParameter(automotriz, "automotriz");
        Intrinsics.checkNotNullParameter(energetico, "energetico");
        Intrinsics.checkNotNullParameter(financiero, "financiero");
        Intrinsics.checkNotNullParameter(telecomunicaciones, "telecomunicaciones");
        Intrinsics.checkNotNullParameter(comercial, "comercial");
        Intrinsics.checkNotNullParameter(turismo, "turismo");
        Intrinsics.checkNotNullParameter(educacion, "educacion");
        Intrinsics.checkNotNullParameter(gobierno, "gobierno");
        Intrinsics.checkNotNullParameter(transporte, "transporte");
        Intrinsics.checkNotNullParameter(tecnologia, "tecnologia");
        this.automotriz = automotriz;
        this.energetico = energetico;
        this.financiero = financiero;
        this.telecomunicaciones = telecomunicaciones;
        this.comercial = comercial;
        this.turismo = turismo;
        this.educacion = educacion;
        this.gobierno = gobierno;
        this.transporte = transporte;
        this.tecnologia = tecnologia;
    }

    public final String getAutomotriz() {
        return this.automotriz;
    }

    public final String getEnergetico() {
        return this.energetico;
    }

    public final String getFinanciero() {
        return this.financiero;
    }

    public final String getTelecomunicaciones() {
        return this.telecomunicaciones;
    }

    public final String getComercial() {
        return this.comercial;
    }

    public final String getTurismo() {
        return this.turismo;
    }

    public final String getEducacion() {
        return this.educacion;
    }

    public final String getGobierno() {
        return this.gobierno;
    }

    public final String getTransporte() {
        return this.transporte;
    }

    public final String getTecnologia() {
        return this.tecnologia;
    }
}
