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

/* compiled from: GeneralCPDTO.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002*+B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bBC\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J1\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\nHÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001J%\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0001¢\u0006\u0002\b)R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011¨\u0006,"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/GeneralCPDTO;", "", "cp", "", "colonia", "municipio", "estado", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCp", "()Ljava/lang/String;", "setCp", "(Ljava/lang/String;)V", "getColonia", "setColonia", "getMunicipio", "setMunicipio", "getEstado", "setEstado", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$composeApp_release", "$serializer", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final /* data */ class GeneralCPDTO {
    private String colonia;
    private String cp;
    private String estado;
    private String municipio;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public GeneralCPDTO() {
        this((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ GeneralCPDTO copy$default(GeneralCPDTO generalCPDTO, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = generalCPDTO.cp;
        }
        if ((i & 2) != 0) {
            str2 = generalCPDTO.colonia;
        }
        if ((i & 4) != 0) {
            str3 = generalCPDTO.municipio;
        }
        if ((i & 8) != 0) {
            str4 = generalCPDTO.estado;
        }
        return generalCPDTO.copy(str, str2, str3, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getCp() {
        return this.cp;
    }

    /* renamed from: component2, reason: from getter */
    public final String getColonia() {
        return this.colonia;
    }

    /* renamed from: component3, reason: from getter */
    public final String getMunicipio() {
        return this.municipio;
    }

    /* renamed from: component4, reason: from getter */
    public final String getEstado() {
        return this.estado;
    }

    public final GeneralCPDTO copy(String cp, String colonia, String municipio, String estado) {
        Intrinsics.checkNotNullParameter(cp, "cp");
        Intrinsics.checkNotNullParameter(colonia, "colonia");
        Intrinsics.checkNotNullParameter(municipio, "municipio");
        Intrinsics.checkNotNullParameter(estado, "estado");
        return new GeneralCPDTO(cp, colonia, municipio, estado);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeneralCPDTO)) {
            return false;
        }
        GeneralCPDTO generalCPDTO = (GeneralCPDTO) other;
        return Intrinsics.areEqual(this.cp, generalCPDTO.cp) && Intrinsics.areEqual(this.colonia, generalCPDTO.colonia) && Intrinsics.areEqual(this.municipio, generalCPDTO.municipio) && Intrinsics.areEqual(this.estado, generalCPDTO.estado);
    }

    public int hashCode() {
        return (((((this.cp.hashCode() * 31) + this.colonia.hashCode()) * 31) + this.municipio.hashCode()) * 31) + this.estado.hashCode();
    }

    public String toString() {
        return "GeneralCPDTO(cp=" + this.cp + ", colonia=" + this.colonia + ", municipio=" + this.municipio + ", estado=" + this.estado + ")";
    }

    /* compiled from: GeneralCPDTO.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/GeneralCPDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/grupopakar/zapateriaspakarapp/dto/GeneralCPDTO;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<GeneralCPDTO> serializer() {
            return GeneralCPDTO$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ GeneralCPDTO(int i, String str, String str2, String str3, String str4, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.cp = "";
        } else {
            this.cp = str;
        }
        if ((i & 2) == 0) {
            this.colonia = "";
        } else {
            this.colonia = str2;
        }
        if ((i & 4) == 0) {
            this.municipio = "";
        } else {
            this.municipio = str3;
        }
        if ((i & 8) == 0) {
            this.estado = "";
        } else {
            this.estado = str4;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$composeApp_release(GeneralCPDTO self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.cp, "")) {
            output.encodeStringElement(serialDesc, 0, self.cp);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.colonia, "")) {
            output.encodeStringElement(serialDesc, 1, self.colonia);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.municipio, "")) {
            output.encodeStringElement(serialDesc, 2, self.municipio);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && Intrinsics.areEqual(self.estado, "")) {
            return;
        }
        output.encodeStringElement(serialDesc, 3, self.estado);
    }

    public GeneralCPDTO(String cp, String colonia, String municipio, String estado) {
        Intrinsics.checkNotNullParameter(cp, "cp");
        Intrinsics.checkNotNullParameter(colonia, "colonia");
        Intrinsics.checkNotNullParameter(municipio, "municipio");
        Intrinsics.checkNotNullParameter(estado, "estado");
        this.cp = cp;
        this.colonia = colonia;
        this.municipio = municipio;
        this.estado = estado;
    }

    public /* synthetic */ GeneralCPDTO(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4);
    }

    public final String getCp() {
        return this.cp;
    }

    public final void setCp(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cp = str;
    }

    public final String getColonia() {
        return this.colonia;
    }

    public final void setColonia(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.colonia = str;
    }

    public final String getMunicipio() {
        return this.municipio;
    }

    public final void setMunicipio(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.municipio = str;
    }

    public final String getEstado() {
        return this.estado;
    }

    public final void setEstado(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.estado = str;
    }
}
