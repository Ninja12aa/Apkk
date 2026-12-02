package com.easytrip.user.core.models.registersocialfacebook;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RegisterFacebookRequest.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/easytrip/user/core/models/registersocialfacebook/RegisterFacebookRequest;", "", "email", "", "phone", "tag", "socialId", "isIndividual", "", "accept", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "getAccept", "()Z", "getEmail", "()Ljava/lang/String;", "getPhone", "getSocialId", "getTag", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class RegisterFacebookRequest {

    @SerializedName("accept")
    private final boolean accept;

    @SerializedName("email")
    private final String email;

    @SerializedName("is_individual")
    private final boolean isIndividual;

    @SerializedName("phone")
    private final String phone;

    @SerializedName("social_id")
    private final String socialId;

    @SerializedName("tag")
    private final String tag;

    public static /* synthetic */ RegisterFacebookRequest copy$default(RegisterFacebookRequest registerFacebookRequest, String str, String str2, String str3, String str4, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = registerFacebookRequest.email;
        }
        if ((i & 2) != 0) {
            str2 = registerFacebookRequest.phone;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = registerFacebookRequest.tag;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            str4 = registerFacebookRequest.socialId;
        }
        String str7 = str4;
        if ((i & 16) != 0) {
            z = registerFacebookRequest.isIndividual;
        }
        boolean z3 = z;
        if ((i & 32) != 0) {
            z2 = registerFacebookRequest.accept;
        }
        return registerFacebookRequest.copy(str, str5, str6, str7, z3, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPhone() {
        return this.phone;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    /* renamed from: component4, reason: from getter */
    public final String getSocialId() {
        return this.socialId;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsIndividual() {
        return this.isIndividual;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getAccept() {
        return this.accept;
    }

    public final RegisterFacebookRequest copy(String email, String phone, String tag, String socialId, boolean isIndividual, boolean accept) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(socialId, "socialId");
        return new RegisterFacebookRequest(email, phone, tag, socialId, isIndividual, accept);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegisterFacebookRequest)) {
            return false;
        }
        RegisterFacebookRequest registerFacebookRequest = (RegisterFacebookRequest) other;
        return Intrinsics.areEqual(this.email, registerFacebookRequest.email) && Intrinsics.areEqual(this.phone, registerFacebookRequest.phone) && Intrinsics.areEqual(this.tag, registerFacebookRequest.tag) && Intrinsics.areEqual(this.socialId, registerFacebookRequest.socialId) && this.isIndividual == registerFacebookRequest.isIndividual && this.accept == registerFacebookRequest.accept;
    }

    public int hashCode() {
        return (((((((((this.email.hashCode() * 31) + this.phone.hashCode()) * 31) + this.tag.hashCode()) * 31) + this.socialId.hashCode()) * 31) + Balance$$ExternalSyntheticBackport0.m(this.isIndividual)) * 31) + Balance$$ExternalSyntheticBackport0.m(this.accept);
    }

    public String toString() {
        return "RegisterFacebookRequest(email=" + this.email + ", phone=" + this.phone + ", tag=" + this.tag + ", socialId=" + this.socialId + ", isIndividual=" + this.isIndividual + ", accept=" + this.accept + ")";
    }

    public RegisterFacebookRequest(String email, String phone, String tag, String socialId, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(socialId, "socialId");
        this.email = email;
        this.phone = phone;
        this.tag = tag;
        this.socialId = socialId;
        this.isIndividual = z;
        this.accept = z2;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getSocialId() {
        return this.socialId;
    }

    public final boolean isIndividual() {
        return this.isIndividual;
    }

    public final boolean getAccept() {
        return this.accept;
    }
}
