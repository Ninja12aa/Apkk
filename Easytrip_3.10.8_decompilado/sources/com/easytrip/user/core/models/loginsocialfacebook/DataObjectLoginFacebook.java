package com.easytrip.user.core.models.loginsocialfacebook;

import androidx.autofill.HintConstants;
import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import com.google.gson.annotations.SerializedName;
import com.huawei.location.lite.common.log.logwrite.LogWriteConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DataObjectLoginFacebook.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001By\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010\u0013J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010'\u001a\u00020\u0006HÆ\u0003J\t\u0010(\u001a\u00020\u0006HÆ\u0003J\t\u0010)\u001a\u00020\u0006HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0006HÆ\u0003J\t\u0010-\u001a\u00020\u0006HÆ\u0003J\t\u0010.\u001a\u00020\u0006HÆ\u0003J\t\u0010/\u001a\u00020\u0006HÆ\u0003J\t\u00100\u001a\u00020\u0006HÆ\u0003J\t\u00101\u001a\u00020\u0006HÆ\u0003J\t\u00102\u001a\u00020\u0006HÆ\u0003J\u0099\u0001\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u000208HÖ\u0001J\t\u00109\u001a\u00020\u0006HÖ\u0001R\u0016\u0010\u000f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u000e\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0016\u0010\u000b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0016\u0010\t\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0016\u0010\n\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0016\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0016\u0010\u0010\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u0016\u0010\f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0015¨\u0006:"}, d2 = {"Lcom/easytrip/user/core/models/loginsocialfacebook/DataObjectLoginFacebook;", "", "id", "", "userId", LogWriteConstants.PROVIDER, "", "providerId", "tokenFacebook", "refreshToken", "tokenExpiresIn", "name", HintConstants.AUTOFILL_HINT_USERNAME, "email", "image", "createdAt", "updatedAt", "user", "Lcom/easytrip/user/core/models/loginsocialfacebook/Profile;", "(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/easytrip/user/core/models/loginsocialfacebook/Profile;)V", "getCreatedAt", "()Ljava/lang/String;", "getEmail", "getId", "()J", "getImage", "getName", "getProvider", "getProviderId", "getRefreshToken", "getTokenExpiresIn", "getTokenFacebook", "getUpdatedAt", "getUser", "()Lcom/easytrip/user/core/models/loginsocialfacebook/Profile;", "getUserId", "getUsername", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class DataObjectLoginFacebook {

    @SerializedName("created_at")
    private final String createdAt;

    @SerializedName("email")
    private final String email;

    @SerializedName("id")
    private final long id;

    @SerializedName("image")
    private final String image;

    @SerializedName("name")
    private final String name;

    @SerializedName(LogWriteConstants.PROVIDER)
    private final String provider;

    @SerializedName("provider_id")
    private final String providerId;

    @SerializedName("refresh_token")
    private final String refreshToken;

    @SerializedName("token_expires_in")
    private final String tokenExpiresIn;

    @SerializedName("token")
    private final String tokenFacebook;

    @SerializedName("updated_at")
    private final String updatedAt;

    @SerializedName("user")
    private final Profile user;

    @SerializedName("user_id")
    private final long userId;

    @SerializedName(HintConstants.AUTOFILL_HINT_USERNAME)
    private final String username;

    /* renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* renamed from: component11, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* renamed from: component12, reason: from getter */
    public final String getCreatedAt() {
        return this.createdAt;
    }

    /* renamed from: component13, reason: from getter */
    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    /* renamed from: component14, reason: from getter */
    public final Profile getUser() {
        return this.user;
    }

    /* renamed from: component2, reason: from getter */
    public final long getUserId() {
        return this.userId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getProvider() {
        return this.provider;
    }

    /* renamed from: component4, reason: from getter */
    public final String getProviderId() {
        return this.providerId;
    }

    /* renamed from: component5, reason: from getter */
    public final String getTokenFacebook() {
        return this.tokenFacebook;
    }

    /* renamed from: component6, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    /* renamed from: component7, reason: from getter */
    public final String getTokenExpiresIn() {
        return this.tokenExpiresIn;
    }

    /* renamed from: component8, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component9, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    public final DataObjectLoginFacebook copy(long id, long userId, String provider, String providerId, String tokenFacebook, String refreshToken, String tokenExpiresIn, String name, String username, String email, String image, String createdAt, String updatedAt, Profile user) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(tokenFacebook, "tokenFacebook");
        Intrinsics.checkNotNullParameter(refreshToken, "refreshToken");
        Intrinsics.checkNotNullParameter(tokenExpiresIn, "tokenExpiresIn");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        return new DataObjectLoginFacebook(id, userId, provider, providerId, tokenFacebook, refreshToken, tokenExpiresIn, name, username, email, image, createdAt, updatedAt, user);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataObjectLoginFacebook)) {
            return false;
        }
        DataObjectLoginFacebook dataObjectLoginFacebook = (DataObjectLoginFacebook) other;
        return this.id == dataObjectLoginFacebook.id && this.userId == dataObjectLoginFacebook.userId && Intrinsics.areEqual(this.provider, dataObjectLoginFacebook.provider) && Intrinsics.areEqual(this.providerId, dataObjectLoginFacebook.providerId) && Intrinsics.areEqual(this.tokenFacebook, dataObjectLoginFacebook.tokenFacebook) && Intrinsics.areEqual(this.refreshToken, dataObjectLoginFacebook.refreshToken) && Intrinsics.areEqual(this.tokenExpiresIn, dataObjectLoginFacebook.tokenExpiresIn) && Intrinsics.areEqual(this.name, dataObjectLoginFacebook.name) && Intrinsics.areEqual(this.username, dataObjectLoginFacebook.username) && Intrinsics.areEqual(this.email, dataObjectLoginFacebook.email) && Intrinsics.areEqual(this.image, dataObjectLoginFacebook.image) && Intrinsics.areEqual(this.createdAt, dataObjectLoginFacebook.createdAt) && Intrinsics.areEqual(this.updatedAt, dataObjectLoginFacebook.updatedAt) && Intrinsics.areEqual(this.user, dataObjectLoginFacebook.user);
    }

    public int hashCode() {
        int m = ((((((((((((((((Balance$$ExternalSyntheticBackport0.m(this.id) * 31) + Balance$$ExternalSyntheticBackport0.m(this.userId)) * 31) + this.provider.hashCode()) * 31) + this.providerId.hashCode()) * 31) + this.tokenFacebook.hashCode()) * 31) + this.refreshToken.hashCode()) * 31) + this.tokenExpiresIn.hashCode()) * 31) + this.name.hashCode()) * 31) + this.username.hashCode()) * 31;
        String str = this.email;
        int hashCode = (((((((m + (str == null ? 0 : str.hashCode())) * 31) + this.image.hashCode()) * 31) + this.createdAt.hashCode()) * 31) + this.updatedAt.hashCode()) * 31;
        Profile profile = this.user;
        return hashCode + (profile != null ? profile.hashCode() : 0);
    }

    public String toString() {
        return "DataObjectLoginFacebook(id=" + this.id + ", userId=" + this.userId + ", provider=" + this.provider + ", providerId=" + this.providerId + ", tokenFacebook=" + this.tokenFacebook + ", refreshToken=" + this.refreshToken + ", tokenExpiresIn=" + this.tokenExpiresIn + ", name=" + this.name + ", username=" + this.username + ", email=" + this.email + ", image=" + this.image + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ", user=" + this.user + ")";
    }

    public DataObjectLoginFacebook(long j, long j2, String provider, String providerId, String tokenFacebook, String refreshToken, String tokenExpiresIn, String name, String username, String str, String image, String createdAt, String updatedAt, Profile profile) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(tokenFacebook, "tokenFacebook");
        Intrinsics.checkNotNullParameter(refreshToken, "refreshToken");
        Intrinsics.checkNotNullParameter(tokenExpiresIn, "tokenExpiresIn");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        this.id = j;
        this.userId = j2;
        this.provider = provider;
        this.providerId = providerId;
        this.tokenFacebook = tokenFacebook;
        this.refreshToken = refreshToken;
        this.tokenExpiresIn = tokenExpiresIn;
        this.name = name;
        this.username = username;
        this.email = str;
        this.image = image;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.user = profile;
    }

    public final long getId() {
        return this.id;
    }

    public final long getUserId() {
        return this.userId;
    }

    public final String getProvider() {
        return this.provider;
    }

    public final String getProviderId() {
        return this.providerId;
    }

    public final String getTokenFacebook() {
        return this.tokenFacebook;
    }

    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public final String getTokenExpiresIn() {
        return this.tokenExpiresIn;
    }

    public final String getName() {
        return this.name;
    }

    public final String getUsername() {
        return this.username;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    public final Profile getUser() {
        return this.user;
    }
}
