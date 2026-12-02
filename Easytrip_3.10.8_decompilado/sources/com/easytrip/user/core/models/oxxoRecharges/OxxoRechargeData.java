package com.easytrip.user.core.models.oxxoRecharges;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OxxoRechargeData.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001By\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0002\u0010\u000fJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0085\u0001\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\u0005HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011R\u0016\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0011¨\u0006/"}, d2 = {"Lcom/easytrip/user/core/models/oxxoRecharges/OxxoRechargeData;", "", "requestAccountRechargeManualStatus", "", "newBalance", "", "prevBalance", "minBalance", "maxBalance", "clientSecret", "remoteStatus", "name", "email", "secret", "stripePk", "(Ljava/lang/String;IILjava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getClientSecret", "()Ljava/lang/String;", "getEmail", "getMaxBalance", "()Ljava/lang/Object;", "getMinBalance", "getName", "getNewBalance", "()I", "getPrevBalance", "getRemoteStatus", "getRequestAccountRechargeManualStatus", "getSecret", "getStripePk", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class OxxoRechargeData {

    @SerializedName("ClientSecret")
    private final String clientSecret;
    private final String email;

    @SerializedName("MaxBalance")
    private final Object maxBalance;

    @SerializedName("MinBalance")
    private final Object minBalance;
    private final String name;

    @SerializedName("NewBalance")
    private final int newBalance;

    @SerializedName("PrevBalance")
    private final int prevBalance;

    @SerializedName("RemoteStatus")
    private final String remoteStatus;

    @SerializedName("RequestAccountRechargeManualStatus")
    private final String requestAccountRechargeManualStatus;
    private final String secret;

    @SerializedName("StripePk")
    private final String stripePk;

    /* renamed from: component1, reason: from getter */
    public final String getRequestAccountRechargeManualStatus() {
        return this.requestAccountRechargeManualStatus;
    }

    /* renamed from: component10, reason: from getter */
    public final String getSecret() {
        return this.secret;
    }

    /* renamed from: component11, reason: from getter */
    public final String getStripePk() {
        return this.stripePk;
    }

    /* renamed from: component2, reason: from getter */
    public final int getNewBalance() {
        return this.newBalance;
    }

    /* renamed from: component3, reason: from getter */
    public final int getPrevBalance() {
        return this.prevBalance;
    }

    /* renamed from: component4, reason: from getter */
    public final Object getMinBalance() {
        return this.minBalance;
    }

    /* renamed from: component5, reason: from getter */
    public final Object getMaxBalance() {
        return this.maxBalance;
    }

    /* renamed from: component6, reason: from getter */
    public final String getClientSecret() {
        return this.clientSecret;
    }

    /* renamed from: component7, reason: from getter */
    public final String getRemoteStatus() {
        return this.remoteStatus;
    }

    /* renamed from: component8, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component9, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    public final OxxoRechargeData copy(String requestAccountRechargeManualStatus, int newBalance, int prevBalance, Object minBalance, Object maxBalance, String clientSecret, String remoteStatus, String name, String email, String secret, String stripePk) {
        Intrinsics.checkNotNullParameter(requestAccountRechargeManualStatus, "requestAccountRechargeManualStatus");
        Intrinsics.checkNotNullParameter(stripePk, "stripePk");
        return new OxxoRechargeData(requestAccountRechargeManualStatus, newBalance, prevBalance, minBalance, maxBalance, clientSecret, remoteStatus, name, email, secret, stripePk);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OxxoRechargeData)) {
            return false;
        }
        OxxoRechargeData oxxoRechargeData = (OxxoRechargeData) other;
        return Intrinsics.areEqual(this.requestAccountRechargeManualStatus, oxxoRechargeData.requestAccountRechargeManualStatus) && this.newBalance == oxxoRechargeData.newBalance && this.prevBalance == oxxoRechargeData.prevBalance && Intrinsics.areEqual(this.minBalance, oxxoRechargeData.minBalance) && Intrinsics.areEqual(this.maxBalance, oxxoRechargeData.maxBalance) && Intrinsics.areEqual(this.clientSecret, oxxoRechargeData.clientSecret) && Intrinsics.areEqual(this.remoteStatus, oxxoRechargeData.remoteStatus) && Intrinsics.areEqual(this.name, oxxoRechargeData.name) && Intrinsics.areEqual(this.email, oxxoRechargeData.email) && Intrinsics.areEqual(this.secret, oxxoRechargeData.secret) && Intrinsics.areEqual(this.stripePk, oxxoRechargeData.stripePk);
    }

    public int hashCode() {
        int hashCode = ((((this.requestAccountRechargeManualStatus.hashCode() * 31) + this.newBalance) * 31) + this.prevBalance) * 31;
        Object obj = this.minBalance;
        int hashCode2 = (hashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.maxBalance;
        int hashCode3 = (hashCode2 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        String str = this.clientSecret;
        int hashCode4 = (hashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.remoteStatus;
        int hashCode5 = (hashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.name;
        int hashCode6 = (hashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.email;
        int hashCode7 = (hashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.secret;
        return ((hashCode7 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.stripePk.hashCode();
    }

    public String toString() {
        return "OxxoRechargeData(requestAccountRechargeManualStatus=" + this.requestAccountRechargeManualStatus + ", newBalance=" + this.newBalance + ", prevBalance=" + this.prevBalance + ", minBalance=" + this.minBalance + ", maxBalance=" + this.maxBalance + ", clientSecret=" + this.clientSecret + ", remoteStatus=" + this.remoteStatus + ", name=" + this.name + ", email=" + this.email + ", secret=" + this.secret + ", stripePk=" + this.stripePk + ")";
    }

    public OxxoRechargeData(String requestAccountRechargeManualStatus, int i, int i2, Object obj, Object obj2, String str, String str2, String str3, String str4, String str5, String stripePk) {
        Intrinsics.checkNotNullParameter(requestAccountRechargeManualStatus, "requestAccountRechargeManualStatus");
        Intrinsics.checkNotNullParameter(stripePk, "stripePk");
        this.requestAccountRechargeManualStatus = requestAccountRechargeManualStatus;
        this.newBalance = i;
        this.prevBalance = i2;
        this.minBalance = obj;
        this.maxBalance = obj2;
        this.clientSecret = str;
        this.remoteStatus = str2;
        this.name = str3;
        this.email = str4;
        this.secret = str5;
        this.stripePk = stripePk;
    }

    public /* synthetic */ OxxoRechargeData(String str, int i, int i2, Object obj, Object obj2, String str2, String str3, String str4, String str5, String str6, String str7, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, i2, (i3 & 8) != 0 ? null : obj, (i3 & 16) != 0 ? null : obj2, (i3 & 32) != 0 ? null : str2, (i3 & 64) != 0 ? null : str3, (i3 & 128) != 0 ? null : str4, (i3 & 256) != 0 ? null : str5, (i3 & 512) != 0 ? null : str6, str7);
    }

    public final String getRequestAccountRechargeManualStatus() {
        return this.requestAccountRechargeManualStatus;
    }

    public final int getNewBalance() {
        return this.newBalance;
    }

    public final int getPrevBalance() {
        return this.prevBalance;
    }

    public final Object getMinBalance() {
        return this.minBalance;
    }

    public final Object getMaxBalance() {
        return this.maxBalance;
    }

    public final String getClientSecret() {
        return this.clientSecret;
    }

    public final String getRemoteStatus() {
        return this.remoteStatus;
    }

    public final String getName() {
        return this.name;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getSecret() {
        return this.secret;
    }

    public final String getStripePk() {
        return this.stripePk;
    }
}
