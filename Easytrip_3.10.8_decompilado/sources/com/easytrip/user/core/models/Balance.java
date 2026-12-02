package com.easytrip.user.core.models;

import com.stripe.android.paymentsheet.viewmodels.BaseSheetViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Balance.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/easytrip/user/core/models/Balance;", "", BaseSheetViewModel.SAVE_AMOUNT, "", "formatted", "", "(JLjava/lang/String;)V", "getAmount", "()J", "getFormatted", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class Balance {
    private final long amount;
    private final String formatted;

    public static /* synthetic */ Balance copy$default(Balance balance, long j, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            j = balance.amount;
        }
        if ((i & 2) != 0) {
            str = balance.formatted;
        }
        return balance.copy(j, str);
    }

    /* renamed from: component1, reason: from getter */
    public final long getAmount() {
        return this.amount;
    }

    /* renamed from: component2, reason: from getter */
    public final String getFormatted() {
        return this.formatted;
    }

    public final Balance copy(long amount, String formatted) {
        Intrinsics.checkNotNullParameter(formatted, "formatted");
        return new Balance(amount, formatted);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Balance)) {
            return false;
        }
        Balance balance = (Balance) other;
        return this.amount == balance.amount && Intrinsics.areEqual(this.formatted, balance.formatted);
    }

    public int hashCode() {
        return (Balance$$ExternalSyntheticBackport0.m(this.amount) * 31) + this.formatted.hashCode();
    }

    public String toString() {
        return "Balance(amount=" + this.amount + ", formatted=" + this.formatted + ")";
    }

    public Balance(long j, String formatted) {
        Intrinsics.checkNotNullParameter(formatted, "formatted");
        this.amount = j;
        this.formatted = formatted;
    }

    public final long getAmount() {
        return this.amount;
    }

    public final String getFormatted() {
        return this.formatted;
    }
}
