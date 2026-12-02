package com.easytrip.user.core.models.gettokengoogle;

import com.facebook.internal.ServerProtocol;
import com.google.gson.annotations.SerializedName;
import com.stripe.android.model.PaymentMethodOptionsParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GetTokenGoogleRequest.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J;\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/easytrip/user/core/models/gettokengoogle/GetTokenGoogleRequest;", "", "grantType", "", PaymentMethodOptionsParams.Blik.PARAM_CODE, "clientId", "clientSecret", "redirectUri", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getClientId", "()Ljava/lang/String;", "getClientSecret", "getCode", "getGrantType", "getRedirectUri", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class GetTokenGoogleRequest {

    @SerializedName("client_id")
    private final String clientId;

    @SerializedName("client_secret")
    private final String clientSecret;

    @SerializedName(PaymentMethodOptionsParams.Blik.PARAM_CODE)
    private final String code;

    @SerializedName("grant_type")
    private final String grantType;

    @SerializedName(ServerProtocol.DIALOG_PARAM_REDIRECT_URI)
    private final String redirectUri;

    public static /* synthetic */ GetTokenGoogleRequest copy$default(GetTokenGoogleRequest getTokenGoogleRequest, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getTokenGoogleRequest.grantType;
        }
        if ((i & 2) != 0) {
            str2 = getTokenGoogleRequest.code;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = getTokenGoogleRequest.clientId;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = getTokenGoogleRequest.clientSecret;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = getTokenGoogleRequest.redirectUri;
        }
        return getTokenGoogleRequest.copy(str, str6, str7, str8, str5);
    }

    /* renamed from: component1, reason: from getter */
    public final String getGrantType() {
        return this.grantType;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* renamed from: component3, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    /* renamed from: component4, reason: from getter */
    public final String getClientSecret() {
        return this.clientSecret;
    }

    /* renamed from: component5, reason: from getter */
    public final String getRedirectUri() {
        return this.redirectUri;
    }

    public final GetTokenGoogleRequest copy(String grantType, String code, String clientId, String clientSecret, String redirectUri) {
        Intrinsics.checkNotNullParameter(grantType, "grantType");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(clientSecret, "clientSecret");
        Intrinsics.checkNotNullParameter(redirectUri, "redirectUri");
        return new GetTokenGoogleRequest(grantType, code, clientId, clientSecret, redirectUri);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetTokenGoogleRequest)) {
            return false;
        }
        GetTokenGoogleRequest getTokenGoogleRequest = (GetTokenGoogleRequest) other;
        return Intrinsics.areEqual(this.grantType, getTokenGoogleRequest.grantType) && Intrinsics.areEqual(this.code, getTokenGoogleRequest.code) && Intrinsics.areEqual(this.clientId, getTokenGoogleRequest.clientId) && Intrinsics.areEqual(this.clientSecret, getTokenGoogleRequest.clientSecret) && Intrinsics.areEqual(this.redirectUri, getTokenGoogleRequest.redirectUri);
    }

    public int hashCode() {
        return (((((((this.grantType.hashCode() * 31) + this.code.hashCode()) * 31) + this.clientId.hashCode()) * 31) + this.clientSecret.hashCode()) * 31) + this.redirectUri.hashCode();
    }

    public String toString() {
        return "GetTokenGoogleRequest(grantType=" + this.grantType + ", code=" + this.code + ", clientId=" + this.clientId + ", clientSecret=" + this.clientSecret + ", redirectUri=" + this.redirectUri + ")";
    }

    public GetTokenGoogleRequest(String grantType, String code, String clientId, String clientSecret, String redirectUri) {
        Intrinsics.checkNotNullParameter(grantType, "grantType");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(clientSecret, "clientSecret");
        Intrinsics.checkNotNullParameter(redirectUri, "redirectUri");
        this.grantType = grantType;
        this.code = code;
        this.clientId = clientId;
        this.clientSecret = clientSecret;
        this.redirectUri = redirectUri;
    }

    public final String getGrantType() {
        return this.grantType;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final String getClientSecret() {
        return this.clientSecret;
    }

    public final String getRedirectUri() {
        return this.redirectUri;
    }
}
