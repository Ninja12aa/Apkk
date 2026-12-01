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
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: SizeDTO.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 42\u00020\u0001:\u000234B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bBG\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u000fJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J;\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u0005HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001J%\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0001¢\u0006\u0002\b2R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001d¨\u00065"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/SizeDTO;", "", "talla", "", "cantidad", "", "codigoVariante", "precio", "", "precioOferta", "<init>", "(Ljava/lang/String;ILjava/lang/String;DD)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;ILjava/lang/String;DDLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTalla", "()Ljava/lang/String;", "setTalla", "(Ljava/lang/String;)V", "getCantidad", "()I", "setCantidad", "(I)V", "getCodigoVariante", "setCodigoVariante", "getPrecio", "()D", "setPrecio", "(D)V", "getPrecioOferta", "setPrecioOferta", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$composeApp_release", "$serializer", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final /* data */ class SizeDTO {
    private int cantidad;
    private String codigoVariante;
    private double precio;
    private double precioOferta;
    private String talla;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public static /* synthetic */ SizeDTO copy$default(SizeDTO sizeDTO, String str, int i, String str2, double d, double d2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = sizeDTO.talla;
        }
        if ((i2 & 2) != 0) {
            i = sizeDTO.cantidad;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            str2 = sizeDTO.codigoVariante;
        }
        String str3 = str2;
        if ((i2 & 8) != 0) {
            d = sizeDTO.precio;
        }
        double d3 = d;
        if ((i2 & 16) != 0) {
            d2 = sizeDTO.precioOferta;
        }
        return sizeDTO.copy(str, i3, str3, d3, d2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTalla() {
        return this.talla;
    }

    /* renamed from: component2, reason: from getter */
    public final int getCantidad() {
        return this.cantidad;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCodigoVariante() {
        return this.codigoVariante;
    }

    /* renamed from: component4, reason: from getter */
    public final double getPrecio() {
        return this.precio;
    }

    /* renamed from: component5, reason: from getter */
    public final double getPrecioOferta() {
        return this.precioOferta;
    }

    public final SizeDTO copy(String talla, int cantidad, String codigoVariante, double precio, double precioOferta) {
        Intrinsics.checkNotNullParameter(talla, "talla");
        Intrinsics.checkNotNullParameter(codigoVariante, "codigoVariante");
        return new SizeDTO(talla, cantidad, codigoVariante, precio, precioOferta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SizeDTO)) {
            return false;
        }
        SizeDTO sizeDTO = (SizeDTO) other;
        return Intrinsics.areEqual(this.talla, sizeDTO.talla) && this.cantidad == sizeDTO.cantidad && Intrinsics.areEqual(this.codigoVariante, sizeDTO.codigoVariante) && Double.compare(this.precio, sizeDTO.precio) == 0 && Double.compare(this.precioOferta, sizeDTO.precioOferta) == 0;
    }

    public int hashCode() {
        return (((((((this.talla.hashCode() * 31) + Integer.hashCode(this.cantidad)) * 31) + this.codigoVariante.hashCode()) * 31) + Double.hashCode(this.precio)) * 31) + Double.hashCode(this.precioOferta);
    }

    public String toString() {
        return "SizeDTO(talla=" + this.talla + ", cantidad=" + this.cantidad + ", codigoVariante=" + this.codigoVariante + ", precio=" + this.precio + ", precioOferta=" + this.precioOferta + ")";
    }

    /* compiled from: SizeDTO.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/SizeDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/grupopakar/zapateriaspakarapp/dto/SizeDTO;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<SizeDTO> serializer() {
            return SizeDTO$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ SizeDTO(int i, String str, int i2, String str2, double d, double d2, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, SizeDTO$$serializer.INSTANCE.getDescriptor());
        }
        this.talla = str;
        if ((i & 2) == 0) {
            this.cantidad = 0;
        } else {
            this.cantidad = i2;
        }
        if ((i & 4) == 0) {
            this.codigoVariante = "";
        } else {
            this.codigoVariante = str2;
        }
        if ((i & 8) == 0) {
            this.precio = AudioStats.AUDIO_AMPLITUDE_NONE;
        } else {
            this.precio = d;
        }
        if ((i & 16) == 0) {
            this.precioOferta = AudioStats.AUDIO_AMPLITUDE_NONE;
        } else {
            this.precioOferta = d2;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$composeApp_release(SizeDTO self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.talla);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.cantidad != 0) {
            output.encodeIntElement(serialDesc, 1, self.cantidad);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.codigoVariante, "")) {
            output.encodeStringElement(serialDesc, 2, self.codigoVariante);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || Double.compare(self.precio, AudioStats.AUDIO_AMPLITUDE_NONE) != 0) {
            output.encodeDoubleElement(serialDesc, 3, self.precio);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 4) && Double.compare(self.precioOferta, AudioStats.AUDIO_AMPLITUDE_NONE) == 0) {
            return;
        }
        output.encodeDoubleElement(serialDesc, 4, self.precioOferta);
    }

    public SizeDTO(String talla, int i, String codigoVariante, double d, double d2) {
        Intrinsics.checkNotNullParameter(talla, "talla");
        Intrinsics.checkNotNullParameter(codigoVariante, "codigoVariante");
        this.talla = talla;
        this.cantidad = i;
        this.codigoVariante = codigoVariante;
        this.precio = d;
        this.precioOferta = d2;
    }

    public final String getTalla() {
        return this.talla;
    }

    public final void setTalla(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.talla = str;
    }

    public final int getCantidad() {
        return this.cantidad;
    }

    public final void setCantidad(int i) {
        this.cantidad = i;
    }

    public /* synthetic */ SizeDTO(String str, int i, String str2, double d, double d2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? 0.0d : d, (i2 & 16) == 0 ? d2 : AudioStats.AUDIO_AMPLITUDE_NONE);
    }

    public final String getCodigoVariante() {
        return this.codigoVariante;
    }

    public final void setCodigoVariante(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.codigoVariante = str;
    }

    public final double getPrecio() {
        return this.precio;
    }

    public final void setPrecio(double d) {
        this.precio = d;
    }

    public final double getPrecioOferta() {
        return this.precioOferta;
    }

    public final void setPrecioOferta(double d) {
        this.precioOferta = d;
    }
}
