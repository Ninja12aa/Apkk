package com.easytrip.user.cases.myroute.calculateroute;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: CalculateRouteFormState.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0006\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\n\u001a\u00020\u000bHÖ\u0001J\t\u0010\f\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0005¨\u0006\u000e"}, d2 = {"Lcom/easytrip/user/cases/myroute/calculateroute/CalculateRouteFormState;", "", "isDataValid", "", "(Z)V", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CalculateRouteFormState {
    private final boolean isDataValid;

    public CalculateRouteFormState() {
        this(false, 1, null);
    }

    public static /* synthetic */ CalculateRouteFormState copy$default(CalculateRouteFormState calculateRouteFormState, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = calculateRouteFormState.isDataValid;
        }
        return calculateRouteFormState.copy(z);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsDataValid() {
        return this.isDataValid;
    }

    public final CalculateRouteFormState copy(boolean isDataValid) {
        return new CalculateRouteFormState(isDataValid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CalculateRouteFormState) && this.isDataValid == ((CalculateRouteFormState) other).isDataValid;
    }

    public int hashCode() {
        return Balance$$ExternalSyntheticBackport0.m(this.isDataValid);
    }

    public String toString() {
        return "CalculateRouteFormState(isDataValid=" + this.isDataValid + ")";
    }

    public CalculateRouteFormState(boolean z) {
        this.isDataValid = z;
    }

    public /* synthetic */ CalculateRouteFormState(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }

    public final boolean isDataValid() {
        return this.isDataValid;
    }
}
