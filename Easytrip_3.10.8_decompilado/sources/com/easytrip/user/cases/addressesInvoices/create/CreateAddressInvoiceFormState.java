package com.easytrip.user.cases.addressesInvoices.create;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CreateAddressInvoiceFormState.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\t\u0010\u001f\u001a\u00020\u000eHÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0090\u0001\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020\u000e2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\u0003HÖ\u0001J\t\u0010-\u001a\u00020.HÖ\u0001R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0014\u0010\u0011R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0015\u0010\u0011R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0017R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0018\u0010\u0011R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0019\u0010\u0011R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u001a\u0010\u0011R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u001b\u0010\u0011R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u001c\u0010\u0011¨\u0006/"}, d2 = {"Lcom/easytrip/user/cases/addressesInvoices/create/CreateAddressInvoiceFormState;", "", "businessNameError", "", "rfcError", "fiscalRegimenError", "cfdiError", "addressError", "postcodeError", "stateError", "cityError", "suburbError", "referencesError", "isDataValid", "", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Z)V", "getAddressError", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBusinessNameError", "getCfdiError", "getCityError", "getFiscalRegimenError", "()Z", "getPostcodeError", "getReferencesError", "getRfcError", "getStateError", "getSuburbError", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Z)Lcom/easytrip/user/cases/addressesInvoices/create/CreateAddressInvoiceFormState;", "equals", "other", "hashCode", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CreateAddressInvoiceFormState {
    private final Integer addressError;
    private final Integer businessNameError;
    private final Integer cfdiError;
    private final Integer cityError;
    private final Integer fiscalRegimenError;
    private final boolean isDataValid;
    private final Integer postcodeError;
    private final Integer referencesError;
    private final Integer rfcError;
    private final Integer stateError;
    private final Integer suburbError;

    public CreateAddressInvoiceFormState() {
        this(null, null, null, null, null, null, null, null, null, null, false, 2047, null);
    }

    /* renamed from: component1, reason: from getter */
    public final Integer getBusinessNameError() {
        return this.businessNameError;
    }

    /* renamed from: component10, reason: from getter */
    public final Integer getReferencesError() {
        return this.referencesError;
    }

    /* renamed from: component11, reason: from getter */
    public final boolean getIsDataValid() {
        return this.isDataValid;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getRfcError() {
        return this.rfcError;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getFiscalRegimenError() {
        return this.fiscalRegimenError;
    }

    /* renamed from: component4, reason: from getter */
    public final Integer getCfdiError() {
        return this.cfdiError;
    }

    /* renamed from: component5, reason: from getter */
    public final Integer getAddressError() {
        return this.addressError;
    }

    /* renamed from: component6, reason: from getter */
    public final Integer getPostcodeError() {
        return this.postcodeError;
    }

    /* renamed from: component7, reason: from getter */
    public final Integer getStateError() {
        return this.stateError;
    }

    /* renamed from: component8, reason: from getter */
    public final Integer getCityError() {
        return this.cityError;
    }

    /* renamed from: component9, reason: from getter */
    public final Integer getSuburbError() {
        return this.suburbError;
    }

    public final CreateAddressInvoiceFormState copy(Integer businessNameError, Integer rfcError, Integer fiscalRegimenError, Integer cfdiError, Integer addressError, Integer postcodeError, Integer stateError, Integer cityError, Integer suburbError, Integer referencesError, boolean isDataValid) {
        return new CreateAddressInvoiceFormState(businessNameError, rfcError, fiscalRegimenError, cfdiError, addressError, postcodeError, stateError, cityError, suburbError, referencesError, isDataValid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateAddressInvoiceFormState)) {
            return false;
        }
        CreateAddressInvoiceFormState createAddressInvoiceFormState = (CreateAddressInvoiceFormState) other;
        return Intrinsics.areEqual(this.businessNameError, createAddressInvoiceFormState.businessNameError) && Intrinsics.areEqual(this.rfcError, createAddressInvoiceFormState.rfcError) && Intrinsics.areEqual(this.fiscalRegimenError, createAddressInvoiceFormState.fiscalRegimenError) && Intrinsics.areEqual(this.cfdiError, createAddressInvoiceFormState.cfdiError) && Intrinsics.areEqual(this.addressError, createAddressInvoiceFormState.addressError) && Intrinsics.areEqual(this.postcodeError, createAddressInvoiceFormState.postcodeError) && Intrinsics.areEqual(this.stateError, createAddressInvoiceFormState.stateError) && Intrinsics.areEqual(this.cityError, createAddressInvoiceFormState.cityError) && Intrinsics.areEqual(this.suburbError, createAddressInvoiceFormState.suburbError) && Intrinsics.areEqual(this.referencesError, createAddressInvoiceFormState.referencesError) && this.isDataValid == createAddressInvoiceFormState.isDataValid;
    }

    public int hashCode() {
        Integer num = this.businessNameError;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.rfcError;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.fiscalRegimenError;
        int hashCode3 = (hashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.cfdiError;
        int hashCode4 = (hashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.addressError;
        int hashCode5 = (hashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.postcodeError;
        int hashCode6 = (hashCode5 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.stateError;
        int hashCode7 = (hashCode6 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.cityError;
        int hashCode8 = (hashCode7 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Integer num9 = this.suburbError;
        int hashCode9 = (hashCode8 + (num9 == null ? 0 : num9.hashCode())) * 31;
        Integer num10 = this.referencesError;
        return ((hashCode9 + (num10 != null ? num10.hashCode() : 0)) * 31) + Balance$$ExternalSyntheticBackport0.m(this.isDataValid);
    }

    public String toString() {
        return "CreateAddressInvoiceFormState(businessNameError=" + this.businessNameError + ", rfcError=" + this.rfcError + ", fiscalRegimenError=" + this.fiscalRegimenError + ", cfdiError=" + this.cfdiError + ", addressError=" + this.addressError + ", postcodeError=" + this.postcodeError + ", stateError=" + this.stateError + ", cityError=" + this.cityError + ", suburbError=" + this.suburbError + ", referencesError=" + this.referencesError + ", isDataValid=" + this.isDataValid + ")";
    }

    public CreateAddressInvoiceFormState(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, Integer num10, boolean z) {
        this.businessNameError = num;
        this.rfcError = num2;
        this.fiscalRegimenError = num3;
        this.cfdiError = num4;
        this.addressError = num5;
        this.postcodeError = num6;
        this.stateError = num7;
        this.cityError = num8;
        this.suburbError = num9;
        this.referencesError = num10;
        this.isDataValid = z;
    }

    public /* synthetic */ CreateAddressInvoiceFormState(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, Integer num10, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : num3, (i & 8) != 0 ? null : num4, (i & 16) != 0 ? null : num5, (i & 32) != 0 ? null : num6, (i & 64) != 0 ? null : num7, (i & 128) != 0 ? null : num8, (i & 256) != 0 ? null : num9, (i & 512) == 0 ? num10 : null, (i & 1024) != 0 ? false : z);
    }

    public final Integer getBusinessNameError() {
        return this.businessNameError;
    }

    public final Integer getRfcError() {
        return this.rfcError;
    }

    public final Integer getFiscalRegimenError() {
        return this.fiscalRegimenError;
    }

    public final Integer getCfdiError() {
        return this.cfdiError;
    }

    public final Integer getAddressError() {
        return this.addressError;
    }

    public final Integer getPostcodeError() {
        return this.postcodeError;
    }

    public final Integer getStateError() {
        return this.stateError;
    }

    public final Integer getCityError() {
        return this.cityError;
    }

    public final Integer getSuburbError() {
        return this.suburbError;
    }

    public final Integer getReferencesError() {
        return this.referencesError;
    }

    public final boolean isDataValid() {
        return this.isDataValid;
    }
}
