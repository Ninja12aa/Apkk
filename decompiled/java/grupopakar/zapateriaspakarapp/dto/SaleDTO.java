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

/* compiled from: SaleDTO.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 :2\u00020\u0001:\u00029:Ba\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eBs\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\r\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003Jc\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\u0005HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001J%\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u00002\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u000207H\u0001¢\u0006\u0002\b8R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0014\"\u0004\b\u001f\u0010 R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014¨\u0006;"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/SaleDTO;", "", "idOrden", "", "idMetodoPago", "", "pagoId", "estatus", "referenciaExterna", "idOrdenMercancia", "extra1", "estra2", "cronologia", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getIdOrden", "()Ljava/lang/String;", "getIdMetodoPago", "()I", "setIdMetodoPago", "(I)V", "getPagoId", "getEstatus", "getReferenciaExterna", "getIdOrdenMercancia", "getExtra1", "getEstra2", "setEstra2", "(Ljava/lang/String;)V", "getCronologia", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$composeApp_release", "$serializer", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final /* data */ class SaleDTO {
    private final String cronologia;
    private final String estatus;
    private String estra2;
    private final String extra1;
    private int idMetodoPago;
    private final String idOrden;
    private final String idOrdenMercancia;
    private final String pagoId;
    private final String referenciaExterna;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public SaleDTO() {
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
    public final String getEstra2() {
        return this.estra2;
    }

    /* renamed from: component9, reason: from getter */
    public final String getCronologia() {
        return this.cronologia;
    }

    public final SaleDTO copy(String idOrden, int idMetodoPago, String pagoId, String estatus, String referenciaExterna, String idOrdenMercancia, String extra1, String estra2, String cronologia) {
        Intrinsics.checkNotNullParameter(idOrden, "idOrden");
        Intrinsics.checkNotNullParameter(pagoId, "pagoId");
        Intrinsics.checkNotNullParameter(estatus, "estatus");
        Intrinsics.checkNotNullParameter(referenciaExterna, "referenciaExterna");
        Intrinsics.checkNotNullParameter(idOrdenMercancia, "idOrdenMercancia");
        Intrinsics.checkNotNullParameter(extra1, "extra1");
        Intrinsics.checkNotNullParameter(estra2, "estra2");
        Intrinsics.checkNotNullParameter(cronologia, "cronologia");
        return new SaleDTO(idOrden, idMetodoPago, pagoId, estatus, referenciaExterna, idOrdenMercancia, extra1, estra2, cronologia);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SaleDTO)) {
            return false;
        }
        SaleDTO saleDTO = (SaleDTO) other;
        return Intrinsics.areEqual(this.idOrden, saleDTO.idOrden) && this.idMetodoPago == saleDTO.idMetodoPago && Intrinsics.areEqual(this.pagoId, saleDTO.pagoId) && Intrinsics.areEqual(this.estatus, saleDTO.estatus) && Intrinsics.areEqual(this.referenciaExterna, saleDTO.referenciaExterna) && Intrinsics.areEqual(this.idOrdenMercancia, saleDTO.idOrdenMercancia) && Intrinsics.areEqual(this.extra1, saleDTO.extra1) && Intrinsics.areEqual(this.estra2, saleDTO.estra2) && Intrinsics.areEqual(this.cronologia, saleDTO.cronologia);
    }

    public int hashCode() {
        return (((((((((((((((this.idOrden.hashCode() * 31) + Integer.hashCode(this.idMetodoPago)) * 31) + this.pagoId.hashCode()) * 31) + this.estatus.hashCode()) * 31) + this.referenciaExterna.hashCode()) * 31) + this.idOrdenMercancia.hashCode()) * 31) + this.extra1.hashCode()) * 31) + this.estra2.hashCode()) * 31) + this.cronologia.hashCode();
    }

    public String toString() {
        return "SaleDTO(idOrden=" + this.idOrden + ", idMetodoPago=" + this.idMetodoPago + ", pagoId=" + this.pagoId + ", estatus=" + this.estatus + ", referenciaExterna=" + this.referenciaExterna + ", idOrdenMercancia=" + this.idOrdenMercancia + ", extra1=" + this.extra1 + ", estra2=" + this.estra2 + ", cronologia=" + this.cronologia + ")";
    }

    /* compiled from: SaleDTO.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/SaleDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/grupopakar/zapateriaspakarapp/dto/SaleDTO;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<SaleDTO> serializer() {
            return SaleDTO$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ SaleDTO(int i, String str, int i2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, SerializationConstructorMarker serializationConstructorMarker) {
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
            this.estra2 = "";
        } else {
            this.estra2 = str7;
        }
        if ((i & 256) == 0) {
            this.cronologia = "";
        } else {
            this.cronologia = str8;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$composeApp_release(SaleDTO self, CompositeEncoder output, SerialDescriptor serialDesc) {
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
        if (output.shouldEncodeElementDefault(serialDesc, 7) || !Intrinsics.areEqual(self.estra2, "")) {
            output.encodeStringElement(serialDesc, 7, self.estra2);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 8) && Intrinsics.areEqual(self.cronologia, "")) {
            return;
        }
        output.encodeStringElement(serialDesc, 8, self.cronologia);
    }

    public SaleDTO(String idOrden, int i, String pagoId, String estatus, String referenciaExterna, String idOrdenMercancia, String extra1, String estra2, String cronologia) {
        Intrinsics.checkNotNullParameter(idOrden, "idOrden");
        Intrinsics.checkNotNullParameter(pagoId, "pagoId");
        Intrinsics.checkNotNullParameter(estatus, "estatus");
        Intrinsics.checkNotNullParameter(referenciaExterna, "referenciaExterna");
        Intrinsics.checkNotNullParameter(idOrdenMercancia, "idOrdenMercancia");
        Intrinsics.checkNotNullParameter(extra1, "extra1");
        Intrinsics.checkNotNullParameter(estra2, "estra2");
        Intrinsics.checkNotNullParameter(cronologia, "cronologia");
        this.idOrden = idOrden;
        this.idMetodoPago = i;
        this.pagoId = pagoId;
        this.estatus = estatus;
        this.referenciaExterna = referenciaExterna;
        this.idOrdenMercancia = idOrdenMercancia;
        this.extra1 = extra1;
        this.estra2 = estra2;
        this.cronologia = cronologia;
    }

    public /* synthetic */ SaleDTO(String str, int i, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? "" : str5, (i2 & 64) != 0 ? "" : str6, (i2 & 128) != 0 ? "" : str7, (i2 & 256) == 0 ? str8 : "");
    }

    public final String getIdOrden() {
        return this.idOrden;
    }

    public final int getIdMetodoPago() {
        return this.idMetodoPago;
    }

    public final void setIdMetodoPago(int i) {
        this.idMetodoPago = i;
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

    public final String getEstra2() {
        return this.estra2;
    }

    public final void setEstra2(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.estra2 = str;
    }

    public final String getCronologia() {
        return this.cronologia;
    }
}
