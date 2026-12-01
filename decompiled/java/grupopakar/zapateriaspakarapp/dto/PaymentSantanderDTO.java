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

/* compiled from: PaymentSantanderDTO.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002!\"B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\tHÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J%\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0001¢\u0006\u0002\b R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006#"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/PaymentSantanderDTO;", "", "referencia", "", "importe", "", "<init>", "(Ljava/lang/String;D)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;DLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getReferencia", "()Ljava/lang/String;", "getImporte", "()D", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$composeApp_release", "$serializer", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final /* data */ class PaymentSantanderDTO {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final double importe;
    private final String referencia;

    public PaymentSantanderDTO() {
        this((String) null, AudioStats.AUDIO_AMPLITUDE_NONE, 3, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ PaymentSantanderDTO copy$default(PaymentSantanderDTO paymentSantanderDTO, String str, double d, int i, Object obj) {
        if ((i & 1) != 0) {
            str = paymentSantanderDTO.referencia;
        }
        if ((i & 2) != 0) {
            d = paymentSantanderDTO.importe;
        }
        return paymentSantanderDTO.copy(str, d);
    }

    /* renamed from: component1, reason: from getter */
    public final String getReferencia() {
        return this.referencia;
    }

    /* renamed from: component2, reason: from getter */
    public final double getImporte() {
        return this.importe;
    }

    public final PaymentSantanderDTO copy(String referencia, double importe) {
        Intrinsics.checkNotNullParameter(referencia, "referencia");
        return new PaymentSantanderDTO(referencia, importe);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentSantanderDTO)) {
            return false;
        }
        PaymentSantanderDTO paymentSantanderDTO = (PaymentSantanderDTO) other;
        return Intrinsics.areEqual(this.referencia, paymentSantanderDTO.referencia) && Double.compare(this.importe, paymentSantanderDTO.importe) == 0;
    }

    public int hashCode() {
        return (this.referencia.hashCode() * 31) + Double.hashCode(this.importe);
    }

    public String toString() {
        return "PaymentSantanderDTO(referencia=" + this.referencia + ", importe=" + this.importe + ")";
    }

    /* compiled from: PaymentSantanderDTO.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/PaymentSantanderDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/grupopakar/zapateriaspakarapp/dto/PaymentSantanderDTO;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<PaymentSantanderDTO> serializer() {
            return PaymentSantanderDTO$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PaymentSantanderDTO(int i, String str, double d, SerializationConstructorMarker serializationConstructorMarker) {
        this.referencia = (i & 1) == 0 ? "" : str;
        if ((i & 2) == 0) {
            this.importe = AudioStats.AUDIO_AMPLITUDE_NONE;
        } else {
            this.importe = d;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$composeApp_release(PaymentSantanderDTO self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.referencia, "")) {
            output.encodeStringElement(serialDesc, 0, self.referencia);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 1) && Double.compare(self.importe, AudioStats.AUDIO_AMPLITUDE_NONE) == 0) {
            return;
        }
        output.encodeDoubleElement(serialDesc, 1, self.importe);
    }

    public PaymentSantanderDTO(String referencia, double d) {
        Intrinsics.checkNotNullParameter(referencia, "referencia");
        this.referencia = referencia;
        this.importe = d;
    }

    public /* synthetic */ PaymentSantanderDTO(String str, double d, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? AudioStats.AUDIO_AMPLITUDE_NONE : d);
    }

    public final String getReferencia() {
        return this.referencia;
    }

    public final double getImporte() {
        return this.importe;
    }
}
