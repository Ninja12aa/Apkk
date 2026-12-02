package com.easytrip.user.cases.addresses.update;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UpdateAddressFormState.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Bo\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\t\u0010!\u001a\u00020\fHÆ\u0003Jx\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020\f2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\t\u0010'\u001a\u00020(HÖ\u0001R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0012\u0010\u000fR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0014R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0015\u0010\u000fR\u0015\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0016\u0010\u000fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0017\u0010\u000fR\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0018\u0010\u000f¨\u0006)"}, d2 = {"Lcom/easytrip/user/cases/addresses/update/UpdateAddressFormState;", "", "addressIdError", "", "aliasError", "addressError", "postcodeError", "stateError", "cityError", "suburbError", "referencesError", "isDataValid", "", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Z)V", "getAddressError", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAddressIdError", "getAliasError", "getCityError", "()Z", "getPostcodeError", "getReferencesError", "getStateError", "getSuburbError", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Z)Lcom/easytrip/user/cases/addresses/update/UpdateAddressFormState;", "equals", "other", "hashCode", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class UpdateAddressFormState {
    private final Integer addressError;
    private final Integer addressIdError;
    private final Integer aliasError;
    private final Integer cityError;
    private final boolean isDataValid;
    private final Integer postcodeError;
    private final Integer referencesError;
    private final Integer stateError;
    private final Integer suburbError;

    public UpdateAddressFormState() {
        this(null, null, null, null, null, null, null, null, false, 511, null);
    }

    /* renamed from: component1, reason: from getter */
    public final Integer getAddressIdError() {
        return this.addressIdError;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getAliasError() {
        return this.aliasError;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getAddressError() {
        return this.addressError;
    }

    /* renamed from: component4, reason: from getter */
    public final Integer getPostcodeError() {
        return this.postcodeError;
    }

    /* renamed from: component5, reason: from getter */
    public final Integer getStateError() {
        return this.stateError;
    }

    /* renamed from: component6, reason: from getter */
    public final Integer getCityError() {
        return this.cityError;
    }

    /* renamed from: component7, reason: from getter */
    public final Integer getSuburbError() {
        return this.suburbError;
    }

    /* renamed from: component8, reason: from getter */
    public final Integer getReferencesError() {
        return this.referencesError;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getIsDataValid() {
        return this.isDataValid;
    }

    public final UpdateAddressFormState copy(Integer addressIdError, Integer aliasError, Integer addressError, Integer postcodeError, Integer stateError, Integer cityError, Integer suburbError, Integer referencesError, boolean isDataValid) {
        return new UpdateAddressFormState(addressIdError, aliasError, addressError, postcodeError, stateError, cityError, suburbError, referencesError, isDataValid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateAddressFormState)) {
            return false;
        }
        UpdateAddressFormState updateAddressFormState = (UpdateAddressFormState) other;
        return Intrinsics.areEqual(this.addressIdError, updateAddressFormState.addressIdError) && Intrinsics.areEqual(this.aliasError, updateAddressFormState.aliasError) && Intrinsics.areEqual(this.addressError, updateAddressFormState.addressError) && Intrinsics.areEqual(this.postcodeError, updateAddressFormState.postcodeError) && Intrinsics.areEqual(this.stateError, updateAddressFormState.stateError) && Intrinsics.areEqual(this.cityError, updateAddressFormState.cityError) && Intrinsics.areEqual(this.suburbError, updateAddressFormState.suburbError) && Intrinsics.areEqual(this.referencesError, updateAddressFormState.referencesError) && this.isDataValid == updateAddressFormState.isDataValid;
    }

    public int hashCode() {
        Integer num = this.addressIdError;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.aliasError;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.addressError;
        int hashCode3 = (hashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.postcodeError;
        int hashCode4 = (hashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.stateError;
        int hashCode5 = (hashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.cityError;
        int hashCode6 = (hashCode5 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.suburbError;
        int hashCode7 = (hashCode6 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.referencesError;
        return ((hashCode7 + (num8 != null ? num8.hashCode() : 0)) * 31) + Balance$$ExternalSyntheticBackport0.m(this.isDataValid);
    }

    public String toString() {
        return "UpdateAddressFormState(addressIdError=" + this.addressIdError + ", aliasError=" + this.aliasError + ", addressError=" + this.addressError + ", postcodeError=" + this.postcodeError + ", stateError=" + this.stateError + ", cityError=" + this.cityError + ", suburbError=" + this.suburbError + ", referencesError=" + this.referencesError + ", isDataValid=" + this.isDataValid + ")";
    }

    public UpdateAddressFormState(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, boolean z) {
        this.addressIdError = num;
        this.aliasError = num2;
        this.addressError = num3;
        this.postcodeError = num4;
        this.stateError = num5;
        this.cityError = num6;
        this.suburbError = num7;
        this.referencesError = num8;
        this.isDataValid = z;
    }

    public /* synthetic */ UpdateAddressFormState(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : num3, (i & 8) != 0 ? null : num4, (i & 16) != 0 ? null : num5, (i & 32) != 0 ? null : num6, (i & 64) != 0 ? null : num7, (i & 128) == 0 ? num8 : null, (i & 256) != 0 ? false : z);
    }

    public final Integer getAddressIdError() {
        return this.addressIdError;
    }

    public final Integer getAliasError() {
        return this.aliasError;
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
