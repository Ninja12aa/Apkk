package com.grupopakar.zapateriaspakarapp.utils;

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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0002%&B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\fJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J.\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001J%\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0001¢\u0006\u0002\b$R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006'"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/utils/ListProducts;", "", "idColeccion", "", "view", "", "route", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getIdColeccion", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getView", "()Ljava/lang/String;", "getRoute", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/grupopakar/zapateriaspakarapp/utils/ListProducts;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$composeApp_release", "$serializer", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final /* data */ class ListProducts {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Integer idColeccion;
    private final String route;
    private final String view;

    public static /* synthetic */ ListProducts copy$default(ListProducts listProducts, Integer num, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = listProducts.idColeccion;
        }
        if ((i & 2) != 0) {
            str = listProducts.view;
        }
        if ((i & 4) != 0) {
            str2 = listProducts.route;
        }
        return listProducts.copy(num, str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final Integer getIdColeccion() {
        return this.idColeccion;
    }

    /* renamed from: component2, reason: from getter */
    public final String getView() {
        return this.view;
    }

    /* renamed from: component3, reason: from getter */
    public final String getRoute() {
        return this.route;
    }

    public final ListProducts copy(Integer idColeccion, String view, String route) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(route, "route");
        return new ListProducts(idColeccion, view, route);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ListProducts)) {
            return false;
        }
        ListProducts listProducts = (ListProducts) other;
        return Intrinsics.areEqual(this.idColeccion, listProducts.idColeccion) && Intrinsics.areEqual(this.view, listProducts.view) && Intrinsics.areEqual(this.route, listProducts.route);
    }

    public int hashCode() {
        Integer num = this.idColeccion;
        return ((((num == null ? 0 : num.hashCode()) * 31) + this.view.hashCode()) * 31) + this.route.hashCode();
    }

    public String toString() {
        return "ListProducts(idColeccion=" + this.idColeccion + ", view=" + this.view + ", route=" + this.route + ")";
    }

    /* compiled from: Navigation.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/utils/ListProducts$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/grupopakar/zapateriaspakarapp/utils/ListProducts;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ListProducts> serializer() {
            return ListProducts$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ListProducts(int i, Integer num, String str, String str2, SerializationConstructorMarker serializationConstructorMarker) {
        if (4 != (i & 4)) {
            PluginExceptionsKt.throwMissingFieldException(i, 4, ListProducts$$serializer.INSTANCE.getDescriptor());
        }
        this.idColeccion = (i & 1) == 0 ? null : num;
        if ((i & 2) == 0) {
            this.view = "FILTROS";
        } else {
            this.view = str;
        }
        this.route = str2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$composeApp_release(ListProducts self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.idColeccion != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, IntSerializer.INSTANCE, self.idColeccion);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.view, "FILTROS")) {
            output.encodeStringElement(serialDesc, 1, self.view);
        }
        output.encodeStringElement(serialDesc, 2, self.route);
    }

    public ListProducts(Integer num, String view, String route) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(route, "route");
        this.idColeccion = num;
        this.view = view;
        this.route = route;
    }

    public final Integer getIdColeccion() {
        return this.idColeccion;
    }

    public /* synthetic */ ListProducts(Integer num, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? "FILTROS" : str, str2);
    }

    public final String getView() {
        return this.view;
    }

    public final String getRoute() {
        return this.route;
    }
}
