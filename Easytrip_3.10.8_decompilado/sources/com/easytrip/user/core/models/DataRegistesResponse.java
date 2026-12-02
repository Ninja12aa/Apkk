package com.easytrip.user.core.models;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DataRegistesResponse.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J5\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/easytrip/user/core/models/DataRegistesResponse;", "", "requestRegisterStatus", "", "accountID", "remoteStatus", "token", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;)V", "getAccountID", "()Ljava/lang/Object;", "getRemoteStatus", "getRequestRegisterStatus", "()Ljava/lang/String;", "getToken", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class DataRegistesResponse {

    @SerializedName("AccountId")
    private final Object accountID;

    @SerializedName("RemoteStatus")
    private final Object remoteStatus;

    @SerializedName("RequestRegisterStatus")
    private final String requestRegisterStatus;
    private final String token;

    public static /* synthetic */ DataRegistesResponse copy$default(DataRegistesResponse dataRegistesResponse, String str, Object obj, Object obj2, String str2, int i, Object obj3) {
        if ((i & 1) != 0) {
            str = dataRegistesResponse.requestRegisterStatus;
        }
        if ((i & 2) != 0) {
            obj = dataRegistesResponse.accountID;
        }
        if ((i & 4) != 0) {
            obj2 = dataRegistesResponse.remoteStatus;
        }
        if ((i & 8) != 0) {
            str2 = dataRegistesResponse.token;
        }
        return dataRegistesResponse.copy(str, obj, obj2, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getRequestRegisterStatus() {
        return this.requestRegisterStatus;
    }

    /* renamed from: component2, reason: from getter */
    public final Object getAccountID() {
        return this.accountID;
    }

    /* renamed from: component3, reason: from getter */
    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    /* renamed from: component4, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    public final DataRegistesResponse copy(String requestRegisterStatus, Object accountID, Object remoteStatus, String token) {
        Intrinsics.checkNotNullParameter(requestRegisterStatus, "requestRegisterStatus");
        Intrinsics.checkNotNullParameter(token, "token");
        return new DataRegistesResponse(requestRegisterStatus, accountID, remoteStatus, token);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataRegistesResponse)) {
            return false;
        }
        DataRegistesResponse dataRegistesResponse = (DataRegistesResponse) other;
        return Intrinsics.areEqual(this.requestRegisterStatus, dataRegistesResponse.requestRegisterStatus) && Intrinsics.areEqual(this.accountID, dataRegistesResponse.accountID) && Intrinsics.areEqual(this.remoteStatus, dataRegistesResponse.remoteStatus) && Intrinsics.areEqual(this.token, dataRegistesResponse.token);
    }

    public int hashCode() {
        int hashCode = this.requestRegisterStatus.hashCode() * 31;
        Object obj = this.accountID;
        int hashCode2 = (hashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.remoteStatus;
        return ((hashCode2 + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.token.hashCode();
    }

    public String toString() {
        return "DataRegistesResponse(requestRegisterStatus=" + this.requestRegisterStatus + ", accountID=" + this.accountID + ", remoteStatus=" + this.remoteStatus + ", token=" + this.token + ")";
    }

    public DataRegistesResponse(String requestRegisterStatus, Object obj, Object obj2, String token) {
        Intrinsics.checkNotNullParameter(requestRegisterStatus, "requestRegisterStatus");
        Intrinsics.checkNotNullParameter(token, "token");
        this.requestRegisterStatus = requestRegisterStatus;
        this.accountID = obj;
        this.remoteStatus = obj2;
        this.token = token;
    }

    public /* synthetic */ DataRegistesResponse(String str, Object obj, Object obj2, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : obj, (i & 4) != 0 ? null : obj2, str2);
    }

    public final String getRequestRegisterStatus() {
        return this.requestRegisterStatus;
    }

    public final Object getAccountID() {
        return this.accountID;
    }

    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    public final String getToken() {
        return this.token;
    }
}
