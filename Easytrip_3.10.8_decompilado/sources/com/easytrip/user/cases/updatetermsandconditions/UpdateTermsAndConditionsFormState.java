package com.easytrip.user.cases.updatetermsandconditions;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UpdateTermsAndConditionsFormState.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\t\u0010\f\u001a\u00020\u0005HÆ\u0003J$\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/easytrip/user/cases/updatetermsandconditions/UpdateTermsAndConditionsFormState;", "", "acceptTermsAndConditionsError", "", "isDataValid", "", "(Ljava/lang/Integer;Z)V", "getAcceptTermsAndConditionsError", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "()Z", "component1", "component2", "copy", "(Ljava/lang/Integer;Z)Lcom/easytrip/user/cases/updatetermsandconditions/UpdateTermsAndConditionsFormState;", "equals", "other", "hashCode", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class UpdateTermsAndConditionsFormState {
    private final Integer acceptTermsAndConditionsError;
    private final boolean isDataValid;

    /* JADX WARN: Multi-variable type inference failed */
    public UpdateTermsAndConditionsFormState() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ UpdateTermsAndConditionsFormState copy$default(UpdateTermsAndConditionsFormState updateTermsAndConditionsFormState, Integer num, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            num = updateTermsAndConditionsFormState.acceptTermsAndConditionsError;
        }
        if ((i & 2) != 0) {
            z = updateTermsAndConditionsFormState.isDataValid;
        }
        return updateTermsAndConditionsFormState.copy(num, z);
    }

    /* renamed from: component1, reason: from getter */
    public final Integer getAcceptTermsAndConditionsError() {
        return this.acceptTermsAndConditionsError;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsDataValid() {
        return this.isDataValid;
    }

    public final UpdateTermsAndConditionsFormState copy(Integer acceptTermsAndConditionsError, boolean isDataValid) {
        return new UpdateTermsAndConditionsFormState(acceptTermsAndConditionsError, isDataValid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateTermsAndConditionsFormState)) {
            return false;
        }
        UpdateTermsAndConditionsFormState updateTermsAndConditionsFormState = (UpdateTermsAndConditionsFormState) other;
        return Intrinsics.areEqual(this.acceptTermsAndConditionsError, updateTermsAndConditionsFormState.acceptTermsAndConditionsError) && this.isDataValid == updateTermsAndConditionsFormState.isDataValid;
    }

    public int hashCode() {
        Integer num = this.acceptTermsAndConditionsError;
        return ((num == null ? 0 : num.hashCode()) * 31) + Balance$$ExternalSyntheticBackport0.m(this.isDataValid);
    }

    public String toString() {
        return "UpdateTermsAndConditionsFormState(acceptTermsAndConditionsError=" + this.acceptTermsAndConditionsError + ", isDataValid=" + this.isDataValid + ")";
    }

    public UpdateTermsAndConditionsFormState(Integer num, boolean z) {
        this.acceptTermsAndConditionsError = num;
        this.isDataValid = z;
    }

    public /* synthetic */ UpdateTermsAndConditionsFormState(Integer num, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? false : z);
    }

    public final Integer getAcceptTermsAndConditionsError() {
        return this.acceptTermsAndConditionsError;
    }

    public final boolean isDataValid() {
        return this.isDataValid;
    }
}
