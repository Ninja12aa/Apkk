package com.grupopakar.zapateriaspakarapp.dto;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: ItemMenuDTO.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 72\u00020\u0001:\u000267B[\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fBg\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u000e\u0010\u0013J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bHÆ\u0003J\t\u0010(\u001a\u00020\rHÆ\u0003J_\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010*\u001a\u00020\r2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\u0003HÖ\u0001J\t\u0010-\u001a\u00020\u0005HÖ\u0001J%\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u00002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000204H\u0001¢\u0006\u0002\b5R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u00068"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/ItemMenuDTO;", "", "idMenu", "", "nombre", "", "idColeccion", "metadato", "padre", "orden", "child", "", "isParentPassed", "", "<init>", "(ILjava/lang/String;ILjava/lang/String;IILjava/util/List;Z)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;ILjava/lang/String;IILjava/util/List;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getIdMenu", "()I", "getNombre", "()Ljava/lang/String;", "getIdColeccion", "getMetadato", "getPadre", "getOrden", "getChild", "()Ljava/util/List;", "()Z", "setParentPassed", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$composeApp_release", "$serializer", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final /* data */ class ItemMenuDTO {
    private final List<ItemMenuDTO> child;
    private final int idColeccion;
    private final int idMenu;
    private boolean isParentPassed;
    private final String metadato;
    private final String nombre;
    private final int orden;
    private final int padre;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.grupopakar.zapateriaspakarapp.dto.ItemMenuDTO$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = ItemMenuDTO._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(ItemMenuDTO$$serializer.INSTANCE);
    }

    /* renamed from: component1, reason: from getter */
    public final int getIdMenu() {
        return this.idMenu;
    }

    /* renamed from: component2, reason: from getter */
    public final String getNombre() {
        return this.nombre;
    }

    /* renamed from: component3, reason: from getter */
    public final int getIdColeccion() {
        return this.idColeccion;
    }

    /* renamed from: component4, reason: from getter */
    public final String getMetadato() {
        return this.metadato;
    }

    /* renamed from: component5, reason: from getter */
    public final int getPadre() {
        return this.padre;
    }

    /* renamed from: component6, reason: from getter */
    public final int getOrden() {
        return this.orden;
    }

    public final List<ItemMenuDTO> component7() {
        return this.child;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getIsParentPassed() {
        return this.isParentPassed;
    }

    public final ItemMenuDTO copy(int idMenu, String nombre, int idColeccion, String metadato, int padre, int orden, List<ItemMenuDTO> child, boolean isParentPassed) {
        Intrinsics.checkNotNullParameter(nombre, "nombre");
        Intrinsics.checkNotNullParameter(metadato, "metadato");
        Intrinsics.checkNotNullParameter(child, "child");
        return new ItemMenuDTO(idMenu, nombre, idColeccion, metadato, padre, orden, child, isParentPassed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemMenuDTO)) {
            return false;
        }
        ItemMenuDTO itemMenuDTO = (ItemMenuDTO) other;
        return this.idMenu == itemMenuDTO.idMenu && Intrinsics.areEqual(this.nombre, itemMenuDTO.nombre) && this.idColeccion == itemMenuDTO.idColeccion && Intrinsics.areEqual(this.metadato, itemMenuDTO.metadato) && this.padre == itemMenuDTO.padre && this.orden == itemMenuDTO.orden && Intrinsics.areEqual(this.child, itemMenuDTO.child) && this.isParentPassed == itemMenuDTO.isParentPassed;
    }

    public int hashCode() {
        return (((((((((((((Integer.hashCode(this.idMenu) * 31) + this.nombre.hashCode()) * 31) + Integer.hashCode(this.idColeccion)) * 31) + this.metadato.hashCode()) * 31) + Integer.hashCode(this.padre)) * 31) + Integer.hashCode(this.orden)) * 31) + this.child.hashCode()) * 31) + Boolean.hashCode(this.isParentPassed);
    }

    public String toString() {
        return "ItemMenuDTO(idMenu=" + this.idMenu + ", nombre=" + this.nombre + ", idColeccion=" + this.idColeccion + ", metadato=" + this.metadato + ", padre=" + this.padre + ", orden=" + this.orden + ", child=" + this.child + ", isParentPassed=" + this.isParentPassed + ")";
    }

    /* compiled from: ItemMenuDTO.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/ItemMenuDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/grupopakar/zapateriaspakarapp/dto/ItemMenuDTO;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ItemMenuDTO> serializer() {
            return ItemMenuDTO$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ItemMenuDTO(int i, int i2, String str, int i3, String str2, int i4, int i5, List list, boolean z, SerializationConstructorMarker serializationConstructorMarker) {
        if (64 != (i & 64)) {
            PluginExceptionsKt.throwMissingFieldException(i, 64, ItemMenuDTO$$serializer.INSTANCE.getDescriptor());
        }
        if ((i & 1) == 0) {
            this.idMenu = 0;
        } else {
            this.idMenu = i2;
        }
        if ((i & 2) == 0) {
            this.nombre = "";
        } else {
            this.nombre = str;
        }
        if ((i & 4) == 0) {
            this.idColeccion = 0;
        } else {
            this.idColeccion = i3;
        }
        if ((i & 8) == 0) {
            this.metadato = "";
        } else {
            this.metadato = str2;
        }
        if ((i & 16) == 0) {
            this.padre = 0;
        } else {
            this.padre = i4;
        }
        if ((i & 32) == 0) {
            this.orden = 0;
        } else {
            this.orden = i5;
        }
        this.child = list;
        if ((i & 128) == 0) {
            this.isParentPassed = false;
        } else {
            this.isParentPassed = z;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$composeApp_release(ItemMenuDTO self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.idMenu != 0) {
            output.encodeIntElement(serialDesc, 0, self.idMenu);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.nombre, "")) {
            output.encodeStringElement(serialDesc, 1, self.nombre);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.idColeccion != 0) {
            output.encodeIntElement(serialDesc, 2, self.idColeccion);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.metadato, "")) {
            output.encodeStringElement(serialDesc, 3, self.metadato);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.padre != 0) {
            output.encodeIntElement(serialDesc, 4, self.padre);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.orden != 0) {
            output.encodeIntElement(serialDesc, 5, self.orden);
        }
        output.encodeSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.child);
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.isParentPassed) {
            output.encodeBooleanElement(serialDesc, 7, self.isParentPassed);
        }
    }

    public ItemMenuDTO(int i, String nombre, int i2, String metadato, int i3, int i4, List<ItemMenuDTO> child, boolean z) {
        Intrinsics.checkNotNullParameter(nombre, "nombre");
        Intrinsics.checkNotNullParameter(metadato, "metadato");
        Intrinsics.checkNotNullParameter(child, "child");
        this.idMenu = i;
        this.nombre = nombre;
        this.idColeccion = i2;
        this.metadato = metadato;
        this.padre = i3;
        this.orden = i4;
        this.child = child;
        this.isParentPassed = z;
    }

    public /* synthetic */ ItemMenuDTO(int i, String str, int i2, String str2, int i3, int i4, List list, boolean z, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 0 : i, (i5 & 2) != 0 ? "" : str, (i5 & 4) != 0 ? 0 : i2, (i5 & 8) != 0 ? "" : str2, (i5 & 16) != 0 ? 0 : i3, (i5 & 32) != 0 ? 0 : i4, list, (i5 & 128) != 0 ? false : z);
    }

    public final int getIdMenu() {
        return this.idMenu;
    }

    public final String getNombre() {
        return this.nombre;
    }

    public final int getIdColeccion() {
        return this.idColeccion;
    }

    public final String getMetadato() {
        return this.metadato;
    }

    public final int getPadre() {
        return this.padre;
    }

    public final int getOrden() {
        return this.orden;
    }

    public final List<ItemMenuDTO> getChild() {
        return this.child;
    }

    public final boolean isParentPassed() {
        return this.isParentPassed;
    }

    public final void setParentPassed(boolean z) {
        this.isParentPassed = z;
    }
}
