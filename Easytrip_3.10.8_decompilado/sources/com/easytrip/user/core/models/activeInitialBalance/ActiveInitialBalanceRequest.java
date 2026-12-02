package com.easytrip.user.core.models.activeInitialBalance;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ActiveInitialBalanceRequest.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/easytrip/user/core/models/activeInitialBalance/ActiveInitialBalanceRequest;", "", "shopifyEmail", "", "shopifyOrder", "(Ljava/lang/String;Ljava/lang/String;)V", "getShopifyEmail", "()Ljava/lang/String;", "getShopifyOrder", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ActiveInitialBalanceRequest {

    @SerializedName("shopify_email")
    private final String shopifyEmail;

    @SerializedName("shopify_order")
    private final String shopifyOrder;

    public static /* synthetic */ ActiveInitialBalanceRequest copy$default(ActiveInitialBalanceRequest activeInitialBalanceRequest, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = activeInitialBalanceRequest.shopifyEmail;
        }
        if ((i & 2) != 0) {
            str2 = activeInitialBalanceRequest.shopifyOrder;
        }
        return activeInitialBalanceRequest.copy(str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getShopifyEmail() {
        return this.shopifyEmail;
    }

    /* renamed from: component2, reason: from getter */
    public final String getShopifyOrder() {
        return this.shopifyOrder;
    }

    public final ActiveInitialBalanceRequest copy(String shopifyEmail, String shopifyOrder) {
        Intrinsics.checkNotNullParameter(shopifyEmail, "shopifyEmail");
        Intrinsics.checkNotNullParameter(shopifyOrder, "shopifyOrder");
        return new ActiveInitialBalanceRequest(shopifyEmail, shopifyOrder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActiveInitialBalanceRequest)) {
            return false;
        }
        ActiveInitialBalanceRequest activeInitialBalanceRequest = (ActiveInitialBalanceRequest) other;
        return Intrinsics.areEqual(this.shopifyEmail, activeInitialBalanceRequest.shopifyEmail) && Intrinsics.areEqual(this.shopifyOrder, activeInitialBalanceRequest.shopifyOrder);
    }

    public int hashCode() {
        return (this.shopifyEmail.hashCode() * 31) + this.shopifyOrder.hashCode();
    }

    public String toString() {
        return "ActiveInitialBalanceRequest(shopifyEmail=" + this.shopifyEmail + ", shopifyOrder=" + this.shopifyOrder + ")";
    }

    public ActiveInitialBalanceRequest(String shopifyEmail, String shopifyOrder) {
        Intrinsics.checkNotNullParameter(shopifyEmail, "shopifyEmail");
        Intrinsics.checkNotNullParameter(shopifyOrder, "shopifyOrder");
        this.shopifyEmail = shopifyEmail;
        this.shopifyOrder = shopifyOrder;
    }

    public final String getShopifyEmail() {
        return this.shopifyEmail;
    }

    public final String getShopifyOrder() {
        return this.shopifyOrder;
    }
}
