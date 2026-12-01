package com.grupopakar.zapateriaspakarapp.dto;

import androidx.camera.video.AudioStats;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: PurchaseDTO.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 A2\u00020\u0001:\u0002@AB\u0081\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012B\u0087\u0001\b\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0006\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0006\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0011\u0010\u0016J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0006HÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\bHÆ\u0003J\t\u0010,\u001a\u00020\u0006HÆ\u0003J\t\u0010-\u001a\u00020\bHÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0006HÆ\u0003J\u0083\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u0006HÆ\u0001J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u00020\u0006HÖ\u0001J\t\u00107\u001a\u00020\u0003HÖ\u0001J%\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\u00002\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>H\u0001¢\u0006\u0002\b?R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0011\u0010\u0010\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001b¨\u0006B"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/PurchaseDTO;", "", "idOrden", "", "idCliente", "idDireccion", "", "subTotal", "", "tipoEnvio", "costoEnvio", "descuentoCF", "total", "fechaCreacion", "fechaVenta", "guia", "idEstatus", "<init>", "(Ljava/lang/String;Ljava/lang/String;IDLjava/lang/String;DIDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;IDLjava/lang/String;DIDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getIdOrden", "()Ljava/lang/String;", "getIdCliente", "getIdDireccion", "()I", "getSubTotal", "()D", "getTipoEnvio", "getCostoEnvio", "getDescuentoCF", "getTotal", "getFechaCreacion", "getFechaVenta", "getGuia", "getIdEstatus", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$composeApp_release", "$serializer", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final /* data */ class PurchaseDTO {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final double costoEnvio;
    private final int descuentoCF;
    private final String fechaCreacion;
    private final String fechaVenta;
    private final String guia;
    private final String idCliente;
    private final int idDireccion;
    private final int idEstatus;
    private final String idOrden;
    private final double subTotal;
    private final String tipoEnvio;
    private final double total;

    public PurchaseDTO() {
        this((String) null, (String) null, 0, AudioStats.AUDIO_AMPLITUDE_NONE, (String) null, AudioStats.AUDIO_AMPLITUDE_NONE, 0, AudioStats.AUDIO_AMPLITUDE_NONE, (String) null, (String) null, (String) null, 0, 4095, (DefaultConstructorMarker) null);
    }

    /* renamed from: component1, reason: from getter */
    public final String getIdOrden() {
        return this.idOrden;
    }

    /* renamed from: component10, reason: from getter */
    public final String getFechaVenta() {
        return this.fechaVenta;
    }

    /* renamed from: component11, reason: from getter */
    public final String getGuia() {
        return this.guia;
    }

    /* renamed from: component12, reason: from getter */
    public final int getIdEstatus() {
        return this.idEstatus;
    }

    /* renamed from: component2, reason: from getter */
    public final String getIdCliente() {
        return this.idCliente;
    }

    /* renamed from: component3, reason: from getter */
    public final int getIdDireccion() {
        return this.idDireccion;
    }

    /* renamed from: component4, reason: from getter */
    public final double getSubTotal() {
        return this.subTotal;
    }

    /* renamed from: component5, reason: from getter */
    public final String getTipoEnvio() {
        return this.tipoEnvio;
    }

    /* renamed from: component6, reason: from getter */
    public final double getCostoEnvio() {
        return this.costoEnvio;
    }

    /* renamed from: component7, reason: from getter */
    public final int getDescuentoCF() {
        return this.descuentoCF;
    }

    /* renamed from: component8, reason: from getter */
    public final double getTotal() {
        return this.total;
    }

    /* renamed from: component9, reason: from getter */
    public final String getFechaCreacion() {
        return this.fechaCreacion;
    }

    public final PurchaseDTO copy(String idOrden, String idCliente, int idDireccion, double subTotal, String tipoEnvio, double costoEnvio, int descuentoCF, double total, String fechaCreacion, String fechaVenta, String guia, int idEstatus) {
        Intrinsics.checkNotNullParameter(idOrden, "idOrden");
        Intrinsics.checkNotNullParameter(idCliente, "idCliente");
        Intrinsics.checkNotNullParameter(tipoEnvio, "tipoEnvio");
        Intrinsics.checkNotNullParameter(fechaCreacion, "fechaCreacion");
        Intrinsics.checkNotNullParameter(fechaVenta, "fechaVenta");
        return new PurchaseDTO(idOrden, idCliente, idDireccion, subTotal, tipoEnvio, costoEnvio, descuentoCF, total, fechaCreacion, fechaVenta, guia, idEstatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PurchaseDTO)) {
            return false;
        }
        PurchaseDTO purchaseDTO = (PurchaseDTO) other;
        return Intrinsics.areEqual(this.idOrden, purchaseDTO.idOrden) && Intrinsics.areEqual(this.idCliente, purchaseDTO.idCliente) && this.idDireccion == purchaseDTO.idDireccion && Double.compare(this.subTotal, purchaseDTO.subTotal) == 0 && Intrinsics.areEqual(this.tipoEnvio, purchaseDTO.tipoEnvio) && Double.compare(this.costoEnvio, purchaseDTO.costoEnvio) == 0 && this.descuentoCF == purchaseDTO.descuentoCF && Double.compare(this.total, purchaseDTO.total) == 0 && Intrinsics.areEqual(this.fechaCreacion, purchaseDTO.fechaCreacion) && Intrinsics.areEqual(this.fechaVenta, purchaseDTO.fechaVenta) && Intrinsics.areEqual(this.guia, purchaseDTO.guia) && this.idEstatus == purchaseDTO.idEstatus;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((((((this.idOrden.hashCode() * 31) + this.idCliente.hashCode()) * 31) + Integer.hashCode(this.idDireccion)) * 31) + Double.hashCode(this.subTotal)) * 31) + this.tipoEnvio.hashCode()) * 31) + Double.hashCode(this.costoEnvio)) * 31) + Integer.hashCode(this.descuentoCF)) * 31) + Double.hashCode(this.total)) * 31) + this.fechaCreacion.hashCode()) * 31) + this.fechaVenta.hashCode()) * 31;
        String str = this.guia;
        return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.idEstatus);
    }

    public String toString() {
        return "PurchaseDTO(idOrden=" + this.idOrden + ", idCliente=" + this.idCliente + ", idDireccion=" + this.idDireccion + ", subTotal=" + this.subTotal + ", tipoEnvio=" + this.tipoEnvio + ", costoEnvio=" + this.costoEnvio + ", descuentoCF=" + this.descuentoCF + ", total=" + this.total + ", fechaCreacion=" + this.fechaCreacion + ", fechaVenta=" + this.fechaVenta + ", guia=" + this.guia + ", idEstatus=" + this.idEstatus + ")";
    }

    /* compiled from: PurchaseDTO.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/PurchaseDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/grupopakar/zapateriaspakarapp/dto/PurchaseDTO;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<PurchaseDTO> serializer() {
            return PurchaseDTO$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PurchaseDTO(int i, String str, String str2, int i2, double d, String str3, double d2, int i3, double d3, String str4, String str5, String str6, int i4, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.idOrden = "";
        } else {
            this.idOrden = str;
        }
        if ((i & 2) == 0) {
            this.idCliente = "";
        } else {
            this.idCliente = str2;
        }
        if ((i & 4) == 0) {
            this.idDireccion = 0;
        } else {
            this.idDireccion = i2;
        }
        int i5 = i & 8;
        double d4 = AudioStats.AUDIO_AMPLITUDE_NONE;
        if (i5 == 0) {
            this.subTotal = AudioStats.AUDIO_AMPLITUDE_NONE;
        } else {
            this.subTotal = d;
        }
        if ((i & 16) == 0) {
            this.tipoEnvio = "";
        } else {
            this.tipoEnvio = str3;
        }
        if ((i & 32) == 0) {
            this.costoEnvio = AudioStats.AUDIO_AMPLITUDE_NONE;
        } else {
            this.costoEnvio = d2;
        }
        if ((i & 64) == 0) {
            this.descuentoCF = 0;
        } else {
            this.descuentoCF = i3;
        }
        this.total = (i & 128) != 0 ? d3 : d4;
        if ((i & 256) == 0) {
            this.fechaCreacion = "";
        } else {
            this.fechaCreacion = str4;
        }
        if ((i & 512) == 0) {
            this.fechaVenta = "";
        } else {
            this.fechaVenta = str5;
        }
        this.guia = (i & 1024) == 0 ? null : str6;
        if ((i & 2048) == 0) {
            this.idEstatus = 0;
        } else {
            this.idEstatus = i4;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$composeApp_release(PurchaseDTO self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.idOrden, "")) {
            output.encodeStringElement(serialDesc, 0, self.idOrden);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.idCliente, "")) {
            output.encodeStringElement(serialDesc, 1, self.idCliente);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.idDireccion != 0) {
            output.encodeIntElement(serialDesc, 2, self.idDireccion);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || Double.compare(self.subTotal, AudioStats.AUDIO_AMPLITUDE_NONE) != 0) {
            output.encodeDoubleElement(serialDesc, 3, self.subTotal);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.tipoEnvio, "")) {
            output.encodeStringElement(serialDesc, 4, self.tipoEnvio);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || Double.compare(self.costoEnvio, AudioStats.AUDIO_AMPLITUDE_NONE) != 0) {
            output.encodeDoubleElement(serialDesc, 5, self.costoEnvio);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.descuentoCF != 0) {
            output.encodeIntElement(serialDesc, 6, self.descuentoCF);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || Double.compare(self.total, AudioStats.AUDIO_AMPLITUDE_NONE) != 0) {
            output.encodeDoubleElement(serialDesc, 7, self.total);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || !Intrinsics.areEqual(self.fechaCreacion, "")) {
            output.encodeStringElement(serialDesc, 8, self.fechaCreacion);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || !Intrinsics.areEqual(self.fechaVenta, "")) {
            output.encodeStringElement(serialDesc, 9, self.fechaVenta);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.guia != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, StringSerializer.INSTANCE, self.guia);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 11) && self.idEstatus == 0) {
            return;
        }
        output.encodeIntElement(serialDesc, 11, self.idEstatus);
    }

    public PurchaseDTO(String idOrden, String idCliente, int i, double d, String tipoEnvio, double d2, int i2, double d3, String fechaCreacion, String fechaVenta, String str, int i3) {
        Intrinsics.checkNotNullParameter(idOrden, "idOrden");
        Intrinsics.checkNotNullParameter(idCliente, "idCliente");
        Intrinsics.checkNotNullParameter(tipoEnvio, "tipoEnvio");
        Intrinsics.checkNotNullParameter(fechaCreacion, "fechaCreacion");
        Intrinsics.checkNotNullParameter(fechaVenta, "fechaVenta");
        this.idOrden = idOrden;
        this.idCliente = idCliente;
        this.idDireccion = i;
        this.subTotal = d;
        this.tipoEnvio = tipoEnvio;
        this.costoEnvio = d2;
        this.descuentoCF = i2;
        this.total = d3;
        this.fechaCreacion = fechaCreacion;
        this.fechaVenta = fechaVenta;
        this.guia = str;
        this.idEstatus = i3;
    }

    public /* synthetic */ PurchaseDTO(String str, String str2, int i, double d, String str3, double d2, int i2, double d3, String str4, String str5, String str6, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? "" : str2, (i4 & 4) != 0 ? 0 : i, (i4 & 8) != 0 ? 0.0d : d, (i4 & 16) != 0 ? "" : str3, (i4 & 32) != 0 ? 0.0d : d2, (i4 & 64) != 0 ? 0 : i2, (i4 & 128) == 0 ? d3 : AudioStats.AUDIO_AMPLITUDE_NONE, (i4 & 256) != 0 ? "" : str4, (i4 & 512) == 0 ? str5 : "", (i4 & 1024) != 0 ? null : str6, (i4 & 2048) == 0 ? i3 : 0);
    }

    public final String getIdOrden() {
        return this.idOrden;
    }

    public final String getIdCliente() {
        return this.idCliente;
    }

    public final int getIdDireccion() {
        return this.idDireccion;
    }

    public final double getSubTotal() {
        return this.subTotal;
    }

    public final String getTipoEnvio() {
        return this.tipoEnvio;
    }

    public final double getCostoEnvio() {
        return this.costoEnvio;
    }

    public final int getDescuentoCF() {
        return this.descuentoCF;
    }

    public final double getTotal() {
        return this.total;
    }

    public final String getFechaCreacion() {
        return this.fechaCreacion;
    }

    public final String getFechaVenta() {
        return this.fechaVenta;
    }

    public final String getGuia() {
        return this.guia;
    }

    public final int getIdEstatus() {
        return this.idEstatus;
    }
}
