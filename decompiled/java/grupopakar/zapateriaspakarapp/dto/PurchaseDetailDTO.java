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
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: PurchaseDetailDTO.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 >2\u00020\u0001:\u0002=>Bu\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011B\u0081\u0001\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0010\u0010\u0015J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u000eHÆ\u0003J\t\u0010.\u001a\u00020\u000eHÆ\u0003Jw\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u00020\u0003HÖ\u0001J\t\u00104\u001a\u00020\u0005HÖ\u0001J%\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u00002\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;H\u0001¢\u0006\u0002\b<R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"¨\u0006?"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/PurchaseDetailDTO;", "", "idLinea", "", "idOrden", "", OptionalModuleUtils.BARCODE, "llave", "talla", "titulo", "imgenURL", "categoria", "cantidad", "precio", "", "precioOferta", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IDD)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IDDLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getIdLinea", "()I", "getIdOrden", "()Ljava/lang/String;", "getBarcode", "getLlave", "getTalla", "getTitulo", "getImgenURL", "getCategoria", "getCantidad", "getPrecio", "()D", "getPrecioOferta", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$composeApp_release", "$serializer", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final /* data */ class PurchaseDetailDTO {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String barcode;
    private final int cantidad;
    private final String categoria;
    private final int idLinea;
    private final String idOrden;
    private final String imgenURL;
    private final String llave;
    private final double precio;
    private final double precioOferta;
    private final String talla;
    private final String titulo;

    public PurchaseDetailDTO() {
        this(0, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, 2047, (DefaultConstructorMarker) null);
    }

    /* renamed from: component1, reason: from getter */
    public final int getIdLinea() {
        return this.idLinea;
    }

    /* renamed from: component10, reason: from getter */
    public final double getPrecio() {
        return this.precio;
    }

    /* renamed from: component11, reason: from getter */
    public final double getPrecioOferta() {
        return this.precioOferta;
    }

    /* renamed from: component2, reason: from getter */
    public final String getIdOrden() {
        return this.idOrden;
    }

    /* renamed from: component3, reason: from getter */
    public final String getBarcode() {
        return this.barcode;
    }

    /* renamed from: component4, reason: from getter */
    public final String getLlave() {
        return this.llave;
    }

    /* renamed from: component5, reason: from getter */
    public final String getTalla() {
        return this.talla;
    }

    /* renamed from: component6, reason: from getter */
    public final String getTitulo() {
        return this.titulo;
    }

    /* renamed from: component7, reason: from getter */
    public final String getImgenURL() {
        return this.imgenURL;
    }

    /* renamed from: component8, reason: from getter */
    public final String getCategoria() {
        return this.categoria;
    }

    /* renamed from: component9, reason: from getter */
    public final int getCantidad() {
        return this.cantidad;
    }

    public final PurchaseDetailDTO copy(int idLinea, String idOrden, String barcode, String llave, String talla, String titulo, String imgenURL, String categoria, int cantidad, double precio, double precioOferta) {
        Intrinsics.checkNotNullParameter(idOrden, "idOrden");
        Intrinsics.checkNotNullParameter(barcode, "barcode");
        Intrinsics.checkNotNullParameter(llave, "llave");
        Intrinsics.checkNotNullParameter(talla, "talla");
        Intrinsics.checkNotNullParameter(titulo, "titulo");
        Intrinsics.checkNotNullParameter(imgenURL, "imgenURL");
        Intrinsics.checkNotNullParameter(categoria, "categoria");
        return new PurchaseDetailDTO(idLinea, idOrden, barcode, llave, talla, titulo, imgenURL, categoria, cantidad, precio, precioOferta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PurchaseDetailDTO)) {
            return false;
        }
        PurchaseDetailDTO purchaseDetailDTO = (PurchaseDetailDTO) other;
        return this.idLinea == purchaseDetailDTO.idLinea && Intrinsics.areEqual(this.idOrden, purchaseDetailDTO.idOrden) && Intrinsics.areEqual(this.barcode, purchaseDetailDTO.barcode) && Intrinsics.areEqual(this.llave, purchaseDetailDTO.llave) && Intrinsics.areEqual(this.talla, purchaseDetailDTO.talla) && Intrinsics.areEqual(this.titulo, purchaseDetailDTO.titulo) && Intrinsics.areEqual(this.imgenURL, purchaseDetailDTO.imgenURL) && Intrinsics.areEqual(this.categoria, purchaseDetailDTO.categoria) && this.cantidad == purchaseDetailDTO.cantidad && Double.compare(this.precio, purchaseDetailDTO.precio) == 0 && Double.compare(this.precioOferta, purchaseDetailDTO.precioOferta) == 0;
    }

    public int hashCode() {
        return (((((((((((((((((((Integer.hashCode(this.idLinea) * 31) + this.idOrden.hashCode()) * 31) + this.barcode.hashCode()) * 31) + this.llave.hashCode()) * 31) + this.talla.hashCode()) * 31) + this.titulo.hashCode()) * 31) + this.imgenURL.hashCode()) * 31) + this.categoria.hashCode()) * 31) + Integer.hashCode(this.cantidad)) * 31) + Double.hashCode(this.precio)) * 31) + Double.hashCode(this.precioOferta);
    }

    public String toString() {
        return "PurchaseDetailDTO(idLinea=" + this.idLinea + ", idOrden=" + this.idOrden + ", barcode=" + this.barcode + ", llave=" + this.llave + ", talla=" + this.talla + ", titulo=" + this.titulo + ", imgenURL=" + this.imgenURL + ", categoria=" + this.categoria + ", cantidad=" + this.cantidad + ", precio=" + this.precio + ", precioOferta=" + this.precioOferta + ")";
    }

    /* compiled from: PurchaseDetailDTO.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/PurchaseDetailDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/grupopakar/zapateriaspakarapp/dto/PurchaseDetailDTO;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<PurchaseDetailDTO> serializer() {
            return PurchaseDetailDTO$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PurchaseDetailDTO(int i, int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i3, double d, double d2, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.idLinea = 0;
        } else {
            this.idLinea = i2;
        }
        if ((i & 2) == 0) {
            this.idOrden = "";
        } else {
            this.idOrden = str;
        }
        if ((i & 4) == 0) {
            this.barcode = "";
        } else {
            this.barcode = str2;
        }
        if ((i & 8) == 0) {
            this.llave = "";
        } else {
            this.llave = str3;
        }
        if ((i & 16) == 0) {
            this.talla = "";
        } else {
            this.talla = str4;
        }
        if ((i & 32) == 0) {
            this.titulo = "";
        } else {
            this.titulo = str5;
        }
        if ((i & 64) == 0) {
            this.imgenURL = "";
        } else {
            this.imgenURL = str6;
        }
        if ((i & 128) == 0) {
            this.categoria = "";
        } else {
            this.categoria = str7;
        }
        if ((i & 256) == 0) {
            this.cantidad = 0;
        } else {
            this.cantidad = i3;
        }
        if ((i & 512) == 0) {
            this.precio = AudioStats.AUDIO_AMPLITUDE_NONE;
        } else {
            this.precio = d;
        }
        if ((i & 1024) == 0) {
            this.precioOferta = AudioStats.AUDIO_AMPLITUDE_NONE;
        } else {
            this.precioOferta = d2;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$composeApp_release(PurchaseDetailDTO self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.idLinea != 0) {
            output.encodeIntElement(serialDesc, 0, self.idLinea);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.idOrden, "")) {
            output.encodeStringElement(serialDesc, 1, self.idOrden);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.barcode, "")) {
            output.encodeStringElement(serialDesc, 2, self.barcode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.llave, "")) {
            output.encodeStringElement(serialDesc, 3, self.llave);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.talla, "")) {
            output.encodeStringElement(serialDesc, 4, self.talla);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.titulo, "")) {
            output.encodeStringElement(serialDesc, 5, self.titulo);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.imgenURL, "")) {
            output.encodeStringElement(serialDesc, 6, self.imgenURL);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || !Intrinsics.areEqual(self.categoria, "")) {
            output.encodeStringElement(serialDesc, 7, self.categoria);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.cantidad != 0) {
            output.encodeIntElement(serialDesc, 8, self.cantidad);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || Double.compare(self.precio, AudioStats.AUDIO_AMPLITUDE_NONE) != 0) {
            output.encodeDoubleElement(serialDesc, 9, self.precio);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 10) && Double.compare(self.precioOferta, AudioStats.AUDIO_AMPLITUDE_NONE) == 0) {
            return;
        }
        output.encodeDoubleElement(serialDesc, 10, self.precioOferta);
    }

    public PurchaseDetailDTO(int i, String idOrden, String barcode, String llave, String talla, String titulo, String imgenURL, String categoria, int i2, double d, double d2) {
        Intrinsics.checkNotNullParameter(idOrden, "idOrden");
        Intrinsics.checkNotNullParameter(barcode, "barcode");
        Intrinsics.checkNotNullParameter(llave, "llave");
        Intrinsics.checkNotNullParameter(talla, "talla");
        Intrinsics.checkNotNullParameter(titulo, "titulo");
        Intrinsics.checkNotNullParameter(imgenURL, "imgenURL");
        Intrinsics.checkNotNullParameter(categoria, "categoria");
        this.idLinea = i;
        this.idOrden = idOrden;
        this.barcode = barcode;
        this.llave = llave;
        this.talla = talla;
        this.titulo = titulo;
        this.imgenURL = imgenURL;
        this.categoria = categoria;
        this.cantidad = i2;
        this.precio = d;
        this.precioOferta = d2;
    }

    public /* synthetic */ PurchaseDetailDTO(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i2, double d, double d2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? "" : str2, (i3 & 8) != 0 ? "" : str3, (i3 & 16) != 0 ? "" : str4, (i3 & 32) != 0 ? "" : str5, (i3 & 64) != 0 ? "" : str6, (i3 & 128) == 0 ? str7 : "", (i3 & 256) == 0 ? i2 : 0, (i3 & 512) != 0 ? 0.0d : d, (i3 & 1024) == 0 ? d2 : AudioStats.AUDIO_AMPLITUDE_NONE);
    }

    public final int getIdLinea() {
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

    public final String getImgenURL() {
        return this.imgenURL;
    }

    public final String getCategoria() {
        return this.categoria;
    }

    public final int getCantidad() {
        return this.cantidad;
    }

    public final double getPrecio() {
        return this.precio;
    }

    public final double getPrecioOferta() {
        return this.precioOferta;
    }
}
