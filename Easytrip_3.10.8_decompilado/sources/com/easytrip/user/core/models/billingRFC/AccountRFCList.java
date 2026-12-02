package com.easytrip.user.core.models.billingRFC;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountRFCList.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u000bHÆ\u0003JU\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010¨\u0006%"}, d2 = {"Lcom/easytrip/user/core/models/billingRFC/AccountRFCList;", "Ljava/io/Serializable;", "rfcNumber", "", "regimenFiscal", "name", "addressID", "", "usoCfdi", "regimenFiscalDesc", "remoteStatus", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "getAddressID", "()J", "getName", "()Ljava/lang/String;", "getRegimenFiscal", "getRegimenFiscalDesc", "getRemoteStatus", "()Ljava/lang/Object;", "getRfcNumber", "getUsoCfdi", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class AccountRFCList implements Serializable {

    @SerializedName("AddressId")
    private final long addressID;

    @SerializedName("Name")
    private final String name;

    @SerializedName("RegimenFiscal")
    private final String regimenFiscal;

    @SerializedName("RegimenFiscalDesc")
    private final String regimenFiscalDesc;

    @SerializedName("RemoteStatus")
    private final Object remoteStatus;

    @SerializedName("RfcNumber")
    private final String rfcNumber;

    @SerializedName("UsoCfdi")
    private final String usoCfdi;

    /* renamed from: component1, reason: from getter */
    public final String getRfcNumber() {
        return this.rfcNumber;
    }

    /* renamed from: component2, reason: from getter */
    public final String getRegimenFiscal() {
        return this.regimenFiscal;
    }

    /* renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component4, reason: from getter */
    public final long getAddressID() {
        return this.addressID;
    }

    /* renamed from: component5, reason: from getter */
    public final String getUsoCfdi() {
        return this.usoCfdi;
    }

    /* renamed from: component6, reason: from getter */
    public final String getRegimenFiscalDesc() {
        return this.regimenFiscalDesc;
    }

    /* renamed from: component7, reason: from getter */
    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    public final AccountRFCList copy(String rfcNumber, String regimenFiscal, String name, long addressID, String usoCfdi, String regimenFiscalDesc, Object remoteStatus) {
        Intrinsics.checkNotNullParameter(rfcNumber, "rfcNumber");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(usoCfdi, "usoCfdi");
        return new AccountRFCList(rfcNumber, regimenFiscal, name, addressID, usoCfdi, regimenFiscalDesc, remoteStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountRFCList)) {
            return false;
        }
        AccountRFCList accountRFCList = (AccountRFCList) other;
        return Intrinsics.areEqual(this.rfcNumber, accountRFCList.rfcNumber) && Intrinsics.areEqual(this.regimenFiscal, accountRFCList.regimenFiscal) && Intrinsics.areEqual(this.name, accountRFCList.name) && this.addressID == accountRFCList.addressID && Intrinsics.areEqual(this.usoCfdi, accountRFCList.usoCfdi) && Intrinsics.areEqual(this.regimenFiscalDesc, accountRFCList.regimenFiscalDesc) && Intrinsics.areEqual(this.remoteStatus, accountRFCList.remoteStatus);
    }

    public int hashCode() {
        int hashCode = this.rfcNumber.hashCode() * 31;
        String str = this.regimenFiscal;
        int hashCode2 = (((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.name.hashCode()) * 31) + Balance$$ExternalSyntheticBackport0.m(this.addressID)) * 31) + this.usoCfdi.hashCode()) * 31;
        String str2 = this.regimenFiscalDesc;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Object obj = this.remoteStatus;
        return hashCode3 + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        return "AccountRFCList(rfcNumber=" + this.rfcNumber + ", regimenFiscal=" + this.regimenFiscal + ", name=" + this.name + ", addressID=" + this.addressID + ", usoCfdi=" + this.usoCfdi + ", regimenFiscalDesc=" + this.regimenFiscalDesc + ", remoteStatus=" + this.remoteStatus + ")";
    }

    public AccountRFCList(String rfcNumber, String str, String name, long j, String usoCfdi, String str2, Object obj) {
        Intrinsics.checkNotNullParameter(rfcNumber, "rfcNumber");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(usoCfdi, "usoCfdi");
        this.rfcNumber = rfcNumber;
        this.regimenFiscal = str;
        this.name = name;
        this.addressID = j;
        this.usoCfdi = usoCfdi;
        this.regimenFiscalDesc = str2;
        this.remoteStatus = obj;
    }

    public /* synthetic */ AccountRFCList(String str, String str2, String str3, long j, String str4, String str5, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, j, str4, str5, (i & 64) != 0 ? null : obj);
    }

    public final String getRfcNumber() {
        return this.rfcNumber;
    }

    public final String getRegimenFiscal() {
        return this.regimenFiscal;
    }

    public final String getName() {
        return this.name;
    }

    public final long getAddressID() {
        return this.addressID;
    }

    public final String getUsoCfdi() {
        return this.usoCfdi;
    }

    public final String getRegimenFiscalDesc() {
        return this.regimenFiscalDesc;
    }

    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }
}
