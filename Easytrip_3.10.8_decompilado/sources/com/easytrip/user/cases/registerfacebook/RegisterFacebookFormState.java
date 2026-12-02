package com.easytrip.user.cases.registerfacebook;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RegisterFacebookFormState.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J<\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000e\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/easytrip/user/cases/registerfacebook/RegisterFacebookFormState;", "", "emailError", "", "phoneError", "acceptError", "isDataValid", "", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Z)V", "getAcceptError", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getEmailError", "()Z", "getPhoneError", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Z)Lcom/easytrip/user/cases/registerfacebook/RegisterFacebookFormState;", "equals", "other", "hashCode", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class RegisterFacebookFormState {
    private final Integer acceptError;
    private final Integer emailError;
    private final boolean isDataValid;
    private final Integer phoneError;

    public RegisterFacebookFormState() {
        this(null, null, null, false, 15, null);
    }

    public static /* synthetic */ RegisterFacebookFormState copy$default(RegisterFacebookFormState registerFacebookFormState, Integer num, Integer num2, Integer num3, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            num = registerFacebookFormState.emailError;
        }
        if ((i & 2) != 0) {
            num2 = registerFacebookFormState.phoneError;
        }
        if ((i & 4) != 0) {
            num3 = registerFacebookFormState.acceptError;
        }
        if ((i & 8) != 0) {
            z = registerFacebookFormState.isDataValid;
        }
        return registerFacebookFormState.copy(num, num2, num3, z);
    }

    /* renamed from: component1, reason: from getter */
    public final Integer getEmailError() {
        return this.emailError;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getPhoneError() {
        return this.phoneError;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getAcceptError() {
        return this.acceptError;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsDataValid() {
        return this.isDataValid;
    }

    public final RegisterFacebookFormState copy(Integer emailError, Integer phoneError, Integer acceptError, boolean isDataValid) {
        return new RegisterFacebookFormState(emailError, phoneError, acceptError, isDataValid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegisterFacebookFormState)) {
            return false;
        }
        RegisterFacebookFormState registerFacebookFormState = (RegisterFacebookFormState) other;
        return Intrinsics.areEqual(this.emailError, registerFacebookFormState.emailError) && Intrinsics.areEqual(this.phoneError, registerFacebookFormState.phoneError) && Intrinsics.areEqual(this.acceptError, registerFacebookFormState.acceptError) && this.isDataValid == registerFacebookFormState.isDataValid;
    }

    public int hashCode() {
        Integer num = this.emailError;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.phoneError;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.acceptError;
        return ((hashCode2 + (num3 != null ? num3.hashCode() : 0)) * 31) + Balance$$ExternalSyntheticBackport0.m(this.isDataValid);
    }

    public String toString() {
        return "RegisterFacebookFormState(emailError=" + this.emailError + ", phoneError=" + this.phoneError + ", acceptError=" + this.acceptError + ", isDataValid=" + this.isDataValid + ")";
    }

    public RegisterFacebookFormState(Integer num, Integer num2, Integer num3, boolean z) {
        this.emailError = num;
        this.phoneError = num2;
        this.acceptError = num3;
        this.isDataValid = z;
    }

    public /* synthetic */ RegisterFacebookFormState(Integer num, Integer num2, Integer num3, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : num3, (i & 8) != 0 ? false : z);
    }

    public final Integer getEmailError() {
        return this.emailError;
    }

    public final Integer getPhoneError() {
        return this.phoneError;
    }

    public final Integer getAcceptError() {
        return this.acceptError;
    }

    public final boolean isDataValid() {
        return this.isDataValid;
    }
}
