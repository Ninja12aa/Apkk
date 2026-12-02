package com.easytrip.user.core.models.billingRFC;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DataBillingRFC.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÆ\u0003J/\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/easytrip/user/core/models/billingRFC/DataBillingRFC;", "", "getAccountRFCStatus", "", "accountRFCList", "", "Lcom/easytrip/user/core/models/billingRFC/AccountRFCList;", "remoteStatus", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Object;)V", "getAccountRFCList", "()Ljava/util/List;", "getGetAccountRFCStatus", "()Ljava/lang/String;", "getRemoteStatus", "()Ljava/lang/Object;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class DataBillingRFC {

    @SerializedName("AccountRfcList")
    private final List<AccountRFCList> accountRFCList;

    @SerializedName("GetAccountRfcStatus")
    private final String getAccountRFCStatus;

    @SerializedName("RemoteStatus")
    private final Object remoteStatus;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DataBillingRFC copy$default(DataBillingRFC dataBillingRFC, String str, List list, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = dataBillingRFC.getAccountRFCStatus;
        }
        if ((i & 2) != 0) {
            list = dataBillingRFC.accountRFCList;
        }
        if ((i & 4) != 0) {
            obj = dataBillingRFC.remoteStatus;
        }
        return dataBillingRFC.copy(str, list, obj);
    }

    /* renamed from: component1, reason: from getter */
    public final String getGetAccountRFCStatus() {
        return this.getAccountRFCStatus;
    }

    public final List<AccountRFCList> component2() {
        return this.accountRFCList;
    }

    /* renamed from: component3, reason: from getter */
    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    public final DataBillingRFC copy(String getAccountRFCStatus, List<AccountRFCList> accountRFCList, Object remoteStatus) {
        Intrinsics.checkNotNullParameter(getAccountRFCStatus, "getAccountRFCStatus");
        Intrinsics.checkNotNullParameter(accountRFCList, "accountRFCList");
        return new DataBillingRFC(getAccountRFCStatus, accountRFCList, remoteStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataBillingRFC)) {
            return false;
        }
        DataBillingRFC dataBillingRFC = (DataBillingRFC) other;
        return Intrinsics.areEqual(this.getAccountRFCStatus, dataBillingRFC.getAccountRFCStatus) && Intrinsics.areEqual(this.accountRFCList, dataBillingRFC.accountRFCList) && Intrinsics.areEqual(this.remoteStatus, dataBillingRFC.remoteStatus);
    }

    public int hashCode() {
        int hashCode = ((this.getAccountRFCStatus.hashCode() * 31) + this.accountRFCList.hashCode()) * 31;
        Object obj = this.remoteStatus;
        return hashCode + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "DataBillingRFC(getAccountRFCStatus=" + this.getAccountRFCStatus + ", accountRFCList=" + this.accountRFCList + ", remoteStatus=" + this.remoteStatus + ")";
    }

    public DataBillingRFC(String getAccountRFCStatus, List<AccountRFCList> accountRFCList, Object obj) {
        Intrinsics.checkNotNullParameter(getAccountRFCStatus, "getAccountRFCStatus");
        Intrinsics.checkNotNullParameter(accountRFCList, "accountRFCList");
        this.getAccountRFCStatus = getAccountRFCStatus;
        this.accountRFCList = accountRFCList;
        this.remoteStatus = obj;
    }

    public /* synthetic */ DataBillingRFC(String str, List list, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i & 4) != 0 ? null : obj);
    }

    public final String getGetAccountRFCStatus() {
        return this.getAccountRFCStatus;
    }

    public final List<AccountRFCList> getAccountRFCList() {
        return this.accountRFCList;
    }

    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }
}
