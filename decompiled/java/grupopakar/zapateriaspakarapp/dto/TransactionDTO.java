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

/* compiled from: TransactionDTO.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 >2\u00020\u0001:\u0002=>BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eBY\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\r\u0010\u0012J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0006HÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J\t\u0010-\u001a\u00020\bHÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\fHÆ\u0003JO\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u00101\u001a\u00020\f2\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u00020\bHÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001J%\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u00002\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;H\u0001¢\u0006\u0002\b<R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001e\"\u0004\b\"\u0010 R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0014\"\u0004\b$\u0010\u0016R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006?"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/TransactionDTO;", "", "transaccion", "", "idTienda", "importe", "", "puntosGenerados", "", "puntosRedimidos", "mensaje", "exito", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;DIILjava/lang/String;Z)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;DIILjava/lang/String;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTransaccion", "()Ljava/lang/String;", "setTransaccion", "(Ljava/lang/String;)V", "getIdTienda", "setIdTienda", "getImporte", "()D", "setImporte", "(D)V", "getPuntosGenerados", "()I", "setPuntosGenerados", "(I)V", "getPuntosRedimidos", "setPuntosRedimidos", "getMensaje", "setMensaje", "getExito", "()Z", "setExito", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$composeApp_release", "$serializer", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final /* data */ class TransactionDTO {
    private boolean exito;
    private String idTienda;
    private double importe;
    private String mensaje;
    private int puntosGenerados;
    private int puntosRedimidos;
    private String transaccion;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public TransactionDTO() {
        this((String) null, (String) null, AudioStats.AUDIO_AMPLITUDE_NONE, 0, 0, (String) null, false, 127, (DefaultConstructorMarker) null);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTransaccion() {
        return this.transaccion;
    }

    /* renamed from: component2, reason: from getter */
    public final String getIdTienda() {
        return this.idTienda;
    }

    /* renamed from: component3, reason: from getter */
    public final double getImporte() {
        return this.importe;
    }

    /* renamed from: component4, reason: from getter */
    public final int getPuntosGenerados() {
        return this.puntosGenerados;
    }

    /* renamed from: component5, reason: from getter */
    public final int getPuntosRedimidos() {
        return this.puntosRedimidos;
    }

    /* renamed from: component6, reason: from getter */
    public final String getMensaje() {
        return this.mensaje;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getExito() {
        return this.exito;
    }

    public final TransactionDTO copy(String transaccion, String idTienda, double importe, int puntosGenerados, int puntosRedimidos, String mensaje, boolean exito) {
        Intrinsics.checkNotNullParameter(transaccion, "transaccion");
        Intrinsics.checkNotNullParameter(idTienda, "idTienda");
        Intrinsics.checkNotNullParameter(mensaje, "mensaje");
        return new TransactionDTO(transaccion, idTienda, importe, puntosGenerados, puntosRedimidos, mensaje, exito);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransactionDTO)) {
            return false;
        }
        TransactionDTO transactionDTO = (TransactionDTO) other;
        return Intrinsics.areEqual(this.transaccion, transactionDTO.transaccion) && Intrinsics.areEqual(this.idTienda, transactionDTO.idTienda) && Double.compare(this.importe, transactionDTO.importe) == 0 && this.puntosGenerados == transactionDTO.puntosGenerados && this.puntosRedimidos == transactionDTO.puntosRedimidos && Intrinsics.areEqual(this.mensaje, transactionDTO.mensaje) && this.exito == transactionDTO.exito;
    }

    public int hashCode() {
        return (((((((((((this.transaccion.hashCode() * 31) + this.idTienda.hashCode()) * 31) + Double.hashCode(this.importe)) * 31) + Integer.hashCode(this.puntosGenerados)) * 31) + Integer.hashCode(this.puntosRedimidos)) * 31) + this.mensaje.hashCode()) * 31) + Boolean.hashCode(this.exito);
    }

    public String toString() {
        return "TransactionDTO(transaccion=" + this.transaccion + ", idTienda=" + this.idTienda + ", importe=" + this.importe + ", puntosGenerados=" + this.puntosGenerados + ", puntosRedimidos=" + this.puntosRedimidos + ", mensaje=" + this.mensaje + ", exito=" + this.exito + ")";
    }

    /* compiled from: TransactionDTO.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/TransactionDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/grupopakar/zapateriaspakarapp/dto/TransactionDTO;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<TransactionDTO> serializer() {
            return TransactionDTO$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TransactionDTO(int i, String str, String str2, double d, int i2, int i3, String str3, boolean z, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.transaccion = "";
        } else {
            this.transaccion = str;
        }
        if ((i & 2) == 0) {
            this.idTienda = "";
        } else {
            this.idTienda = str2;
        }
        if ((i & 4) == 0) {
            this.importe = AudioStats.AUDIO_AMPLITUDE_NONE;
        } else {
            this.importe = d;
        }
        if ((i & 8) == 0) {
            this.puntosGenerados = 0;
        } else {
            this.puntosGenerados = i2;
        }
        if ((i & 16) == 0) {
            this.puntosRedimidos = 0;
        } else {
            this.puntosRedimidos = i3;
        }
        if ((i & 32) == 0) {
            this.mensaje = "";
        } else {
            this.mensaje = str3;
        }
        if ((i & 64) == 0) {
            this.exito = false;
        } else {
            this.exito = z;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$composeApp_release(TransactionDTO self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.transaccion, "")) {
            output.encodeStringElement(serialDesc, 0, self.transaccion);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.idTienda, "")) {
            output.encodeStringElement(serialDesc, 1, self.idTienda);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || Double.compare(self.importe, AudioStats.AUDIO_AMPLITUDE_NONE) != 0) {
            output.encodeDoubleElement(serialDesc, 2, self.importe);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.puntosGenerados != 0) {
            output.encodeIntElement(serialDesc, 3, self.puntosGenerados);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.puntosRedimidos != 0) {
            output.encodeIntElement(serialDesc, 4, self.puntosRedimidos);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.mensaje, "")) {
            output.encodeStringElement(serialDesc, 5, self.mensaje);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.exito) {
            output.encodeBooleanElement(serialDesc, 6, self.exito);
        }
    }

    public TransactionDTO(String transaccion, String idTienda, double d, int i, int i2, String mensaje, boolean z) {
        Intrinsics.checkNotNullParameter(transaccion, "transaccion");
        Intrinsics.checkNotNullParameter(idTienda, "idTienda");
        Intrinsics.checkNotNullParameter(mensaje, "mensaje");
        this.transaccion = transaccion;
        this.idTienda = idTienda;
        this.importe = d;
        this.puntosGenerados = i;
        this.puntosRedimidos = i2;
        this.mensaje = mensaje;
        this.exito = z;
    }

    public /* synthetic */ TransactionDTO(String str, String str2, double d, int i, int i2, String str3, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? AudioStats.AUDIO_AMPLITUDE_NONE : d, (i3 & 8) != 0 ? 0 : i, (i3 & 16) != 0 ? 0 : i2, (i3 & 32) == 0 ? str3 : "", (i3 & 64) == 0 ? z : false);
    }

    public final String getTransaccion() {
        return this.transaccion;
    }

    public final void setTransaccion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.transaccion = str;
    }

    public final String getIdTienda() {
        return this.idTienda;
    }

    public final void setIdTienda(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.idTienda = str;
    }

    public final double getImporte() {
        return this.importe;
    }

    public final void setImporte(double d) {
        this.importe = d;
    }

    public final int getPuntosGenerados() {
        return this.puntosGenerados;
    }

    public final void setPuntosGenerados(int i) {
        this.puntosGenerados = i;
    }

    public final int getPuntosRedimidos() {
        return this.puntosRedimidos;
    }

    public final void setPuntosRedimidos(int i) {
        this.puntosRedimidos = i;
    }

    public final String getMensaje() {
        return this.mensaje;
    }

    public final void setMensaje(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mensaje = str;
    }

    public final boolean getExito() {
        return this.exito;
    }

    public final void setExito(boolean z) {
        this.exito = z;
    }
}
