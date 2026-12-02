package com.easytrip.user.core.models;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NewCardData.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/easytrip/user/core/models/NewCardData;", "", "clientSecret", "", "stripePk", "(Ljava/lang/String;Ljava/lang/String;)V", "getClientSecret", "()Ljava/lang/String;", "getStripePk", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class NewCardData {

    @SerializedName("client_secret")
    private final String clientSecret;

    @SerializedName("stripe_pk")
    private final String stripePk;

    public static /* synthetic */ NewCardData copy$default(NewCardData newCardData, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = newCardData.clientSecret;
        }
        if ((i & 2) != 0) {
            str2 = newCardData.stripePk;
        }
        return newCardData.copy(str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getClientSecret() {
        return this.clientSecret;
    }

    /* renamed from: component2, reason: from getter */
    public final String getStripePk() {
        return this.stripePk;
    }

    public final NewCardData copy(String clientSecret, String stripePk) {
        Intrinsics.checkNotNullParameter(clientSecret, "clientSecret");
        Intrinsics.checkNotNullParameter(stripePk, "stripePk");
        return new NewCardData(clientSecret, stripePk);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewCardData)) {
            return false;
        }
        NewCardData newCardData = (NewCardData) other;
        return Intrinsics.areEqual(this.clientSecret, newCardData.clientSecret) && Intrinsics.areEqual(this.stripePk, newCardData.stripePk);
    }

    public int hashCode() {
        return (this.clientSecret.hashCode() * 31) + this.stripePk.hashCode();
    }

    public String toString() {
        return "NewCardData(clientSecret=" + this.clientSecret + ", stripePk=" + this.stripePk + ")";
    }

    public NewCardData(String clientSecret, String stripePk) {
        Intrinsics.checkNotNullParameter(clientSecret, "clientSecret");
        Intrinsics.checkNotNullParameter(stripePk, "stripePk");
        this.clientSecret = clientSecret;
        this.stripePk = stripePk;
    }

    public final String getClientSecret() {
        return this.clientSecret;
    }

    public final String getStripePk() {
        return this.stripePk;
    }
}
