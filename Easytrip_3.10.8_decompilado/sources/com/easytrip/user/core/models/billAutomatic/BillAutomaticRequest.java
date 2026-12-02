package com.easytrip.user.core.models.billAutomatic;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BillAutomaticRequest.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/easytrip/user/core/models/billAutomatic/BillAutomaticRequest;", "", "rfc", "", TypedValues.CycleType.S_WAVE_PERIOD, "(Ljava/lang/String;Ljava/lang/String;)V", "getPeriod", "()Ljava/lang/String;", "getRfc", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class BillAutomaticRequest {
    private final String period;
    private final String rfc;

    public static /* synthetic */ BillAutomaticRequest copy$default(BillAutomaticRequest billAutomaticRequest, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = billAutomaticRequest.rfc;
        }
        if ((i & 2) != 0) {
            str2 = billAutomaticRequest.period;
        }
        return billAutomaticRequest.copy(str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getRfc() {
        return this.rfc;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPeriod() {
        return this.period;
    }

    public final BillAutomaticRequest copy(String rfc, String period) {
        Intrinsics.checkNotNullParameter(rfc, "rfc");
        Intrinsics.checkNotNullParameter(period, "period");
        return new BillAutomaticRequest(rfc, period);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BillAutomaticRequest)) {
            return false;
        }
        BillAutomaticRequest billAutomaticRequest = (BillAutomaticRequest) other;
        return Intrinsics.areEqual(this.rfc, billAutomaticRequest.rfc) && Intrinsics.areEqual(this.period, billAutomaticRequest.period);
    }

    public int hashCode() {
        return (this.rfc.hashCode() * 31) + this.period.hashCode();
    }

    public String toString() {
        return "BillAutomaticRequest(rfc=" + this.rfc + ", period=" + this.period + ")";
    }

    public BillAutomaticRequest(String rfc, String period) {
        Intrinsics.checkNotNullParameter(rfc, "rfc");
        Intrinsics.checkNotNullParameter(period, "period");
        this.rfc = rfc;
        this.period = period;
    }

    public final String getRfc() {
        return this.rfc;
    }

    public final String getPeriod() {
        return this.period;
    }
}
