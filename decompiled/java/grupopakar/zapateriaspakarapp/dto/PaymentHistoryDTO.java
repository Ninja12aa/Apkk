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

/* compiled from: PaymentHistoryDTO.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 62\u00020\u0001:\u000256Ba\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eBs\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\r\u0010\u0012J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003Jc\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u0005HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001J%\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u00002\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u000203H\u0001¢\u0006\u0002\b4R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014¨\u00067"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/PaymentHistoryDTO;", "", "idOrden", "", "idMetodoPago", "", "pagoId", "estatus", "referenciaExterna", "idOrdenMercancia", "extra1", "extra2", "cronologia", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getIdOrden", "()Ljava/lang/String;", "getIdMetodoPago", "()I", "getPagoId", "getEstatus", "getReferenciaExterna", "getIdOrdenMercancia", "getExtra1", "getExtra2", "getCronologia", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$composeApp_release", "$serializer", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final /* data */ class PaymentHistoryDTO {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String cronologia;
    private final String estatus;
    private final String extra1;
    private final String extra2;
    private final int idMetodoPago;
    private final String idOrden;
    private final String idOrdenMercancia;
    private final String pagoId;
    private final String referenciaExterna;

    public PaymentHistoryDTO() {
        this((String) null, 0, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 511, (DefaultConstructorMarker) null);
    }

    /* renamed from: component1, reason: from getter */
    public final String getIdOrden() {
        return this.idOrden;
    }

    /* renamed from: component2, reason: from getter */
    public final int getIdMetodoPago() {
        return this.idMetodoPago;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPagoId() {
        return this.pagoId;
    }

    /* renamed from: component4, reason: from getter */
    public final String getEstatus() {
        return this.estatus;
    }

    /* renamed from: component5, reason: from getter */
    public final String getReferenciaExterna() {
        return this.referenciaExterna;
    }

    /* renamed from: component6, reason: from getter */
    public final String getIdOrdenMercancia() {
        return this.idOrdenMercancia;
    }

    /* renamed from: component7, reason: from getter */
    public final String getExtra1() {
        return this.extra1;
    }

    /* renamed from: component8, reason: from getter */
    public final String getExtra2() {
        return this.extra2;
    }

    /* renamed from: component9, reason: from getter */
    public final String getCronologia() {
        return this.cronologia;
    }

    public final PaymentHistoryDTO copy(String idOrden, int idMetodoPago, String pagoId, String estatus, String referenciaExterna, String idOrdenMercancia, String extra1, String extra2, String cronologia) {
        Intrinsics.checkNotNullParameter(idOrden, "idOrden");
        Intrinsics.checkNotNullParameter(pagoId, "pagoId");
        Intrinsics.checkNotNullParameter(estatus, "estatus");
        Intrinsics.checkNotNullParameter(referenciaExterna, "referenciaExterna");
        Intrinsics.checkNotNullParameter(idOrdenMercancia, "idOrdenMercancia");
        Intrinsics.checkNotNullParameter(extra1, "extra1");
        Intrinsics.checkNotNullParameter(extra2, "extra2");
        Intrinsics.checkNotNullParameter(cronologia, "cronologia");
        return new PaymentHistoryDTO(idOrden, idMetodoPago, pagoId, estatus, referenciaExterna, idOrdenMercancia, extra1, extra2, cronologia);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentHistoryDTO)) {
            return false;
        }
        PaymentHistoryDTO paymentHistoryDTO = (PaymentHistoryDTO) other;
        return Intrinsics.areEqual(this.idOrden, paymentHistoryDTO.idOrden) && this.idMetodoPago == paymentHistoryDTO.idMetodoPago && Intrinsics.areEqual(this.pagoId, paymentHistoryDTO.pagoId) && Intrinsics.areEqual(this.estatus, paymentHistoryDTO.estatus) && Intrinsics.areEqual(this.referenciaExterna, paymentHistoryDTO.referenciaExterna) && Intrinsics.areEqual(this.idOrdenMercancia, paymentHistoryDTO.idOrdenMercancia) && Intrinsics.areEqual(this.extra1, paymentHistoryDTO.extra1) && Intrinsics.areEqual(this.extra2, paymentHistoryDTO.extra2) && Intrinsics.areEqual(this.cronologia, paymentHistoryDTO.cronologia);
    }

    public int hashCode() {
        return (((((((((((((((this.idOrden.hashCode() * 31) + Integer.hashCode(this.idMetodoPago)) * 31) + this.pagoId.hashCode()) * 31) + this.estatus.hashCode()) * 31) + this.referenciaExterna.hashCode()) * 31) + this.idOrdenMercancia.hashCode()) * 31) + this.extra1.hashCode()) * 31) + this.extra2.hashCode()) * 31) + this.cronologia.hashCode();
    }

    public String toString() {
        return "PaymentHistoryDTO(idOrden=" + this.idOrden + ", idMetodoPago=" + this.idMetodoPago + ", pagoId=" + this.pagoId + ", estatus=" + this.estatus + ", referenciaExterna=" + this.referenciaExterna + ", idOrdenMercancia=" + this.idOrdenMercancia + ", extra1=" + this.extra1 + ", extra2=" + this.extra2 + ", cronologia=" + this.cronologia + ")";
    }

    /* compiled from: PaymentHistoryDTO.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/PaymentHistoryDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/grupopakar/zapateriaspakarapp/dto/PaymentHistoryDTO;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<PaymentHistoryDTO> serializer() {
            return PaymentHistoryDTO$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PaymentHistoryDTO(int i, String str, int i2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.idOrden = "";
        } else {
            this.idOrden = str;
        }
        if ((i & 2) == 0) {
            this.idMetodoPago = 0;
        } else {
            this.idMetodoPago = i2;
        }
        if ((i & 4) == 0) {
            this.pagoId = "";
        } else {
            this.pagoId = str2;
        }
        if ((i & 8) == 0) {
            this.estatus = "";
        } else {
            this.estatus = str3;
        }
        if ((i & 16) == 0) {
            this.referenciaExterna = "";
        } else {
            this.referenciaExterna = str4;
        }
        if ((i & 32) == 0) {
            this.idOrdenMercancia = "";
        } else {
            this.idOrdenMercancia = str5;
        }
        if ((i & 64) == 0) {
            this.extra1 = "";
        } else {
            this.extra1 = str6;
        }
        if ((i & 128) == 0) {
            this.extra2 = "";
        } else {
            this.extra2 = str7;
        }
        if ((i & 256) == 0) {
            this.cronologia = "";
        } else {
            this.cronologia = str8;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$composeApp_release(PaymentHistoryDTO self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.idOrden, "")) {
            output.encodeStringElement(serialDesc, 0, self.idOrden);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.idMetodoPago != 0) {
            output.encodeIntElement(serialDesc, 1, self.idMetodoPago);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.pagoId, "")) {
            output.encodeStringElement(serialDesc, 2, self.pagoId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.estatus, "")) {
            output.encodeStringElement(serialDesc, 3, self.estatus);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.referenciaExterna, "")) {
            output.encodeStringElement(serialDesc, 4, self.referenciaExterna);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.idOrdenMercancia, "")) {
            output.encodeStringElement(serialDesc, 5, self.idOrdenMercancia);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.extra1, "")) {
            output.encodeStringElement(serialDesc, 6, self.extra1);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || !Intrinsics.areEqual(self.extra2, "")) {
            output.encodeStringElement(serialDesc, 7, self.extra2);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 8) && Intrinsics.areEqual(self.cronologia, "")) {
            return;
        }
        output.encodeStringElement(serialDesc, 8, self.cronologia);
    }

    public PaymentHistoryDTO(String idOrden, int i, String pagoId, String estatus, String referenciaExterna, String idOrdenMercancia, String extra1, String extra2, String cronologia) {
        Intrinsics.checkNotNullParameter(idOrden, "idOrden");
        Intrinsics.checkNotNullParameter(pagoId, "pagoId");
        Intrinsics.checkNotNullParameter(estatus, "estatus");
        Intrinsics.checkNotNullParameter(referenciaExterna, "referenciaExterna");
        Intrinsics.checkNotNullParameter(idOrdenMercancia, "idOrdenMercancia");
        Intrinsics.checkNotNullParameter(extra1, "extra1");
        Intrinsics.checkNotNullParameter(extra2, "extra2");
        Intrinsics.checkNotNullParameter(cronologia, "cronologia");
        this.idOrden = idOrden;
        this.idMetodoPago = i;
        this.pagoId = pagoId;
        this.estatus = estatus;
        this.referenciaExterna = referenciaExterna;
        this.idOrdenMercancia = idOrdenMercancia;
        this.extra1 = extra1;
        this.extra2 = extra2;
        this.cronologia = cronologia;
    }

    public /* synthetic */ PaymentHistoryDTO(String str, int i, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? "" : str5, (i2 & 64) != 0 ? "" : str6, (i2 & 128) != 0 ? "" : str7, (i2 & 256) == 0 ? str8 : "");
    }

    public final String getIdOrden() {
        return this.idOrden;
    }

    public final int getIdMetodoPago() {
        return this.idMetodoPago;
    }

    public final String getPagoId() {
        return this.pagoId;
    }

    public final String getEstatus() {
        return this.estatus;
    }

    public final String getReferenciaExterna() {
        return this.referenciaExterna;
    }

    public final String getIdOrdenMercancia() {
        return this.idOrdenMercancia;
    }

    public final String getExtra1() {
        return this.extra1;
    }

    public final String getExtra2() {
        return this.extra2;
    }

    public final String getCronologia() {
        return this.cronologia;
    }
}
