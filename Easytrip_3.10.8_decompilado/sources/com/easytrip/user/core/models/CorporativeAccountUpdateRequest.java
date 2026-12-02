package com.easytrip.user.core.models;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CorporativeAccountUpdateRequest.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J;\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/easytrip/user/core/models/CorporativeAccountUpdateRequest;", "", "phone", "", "docNumber", "designation", "contact", "businessType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBusinessType", "()Ljava/lang/String;", "getContact", "getDesignation", "getDocNumber", "getPhone", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CorporativeAccountUpdateRequest {

    @SerializedName("business_type")
    private final String businessType;
    private final String contact;
    private final String designation;

    @SerializedName("doc_number")
    private final String docNumber;
    private final String phone;

    public static /* synthetic */ CorporativeAccountUpdateRequest copy$default(CorporativeAccountUpdateRequest corporativeAccountUpdateRequest, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = corporativeAccountUpdateRequest.phone;
        }
        if ((i & 2) != 0) {
            str2 = corporativeAccountUpdateRequest.docNumber;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = corporativeAccountUpdateRequest.designation;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = corporativeAccountUpdateRequest.contact;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = corporativeAccountUpdateRequest.businessType;
        }
        return corporativeAccountUpdateRequest.copy(str, str6, str7, str8, str5);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPhone() {
        return this.phone;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDocNumber() {
        return this.docNumber;
    }

    /* renamed from: component3, reason: from getter */
    public final String getDesignation() {
        return this.designation;
    }

    /* renamed from: component4, reason: from getter */
    public final String getContact() {
        return this.contact;
    }

    /* renamed from: component5, reason: from getter */
    public final String getBusinessType() {
        return this.businessType;
    }

    public final CorporativeAccountUpdateRequest copy(String phone, String docNumber, String designation, String contact, String businessType) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(docNumber, "docNumber");
        Intrinsics.checkNotNullParameter(designation, "designation");
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(businessType, "businessType");
        return new CorporativeAccountUpdateRequest(phone, docNumber, designation, contact, businessType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CorporativeAccountUpdateRequest)) {
            return false;
        }
        CorporativeAccountUpdateRequest corporativeAccountUpdateRequest = (CorporativeAccountUpdateRequest) other;
        return Intrinsics.areEqual(this.phone, corporativeAccountUpdateRequest.phone) && Intrinsics.areEqual(this.docNumber, corporativeAccountUpdateRequest.docNumber) && Intrinsics.areEqual(this.designation, corporativeAccountUpdateRequest.designation) && Intrinsics.areEqual(this.contact, corporativeAccountUpdateRequest.contact) && Intrinsics.areEqual(this.businessType, corporativeAccountUpdateRequest.businessType);
    }

    public int hashCode() {
        return (((((((this.phone.hashCode() * 31) + this.docNumber.hashCode()) * 31) + this.designation.hashCode()) * 31) + this.contact.hashCode()) * 31) + this.businessType.hashCode();
    }

    public String toString() {
        return "CorporativeAccountUpdateRequest(phone=" + this.phone + ", docNumber=" + this.docNumber + ", designation=" + this.designation + ", contact=" + this.contact + ", businessType=" + this.businessType + ")";
    }

    public CorporativeAccountUpdateRequest(String phone, String docNumber, String designation, String contact, String businessType) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(docNumber, "docNumber");
        Intrinsics.checkNotNullParameter(designation, "designation");
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(businessType, "businessType");
        this.phone = phone;
        this.docNumber = docNumber;
        this.designation = designation;
        this.contact = contact;
        this.businessType = businessType;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final String getDocNumber() {
        return this.docNumber;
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
}
