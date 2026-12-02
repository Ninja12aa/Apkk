package com.easytrip.user.core.models;

import androidx.autofill.HintConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RegisterRequest.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0002\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003JO\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006!"}, d2 = {"Lcom/easytrip/user/core/models/RegisterRequest;", "", "email", "", HintConstants.AUTOFILL_HINT_PASSWORD, "tag", "passwordConfirmation", "phone", "isIndividual", "", "accept", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "getAccept", "()Z", "getEmail", "()Ljava/lang/String;", "getPassword", "getPasswordConfirmation", "getPhone", "getTag", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class RegisterRequest {
    private final boolean accept;
    private final String email;

    @SerializedName("is_individual")
    private final boolean isIndividual;
    private final String password;

    @SerializedName("password_confirmation")
    private final String passwordConfirmation;
    private final String phone;
    private final String tag;

    public static /* synthetic */ RegisterRequest copy$default(RegisterRequest registerRequest, String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = registerRequest.email;
        }
        if ((i & 2) != 0) {
            str2 = registerRequest.password;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = registerRequest.tag;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = registerRequest.passwordConfirmation;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = registerRequest.phone;
        }
        String str9 = str5;
        if ((i & 32) != 0) {
            z = registerRequest.isIndividual;
        }
        boolean z3 = z;
        if ((i & 64) != 0) {
            z2 = registerRequest.accept;
        }
        return registerRequest.copy(str, str6, str7, str8, str9, z3, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPassword() {
        return this.password;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    /* renamed from: component4, reason: from getter */
    public final String getPasswordConfirmation() {
        return this.passwordConfirmation;
    }

    /* renamed from: component5, reason: from getter */
    public final String getPhone() {
        return this.phone;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getIsIndividual() {
        return this.isIndividual;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getAccept() {
        return this.accept;
    }

    public final RegisterRequest copy(String email, String password, String tag, String passwordConfirmation, String phone, boolean isIndividual, boolean accept) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(passwordConfirmation, "passwordConfirmation");
        Intrinsics.checkNotNullParameter(phone, "phone");
        return new RegisterRequest(email, password, tag, passwordConfirmation, phone, isIndividual, accept);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegisterRequest)) {
            return false;
        }
        RegisterRequest registerRequest = (RegisterRequest) other;
        return Intrinsics.areEqual(this.email, registerRequest.email) && Intrinsics.areEqual(this.password, registerRequest.password) && Intrinsics.areEqual(this.tag, registerRequest.tag) && Intrinsics.areEqual(this.passwordConfirmation, registerRequest.passwordConfirmation) && Intrinsics.areEqual(this.phone, registerRequest.phone) && this.isIndividual == registerRequest.isIndividual && this.accept == registerRequest.accept;
    }

    public int hashCode() {
        return (((((((((((this.email.hashCode() * 31) + this.password.hashCode()) * 31) + this.tag.hashCode()) * 31) + this.passwordConfirmation.hashCode()) * 31) + this.phone.hashCode()) * 31) + Balance$$ExternalSyntheticBackport0.m(this.isIndividual)) * 31) + Balance$$ExternalSyntheticBackport0.m(this.accept);
    }

    public String toString() {
        return "RegisterRequest(email=" + this.email + ", password=" + this.password + ", tag=" + this.tag + ", passwordConfirmation=" + this.passwordConfirmation + ", phone=" + this.phone + ", isIndividual=" + this.isIndividual + ", accept=" + this.accept + ")";
    }

    public RegisterRequest(String email, String password, String tag, String passwordConfirmation, String phone, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(passwordConfirmation, "passwordConfirmation");
        Intrinsics.checkNotNullParameter(phone, "phone");
        this.email = email;
        this.password = password;
        this.tag = tag;
        this.passwordConfirmation = passwordConfirmation;
        this.phone = phone;
        this.isIndividual = z;
        this.accept = z2;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getPassword() {
        return this.password;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getPasswordConfirmation() {
        return this.passwordConfirmation;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final boolean isIndividual() {
        return this.isIndividual;
    }

    public final boolean getAccept() {
        return this.accept;
    }
}
