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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: PointsHistoryDTO.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 <2\u00020\u0001:\u0002;<Bc\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010Bm\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000f\u0010\u0014J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0018J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\t\u0010'\u001a\u00020\u0006HÆ\u0003J\t\u0010(\u001a\u00020\u0006HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u000bHÆ\u0003J\t\u0010+\u001a\u00020\u0006HÆ\u0003J\t\u0010,\u001a\u00020\u000eHÆ\u0003Jj\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001¢\u0006\u0002\u0010.J\u0013\u0010/\u001a\u00020\u000e2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020\u0003HÖ\u0001J\t\u00102\u001a\u00020\u0006HÖ\u0001J%\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u00002\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000209H\u0001¢\u0006\u0002\b:R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u0006="}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/PointsHistoryDTO;", "", "id", "", "idTransaccion", "ticket", "", "fechaMovimiento", "nombreTipoMovimiento", Strings.lb_puntos, "equivalencia", "", "fechaVencimiento", "vencido", "", "<init>", "(ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IDLjava/lang/String;Z)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IDLjava/lang/String;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()I", "getIdTransaccion", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTicket", "()Ljava/lang/String;", "getFechaMovimiento", "getNombreTipoMovimiento", "getPuntos", "getEquivalencia", "()D", "getFechaVencimiento", "getVencido", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IDLjava/lang/String;Z)Lcom/grupopakar/zapateriaspakarapp/dto/PointsHistoryDTO;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$composeApp_release", "$serializer", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final /* data */ class PointsHistoryDTO {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final double equivalencia;
    private final String fechaMovimiento;
    private final String fechaVencimiento;
    private final int id;
    private final Integer idTransaccion;
    private final String nombreTipoMovimiento;
    private final int puntos;
    private final String ticket;
    private final boolean vencido;

    public PointsHistoryDTO() {
        this(0, (Integer) null, (String) null, (String) null, (String) null, 0, AudioStats.AUDIO_AMPLITUDE_NONE, (String) null, false, 511, (DefaultConstructorMarker) null);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getIdTransaccion() {
        return this.idTransaccion;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTicket() {
        return this.ticket;
    }

    /* renamed from: component4, reason: from getter */
    public final String getFechaMovimiento() {
        return this.fechaMovimiento;
    }

    /* renamed from: component5, reason: from getter */
    public final String getNombreTipoMovimiento() {
        return this.nombreTipoMovimiento;
    }

    /* renamed from: component6, reason: from getter */
    public final int getPuntos() {
        return this.puntos;
    }

    /* renamed from: component7, reason: from getter */
    public final double getEquivalencia() {
        return this.equivalencia;
    }

    /* renamed from: component8, reason: from getter */
    public final String getFechaVencimiento() {
        return this.fechaVencimiento;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getVencido() {
        return this.vencido;
    }

    public final PointsHistoryDTO copy(int id, Integer idTransaccion, String ticket, String fechaMovimiento, String nombreTipoMovimiento, int puntos, double equivalencia, String fechaVencimiento, boolean vencido) {
        Intrinsics.checkNotNullParameter(ticket, "ticket");
        Intrinsics.checkNotNullParameter(fechaMovimiento, "fechaMovimiento");
        Intrinsics.checkNotNullParameter(nombreTipoMovimiento, "nombreTipoMovimiento");
        Intrinsics.checkNotNullParameter(fechaVencimiento, "fechaVencimiento");
        return new PointsHistoryDTO(id, idTransaccion, ticket, fechaMovimiento, nombreTipoMovimiento, puntos, equivalencia, fechaVencimiento, vencido);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PointsHistoryDTO)) {
            return false;
        }
        PointsHistoryDTO pointsHistoryDTO = (PointsHistoryDTO) other;
        return this.id == pointsHistoryDTO.id && Intrinsics.areEqual(this.idTransaccion, pointsHistoryDTO.idTransaccion) && Intrinsics.areEqual(this.ticket, pointsHistoryDTO.ticket) && Intrinsics.areEqual(this.fechaMovimiento, pointsHistoryDTO.fechaMovimiento) && Intrinsics.areEqual(this.nombreTipoMovimiento, pointsHistoryDTO.nombreTipoMovimiento) && this.puntos == pointsHistoryDTO.puntos && Double.compare(this.equivalencia, pointsHistoryDTO.equivalencia) == 0 && Intrinsics.areEqual(this.fechaVencimiento, pointsHistoryDTO.fechaVencimiento) && this.vencido == pointsHistoryDTO.vencido;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.id) * 31;
        Integer num = this.idTransaccion;
        return ((((((((((((((hashCode + (num == null ? 0 : num.hashCode())) * 31) + this.ticket.hashCode()) * 31) + this.fechaMovimiento.hashCode()) * 31) + this.nombreTipoMovimiento.hashCode()) * 31) + Integer.hashCode(this.puntos)) * 31) + Double.hashCode(this.equivalencia)) * 31) + this.fechaVencimiento.hashCode()) * 31) + Boolean.hashCode(this.vencido);
    }

    public String toString() {
        return "PointsHistoryDTO(id=" + this.id + ", idTransaccion=" + this.idTransaccion + ", ticket=" + this.ticket + ", fechaMovimiento=" + this.fechaMovimiento + ", nombreTipoMovimiento=" + this.nombreTipoMovimiento + ", puntos=" + this.puntos + ", equivalencia=" + this.equivalencia + ", fechaVencimiento=" + this.fechaVencimiento + ", vencido=" + this.vencido + ")";
    }

    /* compiled from: PointsHistoryDTO.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/PointsHistoryDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/grupopakar/zapateriaspakarapp/dto/PointsHistoryDTO;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<PointsHistoryDTO> serializer() {
            return PointsHistoryDTO$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PointsHistoryDTO(int i, int i2, Integer num, String str, String str2, String str3, int i3, double d, String str4, boolean z, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.id = 0;
        } else {
            this.id = i2;
        }
        if ((i & 2) == 0) {
            this.idTransaccion = null;
        } else {
            this.idTransaccion = num;
        }
        if ((i & 4) == 0) {
            this.ticket = "";
        } else {
            this.ticket = str;
        }
        if ((i & 8) == 0) {
            this.fechaMovimiento = "";
        } else {
            this.fechaMovimiento = str2;
        }
        if ((i & 16) == 0) {
            this.nombreTipoMovimiento = "";
        } else {
            this.nombreTipoMovimiento = str3;
        }
        if ((i & 32) == 0) {
            this.puntos = 0;
        } else {
            this.puntos = i3;
        }
        if ((i & 64) == 0) {
            this.equivalencia = AudioStats.AUDIO_AMPLITUDE_NONE;
        } else {
            this.equivalencia = d;
        }
        if ((i & 128) == 0) {
            this.fechaVencimiento = "";
        } else {
            this.fechaVencimiento = str4;
        }
        if ((i & 256) == 0) {
            this.vencido = false;
        } else {
            this.vencido = z;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$composeApp_release(PointsHistoryDTO self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.id != 0) {
            output.encodeIntElement(serialDesc, 0, self.id);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.idTransaccion != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, IntSerializer.INSTANCE, self.idTransaccion);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.ticket, "")) {
            output.encodeStringElement(serialDesc, 2, self.ticket);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.fechaMovimiento, "")) {
            output.encodeStringElement(serialDesc, 3, self.fechaMovimiento);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.nombreTipoMovimiento, "")) {
            output.encodeStringElement(serialDesc, 4, self.nombreTipoMovimiento);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.puntos != 0) {
            output.encodeIntElement(serialDesc, 5, self.puntos);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || Double.compare(self.equivalencia, AudioStats.AUDIO_AMPLITUDE_NONE) != 0) {
            output.encodeDoubleElement(serialDesc, 6, self.equivalencia);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || !Intrinsics.areEqual(self.fechaVencimiento, "")) {
            output.encodeStringElement(serialDesc, 7, self.fechaVencimiento);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.vencido) {
            output.encodeBooleanElement(serialDesc, 8, self.vencido);
        }
    }

    public PointsHistoryDTO(int i, Integer num, String ticket, String fechaMovimiento, String nombreTipoMovimiento, int i2, double d, String fechaVencimiento, boolean z) {
        Intrinsics.checkNotNullParameter(ticket, "ticket");
        Intrinsics.checkNotNullParameter(fechaMovimiento, "fechaMovimiento");
        Intrinsics.checkNotNullParameter(nombreTipoMovimiento, "nombreTipoMovimiento");
        Intrinsics.checkNotNullParameter(fechaVencimiento, "fechaVencimiento");
        this.id = i;
        this.idTransaccion = num;
        this.ticket = ticket;
        this.fechaMovimiento = fechaMovimiento;
        this.nombreTipoMovimiento = nombreTipoMovimiento;
        this.puntos = i2;
        this.equivalencia = d;
        this.fechaVencimiento = fechaVencimiento;
        this.vencido = z;
    }

    public /* synthetic */ PointsHistoryDTO(int i, Integer num, String str, String str2, String str3, int i2, double d, String str4, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? null : num, (i3 & 4) != 0 ? "" : str, (i3 & 8) != 0 ? "" : str2, (i3 & 16) != 0 ? "" : str3, (i3 & 32) != 0 ? 0 : i2, (i3 & 64) != 0 ? AudioStats.AUDIO_AMPLITUDE_NONE : d, (i3 & 128) == 0 ? str4 : "", (i3 & 256) == 0 ? z : false);
    }

    public final int getId() {
        return this.id;
    }

    public final Integer getIdTransaccion() {
        return this.idTransaccion;
    }

    public final String getTicket() {
        return this.ticket;
    }

    public final String getFechaMovimiento() {
        return this.fechaMovimiento;
    }

    public final String getNombreTipoMovimiento() {
        return this.nombreTipoMovimiento;
    }

    public final int getPuntos() {
        return this.puntos;
    }

    public final double getEquivalencia() {
        return this.equivalencia;
    }

    public final String getFechaVencimiento() {
        return this.fechaVencimiento;
    }

    public final boolean getVencido() {
        return this.vencido;
    }
}
