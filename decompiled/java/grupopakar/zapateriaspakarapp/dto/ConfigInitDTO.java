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
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: ConfigInitDTO.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002)*B;\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nBK\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000eJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J=\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\bHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001J%\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0001¢\u0006\u0002\b(R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006+"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/ConfigInitDTO;", "", "ordenActiva", "", "tipoVenta", "idAlmacen", "almacenNombre", "bolsaItems", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getOrdenActiva", "()Ljava/lang/String;", "getTipoVenta", "getIdAlmacen", "getAlmacenNombre", "getBolsaItems", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$composeApp_release", "$serializer", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final /* data */ class ConfigInitDTO {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String almacenNombre;
    private final int bolsaItems;
    private final String idAlmacen;
    private final String ordenActiva;
    private final String tipoVenta;

    public ConfigInitDTO() {
        this((String) null, (String) null, (String) null, (String) null, 0, 31, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ ConfigInitDTO copy$default(ConfigInitDTO configInitDTO, String str, String str2, String str3, String str4, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = configInitDTO.ordenActiva;
        }
        if ((i2 & 2) != 0) {
            str2 = configInitDTO.tipoVenta;
        }
        String str5 = str2;
        if ((i2 & 4) != 0) {
            str3 = configInitDTO.idAlmacen;
        }
        String str6 = str3;
        if ((i2 & 8) != 0) {
            str4 = configInitDTO.almacenNombre;
        }
        String str7 = str4;
        if ((i2 & 16) != 0) {
            i = configInitDTO.bolsaItems;
        }
        return configInitDTO.copy(str, str5, str6, str7, i);
    }

    /* renamed from: component1, reason: from getter */
    public final String getOrdenActiva() {
        return this.ordenActiva;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTipoVenta() {
        return this.tipoVenta;
    }

    /* renamed from: component3, reason: from getter */
    public final String getIdAlmacen() {
        return this.idAlmacen;
    }

    /* renamed from: component4, reason: from getter */
    public final String getAlmacenNombre() {
        return this.almacenNombre;
    }

    /* renamed from: component5, reason: from getter */
    public final int getBolsaItems() {
        return this.bolsaItems;
    }

    public final ConfigInitDTO copy(String ordenActiva, String tipoVenta, String idAlmacen, String almacenNombre, int bolsaItems) {
        Intrinsics.checkNotNullParameter(tipoVenta, "tipoVenta");
        Intrinsics.checkNotNullParameter(idAlmacen, "idAlmacen");
        Intrinsics.checkNotNullParameter(almacenNombre, "almacenNombre");
        return new ConfigInitDTO(ordenActiva, tipoVenta, idAlmacen, almacenNombre, bolsaItems);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfigInitDTO)) {
            return false;
        }
        ConfigInitDTO configInitDTO = (ConfigInitDTO) other;
        return Intrinsics.areEqual(this.ordenActiva, configInitDTO.ordenActiva) && Intrinsics.areEqual(this.tipoVenta, configInitDTO.tipoVenta) && Intrinsics.areEqual(this.idAlmacen, configInitDTO.idAlmacen) && Intrinsics.areEqual(this.almacenNombre, configInitDTO.almacenNombre) && this.bolsaItems == configInitDTO.bolsaItems;
    }

    public int hashCode() {
        String str = this.ordenActiva;
        return ((((((((str == null ? 0 : str.hashCode()) * 31) + this.tipoVenta.hashCode()) * 31) + this.idAlmacen.hashCode()) * 31) + this.almacenNombre.hashCode()) * 31) + Integer.hashCode(this.bolsaItems);
    }

    public String toString() {
        return "ConfigInitDTO(ordenActiva=" + this.ordenActiva + ", tipoVenta=" + this.tipoVenta + ", idAlmacen=" + this.idAlmacen + ", almacenNombre=" + this.almacenNombre + ", bolsaItems=" + this.bolsaItems + ")";
    }

    /* compiled from: ConfigInitDTO.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/ConfigInitDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/grupopakar/zapateriaspakarapp/dto/ConfigInitDTO;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ConfigInitDTO> serializer() {
            return ConfigInitDTO$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ConfigInitDTO(int i, String str, String str2, String str3, String str4, int i2, SerializationConstructorMarker serializationConstructorMarker) {
        this.ordenActiva = (i & 1) == 0 ? null : str;
        if ((i & 2) == 0) {
            this.tipoVenta = "";
        } else {
            this.tipoVenta = str2;
        }
        if ((i & 4) == 0) {
            this.idAlmacen = "";
        } else {
            this.idAlmacen = str3;
        }
        if ((i & 8) == 0) {
            this.almacenNombre = "";
        } else {
            this.almacenNombre = str4;
        }
        if ((i & 16) == 0) {
            this.bolsaItems = 0;
        } else {
            this.bolsaItems = i2;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$composeApp_release(ConfigInitDTO self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.ordenActiva != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.ordenActiva);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.tipoVenta, "")) {
            output.encodeStringElement(serialDesc, 1, self.tipoVenta);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.idAlmacen, "")) {
            output.encodeStringElement(serialDesc, 2, self.idAlmacen);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.almacenNombre, "")) {
            output.encodeStringElement(serialDesc, 3, self.almacenNombre);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 4) && self.bolsaItems == 0) {
            return;
        }
        output.encodeIntElement(serialDesc, 4, self.bolsaItems);
    }

    public ConfigInitDTO(String str, String tipoVenta, String idAlmacen, String almacenNombre, int i) {
        Intrinsics.checkNotNullParameter(tipoVenta, "tipoVenta");
        Intrinsics.checkNotNullParameter(idAlmacen, "idAlmacen");
        Intrinsics.checkNotNullParameter(almacenNombre, "almacenNombre");
        this.ordenActiva = str;
        this.tipoVenta = tipoVenta;
        this.idAlmacen = idAlmacen;
        this.almacenNombre = almacenNombre;
        this.bolsaItems = i;
    }

    public /* synthetic */ ConfigInitDTO(String str, String str2, String str3, String str4, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) == 0 ? str4 : "", (i2 & 16) != 0 ? 0 : i);
    }

    public final String getOrdenActiva() {
        return this.ordenActiva;
    }

    public final String getTipoVenta() {
        return this.tipoVenta;
    }

    public final String getIdAlmacen() {
        return this.idAlmacen;
    }

    public final String getAlmacenNombre() {
        return this.almacenNombre;
    }

    public final int getBolsaItems() {
        return this.bolsaItems;
    }
}
