package com.easytrip.user.cases.changePassword;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ChangePasswordFormState.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J<\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000e\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/easytrip/user/cases/changePassword/ChangePasswordFormState;", "", "currentPasswordError", "", "newPasswordError", "newPasswordConfirmationError", "isDataValid", "", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Z)V", "getCurrentPasswordError", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "()Z", "getNewPasswordConfirmationError", "getNewPasswordError", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Z)Lcom/easytrip/user/cases/changePassword/ChangePasswordFormState;", "equals", "other", "hashCode", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ChangePasswordFormState {
    private final Integer currentPasswordError;
    private final boolean isDataValid;
    private final Integer newPasswordConfirmationError;
    private final Integer newPasswordError;

    public ChangePasswordFormState() {
        this(null, null, null, false, 15, null);
    }

    public static /* synthetic */ ChangePasswordFormState copy$default(ChangePasswordFormState changePasswordFormState, Integer num, Integer num2, Integer num3, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            num = changePasswordFormState.currentPasswordError;
        }
        if ((i & 2) != 0) {
            num2 = changePasswordFormState.newPasswordError;
        }
        if ((i & 4) != 0) {
            num3 = changePasswordFormState.newPasswordConfirmationError;
        }
        if ((i & 8) != 0) {
            z = changePasswordFormState.isDataValid;
        }
        return changePasswordFormState.copy(num, num2, num3, z);
    }

    /* renamed from: component1, reason: from getter */
    public final Integer getCurrentPasswordError() {
        return this.currentPasswordError;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getNewPasswordError() {
        return this.newPasswordError;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getNewPasswordConfirmationError() {
        return this.newPasswordConfirmationError;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsDataValid() {
        return this.isDataValid;
    }

    public final ChangePasswordFormState copy(Integer currentPasswordError, Integer newPasswordError, Integer newPasswordConfirmationError, boolean isDataValid) {
        return new ChangePasswordFormState(currentPasswordError, newPasswordError, newPasswordConfirmationError, isDataValid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChangePasswordFormState)) {
            return false;
        }
        ChangePasswordFormState changePasswordFormState = (ChangePasswordFormState) other;
        return Intrinsics.areEqual(this.currentPasswordError, changePasswordFormState.currentPasswordError) && Intrinsics.areEqual(this.newPasswordError, changePasswordFormState.newPasswordError) && Intrinsics.areEqual(this.newPasswordConfirmationError, changePasswordFormState.newPasswordConfirmationError) && this.isDataValid == changePasswordFormState.isDataValid;
    }

    public int hashCode() {
        Integer num = this.currentPasswordError;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.newPasswordError;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.newPasswordConfirmationError;
        return ((hashCode2 + (num3 != null ? num3.hashCode() : 0)) * 31) + Balance$$ExternalSyntheticBackport0.m(this.isDataValid);
    }

    public String toString() {
        return "ChangePasswordFormState(currentPasswordError=" + this.currentPasswordError + ", newPasswordError=" + this.newPasswordError + ", newPasswordConfirmationError=" + this.newPasswordConfirmationError + ", isDataValid=" + this.isDataValid + ")";
    }

    public ChangePasswordFormState(Integer num, Integer num2, Integer num3, boolean z) {
        this.currentPasswordError = num;
        this.newPasswordError = num2;
        this.newPasswordConfirmationError = num3;
        this.isDataValid = z;
    }

    public /* synthetic */ ChangePasswordFormState(Integer num, Integer num2, Integer num3, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : num3, (i & 8) != 0 ? false : z);
    }

    public final Integer getCurrentPasswordError() {
        return this.currentPasswordError;
    }

    public final Integer getNewPasswordError() {
        return this.newPasswordError;
    }

    public final Integer getNewPasswordConfirmationError() {
        return this.newPasswordConfirmationError;
    }

    public final boolean isDataValid() {
        return this.isDataValid;
    }
}
