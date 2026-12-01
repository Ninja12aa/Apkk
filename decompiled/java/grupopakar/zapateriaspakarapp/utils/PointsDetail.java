package com.grupopakar.zapateriaspakarapp.utils;

import com.grupopakar.zapateriaspakarapp.dto.PointsHistoryDTO;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: Navigation.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ;2\u00020\u0001:\u0002;<BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fBo\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u000e\u0010\u0013J\u0006\u0010\"\u001a\u00020#J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0017J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\t\u0010'\u001a\u00020\u0006HÆ\u0003J\t\u0010(\u001a\u00020\u0006HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0006HÆ\u0003J\t\u0010+\u001a\u00020\u0006HÆ\u0003J\t\u0010,\u001a\u00020\rHÆ\u0003Jj\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001¢\u0006\u0002\u0010.J\u0013\u0010/\u001a\u00020\r2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020\u0003HÖ\u0001J\t\u00102\u001a\u00020\u0006HÖ\u0001J%\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u00002\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000209H\u0001¢\u0006\u0002\b:R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006="}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/utils/PointsDetail;", "", "id", "", "idTransaccion", "ticket", "", "fechaMovimiento", "nombreTipoMovimiento", Strings.lb_puntos, "equivalencia", "fechaVencimiento", "vencido", "", "<init>", "(ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Z)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()I", "getIdTransaccion", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTicket", "()Ljava/lang/String;", "getFechaMovimiento", "getNombreTipoMovimiento", "getPuntos", "getEquivalencia", "getFechaVencimiento", "getVencido", "()Z", "toDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/PointsHistoryDTO;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Z)Lcom/grupopakar/zapateriaspakarapp/utils/PointsDetail;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$composeApp_release", "Companion", "$serializer", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final /* data */ class PointsDetail {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String equivalencia;
    private final String fechaMovimiento;
    private final String fechaVencimiento;
    private final int id;
    private final Integer idTransaccion;
    private final String nombreTipoMovimiento;
    private final int puntos;
    private final String ticket;
    private final boolean vencido;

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
    public final String getEquivalencia() {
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

    public final PointsDetail copy(int id, Integer idTransaccion, String ticket, String fechaMovimiento, String nombreTipoMovimiento, int puntos, String equivalencia, String fechaVencimiento, boolean vencido) {
        Intrinsics.checkNotNullParameter(ticket, "ticket");
        Intrinsics.checkNotNullParameter(fechaMovimiento, "fechaMovimiento");
        Intrinsics.checkNotNullParameter(nombreTipoMovimiento, "nombreTipoMovimiento");
        Intrinsics.checkNotNullParameter(equivalencia, "equivalencia");
        Intrinsics.checkNotNullParameter(fechaVencimiento, "fechaVencimiento");
        return new PointsDetail(id, idTransaccion, ticket, fechaMovimiento, nombreTipoMovimiento, puntos, equivalencia, fechaVencimiento, vencido);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PointsDetail)) {
            return false;
        }
        PointsDetail pointsDetail = (PointsDetail) other;
        return this.id == pointsDetail.id && Intrinsics.areEqual(this.idTransaccion, pointsDetail.idTransaccion) && Intrinsics.areEqual(this.ticket, pointsDetail.ticket) && Intrinsics.areEqual(this.fechaMovimiento, pointsDetail.fechaMovimiento) && Intrinsics.areEqual(this.nombreTipoMovimiento, pointsDetail.nombreTipoMovimiento) && this.puntos == pointsDetail.puntos && Intrinsics.areEqual(this.equivalencia, pointsDetail.equivalencia) && Intrinsics.areEqual(this.fechaVencimiento, pointsDetail.fechaVencimiento) && this.vencido == pointsDetail.vencido;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.id) * 31;
        Integer num = this.idTransaccion;
        return ((((((((((((((hashCode + (num == null ? 0 : num.hashCode())) * 31) + this.ticket.hashCode()) * 31) + this.fechaMovimiento.hashCode()) * 31) + this.nombreTipoMovimiento.hashCode()) * 31) + Integer.hashCode(this.puntos)) * 31) + this.equivalencia.hashCode()) * 31) + this.fechaVencimiento.hashCode()) * 31) + Boolean.hashCode(this.vencido);
    }

    public String toString() {
        return "PointsDetail(id=" + this.id + ", idTransaccion=" + this.idTransaccion + ", ticket=" + this.ticket + ", fechaMovimiento=" + this.fechaMovimiento + ", nombreTipoMovimiento=" + this.nombreTipoMovimiento + ", puntos=" + this.puntos + ", equivalencia=" + this.equivalencia + ", fechaVencimiento=" + this.fechaVencimiento + ", vencido=" + this.vencido + ")";
    }

    public /* synthetic */ PointsDetail(int i, int i2, Integer num, String str, String str2, String str3, int i3, String str4, String str5, boolean z, SerializationConstructorMarker serializationConstructorMarker) {
        if (509 != (i & 509)) {
            PluginExceptionsKt.throwMissingFieldException(i, 509, PointsDetail$$serializer.INSTANCE.getDescriptor());
        }
        this.id = i2;
        if ((i & 2) == 0) {
            this.idTransaccion = null;
        } else {
            this.idTransaccion = num;
        }
        this.ticket = str;
        this.fechaMovimiento = str2;
        this.nombreTipoMovimiento = str3;
        this.puntos = i3;
        this.equivalencia = str4;
        this.fechaVencimiento = str5;
        this.vencido = z;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$composeApp_release(PointsDetail self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeIntElement(serialDesc, 0, self.id);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.idTransaccion != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, IntSerializer.INSTANCE, self.idTransaccion);
        }
        output.encodeStringElement(serialDesc, 2, self.ticket);
        output.encodeStringElement(serialDesc, 3, self.fechaMovimiento);
        output.encodeStringElement(serialDesc, 4, self.nombreTipoMovimiento);
        output.encodeIntElement(serialDesc, 5, self.puntos);
        output.encodeStringElement(serialDesc, 6, self.equivalencia);
        output.encodeStringElement(serialDesc, 7, self.fechaVencimiento);
        output.encodeBooleanElement(serialDesc, 8, self.vencido);
    }

    public PointsDetail(int i, Integer num, String ticket, String fechaMovimiento, String nombreTipoMovimiento, int i2, String equivalencia, String fechaVencimiento, boolean z) {
        Intrinsics.checkNotNullParameter(ticket, "ticket");
        Intrinsics.checkNotNullParameter(fechaMovimiento, "fechaMovimiento");
        Intrinsics.checkNotNullParameter(nombreTipoMovimiento, "nombreTipoMovimiento");
        Intrinsics.checkNotNullParameter(equivalencia, "equivalencia");
        Intrinsics.checkNotNullParameter(fechaVencimiento, "fechaVencimiento");
        this.id = i;
        this.idTransaccion = num;
        this.ticket = ticket;
        this.fechaMovimiento = fechaMovimiento;
        this.nombreTipoMovimiento = nombreTipoMovimiento;
        this.puntos = i2;
        this.equivalencia = equivalencia;
        this.fechaVencimiento = fechaVencimiento;
        this.vencido = z;
    }

    public /* synthetic */ PointsDetail(int i, Integer num, String str, String str2, String str3, int i2, String str4, String str5, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i3 & 2) != 0 ? null : num, str, str2, str3, i2, str4, str5, z);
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

    public final String getEquivalencia() {
        return this.equivalencia;
    }

    public final String getFechaVencimiento() {
        return this.fechaVencimiento;
    }

    public final boolean getVencido() {
        return this.vencido;
    }

    public final PointsHistoryDTO toDTO() {
        return new PointsHistoryDTO(this.id, this.idTransaccion, this.ticket, this.fechaMovimiento, this.nombreTipoMovimiento, this.puntos, Double.parseDouble(this.equivalencia), this.fechaVencimiento, this.vencido);
    }

    /* compiled from: Navigation.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¨\u0006\n"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/utils/PointsDetail$Companion;", "", "<init>", "()V", "fromDTO", "Lcom/grupopakar/zapateriaspakarapp/utils/PointsDetail;", "dto", "Lcom/grupopakar/zapateriaspakarapp/dto/PointsHistoryDTO;", "serializer", "Lkotlinx/serialization/KSerializer;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<PointsDetail> serializer() {
            return PointsDetail$$serializer.INSTANCE;
        }

        public final PointsDetail fromDTO(PointsHistoryDTO dto) {
            Intrinsics.checkNotNullParameter(dto, "dto");
            return new PointsDetail(dto.getId(), dto.getIdTransaccion(), dto.getTicket(), dto.getFechaMovimiento(), dto.getNombreTipoMovimiento(), dto.getPuntos(), String.valueOf(dto.getEquivalencia()), dto.getFechaVencimiento(), dto.getVencido());
        }
    }
}
