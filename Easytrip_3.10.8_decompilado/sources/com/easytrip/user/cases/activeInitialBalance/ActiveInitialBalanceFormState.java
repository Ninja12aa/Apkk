package com.easytrip.user.cases.activeInitialBalance;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ActiveInitialBalanceFormState.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J0\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\bR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/easytrip/user/cases/activeInitialBalance/ActiveInitialBalanceFormState;", "", "shopifyEmailError", "", "shopifyOrderError", "isDataValid", "", "(Ljava/lang/Integer;Ljava/lang/Integer;Z)V", "()Z", "getShopifyEmailError", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getShopifyOrderError", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Z)Lcom/easytrip/user/cases/activeInitialBalance/ActiveInitialBalanceFormState;", "equals", "other", "hashCode", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ActiveInitialBalanceFormState {
    private final boolean isDataValid;
    private final Integer shopifyEmailError;
    private final Integer shopifyOrderError;

    public ActiveInitialBalanceFormState() {
        this(null, null, false, 7, null);
    }

    public static /* synthetic */ ActiveInitialBalanceFormState copy$default(ActiveInitialBalanceFormState activeInitialBalanceFormState, Integer num, Integer num2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            num = activeInitialBalanceFormState.shopifyEmailError;
        }
        if ((i & 2) != 0) {
            num2 = activeInitialBalanceFormState.shopifyOrderError;
        }
        if ((i & 4) != 0) {
            z = activeInitialBalanceFormState.isDataValid;
        }
        return activeInitialBalanceFormState.copy(num, num2, z);
    }

    /* renamed from: component1, reason: from getter */
    public final Integer getShopifyEmailError() {
        return this.shopifyEmailError;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getShopifyOrderError() {
        return this.shopifyOrderError;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsDataValid() {
        return this.isDataValid;
    }

    public final ActiveInitialBalanceFormState copy(Integer shopifyEmailError, Integer shopifyOrderError, boolean isDataValid) {
        return new ActiveInitialBalanceFormState(shopifyEmailError, shopifyOrderError, isDataValid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActiveInitialBalanceFormState)) {
            return false;
        }
        ActiveInitialBalanceFormState activeInitialBalanceFormState = (ActiveInitialBalanceFormState) other;
        return Intrinsics.areEqual(this.shopifyEmailError, activeInitialBalanceFormState.shopifyEmailError) && Intrinsics.areEqual(this.shopifyOrderError, activeInitialBalanceFormState.shopifyOrderError) && this.isDataValid == activeInitialBalanceFormState.isDataValid;
    }

    public int hashCode() {
        Integer num = this.shopifyEmailError;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.shopifyOrderError;
        return ((hashCode + (num2 != null ? num2.hashCode() : 0)) * 31) + Balance$$ExternalSyntheticBackport0.m(this.isDataValid);
    }

    public String toString() {
        return "ActiveInitialBalanceFormState(shopifyEmailError=" + this.shopifyEmailError + ", shopifyOrderError=" + this.shopifyOrderError + ", isDataValid=" + this.isDataValid + ")";
    }

    public ActiveInitialBalanceFormState(Integer num, Integer num2, boolean z) {
        this.shopifyEmailError = num;
        this.shopifyOrderError = num2;
        this.isDataValid = z;
    }

    public /* synthetic */ ActiveInitialBalanceFormState(Integer num, Integer num2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? false : z);
    }

    public final Integer getShopifyEmailError() {
        return this.shopifyEmailError;
    }

    public final Integer getShopifyOrderError() {
        return this.shopifyOrderError;
    }

    public final boolean isDataValid() {
        return this.isDataValid;
    }
}
