package com.easytrip.user.core.models.addressesInvoices.get;

import com.easytrip.user.core.models.billingRFC.DataBillingRFC;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AddressesInvoicesData.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/easytrip/user/core/models/addressesInvoices/get/AddressesInvoicesData;", "", "getAccountAddressStatus", "", "accountAddressList", "", "Lcom/easytrip/user/core/models/addressesInvoices/get/AccountAddressInvoices;", "rfcGet", "Lcom/easytrip/user/core/models/billingRFC/DataBillingRFC;", "remoteStatus", "(Ljava/lang/String;Ljava/util/List;Lcom/easytrip/user/core/models/billingRFC/DataBillingRFC;Ljava/lang/Object;)V", "getAccountAddressList", "()Ljava/util/List;", "getGetAccountAddressStatus", "()Ljava/lang/String;", "getRemoteStatus", "()Ljava/lang/Object;", "getRfcGet", "()Lcom/easytrip/user/core/models/billingRFC/DataBillingRFC;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class AddressesInvoicesData {

    @SerializedName("AccountAddressList")
    private final List<AccountAddressInvoices> accountAddressList;

    @SerializedName("GetAccountAddressStatus")
    private final String getAccountAddressStatus;

    @SerializedName("RemoteStatus")
    private final Object remoteStatus;

    @SerializedName("RfcGet")
    private final DataBillingRFC rfcGet;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AddressesInvoicesData copy$default(AddressesInvoicesData addressesInvoicesData, String str, List list, DataBillingRFC dataBillingRFC, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = addressesInvoicesData.getAccountAddressStatus;
        }
        if ((i & 2) != 0) {
            list = addressesInvoicesData.accountAddressList;
        }
        if ((i & 4) != 0) {
            dataBillingRFC = addressesInvoicesData.rfcGet;
        }
        if ((i & 8) != 0) {
            obj = addressesInvoicesData.remoteStatus;
        }
        return addressesInvoicesData.copy(str, list, dataBillingRFC, obj);
    }

    /* renamed from: component1, reason: from getter */
    public final String getGetAccountAddressStatus() {
        return this.getAccountAddressStatus;
    }

    public final List<AccountAddressInvoices> component2() {
        return this.accountAddressList;
    }

    /* renamed from: component3, reason: from getter */
    public final DataBillingRFC getRfcGet() {
        return this.rfcGet;
    }

    /* renamed from: component4, reason: from getter */
    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    public final AddressesInvoicesData copy(String getAccountAddressStatus, List<AccountAddressInvoices> accountAddressList, DataBillingRFC rfcGet, Object remoteStatus) {
        Intrinsics.checkNotNullParameter(getAccountAddressStatus, "getAccountAddressStatus");
        return new AddressesInvoicesData(getAccountAddressStatus, accountAddressList, rfcGet, remoteStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddressesInvoicesData)) {
            return false;
        }
        AddressesInvoicesData addressesInvoicesData = (AddressesInvoicesData) other;
        return Intrinsics.areEqual(this.getAccountAddressStatus, addressesInvoicesData.getAccountAddressStatus) && Intrinsics.areEqual(this.accountAddressList, addressesInvoicesData.accountAddressList) && Intrinsics.areEqual(this.rfcGet, addressesInvoicesData.rfcGet) && Intrinsics.areEqual(this.remoteStatus, addressesInvoicesData.remoteStatus);
    }

    public int hashCode() {
        int hashCode = this.getAccountAddressStatus.hashCode() * 31;
        List<AccountAddressInvoices> list = this.accountAddressList;
        int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
        DataBillingRFC dataBillingRFC = this.rfcGet;
        int hashCode3 = (hashCode2 + (dataBillingRFC == null ? 0 : dataBillingRFC.hashCode())) * 31;
        Object obj = this.remoteStatus;
        return hashCode3 + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        return "AddressesInvoicesData(getAccountAddressStatus=" + this.getAccountAddressStatus + ", accountAddressList=" + this.accountAddressList + ", rfcGet=" + this.rfcGet + ", remoteStatus=" + this.remoteStatus + ")";
    }

    public AddressesInvoicesData(String getAccountAddressStatus, List<AccountAddressInvoices> list, DataBillingRFC dataBillingRFC, Object obj) {
        Intrinsics.checkNotNullParameter(getAccountAddressStatus, "getAccountAddressStatus");
        this.getAccountAddressStatus = getAccountAddressStatus;
        this.accountAddressList = list;
        this.rfcGet = dataBillingRFC;
        this.remoteStatus = obj;
    }

    public /* synthetic */ AddressesInvoicesData(String str, List list, DataBillingRFC dataBillingRFC, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i & 4) != 0 ? null : dataBillingRFC, (i & 8) != 0 ? null : obj);
    }

    public final String getGetAccountAddressStatus() {
        return this.getAccountAddressStatus;
    }

    public final List<AccountAddressInvoices> getAccountAddressList() {
        return this.accountAddressList;
    }

    public final DataBillingRFC getRfcGet() {
        return this.rfcGet;
    }

    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }
}
