package com.easytrip.user.cases.login;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LoginFormState.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J0\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/easytrip/user/cases/login/LoginFormState;", "", "emailError", "", "passwordError", "isDataValid", "", "(Ljava/lang/Integer;Ljava/lang/Integer;Z)V", "getEmailError", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "()Z", "getPasswordError", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Z)Lcom/easytrip/user/cases/login/LoginFormState;", "equals", "other", "hashCode", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class LoginFormState {
    private final Integer emailError;
    private final boolean isDataValid;
    private final Integer passwordError;

    public LoginFormState() {
        this(null, null, false, 7, null);
    }

    public static /* synthetic */ LoginFormState copy$default(LoginFormState loginFormState, Integer num, Integer num2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            num = loginFormState.emailError;
        }
        if ((i & 2) != 0) {
            num2 = loginFormState.passwordError;
        }
        if ((i & 4) != 0) {
            z = loginFormState.isDataValid;
        }
        return loginFormState.copy(num, num2, z);
    }

    /* renamed from: component1, reason: from getter */
    public final Integer getEmailError() {
        return this.emailError;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getPasswordError() {
        return this.passwordError;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsDataValid() {
        return this.isDataValid;
    }

    public final LoginFormState copy(Integer emailError, Integer passwordError, boolean isDataValid) {
        return new LoginFormState(emailError, passwordError, isDataValid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoginFormState)) {
            return false;
        }
        LoginFormState loginFormState = (LoginFormState) other;
        return Intrinsics.areEqual(this.emailError, loginFormState.emailError) && Intrinsics.areEqual(this.passwordError, loginFormState.passwordError) && this.isDataValid == loginFormState.isDataValid;
    }

    public int hashCode() {
        Integer num = this.emailError;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.passwordError;
        return ((hashCode + (num2 != null ? num2.hashCode() : 0)) * 31) + Balance$$ExternalSyntheticBackport0.m(this.isDataValid);
    }

    public String toString() {
        return "LoginFormState(emailError=" + this.emailError + ", passwordError=" + this.passwordError + ", isDataValid=" + this.isDataValid + ")";
    }

    public LoginFormState(Integer num, Integer num2, boolean z) {
        this.emailError = num;
        this.passwordError = num2;
        this.isDataValid = z;
    }

    public /* synthetic */ LoginFormState(Integer num, Integer num2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? false : z);
    }

    public final Integer getEmailError() {
        return this.emailError;
    }

    public final Integer getPasswordError() {
        return this.passwordError;
    }

    public final boolean isDataValid() {
        return this.isDataValid;
    }
}
