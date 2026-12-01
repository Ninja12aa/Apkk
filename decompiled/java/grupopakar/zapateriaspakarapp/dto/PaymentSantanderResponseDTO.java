package com.grupopakar.zapateriaspakarapp.dto;

import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: PaymentSantanderResponseDTO.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002#$B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bB7\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\nHÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J%\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0001¢\u0006\u0002\b\"R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006%"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/PaymentSantanderResponseDTO;", "", "mensaje", "", ImagesContract.URL, "exito", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getMensaje", "()Ljava/lang/String;", "getUrl", "getExito", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$composeApp_release", "$serializer", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final /* data */ class PaymentSantanderResponseDTO {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean exito;
    private final String mensaje;
    private final String url;

    public PaymentSantanderResponseDTO() {
        this((String) null, (String) null, false, 7, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ PaymentSantanderResponseDTO copy$default(PaymentSantanderResponseDTO paymentSantanderResponseDTO, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = paymentSantanderResponseDTO.mensaje;
        }
        if ((i & 2) != 0) {
            str2 = paymentSantanderResponseDTO.url;
        }
        if ((i & 4) != 0) {
            z = paymentSantanderResponseDTO.exito;
        }
        return paymentSantanderResponseDTO.copy(str, str2, z);
    }

    /* renamed from: component1, reason: from getter */
    public final String getMensaje() {
        return this.mensaje;
    }

    /* renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getExito() {
        return this.exito;
    }

    public final PaymentSantanderResponseDTO copy(String mensaje, String url, boolean exito) {
        Intrinsics.checkNotNullParameter(mensaje, "mensaje");
        Intrinsics.checkNotNullParameter(url, "url");
        return new PaymentSantanderResponseDTO(mensaje, url, exito);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentSantanderResponseDTO)) {
            return false;
        }
        PaymentSantanderResponseDTO paymentSantanderResponseDTO = (PaymentSantanderResponseDTO) other;
        return Intrinsics.areEqual(this.mensaje, paymentSantanderResponseDTO.mensaje) && Intrinsics.areEqual(this.url, paymentSantanderResponseDTO.url) && this.exito == paymentSantanderResponseDTO.exito;
    }

    public int hashCode() {
        return (((this.mensaje.hashCode() * 31) + this.url.hashCode()) * 31) + Boolean.hashCode(this.exito);
    }

    public String toString() {
        return "PaymentSantanderResponseDTO(mensaje=" + this.mensaje + ", url=" + this.url + ", exito=" + this.exito + ")";
    }

    /* compiled from: PaymentSantanderResponseDTO.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/PaymentSantanderResponseDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/grupopakar/zapateriaspakarapp/dto/PaymentSantanderResponseDTO;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<PaymentSantanderResponseDTO> serializer() {
            return PaymentSantanderResponseDTO$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PaymentSantanderResponseDTO(int i, String str, String str2, boolean z, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.mensaje = "";
        } else {
            this.mensaje = str;
        }
        if ((i & 2) == 0) {
            this.url = "";
        } else {
            this.url = str2;
        }
        if ((i & 4) == 0) {
            this.exito = false;
        } else {
            this.exito = z;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$composeApp_release(PaymentSantanderResponseDTO self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.mensaje, "")) {
            output.encodeStringElement(serialDesc, 0, self.mensaje);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.url, "")) {
            output.encodeStringElement(serialDesc, 1, self.url);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.exito) {
            output.encodeBooleanElement(serialDesc, 2, self.exito);
        }
    }

    public PaymentSantanderResponseDTO(String mensaje, String url, boolean z) {
        Intrinsics.checkNotNullParameter(mensaje, "mensaje");
        Intrinsics.checkNotNullParameter(url, "url");
        this.mensaje = mensaje;
        this.url = url;
        this.exito = z;
    }

    public /* synthetic */ PaymentSantanderResponseDTO(String str, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? false : z);
    }

    public final String getMensaje() {
        return this.mensaje;
    }

    public final String getUrl() {
        return this.url;
    }

    public final boolean getExito() {
        return this.exito;
    }
}
