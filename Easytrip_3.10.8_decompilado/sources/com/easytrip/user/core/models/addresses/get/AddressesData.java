package com.easytrip.user.core.models.addresses.get;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AddressesData.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÆ\u0003J=\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/easytrip/user/core/models/addresses/get/AddressesData;", "", "getAccountAddressStatus", "", "accountAddressList", "", "Lcom/easytrip/user/core/models/addresses/get/AccountAddress;", "rfcGet", "remoteStatus", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Object;Ljava/lang/Object;)V", "getAccountAddressList", "()Ljava/util/List;", "getGetAccountAddressStatus", "()Ljava/lang/String;", "getRemoteStatus", "()Ljava/lang/Object;", "getRfcGet", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class AddressesData {

    @SerializedName("AccountAddressList")
    private final List<AccountAddress> accountAddressList;

    @SerializedName("GetAccountAddressStatus")
    private final String getAccountAddressStatus;

    @SerializedName("RemoteStatus")
    private final Object remoteStatus;

    @SerializedName("RfcGet")
    private final Object rfcGet;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AddressesData copy$default(AddressesData addressesData, String str, List list, Object obj, Object obj2, int i, Object obj3) {
        if ((i & 1) != 0) {
            str = addressesData.getAccountAddressStatus;
        }
        if ((i & 2) != 0) {
            list = addressesData.accountAddressList;
        }
        if ((i & 4) != 0) {
            obj = addressesData.rfcGet;
        }
        if ((i & 8) != 0) {
            obj2 = addressesData.remoteStatus;
        }
        return addressesData.copy(str, list, obj, obj2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getGetAccountAddressStatus() {
        return this.getAccountAddressStatus;
    }

    public final List<AccountAddress> component2() {
        return this.accountAddressList;
    }

    /* renamed from: component3, reason: from getter */
    public final Object getRfcGet() {
        return this.rfcGet;
    }

    /* renamed from: component4, reason: from getter */
    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    public final AddressesData copy(String getAccountAddressStatus, List<AccountAddress> accountAddressList, Object rfcGet, Object remoteStatus) {
        Intrinsics.checkNotNullParameter(getAccountAddressStatus, "getAccountAddressStatus");
        return new AddressesData(getAccountAddressStatus, accountAddressList, rfcGet, remoteStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddressesData)) {
            return false;
        }
        AddressesData addressesData = (AddressesData) other;
        return Intrinsics.areEqual(this.getAccountAddressStatus, addressesData.getAccountAddressStatus) && Intrinsics.areEqual(this.accountAddressList, addressesData.accountAddressList) && Intrinsics.areEqual(this.rfcGet, addressesData.rfcGet) && Intrinsics.areEqual(this.remoteStatus, addressesData.remoteStatus);
    }

    public int hashCode() {
        int hashCode = this.getAccountAddressStatus.hashCode() * 31;
        List<AccountAddress> list = this.accountAddressList;
        int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
        Object obj = this.rfcGet;
        int hashCode3 = (hashCode2 + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.remoteStatus;
        return hashCode3 + (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "AddressesData(getAccountAddressStatus=" + this.getAccountAddressStatus + ", accountAddressList=" + this.accountAddressList + ", rfcGet=" + this.rfcGet + ", remoteStatus=" + this.remoteStatus + ")";
    }

    public AddressesData(String getAccountAddressStatus, List<AccountAddress> list, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(getAccountAddressStatus, "getAccountAddressStatus");
        this.getAccountAddressStatus = getAccountAddressStatus;
        this.accountAddressList = list;
        this.rfcGet = obj;
        this.remoteStatus = obj2;
    }

    public /* synthetic */ AddressesData(String str, List list, Object obj, Object obj2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i & 4) != 0 ? null : obj, (i & 8) != 0 ? null : obj2);
    }

    public final String getGetAccountAddressStatus() {
        return this.getAccountAddressStatus;
    }

    public final List<AccountAddress> getAccountAddressList() {
        return this.accountAddressList;
    }

    public final Object getRfcGet() {
        return this.rfcGet;
    }

    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }
}
