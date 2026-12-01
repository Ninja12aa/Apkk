package com.grupopakar.zapateriaspakarapp.dto;

import androidx.camera.video.AudioStats;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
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

/* compiled from: LoyaltyClientDTO.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 L2\u00020\u0001:\u0002KLBw\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011B\u0083\u0001\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0010\u0010\u0015J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u000bHÆ\u0003J\t\u0010:\u001a\u00020\rHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010<\u001a\u00020\rHÆ\u0003Jy\u0010=\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\rHÆ\u0001J\u0013\u0010>\u001a\u00020?2\b\u0010@\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010A\u001a\u00020\u000bHÖ\u0001J\t\u0010B\u001a\u00020\u0003HÖ\u0001J%\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020\u00002\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020IH\u0001¢\u0006\u0002\bJR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0017\"\u0004\b\u001f\u0010\u0019R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0017\"\u0004\b!\u0010\u0019R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0017\"\u0004\b#\u0010\u0019R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0017\"\u0004\b%\u0010\u0019R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0017\"\u0004\b/\u0010\u0019R\u001a\u0010\u000f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010+\"\u0004\b1\u0010-¨\u0006M"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/LoyaltyClientDTO;", "", "idCliente", "", "nombres", "apellidos", "telefono", "codigoPostal", "correo", "esquemaNombre", Strings.lb_puntos, "", "equivalencia", "", "fechaUltimoCambio", "acumuladoCompra", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IDLjava/lang/String;D)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IDLjava/lang/String;DLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getIdCliente", "()Ljava/lang/String;", "setIdCliente", "(Ljava/lang/String;)V", "getNombres", "setNombres", "getApellidos", "setApellidos", "getTelefono", "setTelefono", "getCodigoPostal", "setCodigoPostal", "getCorreo", "setCorreo", "getEsquemaNombre", "setEsquemaNombre", "getPuntos", "()I", "setPuntos", "(I)V", "getEquivalencia", "()D", "setEquivalencia", "(D)V", "getFechaUltimoCambio", "setFechaUltimoCambio", "getAcumuladoCompra", "setAcumuladoCompra", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$composeApp_release", "$serializer", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final /* data */ class LoyaltyClientDTO {
    private double acumuladoCompra;
    private String apellidos;
    private String codigoPostal;
    private String correo;
    private double equivalencia;
    private String esquemaNombre;
    private String fechaUltimoCambio;
    private String idCliente;
    private String nombres;
    private int puntos;
    private String telefono;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public LoyaltyClientDTO() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, AudioStats.AUDIO_AMPLITUDE_NONE, (String) null, AudioStats.AUDIO_AMPLITUDE_NONE, 2047, (DefaultConstructorMarker) null);
    }

    /* renamed from: component1, reason: from getter */
    public final String getIdCliente() {
        return this.idCliente;
    }

    /* renamed from: component10, reason: from getter */
    public final String getFechaUltimoCambio() {
        return this.fechaUltimoCambio;
    }

    /* renamed from: component11, reason: from getter */
    public final double getAcumuladoCompra() {
        return this.acumuladoCompra;
    }

    /* renamed from: component2, reason: from getter */
    public final String getNombres() {
        return this.nombres;
    }

    /* renamed from: component3, reason: from getter */
    public final String getApellidos() {
        return this.apellidos;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTelefono() {
        return this.telefono;
    }

    /* renamed from: component5, reason: from getter */
    public final String getCodigoPostal() {
        return this.codigoPostal;
    }

    /* renamed from: component6, reason: from getter */
    public final String getCorreo() {
        return this.correo;
    }

    /* renamed from: component7, reason: from getter */
    public final String getEsquemaNombre() {
        return this.esquemaNombre;
    }

    /* renamed from: component8, reason: from getter */
    public final int getPuntos() {
        return this.puntos;
    }

    /* renamed from: component9, reason: from getter */
    public final double getEquivalencia() {
        return this.equivalencia;
    }

    public final LoyaltyClientDTO copy(String idCliente, String nombres, String apellidos, String telefono, String codigoPostal, String correo, String esquemaNombre, int puntos, double equivalencia, String fechaUltimoCambio, double acumuladoCompra) {
        Intrinsics.checkNotNullParameter(idCliente, "idCliente");
        Intrinsics.checkNotNullParameter(nombres, "nombres");
        Intrinsics.checkNotNullParameter(apellidos, "apellidos");
        Intrinsics.checkNotNullParameter(telefono, "telefono");
        Intrinsics.checkNotNullParameter(codigoPostal, "codigoPostal");
        Intrinsics.checkNotNullParameter(correo, "correo");
        Intrinsics.checkNotNullParameter(esquemaNombre, "esquemaNombre");
        return new LoyaltyClientDTO(idCliente, nombres, apellidos, telefono, codigoPostal, correo, esquemaNombre, puntos, equivalencia, fechaUltimoCambio, acumuladoCompra);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoyaltyClientDTO)) {
            return false;
        }
        LoyaltyClientDTO loyaltyClientDTO = (LoyaltyClientDTO) other;
        return Intrinsics.areEqual(this.idCliente, loyaltyClientDTO.idCliente) && Intrinsics.areEqual(this.nombres, loyaltyClientDTO.nombres) && Intrinsics.areEqual(this.apellidos, loyaltyClientDTO.apellidos) && Intrinsics.areEqual(this.telefono, loyaltyClientDTO.telefono) && Intrinsics.areEqual(this.codigoPostal, loyaltyClientDTO.codigoPostal) && Intrinsics.areEqual(this.correo, loyaltyClientDTO.correo) && Intrinsics.areEqual(this.esquemaNombre, loyaltyClientDTO.esquemaNombre) && this.puntos == loyaltyClientDTO.puntos && Double.compare(this.equivalencia, loyaltyClientDTO.equivalencia) == 0 && Intrinsics.areEqual(this.fechaUltimoCambio, loyaltyClientDTO.fechaUltimoCambio) && Double.compare(this.acumuladoCompra, loyaltyClientDTO.acumuladoCompra) == 0;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((((this.idCliente.hashCode() * 31) + this.nombres.hashCode()) * 31) + this.apellidos.hashCode()) * 31) + this.telefono.hashCode()) * 31) + this.codigoPostal.hashCode()) * 31) + this.correo.hashCode()) * 31) + this.esquemaNombre.hashCode()) * 31) + Integer.hashCode(this.puntos)) * 31) + Double.hashCode(this.equivalencia)) * 31;
        String str = this.fechaUltimoCambio;
        return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Double.hashCode(this.acumuladoCompra);
    }

    public String toString() {
        return "LoyaltyClientDTO(idCliente=" + this.idCliente + ", nombres=" + this.nombres + ", apellidos=" + this.apellidos + ", telefono=" + this.telefono + ", codigoPostal=" + this.codigoPostal + ", correo=" + this.correo + ", esquemaNombre=" + this.esquemaNombre + ", puntos=" + this.puntos + ", equivalencia=" + this.equivalencia + ", fechaUltimoCambio=" + this.fechaUltimoCambio + ", acumuladoCompra=" + this.acumuladoCompra + ")";
    }

    /* compiled from: LoyaltyClientDTO.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/LoyaltyClientDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/grupopakar/zapateriaspakarapp/dto/LoyaltyClientDTO;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<LoyaltyClientDTO> serializer() {
            return LoyaltyClientDTO$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ LoyaltyClientDTO(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i2, double d, String str8, double d2, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.idCliente = "";
        } else {
            this.idCliente = str;
        }
        if ((i & 2) == 0) {
            this.nombres = "";
        } else {
            this.nombres = str2;
        }
        if ((i & 4) == 0) {
            this.apellidos = "";
        } else {
            this.apellidos = str3;
        }
        if ((i & 8) == 0) {
            this.telefono = "";
        } else {
            this.telefono = str4;
        }
        if ((i & 16) == 0) {
            this.codigoPostal = "";
        } else {
            this.codigoPostal = str5;
        }
        if ((i & 32) == 0) {
            this.correo = "";
        } else {
            this.correo = str6;
        }
        if ((i & 64) == 0) {
            this.esquemaNombre = "";
        } else {
            this.esquemaNombre = str7;
        }
        this.puntos = (i & 128) == 0 ? 0 : i2;
        if ((i & 256) == 0) {
            this.equivalencia = AudioStats.AUDIO_AMPLITUDE_NONE;
        } else {
            this.equivalencia = d;
        }
        this.fechaUltimoCambio = (i & 512) == 0 ? null : str8;
        if ((i & 1024) == 0) {
            this.acumuladoCompra = AudioStats.AUDIO_AMPLITUDE_NONE;
        } else {
            this.acumuladoCompra = d2;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$composeApp_release(LoyaltyClientDTO self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.idCliente, "")) {
            output.encodeStringElement(serialDesc, 0, self.idCliente);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.nombres, "")) {
            output.encodeStringElement(serialDesc, 1, self.nombres);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.apellidos, "")) {
            output.encodeStringElement(serialDesc, 2, self.apellidos);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.telefono, "")) {
            output.encodeStringElement(serialDesc, 3, self.telefono);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.codigoPostal, "")) {
            output.encodeStringElement(serialDesc, 4, self.codigoPostal);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.correo, "")) {
            output.encodeStringElement(serialDesc, 5, self.correo);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.esquemaNombre, "")) {
            output.encodeStringElement(serialDesc, 6, self.esquemaNombre);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.puntos != 0) {
            output.encodeIntElement(serialDesc, 7, self.puntos);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || Double.compare(self.equivalencia, AudioStats.AUDIO_AMPLITUDE_NONE) != 0) {
            output.encodeDoubleElement(serialDesc, 8, self.equivalencia);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.fechaUltimoCambio != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, StringSerializer.INSTANCE, self.fechaUltimoCambio);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 10) && Double.compare(self.acumuladoCompra, AudioStats.AUDIO_AMPLITUDE_NONE) == 0) {
            return;
        }
        output.encodeDoubleElement(serialDesc, 10, self.acumuladoCompra);
    }

    public LoyaltyClientDTO(String idCliente, String nombres, String apellidos, String telefono, String codigoPostal, String correo, String esquemaNombre, int i, double d, String str, double d2) {
        Intrinsics.checkNotNullParameter(idCliente, "idCliente");
        Intrinsics.checkNotNullParameter(nombres, "nombres");
        Intrinsics.checkNotNullParameter(apellidos, "apellidos");
        Intrinsics.checkNotNullParameter(telefono, "telefono");
        Intrinsics.checkNotNullParameter(codigoPostal, "codigoPostal");
        Intrinsics.checkNotNullParameter(correo, "correo");
        Intrinsics.checkNotNullParameter(esquemaNombre, "esquemaNombre");
        this.idCliente = idCliente;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.telefono = telefono;
        this.codigoPostal = codigoPostal;
        this.correo = correo;
        this.esquemaNombre = esquemaNombre;
        this.puntos = i;
        this.equivalencia = d;
        this.fechaUltimoCambio = str;
        this.acumuladoCompra = d2;
    }

    public /* synthetic */ LoyaltyClientDTO(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, double d, String str8, double d2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? "" : str6, (i2 & 64) == 0 ? str7 : "", (i2 & 128) != 0 ? 0 : i, (i2 & 256) != 0 ? 0.0d : d, (i2 & 512) != 0 ? null : str8, (i2 & 1024) == 0 ? d2 : AudioStats.AUDIO_AMPLITUDE_NONE);
    }

    public final String getIdCliente() {
        return this.idCliente;
    }

    public final void setIdCliente(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.idCliente = str;
    }

    public final String getNombres() {
        return this.nombres;
    }

    public final void setNombres(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nombres = str;
    }

    public final String getApellidos() {
        return this.apellidos;
    }

    public final void setApellidos(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.apellidos = str;
    }

    public final String getTelefono() {
        return this.telefono;
    }

    public final void setTelefono(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.telefono = str;
    }

    public final String getCodigoPostal() {
        return this.codigoPostal;
    }

    public final void setCodigoPostal(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.codigoPostal = str;
    }

    public final String getCorreo() {
        return this.correo;
    }

    public final void setCorreo(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.correo = str;
    }

    public final String getEsquemaNombre() {
        return this.esquemaNombre;
    }

    public final void setEsquemaNombre(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.esquemaNombre = str;
    }

    public final int getPuntos() {
        return this.puntos;
    }

    public final void setPuntos(int i) {
        this.puntos = i;
    }

    public final double getEquivalencia() {
        return this.equivalencia;
    }

    public final void setEquivalencia(double d) {
        this.equivalencia = d;
    }

    public final String getFechaUltimoCambio() {
        return this.fechaUltimoCambio;
    }

    public final void setFechaUltimoCambio(String str) {
        this.fechaUltimoCambio = str;
    }

    public final double getAcumuladoCompra() {
        return this.acumuladoCompra;
    }

    public final void setAcumuladoCompra(double d) {
        this.acumuladoCompra = d;
    }
}
