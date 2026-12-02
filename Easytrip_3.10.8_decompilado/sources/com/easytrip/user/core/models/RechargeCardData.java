package com.easytrip.user.core.models;

import com.google.gson.annotations.SerializedName;
import com.huawei.wisesecurity.ucs.common.exception.UcsErrorCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RechargeCardData.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B}\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010%\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010&\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u0086\u0001\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÆ\u0001¢\u0006\u0002\u0010*J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\n\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0017\u0010\u0015R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0018\u0010\u0015R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u001b\u0010\u0015R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013¨\u00061"}, d2 = {"Lcom/easytrip/user/core/models/RechargeCardData;", "", "paymentIntent", "Lcom/easytrip/user/core/models/PaymentIntentObject;", "status", "", "requestAccountRechargeManualStatus", "newBalance", "", "prevBalance", "minBalance", "maxBalance", "clientSecret", "cardErrorDetails", "remoteStatus", "(Lcom/easytrip/user/core/models/PaymentIntentObject;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V", "getCardErrorDetails", "()Ljava/lang/Object;", "getClientSecret", "()Ljava/lang/String;", "getMaxBalance", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getMinBalance", "getNewBalance", "getPaymentIntent", "()Lcom/easytrip/user/core/models/PaymentIntentObject;", "getPrevBalance", "getRemoteStatus", "getRequestAccountRechargeManualStatus", "getStatus", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lcom/easytrip/user/core/models/PaymentIntentObject;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)Lcom/easytrip/user/core/models/RechargeCardData;", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class RechargeCardData {

    @SerializedName("cardErrorDetails")
    private final Object cardErrorDetails;

    @SerializedName("ClientSecret")
    private final String clientSecret;

    @SerializedName("MaxBalance")
    private final Long maxBalance;

    @SerializedName("MinBalance")
    private final Long minBalance;

    @SerializedName("NewBalance")
    private final Long newBalance;

    @SerializedName("paymentIntent")
    private final PaymentIntentObject paymentIntent;

    @SerializedName("PrevBalance")
    private final Long prevBalance;

    @SerializedName("RemoteStatus")
    private final Object remoteStatus;

    @SerializedName("RequestAccountRechargeManualStatus")
    private final String requestAccountRechargeManualStatus;

    @SerializedName("status")
    private final String status;

    public RechargeCardData() {
        this(null, null, null, null, null, null, null, null, null, null, UcsErrorCode.CHECK_PKGNAME_CERTFP_ERROR, null);
    }

    /* renamed from: component1, reason: from getter */
    public final PaymentIntentObject getPaymentIntent() {
        return this.paymentIntent;
    }

    /* renamed from: component10, reason: from getter */
    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    /* renamed from: component2, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* renamed from: component3, reason: from getter */
    public final String getRequestAccountRechargeManualStatus() {
        return this.requestAccountRechargeManualStatus;
    }

    /* renamed from: component4, reason: from getter */
    public final Long getNewBalance() {
        return this.newBalance;
    }

    /* renamed from: component5, reason: from getter */
    public final Long getPrevBalance() {
        return this.prevBalance;
    }

    /* renamed from: component6, reason: from getter */
    public final Long getMinBalance() {
        return this.minBalance;
    }

    /* renamed from: component7, reason: from getter */
    public final Long getMaxBalance() {
        return this.maxBalance;
    }

    /* renamed from: component8, reason: from getter */
    public final String getClientSecret() {
        return this.clientSecret;
    }

    /* renamed from: component9, reason: from getter */
    public final Object getCardErrorDetails() {
        return this.cardErrorDetails;
    }

    public final RechargeCardData copy(PaymentIntentObject paymentIntent, String status, String requestAccountRechargeManualStatus, Long newBalance, Long prevBalance, Long minBalance, Long maxBalance, String clientSecret, Object cardErrorDetails, Object remoteStatus) {
        return new RechargeCardData(paymentIntent, status, requestAccountRechargeManualStatus, newBalance, prevBalance, minBalance, maxBalance, clientSecret, cardErrorDetails, remoteStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RechargeCardData)) {
            return false;
        }
        RechargeCardData rechargeCardData = (RechargeCardData) other;
        return Intrinsics.areEqual(this.paymentIntent, rechargeCardData.paymentIntent) && Intrinsics.areEqual(this.status, rechargeCardData.status) && Intrinsics.areEqual(this.requestAccountRechargeManualStatus, rechargeCardData.requestAccountRechargeManualStatus) && Intrinsics.areEqual(this.newBalance, rechargeCardData.newBalance) && Intrinsics.areEqual(this.prevBalance, rechargeCardData.prevBalance) && Intrinsics.areEqual(this.minBalance, rechargeCardData.minBalance) && Intrinsics.areEqual(this.maxBalance, rechargeCardData.maxBalance) && Intrinsics.areEqual(this.clientSecret, rechargeCardData.clientSecret) && Intrinsics.areEqual(this.cardErrorDetails, rechargeCardData.cardErrorDetails) && Intrinsics.areEqual(this.remoteStatus, rechargeCardData.remoteStatus);
    }

    public int hashCode() {
        PaymentIntentObject paymentIntentObject = this.paymentIntent;
        int hashCode = (paymentIntentObject == null ? 0 : paymentIntentObject.hashCode()) * 31;
        String str = this.status;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.requestAccountRechargeManualStatus;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.newBalance;
        int hashCode4 = (hashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.prevBalance;
        int hashCode5 = (hashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.minBalance;
        int hashCode6 = (hashCode5 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.maxBalance;
        int hashCode7 = (hashCode6 + (l4 == null ? 0 : l4.hashCode())) * 31;
        String str3 = this.clientSecret;
        int hashCode8 = (hashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Object obj = this.cardErrorDetails;
        int hashCode9 = (hashCode8 + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.remoteStatus;
        return hashCode9 + (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "RechargeCardData(paymentIntent=" + this.paymentIntent + ", status=" + this.status + ", requestAccountRechargeManualStatus=" + this.requestAccountRechargeManualStatus + ", newBalance=" + this.newBalance + ", prevBalance=" + this.prevBalance + ", minBalance=" + this.minBalance + ", maxBalance=" + this.maxBalance + ", clientSecret=" + this.clientSecret + ", cardErrorDetails=" + this.cardErrorDetails + ", remoteStatus=" + this.remoteStatus + ")";
    }

    public RechargeCardData(PaymentIntentObject paymentIntentObject, String str, String str2, Long l, Long l2, Long l3, Long l4, String str3, Object obj, Object obj2) {
        this.paymentIntent = paymentIntentObject;
        this.status = str;
        this.requestAccountRechargeManualStatus = str2;
        this.newBalance = l;
        this.prevBalance = l2;
        this.minBalance = l3;
        this.maxBalance = l4;
        this.clientSecret = str3;
        this.cardErrorDetails = obj;
        this.remoteStatus = obj2;
    }

    public /* synthetic */ RechargeCardData(PaymentIntentObject paymentIntentObject, String str, String str2, Long l, Long l2, Long l3, Long l4, String str3, Object obj, Object obj2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : paymentIntentObject, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : l, (i & 16) != 0 ? null : l2, (i & 32) != 0 ? null : l3, (i & 64) != 0 ? null : l4, (i & 128) != 0 ? null : str3, (i & 256) != 0 ? null : obj, (i & 512) == 0 ? obj2 : null);
    }

    public final PaymentIntentObject getPaymentIntent() {
        return this.paymentIntent;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getRequestAccountRechargeManualStatus() {
        return this.requestAccountRechargeManualStatus;
    }

    public final Long getNewBalance() {
        return this.newBalance;
    }

    public final Long getPrevBalance() {
        return this.prevBalance;
    }

    public final Long getMinBalance() {
        return this.minBalance;
    }

    public final Long getMaxBalance() {
        return this.maxBalance;
    }

    public final String getClientSecret() {
        return this.clientSecret;
    }

    public final Object getCardErrorDetails() {
        return this.cardErrorDetails;
    }

    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }
}
