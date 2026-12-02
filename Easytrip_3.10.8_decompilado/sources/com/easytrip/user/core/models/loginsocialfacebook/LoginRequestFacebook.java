package com.easytrip.user.core.models.loginsocialfacebook;

import com.google.gson.annotations.SerializedName;
import com.huawei.location.lite.common.log.logwrite.LogWriteConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LoginRequestFacebook.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/easytrip/user/core/models/loginsocialfacebook/LoginRequestFacebook;", "", LogWriteConstants.PROVIDER, "", "providerId", "token", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getProvider", "()Ljava/lang/String;", "getProviderId", "getToken", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class LoginRequestFacebook {

    @SerializedName(LogWriteConstants.PROVIDER)
    private final String provider;

    @SerializedName("provider_id")
    private final String providerId;

    @SerializedName("token")
    private final String token;

    public static /* synthetic */ LoginRequestFacebook copy$default(LoginRequestFacebook loginRequestFacebook, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = loginRequestFacebook.provider;
        }
        if ((i & 2) != 0) {
            str2 = loginRequestFacebook.providerId;
        }
        if ((i & 4) != 0) {
            str3 = loginRequestFacebook.token;
        }
        return loginRequestFacebook.copy(str, str2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getProvider() {
        return this.provider;
    }

    /* renamed from: component2, reason: from getter */
    public final String getProviderId() {
        return this.providerId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    public final LoginRequestFacebook copy(String provider, String providerId, String token) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(token, "token");
        return new LoginRequestFacebook(provider, providerId, token);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoginRequestFacebook)) {
            return false;
        }
        LoginRequestFacebook loginRequestFacebook = (LoginRequestFacebook) other;
        return Intrinsics.areEqual(this.provider, loginRequestFacebook.provider) && Intrinsics.areEqual(this.providerId, loginRequestFacebook.providerId) && Intrinsics.areEqual(this.token, loginRequestFacebook.token);
    }

    public int hashCode() {
        return (((this.provider.hashCode() * 31) + this.providerId.hashCode()) * 31) + this.token.hashCode();
    }

    public String toString() {
        return "LoginRequestFacebook(provider=" + this.provider + ", providerId=" + this.providerId + ", token=" + this.token + ")";
    }

    public LoginRequestFacebook(String provider, String providerId, String token) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(token, "token");
        this.provider = provider;
        this.providerId = providerId;
        this.token = token;
    }

    public final String getProvider() {
        return this.provider;
    }

    public final String getProviderId() {
        return this.providerId;
    }

    public final String getToken() {
        return this.token;
    }
}
