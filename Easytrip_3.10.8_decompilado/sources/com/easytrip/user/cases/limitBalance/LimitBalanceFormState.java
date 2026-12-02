package com.easytrip.user.cases.limitBalance;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LimitBalanceFormState.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J0\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\bR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/easytrip/user/cases/limitBalance/LimitBalanceFormState;", "", "maxSpendingError", "", "spendingPeriodError", "isDataValid", "", "(Ljava/lang/Integer;Ljava/lang/Integer;Z)V", "()Z", "getMaxSpendingError", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSpendingPeriodError", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Z)Lcom/easytrip/user/cases/limitBalance/LimitBalanceFormState;", "equals", "other", "hashCode", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class LimitBalanceFormState {
    private final boolean isDataValid;
    private final Integer maxSpendingError;
    private final Integer spendingPeriodError;

    public LimitBalanceFormState() {
        this(null, null, false, 7, null);
    }

    public static /* synthetic */ LimitBalanceFormState copy$default(LimitBalanceFormState limitBalanceFormState, Integer num, Integer num2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            num = limitBalanceFormState.maxSpendingError;
        }
        if ((i & 2) != 0) {
            num2 = limitBalanceFormState.spendingPeriodError;
        }
        if ((i & 4) != 0) {
            z = limitBalanceFormState.isDataValid;
        }
        return limitBalanceFormState.copy(num, num2, z);
    }

    /* renamed from: component1, reason: from getter */
    public final Integer getMaxSpendingError() {
        return this.maxSpendingError;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getSpendingPeriodError() {
        return this.spendingPeriodError;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsDataValid() {
        return this.isDataValid;
    }

    public final LimitBalanceFormState copy(Integer maxSpendingError, Integer spendingPeriodError, boolean isDataValid) {
        return new LimitBalanceFormState(maxSpendingError, spendingPeriodError, isDataValid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LimitBalanceFormState)) {
            return false;
        }
        LimitBalanceFormState limitBalanceFormState = (LimitBalanceFormState) other;
        return Intrinsics.areEqual(this.maxSpendingError, limitBalanceFormState.maxSpendingError) && Intrinsics.areEqual(this.spendingPeriodError, limitBalanceFormState.spendingPeriodError) && this.isDataValid == limitBalanceFormState.isDataValid;
    }

    public int hashCode() {
        Integer num = this.maxSpendingError;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.spendingPeriodError;
        return ((hashCode + (num2 != null ? num2.hashCode() : 0)) * 31) + Balance$$ExternalSyntheticBackport0.m(this.isDataValid);
    }

    public String toString() {
        return "LimitBalanceFormState(maxSpendingError=" + this.maxSpendingError + ", spendingPeriodError=" + this.spendingPeriodError + ", isDataValid=" + this.isDataValid + ")";
    }

    public LimitBalanceFormState(Integer num, Integer num2, boolean z) {
        this.maxSpendingError = num;
        this.spendingPeriodError = num2;
        this.isDataValid = z;
    }

    public /* synthetic */ LimitBalanceFormState(Integer num, Integer num2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? false : z);
    }

    public final Integer getMaxSpendingError() {
        return this.maxSpendingError;
    }

    public final Integer getSpendingPeriodError() {
        return this.spendingPeriodError;
    }

    public final boolean isDataValid() {
        return this.isDataValid;
    }
}
