package com.grupopakar.zapateriaspakarapp.utils;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: Navigation.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0002 !B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\tHÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J%\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0001¢\u0006\u0002\b\u001fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\""}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/utils/PurchaseDetail;", "", "idOrder", "", "inProcessPurchase", "", "<init>", "(Ljava/lang/String;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getIdOrder", "()Ljava/lang/String;", "getInProcessPurchase", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$composeApp_release", "$serializer", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final /* data */ class PurchaseDetail {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String idOrder;
    private final boolean inProcessPurchase;

    public static /* synthetic */ PurchaseDetail copy$default(PurchaseDetail purchaseDetail, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = purchaseDetail.idOrder;
        }
        if ((i & 2) != 0) {
            z = purchaseDetail.inProcessPurchase;
        }
        return purchaseDetail.copy(str, z);
    }

    /* renamed from: component1, reason: from getter */
    public final String getIdOrder() {
        return this.idOrder;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getInProcessPurchase() {
        return this.inProcessPurchase;
    }

    public final PurchaseDetail copy(String idOrder, boolean inProcessPurchase) {
        Intrinsics.checkNotNullParameter(idOrder, "idOrder");
        return new PurchaseDetail(idOrder, inProcessPurchase);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PurchaseDetail)) {
            return false;
        }
        PurchaseDetail purchaseDetail = (PurchaseDetail) other;
        return Intrinsics.areEqual(this.idOrder, purchaseDetail.idOrder) && this.inProcessPurchase == purchaseDetail.inProcessPurchase;
    }

    public int hashCode() {
        return (this.idOrder.hashCode() * 31) + Boolean.hashCode(this.inProcessPurchase);
    }

    public String toString() {
        return "PurchaseDetail(idOrder=" + this.idOrder + ", inProcessPurchase=" + this.inProcessPurchase + ")";
    }

    /* compiled from: Navigation.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/utils/PurchaseDetail$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/grupopakar/zapateriaspakarapp/utils/PurchaseDetail;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<PurchaseDetail> serializer() {
            return PurchaseDetail$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PurchaseDetail(int i, String str, boolean z, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, PurchaseDetail$$serializer.INSTANCE.getDescriptor());
        }
        this.idOrder = str;
        if ((i & 2) == 0) {
            this.inProcessPurchase = false;
        } else {
            this.inProcessPurchase = z;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$composeApp_release(PurchaseDetail self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.idOrder);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.inProcessPurchase) {
            output.encodeBooleanElement(serialDesc, 1, self.inProcessPurchase);
        }
    }

    public PurchaseDetail(String idOrder, boolean z) {
        Intrinsics.checkNotNullParameter(idOrder, "idOrder");
        this.idOrder = idOrder;
        this.inProcessPurchase = z;
    }

    public /* synthetic */ PurchaseDetail(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? false : z);
    }

    public final String getIdOrder() {
        return this.idOrder;
    }

    public final boolean getInProcessPurchase() {
        return this.inProcessPurchase;
    }
}
