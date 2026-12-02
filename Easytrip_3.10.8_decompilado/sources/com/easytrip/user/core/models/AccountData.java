package com.easytrip.user.core.models;

import androidx.autofill.HintConstants;
import com.facebook.appevents.AppEventsConstants;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountData.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b9\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BÍ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0017\u001a\u00020\u0003¢\u0006\u0002\u0010\u0018J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0005HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jß\u0001\u0010B\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0017\u001a\u00020\u0003HÆ\u0001J\u0013\u0010C\u001a\u00020\u00052\b\u0010D\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010E\u001a\u00020FHÖ\u0001J\t\u0010G\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0016\u0010\u0017\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001dR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001dR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001dR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001dR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001dR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001aR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001dR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001d¨\u0006H"}, d2 = {"Lcom/easytrip/user/core/models/AccountData;", "Ljava/io/Serializable;", "getAccountDataStatus", "", "individual", "", "email", "phone", "status", "docType", "docNumber", "avatar", "", "contractURL", "forename", "surname", "birthDate", HintConstants.AUTOFILL_HINT_GENDER, "designation", "contact", "businessType", "billingAddress", "remoteStatus", "contractAcceptedAt", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;)V", "getAvatar", "()Ljava/lang/Object;", "getBillingAddress", "getBirthDate", "()Ljava/lang/String;", "getBusinessType", "getContact", "getContractAcceptedAt", "getContractURL", "getDesignation", "getDocNumber", "getDocType", "getEmail", "getForename", "getGender", "getGetAccountDataStatus", "getIndividual", "()Z", "getPhone", "getRemoteStatus", "getStatus", "getSurname", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class AccountData implements Serializable {

    @SerializedName("Avatar")
    private final Object avatar;

    @SerializedName("BillingAddress")
    private final Object billingAddress;

    @SerializedName("BirthDate")
    private final String birthDate;

    @SerializedName("BusinessType")
    private final String businessType;

    @SerializedName(AppEventsConstants.EVENT_NAME_CONTACT)
    private final String contact;

    @SerializedName("ContractAcceptedAt")
    private final String contractAcceptedAt;

    @SerializedName("ContractUrl")
    private final String contractURL;

    @SerializedName("Designation")
    private final String designation;

    @SerializedName("DocNumber")
    private final String docNumber;

    @SerializedName("DocType")
    private final String docType;

    @SerializedName("Email")
    private final String email;

    @SerializedName("Forename")
    private final String forename;

    @SerializedName("Gender")
    private final String gender;

    @SerializedName("GetAccountDataStatus")
    private final String getAccountDataStatus;

    @SerializedName("Individual")
    private final boolean individual;

    @SerializedName("Phone")
    private final String phone;

    @SerializedName("RemoteStatus")
    private final Object remoteStatus;

    @SerializedName("Status")
    private final String status;

    @SerializedName("Surname")
    private final String surname;

    /* renamed from: component1, reason: from getter */
    public final String getGetAccountDataStatus() {
        return this.getAccountDataStatus;
    }

    /* renamed from: component10, reason: from getter */
    public final String getForename() {
        return this.forename;
    }

    /* renamed from: component11, reason: from getter */
    public final String getSurname() {
        return this.surname;
    }

    /* renamed from: component12, reason: from getter */
    public final String getBirthDate() {
        return this.birthDate;
    }

    /* renamed from: component13, reason: from getter */
    public final String getGender() {
        return this.gender;
    }

    /* renamed from: component14, reason: from getter */
    public final String getDesignation() {
        return this.designation;
    }

    /* renamed from: component15, reason: from getter */
    public final String getContact() {
        return this.contact;
    }

    /* renamed from: component16, reason: from getter */
    public final String getBusinessType() {
        return this.businessType;
    }

    /* renamed from: component17, reason: from getter */
    public final Object getBillingAddress() {
        return this.billingAddress;
    }

    /* renamed from: component18, reason: from getter */
    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    /* renamed from: component19, reason: from getter */
    public final String getContractAcceptedAt() {
        return this.contractAcceptedAt;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIndividual() {
        return this.individual;
    }

    /* renamed from: component3, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* renamed from: component4, reason: from getter */
    public final String getPhone() {
        return this.phone;
    }

    /* renamed from: component5, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* renamed from: component6, reason: from getter */
    public final String getDocType() {
        return this.docType;
    }

    /* renamed from: component7, reason: from getter */
    public final String getDocNumber() {
        return this.docNumber;
    }

    /* renamed from: component8, reason: from getter */
    public final Object getAvatar() {
        return this.avatar;
    }

    /* renamed from: component9, reason: from getter */
    public final String getContractURL() {
        return this.contractURL;
    }

    public final AccountData copy(String getAccountDataStatus, boolean individual, String email, String phone, String status, String docType, String docNumber, Object avatar, String contractURL, String forename, String surname, String birthDate, String gender, String designation, String contact, String businessType, Object billingAddress, Object remoteStatus, String contractAcceptedAt) {
        Intrinsics.checkNotNullParameter(getAccountDataStatus, "getAccountDataStatus");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(docType, "docType");
        Intrinsics.checkNotNullParameter(contractAcceptedAt, "contractAcceptedAt");
        return new AccountData(getAccountDataStatus, individual, email, phone, status, docType, docNumber, avatar, contractURL, forename, surname, birthDate, gender, designation, contact, businessType, billingAddress, remoteStatus, contractAcceptedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountData)) {
            return false;
        }
        AccountData accountData = (AccountData) other;
        return Intrinsics.areEqual(this.getAccountDataStatus, accountData.getAccountDataStatus) && this.individual == accountData.individual && Intrinsics.areEqual(this.email, accountData.email) && Intrinsics.areEqual(this.phone, accountData.phone) && Intrinsics.areEqual(this.status, accountData.status) && Intrinsics.areEqual(this.docType, accountData.docType) && Intrinsics.areEqual(this.docNumber, accountData.docNumber) && Intrinsics.areEqual(this.avatar, accountData.avatar) && Intrinsics.areEqual(this.contractURL, accountData.contractURL) && Intrinsics.areEqual(this.forename, accountData.forename) && Intrinsics.areEqual(this.surname, accountData.surname) && Intrinsics.areEqual(this.birthDate, accountData.birthDate) && Intrinsics.areEqual(this.gender, accountData.gender) && Intrinsics.areEqual(this.designation, accountData.designation) && Intrinsics.areEqual(this.contact, accountData.contact) && Intrinsics.areEqual(this.businessType, accountData.businessType) && Intrinsics.areEqual(this.billingAddress, accountData.billingAddress) && Intrinsics.areEqual(this.remoteStatus, accountData.remoteStatus) && Intrinsics.areEqual(this.contractAcceptedAt, accountData.contractAcceptedAt);
    }

    public int hashCode() {
        int hashCode = ((((((((((this.getAccountDataStatus.hashCode() * 31) + Balance$$ExternalSyntheticBackport0.m(this.individual)) * 31) + this.email.hashCode()) * 31) + this.phone.hashCode()) * 31) + this.status.hashCode()) * 31) + this.docType.hashCode()) * 31;
        String str = this.docNumber;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Object obj = this.avatar;
        int hashCode3 = (hashCode2 + (obj == null ? 0 : obj.hashCode())) * 31;
        String str2 = this.contractURL;
        int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.forename;
        int hashCode5 = (hashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.surname;
        int hashCode6 = (hashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.birthDate;
        int hashCode7 = (hashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.gender;
        int hashCode8 = (hashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.designation;
        int hashCode9 = (hashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.contact;
        int hashCode10 = (hashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.businessType;
        int hashCode11 = (hashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Object obj2 = this.billingAddress;
        int hashCode12 = (hashCode11 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.remoteStatus;
        return ((hashCode12 + (obj3 != null ? obj3.hashCode() : 0)) * 31) + this.contractAcceptedAt.hashCode();
    }

    public String toString() {
        return "AccountData(getAccountDataStatus=" + this.getAccountDataStatus + ", individual=" + this.individual + ", email=" + this.email + ", phone=" + this.phone + ", status=" + this.status + ", docType=" + this.docType + ", docNumber=" + this.docNumber + ", avatar=" + this.avatar + ", contractURL=" + this.contractURL + ", forename=" + this.forename + ", surname=" + this.surname + ", birthDate=" + this.birthDate + ", gender=" + this.gender + ", designation=" + this.designation + ", contact=" + this.contact + ", businessType=" + this.businessType + ", billingAddress=" + this.billingAddress + ", remoteStatus=" + this.remoteStatus + ", contractAcceptedAt=" + this.contractAcceptedAt + ")";
    }

    public AccountData(String getAccountDataStatus, boolean z, String email, String phone, String status, String docType, String str, Object obj, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Object obj2, Object obj3, String contractAcceptedAt) {
        Intrinsics.checkNotNullParameter(getAccountDataStatus, "getAccountDataStatus");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(docType, "docType");
        Intrinsics.checkNotNullParameter(contractAcceptedAt, "contractAcceptedAt");
        this.getAccountDataStatus = getAccountDataStatus;
        this.individual = z;
        this.email = email;
        this.phone = phone;
        this.status = status;
        this.docType = docType;
        this.docNumber = str;
        this.avatar = obj;
        this.contractURL = str2;
        this.forename = str3;
        this.surname = str4;
        this.birthDate = str5;
        this.gender = str6;
        this.designation = str7;
        this.contact = str8;
        this.businessType = str9;
        this.billingAddress = obj2;
        this.remoteStatus = obj3;
        this.contractAcceptedAt = contractAcceptedAt;
    }

    public /* synthetic */ AccountData(String str, boolean z, String str2, String str3, String str4, String str5, String str6, Object obj, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, Object obj2, Object obj3, String str15, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, str2, str3, str4, str5, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? null : obj, (i & 256) != 0 ? null : str7, (i & 512) != 0 ? null : str8, (i & 1024) != 0 ? null : str9, (i & 2048) != 0 ? null : str10, (i & 4096) != 0 ? null : str11, (i & 8192) != 0 ? null : str12, (i & 16384) != 0 ? null : str13, (32768 & i) != 0 ? null : str14, (65536 & i) != 0 ? null : obj2, (i & 131072) != 0 ? null : obj3, str15);
    }

    public final String getGetAccountDataStatus() {
        return this.getAccountDataStatus;
    }

    public final boolean getIndividual() {
        return this.individual;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getDocType() {
        return this.docType;
    }

    public final String getDocNumber() {
        return this.docNumber;
    }

    public final Object getAvatar() {
        return this.avatar;
    }

    public final String getContractURL() {
        return this.contractURL;
    }

    public final String getForename() {
        return this.forename;
    }

    public final String getSurname() {
        return this.surname;
    }

    public final String getBirthDate() {
        return this.birthDate;
    }

    public final String getGender() {
        return this.gender;
    }

    public final String getDesignation() {
        return this.designation;
    }

    public final String getContact() {
        return this.contact;
    }

    public final String getBusinessType() {
        return this.businessType;
    }

    public final Object getBillingAddress() {
        return this.billingAddress;
    }

    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    public final String getContractAcceptedAt() {
        return this.contractAcceptedAt;
    }
}
