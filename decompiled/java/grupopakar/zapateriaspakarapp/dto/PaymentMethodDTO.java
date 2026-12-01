package com.grupopakar.zapateriaspakarapp.dto;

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

/* compiled from: PaymentMethodDTO.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 72\u00020\u0001:\u000267BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fBm\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\f\u001a\u00020\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u000e\u0010\u0013J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\tHÆ\u0003J\t\u0010%\u001a\u00020\tHÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003Jc\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u0005HÆ\u0001J\u0013\u0010*\u001a\u00020\t2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\u0003HÖ\u0001J\t\u0010-\u001a\u00020\u0005HÖ\u0001J%\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u00002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000204H\u0001¢\u0006\u0002\b5R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017¨\u00068"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/PaymentMethodDTO;", "", "idFormaPago", "", "nombre", "", "descripcion", "tipo", "conciliacion", "", "comprobante", "referencia", "activo", "empresa", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;ZLjava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;ZLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getIdFormaPago", "()I", "getNombre", "()Ljava/lang/String;", "getDescripcion", "getTipo", "getConciliacion", "()Z", "getComprobante", "getReferencia", "getActivo", "getEmpresa", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$composeApp_release", "$serializer", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final /* data */ class PaymentMethodDTO {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean activo;
    private final boolean comprobante;
    private final boolean conciliacion;
    private final String descripcion;
    private final String empresa;
    private final int idFormaPago;
    private final String nombre;
    private final String referencia;
    private final String tipo;

    /* renamed from: component1, reason: from getter */
    public final int getIdFormaPago() {
        return this.idFormaPago;
    }

    /* renamed from: component2, reason: from getter */
    public final String getNombre() {
        return this.nombre;
    }

    /* renamed from: component3, reason: from getter */
    public final String getDescripcion() {
        return this.descripcion;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTipo() {
        return this.tipo;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getConciliacion() {
        return this.conciliacion;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getComprobante() {
        return this.comprobante;
    }

    /* renamed from: component7, reason: from getter */
    public final String getReferencia() {
        return this.referencia;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getActivo() {
        return this.activo;
    }

    /* renamed from: component9, reason: from getter */
    public final String getEmpresa() {
        return this.empresa;
    }

    public final PaymentMethodDTO copy(int idFormaPago, String nombre, String descripcion, String tipo, boolean conciliacion, boolean comprobante, String referencia, boolean activo, String empresa) {
        Intrinsics.checkNotNullParameter(nombre, "nombre");
        Intrinsics.checkNotNullParameter(descripcion, "descripcion");
        Intrinsics.checkNotNullParameter(tipo, "tipo");
        Intrinsics.checkNotNullParameter(referencia, "referencia");
        Intrinsics.checkNotNullParameter(empresa, "empresa");
        return new PaymentMethodDTO(idFormaPago, nombre, descripcion, tipo, conciliacion, comprobante, referencia, activo, empresa);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentMethodDTO)) {
            return false;
        }
        PaymentMethodDTO paymentMethodDTO = (PaymentMethodDTO) other;
        return this.idFormaPago == paymentMethodDTO.idFormaPago && Intrinsics.areEqual(this.nombre, paymentMethodDTO.nombre) && Intrinsics.areEqual(this.descripcion, paymentMethodDTO.descripcion) && Intrinsics.areEqual(this.tipo, paymentMethodDTO.tipo) && this.conciliacion == paymentMethodDTO.conciliacion && this.comprobante == paymentMethodDTO.comprobante && Intrinsics.areEqual(this.referencia, paymentMethodDTO.referencia) && this.activo == paymentMethodDTO.activo && Intrinsics.areEqual(this.empresa, paymentMethodDTO.empresa);
    }

    public int hashCode() {
        return (((((((((((((((Integer.hashCode(this.idFormaPago) * 31) + this.nombre.hashCode()) * 31) + this.descripcion.hashCode()) * 31) + this.tipo.hashCode()) * 31) + Boolean.hashCode(this.conciliacion)) * 31) + Boolean.hashCode(this.comprobante)) * 31) + this.referencia.hashCode()) * 31) + Boolean.hashCode(this.activo)) * 31) + this.empresa.hashCode();
    }

    public String toString() {
        return "PaymentMethodDTO(idFormaPago=" + this.idFormaPago + ", nombre=" + this.nombre + ", descripcion=" + this.descripcion + ", tipo=" + this.tipo + ", conciliacion=" + this.conciliacion + ", comprobante=" + this.comprobante + ", referencia=" + this.referencia + ", activo=" + this.activo + ", empresa=" + this.empresa + ")";
    }

    /* compiled from: PaymentMethodDTO.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/PaymentMethodDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/grupopakar/zapateriaspakarapp/dto/PaymentMethodDTO;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<PaymentMethodDTO> serializer() {
            return PaymentMethodDTO$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PaymentMethodDTO(int i, int i2, String str, String str2, String str3, boolean z, boolean z2, String str4, boolean z3, String str5, SerializationConstructorMarker serializationConstructorMarker) {
        if (439 != (i & 439)) {
            PluginExceptionsKt.throwMissingFieldException(i, 439, PaymentMethodDTO$$serializer.INSTANCE.getDescriptor());
        }
        this.idFormaPago = i2;
        this.nombre = str;
        this.descripcion = str2;
        if ((i & 8) == 0) {
            this.tipo = "";
        } else {
            this.tipo = str3;
        }
        this.conciliacion = z;
        this.comprobante = z2;
        if ((i & 64) == 0) {
            this.referencia = "";
        } else {
            this.referencia = str4;
        }
        this.activo = z3;
        this.empresa = str5;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$composeApp_release(PaymentMethodDTO self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeIntElement(serialDesc, 0, self.idFormaPago);
        output.encodeStringElement(serialDesc, 1, self.nombre);
        output.encodeStringElement(serialDesc, 2, self.descripcion);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.tipo, "")) {
            output.encodeStringElement(serialDesc, 3, self.tipo);
        }
        output.encodeBooleanElement(serialDesc, 4, self.conciliacion);
        output.encodeBooleanElement(serialDesc, 5, self.comprobante);
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.referencia, "")) {
            output.encodeStringElement(serialDesc, 6, self.referencia);
        }
        output.encodeBooleanElement(serialDesc, 7, self.activo);
        output.encodeStringElement(serialDesc, 8, self.empresa);
    }

    public PaymentMethodDTO(int i, String nombre, String descripcion, String tipo, boolean z, boolean z2, String referencia, boolean z3, String empresa) {
        Intrinsics.checkNotNullParameter(nombre, "nombre");
        Intrinsics.checkNotNullParameter(descripcion, "descripcion");
        Intrinsics.checkNotNullParameter(tipo, "tipo");
        Intrinsics.checkNotNullParameter(referencia, "referencia");
        Intrinsics.checkNotNullParameter(empresa, "empresa");
        this.idFormaPago = i;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.tipo = tipo;
        this.conciliacion = z;
        this.comprobante = z2;
        this.referencia = referencia;
        this.activo = z3;
        this.empresa = empresa;
    }

    public /* synthetic */ PaymentMethodDTO(int i, String str, String str2, String str3, boolean z, boolean z2, String str4, boolean z3, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, str2, (i2 & 8) != 0 ? "" : str3, z, z2, (i2 & 64) != 0 ? "" : str4, z3, str5);
    }

    public final int getIdFormaPago() {
        return this.idFormaPago;
    }

    public final String getNombre() {
        return this.nombre;
    }

    public final String getDescripcion() {
        return this.descripcion;
    }

    public final String getTipo() {
        return this.tipo;
    }

    public final boolean getConciliacion() {
        return this.conciliacion;
    }

    public final boolean getComprobante() {
        return this.comprobante;
    }

    public final String getReferencia() {
        return this.referencia;
    }

    public final boolean getActivo() {
        return this.activo;
    }

    public final String getEmpresa() {
        return this.empresa;
    }
}
