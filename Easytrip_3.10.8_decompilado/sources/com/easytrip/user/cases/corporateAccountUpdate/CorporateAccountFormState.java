package com.easytrip.user.cases.corporateAccountUpdate;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CorporateAccountFormState.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0018\u001a\u00020\tHÆ\u0003JT\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000f\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0011R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0012\u0010\f¨\u0006 "}, d2 = {"Lcom/easytrip/user/cases/corporateAccountUpdate/CorporateAccountFormState;", "", "phoneError", "", "docNumberError", "designationError", "contactError", "businessTypeError", "isDataValid", "", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Z)V", "getBusinessTypeError", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getContactError", "getDesignationError", "getDocNumberError", "()Z", "getPhoneError", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Z)Lcom/easytrip/user/cases/corporateAccountUpdate/CorporateAccountFormState;", "equals", "other", "hashCode", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CorporateAccountFormState {
    private final Integer businessTypeError;
    private final Integer contactError;
    private final Integer designationError;
    private final Integer docNumberError;
    private final boolean isDataValid;
    private final Integer phoneError;

    public CorporateAccountFormState() {
        this(null, null, null, null, null, false, 63, null);
    }

    public static /* synthetic */ CorporateAccountFormState copy$default(CorporateAccountFormState corporateAccountFormState, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            num = corporateAccountFormState.phoneError;
        }
        if ((i & 2) != 0) {
            num2 = corporateAccountFormState.docNumberError;
        }
        Integer num6 = num2;
        if ((i & 4) != 0) {
            num3 = corporateAccountFormState.designationError;
        }
        Integer num7 = num3;
        if ((i & 8) != 0) {
            num4 = corporateAccountFormState.contactError;
        }
        Integer num8 = num4;
        if ((i & 16) != 0) {
            num5 = corporateAccountFormState.businessTypeError;
        }
        Integer num9 = num5;
        if ((i & 32) != 0) {
            z = corporateAccountFormState.isDataValid;
        }
        return corporateAccountFormState.copy(num, num6, num7, num8, num9, z);
    }

    /* renamed from: component1, reason: from getter */
    public final Integer getPhoneError() {
        return this.phoneError;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getDocNumberError() {
        return this.docNumberError;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getDesignationError() {
        return this.designationError;
    }

    /* renamed from: component4, reason: from getter */
    public final Integer getContactError() {
        return this.contactError;
    }

    /* renamed from: component5, reason: from getter */
    public final Integer getBusinessTypeError() {
        return this.businessTypeError;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getIsDataValid() {
        return this.isDataValid;
    }

    public final CorporateAccountFormState copy(Integer phoneError, Integer docNumberError, Integer designationError, Integer contactError, Integer businessTypeError, boolean isDataValid) {
        return new CorporateAccountFormState(phoneError, docNumberError, designationError, contactError, businessTypeError, isDataValid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CorporateAccountFormState)) {
            return false;
        }
        CorporateAccountFormState corporateAccountFormState = (CorporateAccountFormState) other;
        return Intrinsics.areEqual(this.phoneError, corporateAccountFormState.phoneError) && Intrinsics.areEqual(this.docNumberError, corporateAccountFormState.docNumberError) && Intrinsics.areEqual(this.designationError, corporateAccountFormState.designationError) && Intrinsics.areEqual(this.contactError, corporateAccountFormState.contactError) && Intrinsics.areEqual(this.businessTypeError, corporateAccountFormState.businessTypeError) && this.isDataValid == corporateAccountFormState.isDataValid;
    }

    public int hashCode() {
        Integer num = this.phoneError;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.docNumberError;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.designationError;
        int hashCode3 = (hashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.contactError;
        int hashCode4 = (hashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.businessTypeError;
        return ((hashCode4 + (num5 != null ? num5.hashCode() : 0)) * 31) + Balance$$ExternalSyntheticBackport0.m(this.isDataValid);
    }

    public String toString() {
        return "CorporateAccountFormState(phoneError=" + this.phoneError + ", docNumberError=" + this.docNumberError + ", designationError=" + this.designationError + ", contactError=" + this.contactError + ", businessTypeError=" + this.businessTypeError + ", isDataValid=" + this.isDataValid + ")";
    }

    public CorporateAccountFormState(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, boolean z) {
        this.phoneError = num;
        this.docNumberError = num2;
        this.designationError = num3;
        this.contactError = num4;
        this.businessTypeError = num5;
        this.isDataValid = z;
    }

    public /* synthetic */ CorporateAccountFormState(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : num3, (i & 8) != 0 ? null : num4, (i & 16) == 0 ? num5 : null, (i & 32) != 0 ? false : z);
    }

    public final Integer getPhoneError() {
        return this.phoneError;
    }

    public final Integer getDocNumberError() {
        return this.docNumberError;
    }

    public final Integer getDesignationError() {
        return this.designationError;
    }

    public final Integer getContactError() {
        return this.contactError;
    }

    public final Integer getBusinessTypeError() {
        return this.businessTypeError;
    }

    public final boolean isDataValid() {
        return this.isDataValid;
    }
}
