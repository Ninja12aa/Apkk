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

/* compiled from: FavoriteDTO.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0002&'B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007B9\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J'\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\tHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J%\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0001¢\u0006\u0002\b%R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010¨\u0006("}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/FavoriteDTO;", "", "idCliente", "", "llave", "codigoVisible", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getIdCliente", "()Ljava/lang/String;", "setIdCliente", "(Ljava/lang/String;)V", "getLlave", "setLlave", "getCodigoVisible", "setCodigoVisible", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$composeApp_release", "$serializer", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final /* data */ class FavoriteDTO {
    private String codigoVisible;
    private String idCliente;
    private String llave;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public FavoriteDTO() {
        this((String) null, (String) null, (String) null, 7, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ FavoriteDTO copy$default(FavoriteDTO favoriteDTO, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = favoriteDTO.idCliente;
        }
        if ((i & 2) != 0) {
            str2 = favoriteDTO.llave;
        }
        if ((i & 4) != 0) {
            str3 = favoriteDTO.codigoVisible;
        }
        return favoriteDTO.copy(str, str2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getIdCliente() {
        return this.idCliente;
    }

    /* renamed from: component2, reason: from getter */
    public final String getLlave() {
        return this.llave;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCodigoVisible() {
        return this.codigoVisible;
    }

    public final FavoriteDTO copy(String idCliente, String llave, String codigoVisible) {
        Intrinsics.checkNotNullParameter(idCliente, "idCliente");
        Intrinsics.checkNotNullParameter(llave, "llave");
        Intrinsics.checkNotNullParameter(codigoVisible, "codigoVisible");
        return new FavoriteDTO(idCliente, llave, codigoVisible);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FavoriteDTO)) {
            return false;
        }
        FavoriteDTO favoriteDTO = (FavoriteDTO) other;
        return Intrinsics.areEqual(this.idCliente, favoriteDTO.idCliente) && Intrinsics.areEqual(this.llave, favoriteDTO.llave) && Intrinsics.areEqual(this.codigoVisible, favoriteDTO.codigoVisible);
    }

    public int hashCode() {
        return (((this.idCliente.hashCode() * 31) + this.llave.hashCode()) * 31) + this.codigoVisible.hashCode();
    }

    public String toString() {
        return "FavoriteDTO(idCliente=" + this.idCliente + ", llave=" + this.llave + ", codigoVisible=" + this.codigoVisible + ")";
    }

    /* compiled from: FavoriteDTO.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/FavoriteDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/grupopakar/zapateriaspakarapp/dto/FavoriteDTO;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<FavoriteDTO> serializer() {
            return FavoriteDTO$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ FavoriteDTO(int i, String str, String str2, String str3, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.idCliente = "";
        } else {
            this.idCliente = str;
        }
        if ((i & 2) == 0) {
            this.llave = "";
        } else {
            this.llave = str2;
        }
        if ((i & 4) == 0) {
            this.codigoVisible = "";
        } else {
            this.codigoVisible = str3;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$composeApp_release(FavoriteDTO self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.idCliente, "")) {
            output.encodeStringElement(serialDesc, 0, self.idCliente);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.llave, "")) {
            output.encodeStringElement(serialDesc, 1, self.llave);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 2) && Intrinsics.areEqual(self.codigoVisible, "")) {
            return;
        }
        output.encodeStringElement(serialDesc, 2, self.codigoVisible);
    }

    public FavoriteDTO(String idCliente, String llave, String codigoVisible) {
        Intrinsics.checkNotNullParameter(idCliente, "idCliente");
        Intrinsics.checkNotNullParameter(llave, "llave");
        Intrinsics.checkNotNullParameter(codigoVisible, "codigoVisible");
        this.idCliente = idCliente;
        this.llave = llave;
        this.codigoVisible = codigoVisible;
    }

    public /* synthetic */ FavoriteDTO(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3);
    }

    public final String getIdCliente() {
        return this.idCliente;
    }

    public final void setIdCliente(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.idCliente = str;
    }

    public final String getLlave() {
        return this.llave;
    }

    public final void setLlave(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.llave = str;
    }

    public final String getCodigoVisible() {
        return this.codigoVisible;
    }

    public final void setCodigoVisible(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.codigoVisible = str;
    }
}
