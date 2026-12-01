package com.grupopakar.zapateriaspakarapp.dto;

import androidx.camera.video.AudioStats;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: BagDTO.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b7\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 `2\u00020\u0001:\u0002_`B¿\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003¢\u0006\u0004\b\u0017\u0010\u0018BÅ\u0001\b\u0010\u0012\u0006\u0010\u0019\u001a\u00020\u0005\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u0012\u0006\u0010\u0013\u001a\u00020\u0005\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u0017\u0010\u001cJ\t\u0010>\u001a\u00020\u0003HÆ\u0003J\u0010\u0010?\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010 J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0005HÆ\u0003J\t\u0010H\u001a\u00020\u000fHÆ\u0003J\t\u0010I\u001a\u00020\u000fHÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010K\u001a\u00020\u0005HÆ\u0003J\t\u0010L\u001a\u00020\u0005HÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\t\u0010O\u001a\u00020\u0003HÆ\u0003JÆ\u0001\u0010P\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010QJ\u0013\u0010R\u001a\u00020S2\b\u0010T\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010U\u001a\u00020\u0005HÖ\u0001J\t\u0010V\u001a\u00020\u0003HÖ\u0001J%\u0010W\u001a\u00020X2\u0006\u0010Y\u001a\u00020\u00002\u0006\u0010Z\u001a\u00020[2\u0006\u0010\\\u001a\u00020]H\u0001¢\u0006\u0002\b^R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001eR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001eR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001eR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0011\u0010\u0010\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b1\u0010.R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u001e\"\u0004\b3\u00104R\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b5\u0010*R\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010*\"\u0004\b7\u0010,R\u001a\u0010\u0014\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u001e\"\u0004\b9\u00104R\u001a\u0010\u0015\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u001e\"\u0004\b;\u00104R\u001a\u0010\u0016\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u001e\"\u0004\b=\u00104¨\u0006a"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/BagDTO;", "", "idCliente", "", "idLinea", "", "idOrden", OptionalModuleUtils.BARCODE, "llave", "talla", "titulo", "imagenURL", "categoria", "cantidad", "precio", "", "prefioOferta", "operador", "descuentoCF", "disponible", "tiendaDestino", "fechaPromesa", "messageSuccess", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IDDLjava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IDDLjava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getIdCliente", "()Ljava/lang/String;", "getIdLinea", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getIdOrden", "getBarcode", "getLlave", "getTalla", "getTitulo", "getImagenURL", "getCategoria", "getCantidad", "()I", "setCantidad", "(I)V", "getPrecio", "()D", "setPrecio", "(D)V", "getPrefioOferta", "getOperador", "setOperador", "(Ljava/lang/String;)V", "getDescuentoCF", "getDisponible", "setDisponible", "getTiendaDestino", "setTiendaDestino", "getFechaPromesa", "setFechaPromesa", "getMessageSuccess", "setMessageSuccess", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IDDLjava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/grupopakar/zapateriaspakarapp/dto/BagDTO;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$composeApp_release", "$serializer", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final /* data */ class BagDTO {
    private final String barcode;
    private int cantidad;
    private final String categoria;
    private final int descuentoCF;
    private int disponible;
    private String fechaPromesa;
    private final String idCliente;
    private final Integer idLinea;
    private final String idOrden;
    private final String imagenURL;
    private final String llave;
    private String messageSuccess;
    private String operador;
    private double precio;
    private final double prefioOferta;
    private final String talla;
    private String tiendaDestino;
    private final String titulo;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public BagDTO() {
        this((String) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, (String) null, 0, 0, (String) null, (String) null, (String) null, 262143, (DefaultConstructorMarker) null);
    }

    /* renamed from: component1, reason: from getter */
    public final String getIdCliente() {
        return this.idCliente;
    }

    /* renamed from: component10, reason: from getter */
    public final int getCantidad() {
        return this.cantidad;
    }

    /* renamed from: component11, reason: from getter */
    public final double getPrecio() {
        return this.precio;
    }

    /* renamed from: component12, reason: from getter */
    public final double getPrefioOferta() {
        return this.prefioOferta;
    }

    /* renamed from: component13, reason: from getter */
    public final String getOperador() {
        return this.operador;
    }

    /* renamed from: component14, reason: from getter */
    public final int getDescuentoCF() {
        return this.descuentoCF;
    }

    /* renamed from: component15, reason: from getter */
    public final int getDisponible() {
        return this.disponible;
    }

    /* renamed from: component16, reason: from getter */
    public final String getTiendaDestino() {
        return this.tiendaDestino;
    }

    /* renamed from: component17, reason: from getter */
    public final String getFechaPromesa() {
        return this.fechaPromesa;
    }

    /* renamed from: component18, reason: from getter */
    public final String getMessageSuccess() {
        return this.messageSuccess;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getIdLinea() {
        return this.idLinea;
    }

    /* renamed from: component3, reason: from getter */
    public final String getIdOrden() {
        return this.idOrden;
    }

    /* renamed from: component4, reason: from getter */
    public final String getBarcode() {
        return this.barcode;
    }

    /* renamed from: component5, reason: from getter */
    public final String getLlave() {
        return this.llave;
    }

    /* renamed from: component6, reason: from getter */
    public final String getTalla() {
        return this.talla;
    }

    /* renamed from: component7, reason: from getter */
    public final String getTitulo() {
        return this.titulo;
    }

    /* renamed from: component8, reason: from getter */
    public final String getImagenURL() {
        return this.imagenURL;
    }

    /* renamed from: component9, reason: from getter */
    public final String getCategoria() {
        return this.categoria;
    }

    public final BagDTO copy(String idCliente, Integer idLinea, String idOrden, String barcode, String llave, String talla, String titulo, String imagenURL, String categoria, int cantidad, double precio, double prefioOferta, String operador, int descuentoCF, int disponible, String tiendaDestino, String fechaPromesa, String messageSuccess) {
        Intrinsics.checkNotNullParameter(idCliente, "idCliente");
        Intrinsics.checkNotNullParameter(idOrden, "idOrden");
        Intrinsics.checkNotNullParameter(barcode, "barcode");
        Intrinsics.checkNotNullParameter(llave, "llave");
        Intrinsics.checkNotNullParameter(talla, "talla");
        Intrinsics.checkNotNullParameter(titulo, "titulo");
        Intrinsics.checkNotNullParameter(imagenURL, "imagenURL");
        Intrinsics.checkNotNullParameter(categoria, "categoria");
        Intrinsics.checkNotNullParameter(tiendaDestino, "tiendaDestino");
        Intrinsics.checkNotNullParameter(fechaPromesa, "fechaPromesa");
        Intrinsics.checkNotNullParameter(messageSuccess, "messageSuccess");
        return new BagDTO(idCliente, idLinea, idOrden, barcode, llave, talla, titulo, imagenURL, categoria, cantidad, precio, prefioOferta, operador, descuentoCF, disponible, tiendaDestino, fechaPromesa, messageSuccess);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BagDTO)) {
            return false;
        }
        BagDTO bagDTO = (BagDTO) other;
        return Intrinsics.areEqual(this.idCliente, bagDTO.idCliente) && Intrinsics.areEqual(this.idLinea, bagDTO.idLinea) && Intrinsics.areEqual(this.idOrden, bagDTO.idOrden) && Intrinsics.areEqual(this.barcode, bagDTO.barcode) && Intrinsics.areEqual(this.llave, bagDTO.llave) && Intrinsics.areEqual(this.talla, bagDTO.talla) && Intrinsics.areEqual(this.titulo, bagDTO.titulo) && Intrinsics.areEqual(this.imagenURL, bagDTO.imagenURL) && Intrinsics.areEqual(this.categoria, bagDTO.categoria) && this.cantidad == bagDTO.cantidad && Double.compare(this.precio, bagDTO.precio) == 0 && Double.compare(this.prefioOferta, bagDTO.prefioOferta) == 0 && Intrinsics.areEqual(this.operador, bagDTO.operador) && this.descuentoCF == bagDTO.descuentoCF && this.disponible == bagDTO.disponible && Intrinsics.areEqual(this.tiendaDestino, bagDTO.tiendaDestino) && Intrinsics.areEqual(this.fechaPromesa, bagDTO.fechaPromesa) && Intrinsics.areEqual(this.messageSuccess, bagDTO.messageSuccess);
    }

    public int hashCode() {
        int hashCode = this.idCliente.hashCode() * 31;
        Integer num = this.idLinea;
        int hashCode2 = (((((((((((((((((((((hashCode + (num == null ? 0 : num.hashCode())) * 31) + this.idOrden.hashCode()) * 31) + this.barcode.hashCode()) * 31) + this.llave.hashCode()) * 31) + this.talla.hashCode()) * 31) + this.titulo.hashCode()) * 31) + this.imagenURL.hashCode()) * 31) + this.categoria.hashCode()) * 31) + Integer.hashCode(this.cantidad)) * 31) + Double.hashCode(this.precio)) * 31) + Double.hashCode(this.prefioOferta)) * 31;
        String str = this.operador;
        return ((((((((((hashCode2 + (str != null ? str.hashCode() : 0)) * 31) + Integer.hashCode(this.descuentoCF)) * 31) + Integer.hashCode(this.disponible)) * 31) + this.tiendaDestino.hashCode()) * 31) + this.fechaPromesa.hashCode()) * 31) + this.messageSuccess.hashCode();
    }

    public String toString() {
        return "BagDTO(idCliente=" + this.idCliente + ", idLinea=" + this.idLinea + ", idOrden=" + this.idOrden + ", barcode=" + this.barcode + ", llave=" + this.llave + ", talla=" + this.talla + ", titulo=" + this.titulo + ", imagenURL=" + this.imagenURL + ", categoria=" + this.categoria + ", cantidad=" + this.cantidad + ", precio=" + this.precio + ", prefioOferta=" + this.prefioOferta + ", operador=" + this.operador + ", descuentoCF=" + this.descuentoCF + ", disponible=" + this.disponible + ", tiendaDestino=" + this.tiendaDestino + ", fechaPromesa=" + this.fechaPromesa + ", messageSuccess=" + this.messageSuccess + ")";
    }

    /* compiled from: BagDTO.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/BagDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/grupopakar/zapateriaspakarapp/dto/BagDTO;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<BagDTO> serializer() {
            return BagDTO$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ BagDTO(int i, String str, Integer num, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i2, double d, double d2, String str9, int i3, int i4, String str10, String str11, String str12, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.idCliente = "";
        } else {
            this.idCliente = str;
        }
        if ((i & 2) == 0) {
            this.idLinea = null;
        } else {
            this.idLinea = num;
        }
        if ((i & 4) == 0) {
            this.idOrden = "";
        } else {
            this.idOrden = str2;
        }
        if ((i & 8) == 0) {
            this.barcode = "";
        } else {
            this.barcode = str3;
        }
        if ((i & 16) == 0) {
            this.llave = "";
        } else {
            this.llave = str4;
        }
        if ((i & 32) == 0) {
            this.talla = "";
        } else {
            this.talla = str5;
        }
        if ((i & 64) == 0) {
            this.titulo = "";
        } else {
            this.titulo = str6;
        }
        if ((i & 128) == 0) {
            this.imagenURL = "";
        } else {
            this.imagenURL = str7;
        }
        if ((i & 256) == 0) {
            this.categoria = "";
        } else {
            this.categoria = str8;
        }
        if ((i & 512) == 0) {
            this.cantidad = 0;
        } else {
            this.cantidad = i2;
        }
        int i5 = i & 1024;
        double d3 = AudioStats.AUDIO_AMPLITUDE_NONE;
        if (i5 == 0) {
            this.precio = AudioStats.AUDIO_AMPLITUDE_NONE;
        } else {
            this.precio = d;
        }
        this.prefioOferta = (i & 2048) != 0 ? d2 : d3;
        if ((i & 4096) == 0) {
            this.operador = null;
        } else {
            this.operador = str9;
        }
        if ((i & 8192) == 0) {
            this.descuentoCF = 0;
        } else {
            this.descuentoCF = i3;
        }
        if ((i & 16384) == 0) {
            this.disponible = 0;
        } else {
            this.disponible = i4;
        }
        if ((32768 & i) == 0) {
            this.tiendaDestino = "";
        } else {
            this.tiendaDestino = str10;
        }
        if ((65536 & i) == 0) {
            this.fechaPromesa = "";
        } else {
            this.fechaPromesa = str11;
        }
        if ((i & 131072) == 0) {
            this.messageSuccess = "";
        } else {
            this.messageSuccess = str12;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$composeApp_release(BagDTO self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.idCliente, "")) {
            output.encodeStringElement(serialDesc, 0, self.idCliente);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.idLinea != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, IntSerializer.INSTANCE, self.idLinea);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.idOrden, "")) {
            output.encodeStringElement(serialDesc, 2, self.idOrden);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.barcode, "")) {
            output.encodeStringElement(serialDesc, 3, self.barcode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.llave, "")) {
            output.encodeStringElement(serialDesc, 4, self.llave);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.talla, "")) {
            output.encodeStringElement(serialDesc, 5, self.talla);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.titulo, "")) {
            output.encodeStringElement(serialDesc, 6, self.titulo);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || !Intrinsics.areEqual(self.imagenURL, "")) {
            output.encodeStringElement(serialDesc, 7, self.imagenURL);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || !Intrinsics.areEqual(self.categoria, "")) {
            output.encodeStringElement(serialDesc, 8, self.categoria);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.cantidad != 0) {
            output.encodeIntElement(serialDesc, 9, self.cantidad);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || Double.compare(self.precio, AudioStats.AUDIO_AMPLITUDE_NONE) != 0) {
            output.encodeDoubleElement(serialDesc, 10, self.precio);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || Double.compare(self.prefioOferta, AudioStats.AUDIO_AMPLITUDE_NONE) != 0) {
            output.encodeDoubleElement(serialDesc, 11, self.prefioOferta);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.operador != null) {
            output.encodeNullableSerializableElement(serialDesc, 12, StringSerializer.INSTANCE, self.operador);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || self.descuentoCF != 0) {
            output.encodeIntElement(serialDesc, 13, self.descuentoCF);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || self.disponible != 0) {
            output.encodeIntElement(serialDesc, 14, self.disponible);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 15) || !Intrinsics.areEqual(self.tiendaDestino, "")) {
            output.encodeStringElement(serialDesc, 15, self.tiendaDestino);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 16) || !Intrinsics.areEqual(self.fechaPromesa, "")) {
            output.encodeStringElement(serialDesc, 16, self.fechaPromesa);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 17) && Intrinsics.areEqual(self.messageSuccess, "")) {
            return;
        }
        output.encodeStringElement(serialDesc, 17, self.messageSuccess);
    }

    public BagDTO(String idCliente, Integer num, String idOrden, String barcode, String llave, String talla, String titulo, String imagenURL, String categoria, int i, double d, double d2, String str, int i2, int i3, String tiendaDestino, String fechaPromesa, String messageSuccess) {
        Intrinsics.checkNotNullParameter(idCliente, "idCliente");
        Intrinsics.checkNotNullParameter(idOrden, "idOrden");
        Intrinsics.checkNotNullParameter(barcode, "barcode");
        Intrinsics.checkNotNullParameter(llave, "llave");
        Intrinsics.checkNotNullParameter(talla, "talla");
        Intrinsics.checkNotNullParameter(titulo, "titulo");
        Intrinsics.checkNotNullParameter(imagenURL, "imagenURL");
        Intrinsics.checkNotNullParameter(categoria, "categoria");
        Intrinsics.checkNotNullParameter(tiendaDestino, "tiendaDestino");
        Intrinsics.checkNotNullParameter(fechaPromesa, "fechaPromesa");
        Intrinsics.checkNotNullParameter(messageSuccess, "messageSuccess");
        this.idCliente = idCliente;
        this.idLinea = num;
        this.idOrden = idOrden;
        this.barcode = barcode;
        this.llave = llave;
        this.talla = talla;
        this.titulo = titulo;
        this.imagenURL = imagenURL;
        this.categoria = categoria;
        this.cantidad = i;
        this.precio = d;
        this.prefioOferta = d2;
        this.operador = str;
        this.descuentoCF = i2;
        this.disponible = i3;
        this.tiendaDestino = tiendaDestino;
        this.fechaPromesa = fechaPromesa;
        this.messageSuccess = messageSuccess;
    }

    public /* synthetic */ BagDTO(String str, Integer num, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, double d, double d2, String str9, int i2, int i3, String str10, String str11, String str12, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? null : num, (i4 & 4) != 0 ? "" : str2, (i4 & 8) != 0 ? "" : str3, (i4 & 16) != 0 ? "" : str4, (i4 & 32) != 0 ? "" : str5, (i4 & 64) != 0 ? "" : str6, (i4 & 128) != 0 ? "" : str7, (i4 & 256) != 0 ? "" : str8, (i4 & 512) != 0 ? 0 : i, (i4 & 1024) != 0 ? 0.0d : d, (i4 & 2048) == 0 ? d2 : AudioStats.AUDIO_AMPLITUDE_NONE, (i4 & 4096) == 0 ? str9 : null, (i4 & 8192) != 0 ? 0 : i2, (i4 & 16384) != 0 ? 0 : i3, (i4 & 32768) != 0 ? "" : str10, (i4 & 65536) != 0 ? "" : str11, (i4 & 131072) == 0 ? str12 : "");
    }

    public final String getIdCliente() {
        return this.idCliente;
    }

    public final Integer getIdLinea() {
        return this.idLinea;
    }

    public final String getIdOrden() {
        return this.idOrden;
    }

    public final String getBarcode() {
        return this.barcode;
    }

    public final String getLlave() {
        return this.llave;
    }

    public final String getTalla() {
        return this.talla;
    }

    public final String getTitulo() {
        return this.titulo;
    }

    public final String getImagenURL() {
        return this.imagenURL;
    }

    public final String getCategoria() {
        return this.categoria;
    }

    public final int getCantidad() {
        return this.cantidad;
    }

    public final void setCantidad(int i) {
        this.cantidad = i;
    }

    public final double getPrecio() {
        return this.precio;
    }

    public final void setPrecio(double d) {
        this.precio = d;
    }

    public final double getPrefioOferta() {
        return this.prefioOferta;
    }

    public final String getOperador() {
        return this.operador;
    }

    public final void setOperador(String str) {
        this.operador = str;
    }

    public final int getDescuentoCF() {
        return this.descuentoCF;
    }

    public final int getDisponible() {
        return this.disponible;
    }

    public final void setDisponible(int i) {
        this.disponible = i;
    }

    public final String getTiendaDestino() {
        return this.tiendaDestino;
    }

    public final void setTiendaDestino(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tiendaDestino = str;
    }

    public final String getFechaPromesa() {
        return this.fechaPromesa;
    }

    public final void setFechaPromesa(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fechaPromesa = str;
    }

    public final String getMessageSuccess() {
        return this.messageSuccess;
    }

    public final void setMessageSuccess(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.messageSuccess = str;
    }
}
