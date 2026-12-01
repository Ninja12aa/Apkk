package com.grupopakar.zapateriaspakarapp.dto;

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

/* compiled from: PurchaseGeneralDTO.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 U2\u00020\u0001:\u0002TUB\u009b\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013B£\u0001\b\u0010\u0012\u0006\u0010\u0014\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0010\u001a\u00020\t\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0012\u0010\u0017J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010=\u001a\u00020\tHÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010D\u001a\u00020\tHÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\u009d\u0001\u0010F\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\u0003HÆ\u0001J\u0013\u0010G\u001a\u00020H2\b\u0010I\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010J\u001a\u00020\tHÖ\u0001J\t\u0010K\u001a\u00020\u0003HÖ\u0001J%\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020\u00002\u0006\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020RH\u0001¢\u0006\u0002\bSR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0019\"\u0004\b#\u0010\u001bR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0019\"\u0004\b)\u0010\u001bR\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0019\"\u0004\b+\u0010\u001bR\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0019\"\u0004\b-\u0010\u001bR\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0019\"\u0004\b/\u0010\u001bR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0019\"\u0004\b1\u0010\u001bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0019\"\u0004\b3\u0010\u001bR\u001a\u0010\u0010\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010%\"\u0004\b5\u0010'R\u001a\u0010\u0011\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u0019\"\u0004\b7\u0010\u001b¨\u0006V"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/PurchaseGeneralDTO;", "", "idOrden", "", "nombreFormaPago", "total", "referencia", "estatus", "estatusPedido", "", "alias", "direccion", "telefono", "tipoEnvio", "guia", "fechaVenta", "valoracion", "idPedido", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getIdOrden", "()Ljava/lang/String;", "setIdOrden", "(Ljava/lang/String;)V", "getNombreFormaPago", "setNombreFormaPago", "getTotal", "setTotal", "getReferencia", "setReferencia", "getEstatus", "setEstatus", "getEstatusPedido", "()I", "setEstatusPedido", "(I)V", "getAlias", "setAlias", "getDireccion", "setDireccion", "getTelefono", "setTelefono", "getTipoEnvio", "setTipoEnvio", "getGuia", "setGuia", "getFechaVenta", "setFechaVenta", "getValoracion", "setValoracion", "getIdPedido", "setIdPedido", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$composeApp_release", "$serializer", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final /* data */ class PurchaseGeneralDTO {
    private String alias;
    private String direccion;
    private String estatus;
    private int estatusPedido;
    private String fechaVenta;
    private String guia;
    private String idOrden;
    private String idPedido;
    private String nombreFormaPago;
    private String referencia;
    private String telefono;
    private String tipoEnvio;
    private String total;
    private int valoracion;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public PurchaseGeneralDTO() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, 0, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, (String) null, 16383, (DefaultConstructorMarker) null);
    }

    /* renamed from: component1, reason: from getter */
    public final String getIdOrden() {
        return this.idOrden;
    }

    /* renamed from: component10, reason: from getter */
    public final String getTipoEnvio() {
        return this.tipoEnvio;
    }

    /* renamed from: component11, reason: from getter */
    public final String getGuia() {
        return this.guia;
    }

    /* renamed from: component12, reason: from getter */
    public final String getFechaVenta() {
        return this.fechaVenta;
    }

    /* renamed from: component13, reason: from getter */
    public final int getValoracion() {
        return this.valoracion;
    }

    /* renamed from: component14, reason: from getter */
    public final String getIdPedido() {
        return this.idPedido;
    }

    /* renamed from: component2, reason: from getter */
    public final String getNombreFormaPago() {
        return this.nombreFormaPago;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTotal() {
        return this.total;
    }

    /* renamed from: component4, reason: from getter */
    public final String getReferencia() {
        return this.referencia;
    }

    /* renamed from: component5, reason: from getter */
    public final String getEstatus() {
        return this.estatus;
    }

    /* renamed from: component6, reason: from getter */
    public final int getEstatusPedido() {
        return this.estatusPedido;
    }

    /* renamed from: component7, reason: from getter */
    public final String getAlias() {
        return this.alias;
    }

    /* renamed from: component8, reason: from getter */
    public final String getDireccion() {
        return this.direccion;
    }

    /* renamed from: component9, reason: from getter */
    public final String getTelefono() {
        return this.telefono;
    }

    public final PurchaseGeneralDTO copy(String idOrden, String nombreFormaPago, String total, String referencia, String estatus, int estatusPedido, String alias, String direccion, String telefono, String tipoEnvio, String guia, String fechaVenta, int valoracion, String idPedido) {
        Intrinsics.checkNotNullParameter(idOrden, "idOrden");
        Intrinsics.checkNotNullParameter(nombreFormaPago, "nombreFormaPago");
        Intrinsics.checkNotNullParameter(total, "total");
        Intrinsics.checkNotNullParameter(alias, "alias");
        Intrinsics.checkNotNullParameter(direccion, "direccion");
        Intrinsics.checkNotNullParameter(telefono, "telefono");
        Intrinsics.checkNotNullParameter(tipoEnvio, "tipoEnvio");
        Intrinsics.checkNotNullParameter(idPedido, "idPedido");
        return new PurchaseGeneralDTO(idOrden, nombreFormaPago, total, referencia, estatus, estatusPedido, alias, direccion, telefono, tipoEnvio, guia, fechaVenta, valoracion, idPedido);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PurchaseGeneralDTO)) {
            return false;
        }
        PurchaseGeneralDTO purchaseGeneralDTO = (PurchaseGeneralDTO) other;
        return Intrinsics.areEqual(this.idOrden, purchaseGeneralDTO.idOrden) && Intrinsics.areEqual(this.nombreFormaPago, purchaseGeneralDTO.nombreFormaPago) && Intrinsics.areEqual(this.total, purchaseGeneralDTO.total) && Intrinsics.areEqual(this.referencia, purchaseGeneralDTO.referencia) && Intrinsics.areEqual(this.estatus, purchaseGeneralDTO.estatus) && this.estatusPedido == purchaseGeneralDTO.estatusPedido && Intrinsics.areEqual(this.alias, purchaseGeneralDTO.alias) && Intrinsics.areEqual(this.direccion, purchaseGeneralDTO.direccion) && Intrinsics.areEqual(this.telefono, purchaseGeneralDTO.telefono) && Intrinsics.areEqual(this.tipoEnvio, purchaseGeneralDTO.tipoEnvio) && Intrinsics.areEqual(this.guia, purchaseGeneralDTO.guia) && Intrinsics.areEqual(this.fechaVenta, purchaseGeneralDTO.fechaVenta) && this.valoracion == purchaseGeneralDTO.valoracion && Intrinsics.areEqual(this.idPedido, purchaseGeneralDTO.idPedido);
    }

    public int hashCode() {
        int hashCode = ((((this.idOrden.hashCode() * 31) + this.nombreFormaPago.hashCode()) * 31) + this.total.hashCode()) * 31;
        String str = this.referencia;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.estatus;
        int hashCode3 = (((((((((((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.estatusPedido)) * 31) + this.alias.hashCode()) * 31) + this.direccion.hashCode()) * 31) + this.telefono.hashCode()) * 31) + this.tipoEnvio.hashCode()) * 31;
        String str3 = this.guia;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.fechaVenta;
        return ((((hashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + Integer.hashCode(this.valoracion)) * 31) + this.idPedido.hashCode();
    }

    public String toString() {
        return "PurchaseGeneralDTO(idOrden=" + this.idOrden + ", nombreFormaPago=" + this.nombreFormaPago + ", total=" + this.total + ", referencia=" + this.referencia + ", estatus=" + this.estatus + ", estatusPedido=" + this.estatusPedido + ", alias=" + this.alias + ", direccion=" + this.direccion + ", telefono=" + this.telefono + ", tipoEnvio=" + this.tipoEnvio + ", guia=" + this.guia + ", fechaVenta=" + this.fechaVenta + ", valoracion=" + this.valoracion + ", idPedido=" + this.idPedido + ")";
    }

    /* compiled from: PurchaseGeneralDTO.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/PurchaseGeneralDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/grupopakar/zapateriaspakarapp/dto/PurchaseGeneralDTO;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<PurchaseGeneralDTO> serializer() {
            return PurchaseGeneralDTO$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PurchaseGeneralDTO(int i, String str, String str2, String str3, String str4, String str5, int i2, String str6, String str7, String str8, String str9, String str10, String str11, int i3, String str12, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.idOrden = "";
        } else {
            this.idOrden = str;
        }
        if ((i & 2) == 0) {
            this.nombreFormaPago = "";
        } else {
            this.nombreFormaPago = str2;
        }
        if ((i & 4) == 0) {
            this.total = "";
        } else {
            this.total = str3;
        }
        if ((i & 8) == 0) {
            this.referencia = null;
        } else {
            this.referencia = str4;
        }
        if ((i & 16) == 0) {
            this.estatus = null;
        } else {
            this.estatus = str5;
        }
        if ((i & 32) == 0) {
            this.estatusPedido = 0;
        } else {
            this.estatusPedido = i2;
        }
        if ((i & 64) == 0) {
            this.alias = "";
        } else {
            this.alias = str6;
        }
        if ((i & 128) == 0) {
            this.direccion = "";
        } else {
            this.direccion = str7;
        }
        if ((i & 256) == 0) {
            this.telefono = "";
        } else {
            this.telefono = str8;
        }
        if ((i & 512) == 0) {
            this.tipoEnvio = "";
        } else {
            this.tipoEnvio = str9;
        }
        if ((i & 1024) == 0) {
            this.guia = null;
        } else {
            this.guia = str10;
        }
        if ((i & 2048) == 0) {
            this.fechaVenta = null;
        } else {
            this.fechaVenta = str11;
        }
        if ((i & 4096) == 0) {
            this.valoracion = 0;
        } else {
            this.valoracion = i3;
        }
        if ((i & 8192) == 0) {
            this.idPedido = "";
        } else {
            this.idPedido = str12;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$composeApp_release(PurchaseGeneralDTO self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.idOrden, "")) {
            output.encodeStringElement(serialDesc, 0, self.idOrden);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.nombreFormaPago, "")) {
            output.encodeStringElement(serialDesc, 1, self.nombreFormaPago);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.total, "")) {
            output.encodeStringElement(serialDesc, 2, self.total);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.referencia != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.referencia);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.estatus != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.estatus);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.estatusPedido != 0) {
            output.encodeIntElement(serialDesc, 5, self.estatusPedido);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.alias, "")) {
            output.encodeStringElement(serialDesc, 6, self.alias);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || !Intrinsics.areEqual(self.direccion, "")) {
            output.encodeStringElement(serialDesc, 7, self.direccion);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || !Intrinsics.areEqual(self.telefono, "")) {
            output.encodeStringElement(serialDesc, 8, self.telefono);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || !Intrinsics.areEqual(self.tipoEnvio, "")) {
            output.encodeStringElement(serialDesc, 9, self.tipoEnvio);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.guia != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, StringSerializer.INSTANCE, self.guia);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.fechaVenta != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, StringSerializer.INSTANCE, self.fechaVenta);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.valoracion != 0) {
            output.encodeIntElement(serialDesc, 12, self.valoracion);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 13) && Intrinsics.areEqual(self.idPedido, "")) {
            return;
        }
        output.encodeStringElement(serialDesc, 13, self.idPedido);
    }

    public PurchaseGeneralDTO(String idOrden, String nombreFormaPago, String total, String str, String str2, int i, String alias, String direccion, String telefono, String tipoEnvio, String str3, String str4, int i2, String idPedido) {
        Intrinsics.checkNotNullParameter(idOrden, "idOrden");
        Intrinsics.checkNotNullParameter(nombreFormaPago, "nombreFormaPago");
        Intrinsics.checkNotNullParameter(total, "total");
        Intrinsics.checkNotNullParameter(alias, "alias");
        Intrinsics.checkNotNullParameter(direccion, "direccion");
        Intrinsics.checkNotNullParameter(telefono, "telefono");
        Intrinsics.checkNotNullParameter(tipoEnvio, "tipoEnvio");
        Intrinsics.checkNotNullParameter(idPedido, "idPedido");
        this.idOrden = idOrden;
        this.nombreFormaPago = nombreFormaPago;
        this.total = total;
        this.referencia = str;
        this.estatus = str2;
        this.estatusPedido = i;
        this.alias = alias;
        this.direccion = direccion;
        this.telefono = telefono;
        this.tipoEnvio = tipoEnvio;
        this.guia = str3;
        this.fechaVenta = str4;
        this.valoracion = i2;
        this.idPedido = idPedido;
    }

    public /* synthetic */ PurchaseGeneralDTO(String str, String str2, String str3, String str4, String str5, int i, String str6, String str7, String str8, String str9, String str10, String str11, int i2, String str12, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? "" : str3, (i3 & 8) != 0 ? null : str4, (i3 & 16) != 0 ? null : str5, (i3 & 32) != 0 ? 0 : i, (i3 & 64) != 0 ? "" : str6, (i3 & 128) != 0 ? "" : str7, (i3 & 256) != 0 ? "" : str8, (i3 & 512) != 0 ? "" : str9, (i3 & 1024) != 0 ? null : str10, (i3 & 2048) == 0 ? str11 : null, (i3 & 4096) == 0 ? i2 : 0, (i3 & 8192) == 0 ? str12 : "");
    }

    public final String getIdOrden() {
        return this.idOrden;
    }

    public final void setIdOrden(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.idOrden = str;
    }

    public final String getNombreFormaPago() {
        return this.nombreFormaPago;
    }

    public final void setNombreFormaPago(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nombreFormaPago = str;
    }

    public final String getTotal() {
        return this.total;
    }

    public final void setTotal(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.total = str;
    }

    public final String getReferencia() {
        return this.referencia;
    }

    public final void setReferencia(String str) {
        this.referencia = str;
    }

    public final String getEstatus() {
        return this.estatus;
    }

    public final void setEstatus(String str) {
        this.estatus = str;
    }

    public final int getEstatusPedido() {
        return this.estatusPedido;
    }

    public final void setEstatusPedido(int i) {
        this.estatusPedido = i;
    }

    public final String getAlias() {
        return this.alias;
    }

    public final void setAlias(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.alias = str;
    }

    public final String getDireccion() {
        return this.direccion;
    }

    public final void setDireccion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.direccion = str;
    }

    public final String getTelefono() {
        return this.telefono;
    }

    public final void setTelefono(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.telefono = str;
    }

    public final String getTipoEnvio() {
        return this.tipoEnvio;
    }

    public final void setTipoEnvio(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tipoEnvio = str;
    }

    public final String getGuia() {
        return this.guia;
    }

    public final void setGuia(String str) {
        this.guia = str;
    }

    public final String getFechaVenta() {
        return this.fechaVenta;
    }

    public final void setFechaVenta(String str) {
        this.fechaVenta = str;
    }

    public final int getValoracion() {
        return this.valoracion;
    }

    public final void setValoracion(int i) {
        this.valoracion = i;
    }

    public final String getIdPedido() {
        return this.idPedido;
    }

    public final void setIdPedido(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.idPedido = str;
    }
}
