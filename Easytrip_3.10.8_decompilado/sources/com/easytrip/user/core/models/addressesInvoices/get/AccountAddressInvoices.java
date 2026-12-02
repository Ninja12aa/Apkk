package com.easytrip.user.core.models.addressesInvoices.get;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import com.easytrip.user.core.models.billingRFC.AccountRFCList;
import com.facebook.internal.ServerProtocol;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountAddressInvoices.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0011J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u008b\u0001\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0013¨\u00063"}, d2 = {"Lcom/easytrip/user/core/models/addressesInvoices/get/AccountAddressInvoices;", "Ljava/io/Serializable;", "addressID", "", "addressType", "", "addressAlias", "street", TypedValues.Custom.S_REFERENCE, "zipCode", ServerProtocol.DIALOG_PARAM_STATE, "municipality", "suburb", "rfcItem", "Lcom/easytrip/user/core/models/billingRFC/AccountRFCList;", "remoteStatus", "", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/easytrip/user/core/models/billingRFC/AccountRFCList;Ljava/lang/Object;)V", "getAddressAlias", "()Ljava/lang/String;", "getAddressID", "()J", "getAddressType", "getMunicipality", "getReference", "getRemoteStatus", "()Ljava/lang/Object;", "getRfcItem", "()Lcom/easytrip/user/core/models/billingRFC/AccountRFCList;", "getState", "getStreet", "getSuburb", "getZipCode", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class AccountAddressInvoices implements Serializable {

    @SerializedName("AddressAlias")
    private final String addressAlias;

    @SerializedName("AddressId")
    private final long addressID;

    @SerializedName("AddressType")
    private final String addressType;

    @SerializedName("Municipality")
    private final String municipality;

    @SerializedName("Reference")
    private final String reference;

    @SerializedName("RemoteStatus")
    private final Object remoteStatus;

    @SerializedName("RfcItem")
    private final AccountRFCList rfcItem;

    @SerializedName("State")
    private final String state;

    @SerializedName("Street")
    private final String street;

    @SerializedName("Suburb")
    private final String suburb;

    @SerializedName("ZipCode")
    private final String zipCode;

    /* renamed from: component1, reason: from getter */
    public final long getAddressID() {
        return this.addressID;
    }

    /* renamed from: component10, reason: from getter */
    public final AccountRFCList getRfcItem() {
        return this.rfcItem;
    }

    /* renamed from: component11, reason: from getter */
    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    /* renamed from: component2, reason: from getter */
    public final String getAddressType() {
        return this.addressType;
    }

    /* renamed from: component3, reason: from getter */
    public final String getAddressAlias() {
        return this.addressAlias;
    }

    /* renamed from: component4, reason: from getter */
    public final String getStreet() {
        return this.street;
    }

    /* renamed from: component5, reason: from getter */
    public final String getReference() {
        return this.reference;
    }

    /* renamed from: component6, reason: from getter */
    public final String getZipCode() {
        return this.zipCode;
    }

    /* renamed from: component7, reason: from getter */
    public final String getState() {
        return this.state;
    }

    /* renamed from: component8, reason: from getter */
    public final String getMunicipality() {
        return this.municipality;
    }

    /* renamed from: component9, reason: from getter */
    public final String getSuburb() {
        return this.suburb;
    }

    public final AccountAddressInvoices copy(long addressID, String addressType, String addressAlias, String street, String reference, String zipCode, String state, String municipality, String suburb, AccountRFCList rfcItem, Object remoteStatus) {
        return new AccountAddressInvoices(addressID, addressType, addressAlias, street, reference, zipCode, state, municipality, suburb, rfcItem, remoteStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountAddressInvoices)) {
            return false;
        }
        AccountAddressInvoices accountAddressInvoices = (AccountAddressInvoices) other;
        return this.addressID == accountAddressInvoices.addressID && Intrinsics.areEqual(this.addressType, accountAddressInvoices.addressType) && Intrinsics.areEqual(this.addressAlias, accountAddressInvoices.addressAlias) && Intrinsics.areEqual(this.street, accountAddressInvoices.street) && Intrinsics.areEqual(this.reference, accountAddressInvoices.reference) && Intrinsics.areEqual(this.zipCode, accountAddressInvoices.zipCode) && Intrinsics.areEqual(this.state, accountAddressInvoices.state) && Intrinsics.areEqual(this.municipality, accountAddressInvoices.municipality) && Intrinsics.areEqual(this.suburb, accountAddressInvoices.suburb) && Intrinsics.areEqual(this.rfcItem, accountAddressInvoices.rfcItem) && Intrinsics.areEqual(this.remoteStatus, accountAddressInvoices.remoteStatus);
    }

    public int hashCode() {
        int m = Balance$$ExternalSyntheticBackport0.m(this.addressID) * 31;
        String str = this.addressType;
        int hashCode = (m + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.addressAlias;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.street;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.reference;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.zipCode;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.state;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.municipality;
        int hashCode7 = (hashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.suburb;
        int hashCode8 = (hashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        AccountRFCList accountRFCList = this.rfcItem;
        int hashCode9 = (hashCode8 + (accountRFCList == null ? 0 : accountRFCList.hashCode())) * 31;
        Object obj = this.remoteStatus;
        return hashCode9 + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        return "AccountAddressInvoices(addressID=" + this.addressID + ", addressType=" + this.addressType + ", addressAlias=" + this.addressAlias + ", street=" + this.street + ", reference=" + this.reference + ", zipCode=" + this.zipCode + ", state=" + this.state + ", municipality=" + this.municipality + ", suburb=" + this.suburb + ", rfcItem=" + this.rfcItem + ", remoteStatus=" + this.remoteStatus + ")";
    }

    public AccountAddressInvoices(long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, AccountRFCList accountRFCList, Object obj) {
        this.addressID = j;
        this.addressType = str;
        this.addressAlias = str2;
        this.street = str3;
        this.reference = str4;
        this.zipCode = str5;
        this.state = str6;
        this.municipality = str7;
        this.suburb = str8;
        this.rfcItem = accountRFCList;
        this.remoteStatus = obj;
    }

    public /* synthetic */ AccountAddressInvoices(long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, AccountRFCList accountRFCList, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? null : str7, (i & 256) != 0 ? null : str8, accountRFCList, (i & 1024) != 0 ? null : obj);
    }

    public final long getAddressID() {
        return this.addressID;
    }

    public final String getAddressType() {
        return this.addressType;
    }

    public final String getAddressAlias() {
        return this.addressAlias;
    }

    public final String getStreet() {
        return this.street;
    }

    public final String getReference() {
        return this.reference;
    }

    public final String getZipCode() {
        return this.zipCode;
    }

    public final String getState() {
        return this.state;
    }

    public final String getMunicipality() {
        return this.municipality;
    }

    public final String getSuburb() {
        return this.suburb;
    }

    public final AccountRFCList getRfcItem() {
        return this.rfcItem;
    }

    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }
}
