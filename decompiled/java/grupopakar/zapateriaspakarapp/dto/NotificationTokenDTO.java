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

/* compiled from: NotificationTokenDTO.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002)*B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nBI\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000eJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001J%\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0001¢\u0006\u0002\b(R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006+"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/NotificationTokenDTO;", "", "idSocio", "", "token", "fecha", "idAplicativo", "", "idOrigen", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getIdSocio", "()Ljava/lang/String;", "getToken", "getFecha", "getIdAplicativo", "()I", "getIdOrigen", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$composeApp_release", "$serializer", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final /* data */ class NotificationTokenDTO {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String fecha;
    private final int idAplicativo;
    private final int idOrigen;
    private final String idSocio;
    private final String token;

    public NotificationTokenDTO() {
        this((String) null, (String) null, (String) null, 0, 0, 31, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ NotificationTokenDTO copy$default(NotificationTokenDTO notificationTokenDTO, String str, String str2, String str3, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = notificationTokenDTO.idSocio;
        }
        if ((i3 & 2) != 0) {
            str2 = notificationTokenDTO.token;
        }
        String str4 = str2;
        if ((i3 & 4) != 0) {
            str3 = notificationTokenDTO.fecha;
        }
        String str5 = str3;
        if ((i3 & 8) != 0) {
            i = notificationTokenDTO.idAplicativo;
        }
        int i4 = i;
        if ((i3 & 16) != 0) {
            i2 = notificationTokenDTO.idOrigen;
        }
        return notificationTokenDTO.copy(str, str4, str5, i4, i2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getIdSocio() {
        return this.idSocio;
    }

    /* renamed from: component2, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    /* renamed from: component3, reason: from getter */
    public final String getFecha() {
        return this.fecha;
    }

    /* renamed from: component4, reason: from getter */
    public final int getIdAplicativo() {
        return this.idAplicativo;
    }

    /* renamed from: component5, reason: from getter */
    public final int getIdOrigen() {
        return this.idOrigen;
    }

    public final NotificationTokenDTO copy(String idSocio, String token, String fecha, int idAplicativo, int idOrigen) {
        Intrinsics.checkNotNullParameter(idSocio, "idSocio");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(fecha, "fecha");
        return new NotificationTokenDTO(idSocio, token, fecha, idAplicativo, idOrigen);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotificationTokenDTO)) {
            return false;
        }
        NotificationTokenDTO notificationTokenDTO = (NotificationTokenDTO) other;
        return Intrinsics.areEqual(this.idSocio, notificationTokenDTO.idSocio) && Intrinsics.areEqual(this.token, notificationTokenDTO.token) && Intrinsics.areEqual(this.fecha, notificationTokenDTO.fecha) && this.idAplicativo == notificationTokenDTO.idAplicativo && this.idOrigen == notificationTokenDTO.idOrigen;
    }

    public int hashCode() {
        return (((((((this.idSocio.hashCode() * 31) + this.token.hashCode()) * 31) + this.fecha.hashCode()) * 31) + Integer.hashCode(this.idAplicativo)) * 31) + Integer.hashCode(this.idOrigen);
    }

    public String toString() {
        return "NotificationTokenDTO(idSocio=" + this.idSocio + ", token=" + this.token + ", fecha=" + this.fecha + ", idAplicativo=" + this.idAplicativo + ", idOrigen=" + this.idOrigen + ")";
    }

    /* compiled from: NotificationTokenDTO.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/NotificationTokenDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/grupopakar/zapateriaspakarapp/dto/NotificationTokenDTO;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<NotificationTokenDTO> serializer() {
            return NotificationTokenDTO$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ NotificationTokenDTO(int i, String str, String str2, String str3, int i2, int i3, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.idSocio = "";
        } else {
            this.idSocio = str;
        }
        if ((i & 2) == 0) {
            this.token = "";
        } else {
            this.token = str2;
        }
        if ((i & 4) == 0) {
            this.fecha = "";
        } else {
            this.fecha = str3;
        }
        if ((i & 8) == 0) {
            this.idAplicativo = 0;
        } else {
            this.idAplicativo = i2;
        }
        if ((i & 16) == 0) {
            this.idOrigen = 0;
        } else {
            this.idOrigen = i3;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$composeApp_release(NotificationTokenDTO self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.idSocio, "")) {
            output.encodeStringElement(serialDesc, 0, self.idSocio);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.token, "")) {
            output.encodeStringElement(serialDesc, 1, self.token);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.fecha, "")) {
            output.encodeStringElement(serialDesc, 2, self.fecha);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.idAplicativo != 0) {
            output.encodeIntElement(serialDesc, 3, self.idAplicativo);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 4) && self.idOrigen == 0) {
            return;
        }
        output.encodeIntElement(serialDesc, 4, self.idOrigen);
    }

    public NotificationTokenDTO(String idSocio, String token, String fecha, int i, int i2) {
        Intrinsics.checkNotNullParameter(idSocio, "idSocio");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(fecha, "fecha");
        this.idSocio = idSocio;
        this.token = token;
        this.fecha = fecha;
        this.idAplicativo = i;
        this.idOrigen = i2;
    }

    public /* synthetic */ NotificationTokenDTO(String str, String str2, String str3, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) == 0 ? str3 : "", (i3 & 8) != 0 ? 0 : i, (i3 & 16) != 0 ? 0 : i2);
    }

    public final String getIdSocio() {
        return this.idSocio;
    }

    public final String getToken() {
        return this.token;
    }

    public final String getFecha() {
        return this.fecha;
    }

    public final int getIdAplicativo() {
        return this.idAplicativo;
    }

    public final int getIdOrigen() {
        return this.idOrigen;
    }
}
