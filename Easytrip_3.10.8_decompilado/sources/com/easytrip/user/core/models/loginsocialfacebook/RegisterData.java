package com.easytrip.user.core.models.loginsocialfacebook;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RegisterData.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005¢\u0006\u0002\u0010\u000eJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003Jc\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000fR\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u000fR\u0016\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u000fR\u0016\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000fR\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u000fR\u0016\u0010\r\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000fR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\""}, d2 = {"Lcom/easytrip/user/core/models/loginsocialfacebook/RegisterData;", "", "phone", "", "isUserConfirmed", "", "isUserConfigured", "", "isFiscalAddressConfigured", "isDocumentContractUploaded", "isDocumentActUploaded", "isDocumentIDUploaded", "isDocumentsConfigured", "isShippingAddressConfigured", "(Ljava/lang/String;ZJZZZZZZ)V", "()Z", "()J", "getPhone", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class RegisterData {

    @SerializedName("is_document_act_uploaded")
    private final boolean isDocumentActUploaded;

    @SerializedName("is_document_contract_uploaded")
    private final boolean isDocumentContractUploaded;

    @SerializedName("is_document_id_uploaded")
    private final boolean isDocumentIDUploaded;

    @SerializedName("is_documents_configured")
    private final boolean isDocumentsConfigured;

    @SerializedName("is_fiscal_address_configured")
    private final boolean isFiscalAddressConfigured;

    @SerializedName("is_shipping_address_configured")
    private final boolean isShippingAddressConfigured;

    @SerializedName("is_user_configured")
    private final long isUserConfigured;

    @SerializedName("is_user_confirmed")
    private final boolean isUserConfirmed;

    @SerializedName("phone")
    private final String phone;

    /* renamed from: component1, reason: from getter */
    public final String getPhone() {
        return this.phone;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsUserConfirmed() {
        return this.isUserConfirmed;
    }

    /* renamed from: component3, reason: from getter */
    public final long getIsUserConfigured() {
        return this.isUserConfigured;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsFiscalAddressConfigured() {
        return this.isFiscalAddressConfigured;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsDocumentContractUploaded() {
        return this.isDocumentContractUploaded;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getIsDocumentActUploaded() {
        return this.isDocumentActUploaded;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getIsDocumentIDUploaded() {
        return this.isDocumentIDUploaded;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getIsDocumentsConfigured() {
        return this.isDocumentsConfigured;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getIsShippingAddressConfigured() {
        return this.isShippingAddressConfigured;
    }

    public final RegisterData copy(String phone, boolean isUserConfirmed, long isUserConfigured, boolean isFiscalAddressConfigured, boolean isDocumentContractUploaded, boolean isDocumentActUploaded, boolean isDocumentIDUploaded, boolean isDocumentsConfigured, boolean isShippingAddressConfigured) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        return new RegisterData(phone, isUserConfirmed, isUserConfigured, isFiscalAddressConfigured, isDocumentContractUploaded, isDocumentActUploaded, isDocumentIDUploaded, isDocumentsConfigured, isShippingAddressConfigured);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegisterData)) {
            return false;
        }
        RegisterData registerData = (RegisterData) other;
        return Intrinsics.areEqual(this.phone, registerData.phone) && this.isUserConfirmed == registerData.isUserConfirmed && this.isUserConfigured == registerData.isUserConfigured && this.isFiscalAddressConfigured == registerData.isFiscalAddressConfigured && this.isDocumentContractUploaded == registerData.isDocumentContractUploaded && this.isDocumentActUploaded == registerData.isDocumentActUploaded && this.isDocumentIDUploaded == registerData.isDocumentIDUploaded && this.isDocumentsConfigured == registerData.isDocumentsConfigured && this.isShippingAddressConfigured == registerData.isShippingAddressConfigured;
    }

    public int hashCode() {
        return (((((((((((((((this.phone.hashCode() * 31) + Balance$$ExternalSyntheticBackport0.m(this.isUserConfirmed)) * 31) + Balance$$ExternalSyntheticBackport0.m(this.isUserConfigured)) * 31) + Balance$$ExternalSyntheticBackport0.m(this.isFiscalAddressConfigured)) * 31) + Balance$$ExternalSyntheticBackport0.m(this.isDocumentContractUploaded)) * 31) + Balance$$ExternalSyntheticBackport0.m(this.isDocumentActUploaded)) * 31) + Balance$$ExternalSyntheticBackport0.m(this.isDocumentIDUploaded)) * 31) + Balance$$ExternalSyntheticBackport0.m(this.isDocumentsConfigured)) * 31) + Balance$$ExternalSyntheticBackport0.m(this.isShippingAddressConfigured);
    }

    public String toString() {
        return "RegisterData(phone=" + this.phone + ", isUserConfirmed=" + this.isUserConfirmed + ", isUserConfigured=" + this.isUserConfigured + ", isFiscalAddressConfigured=" + this.isFiscalAddressConfigured + ", isDocumentContractUploaded=" + this.isDocumentContractUploaded + ", isDocumentActUploaded=" + this.isDocumentActUploaded + ", isDocumentIDUploaded=" + this.isDocumentIDUploaded + ", isDocumentsConfigured=" + this.isDocumentsConfigured + ", isShippingAddressConfigured=" + this.isShippingAddressConfigured + ")";
    }

    public RegisterData(String phone, boolean z, long j, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        this.phone = phone;
        this.isUserConfirmed = z;
        this.isUserConfigured = j;
        this.isFiscalAddressConfigured = z2;
        this.isDocumentContractUploaded = z3;
        this.isDocumentActUploaded = z4;
        this.isDocumentIDUploaded = z5;
        this.isDocumentsConfigured = z6;
        this.isShippingAddressConfigured = z7;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final boolean isUserConfirmed() {
        return this.isUserConfirmed;
    }

    public final long isUserConfigured() {
        return this.isUserConfigured;
    }

    public final boolean isFiscalAddressConfigured() {
        return this.isFiscalAddressConfigured;
    }

    public final boolean isDocumentContractUploaded() {
        return this.isDocumentContractUploaded;
    }

    public final boolean isDocumentActUploaded() {
        return this.isDocumentActUploaded;
    }

    public final boolean isDocumentIDUploaded() {
        return this.isDocumentIDUploaded;
    }

    public final boolean isDocumentsConfigured() {
        return this.isDocumentsConfigured;
    }

    public final boolean isShippingAddressConfigured() {
        return this.isShippingAddressConfigured;
    }
}
