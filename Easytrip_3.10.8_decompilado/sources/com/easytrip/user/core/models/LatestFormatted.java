package com.easytrip.user.core.models;

import com.google.gson.annotations.SerializedName;
import com.stripe.android.paymentsheet.viewmodels.BaseSheetViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LatestFormatted.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/easytrip/user/core/models/LatestFormatted;", "", BaseSheetViewModel.SAVE_AMOUNT, "", "passageTime", "(Ljava/lang/String;Ljava/lang/String;)V", "getAmount", "()Ljava/lang/String;", "getPassageTime", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class LatestFormatted {

    @SerializedName("Amount")
    private final String amount;

    @SerializedName("PassageTime")
    private final String passageTime;

    public static /* synthetic */ LatestFormatted copy$default(LatestFormatted latestFormatted, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = latestFormatted.amount;
        }
        if ((i & 2) != 0) {
            str2 = latestFormatted.passageTime;
        }
        return latestFormatted.copy(str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPassageTime() {
        return this.passageTime;
    }

    public final LatestFormatted copy(String amount, String passageTime) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(passageTime, "passageTime");
        return new LatestFormatted(amount, passageTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LatestFormatted)) {
            return false;
        }
        LatestFormatted latestFormatted = (LatestFormatted) other;
        return Intrinsics.areEqual(this.amount, latestFormatted.amount) && Intrinsics.areEqual(this.passageTime, latestFormatted.passageTime);
    }

    public int hashCode() {
        return (this.amount.hashCode() * 31) + this.passageTime.hashCode();
    }

    public String toString() {
        return "LatestFormatted(amount=" + this.amount + ", passageTime=" + this.passageTime + ")";
    }

    public LatestFormatted(String amount, String passageTime) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(passageTime, "passageTime");
        this.amount = amount;
        this.passageTime = passageTime;
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getPassageTime() {
        return this.passageTime;
    }
}
