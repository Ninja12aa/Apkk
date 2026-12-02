package com.easytrip.user.cases.addresses.create;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CreateAddressFormState.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Bc\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003Jl\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0012R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0013\u0010\u000eR\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0014\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0015\u0010\u000eR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0016\u0010\u000e¨\u0006&"}, d2 = {"Lcom/easytrip/user/cases/addresses/create/CreateAddressFormState;", "", "aliasError", "", "addressError", "postcodeError", "stateError", "cityError", "suburbError", "referencesError", "isDataValid", "", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Z)V", "getAddressError", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAliasError", "getCityError", "()Z", "getPostcodeError", "getReferencesError", "getStateError", "getSuburbError", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Z)Lcom/easytrip/user/cases/addresses/create/CreateAddressFormState;", "equals", "other", "hashCode", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CreateAddressFormState {
    private final Integer addressError;
    private final Integer aliasError;
    private final Integer cityError;
    private final boolean isDataValid;
    private final Integer postcodeError;
    private final Integer referencesError;
    private final Integer stateError;
    private final Integer suburbError;

    public CreateAddressFormState() {
        this(null, null, null, null, null, null, null, false, 255, null);
    }

    /* renamed from: component1, reason: from getter */
    public final Integer getAliasError() {
        return this.aliasError;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getAddressError() {
        return this.addressError;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getPostcodeError() {
        return this.postcodeError;
    }

    /* renamed from: component4, reason: from getter */
    public final Integer getStateError() {
        return this.stateError;
    }

    /* renamed from: component5, reason: from getter */
    public final Integer getCityError() {
        return this.cityError;
    }

    /* renamed from: component6, reason: from getter */
    public final Integer getSuburbError() {
        return this.suburbError;
    }

    /* renamed from: component7, reason: from getter */
    public final Integer getReferencesError() {
        return this.referencesError;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getIsDataValid() {
        return this.isDataValid;
    }

    public final CreateAddressFormState copy(Integer aliasError, Integer addressError, Integer postcodeError, Integer stateError, Integer cityError, Integer suburbError, Integer referencesError, boolean isDataValid) {
        return new CreateAddressFormState(aliasError, addressError, postcodeError, stateError, cityError, suburbError, referencesError, isDataValid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateAddressFormState)) {
            return false;
        }
        CreateAddressFormState createAddressFormState = (CreateAddressFormState) other;
        return Intrinsics.areEqual(this.aliasError, createAddressFormState.aliasError) && Intrinsics.areEqual(this.addressError, createAddressFormState.addressError) && Intrinsics.areEqual(this.postcodeError, createAddressFormState.postcodeError) && Intrinsics.areEqual(this.stateError, createAddressFormState.stateError) && Intrinsics.areEqual(this.cityError, createAddressFormState.cityError) && Intrinsics.areEqual(this.suburbError, createAddressFormState.suburbError) && Intrinsics.areEqual(this.referencesError, createAddressFormState.referencesError) && this.isDataValid == createAddressFormState.isDataValid;
    }

    public int hashCode() {
        Integer num = this.aliasError;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.addressError;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.postcodeError;
        int hashCode3 = (hashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.stateError;
        int hashCode4 = (hashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.cityError;
        int hashCode5 = (hashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.suburbError;
        int hashCode6 = (hashCode5 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.referencesError;
        return ((hashCode6 + (num7 != null ? num7.hashCode() : 0)) * 31) + Balance$$ExternalSyntheticBackport0.m(this.isDataValid);
    }

    public String toString() {
        return "CreateAddressFormState(aliasError=" + this.aliasError + ", addressError=" + this.addressError + ", postcodeError=" + this.postcodeError + ", stateError=" + this.stateError + ", cityError=" + this.cityError + ", suburbError=" + this.suburbError + ", referencesError=" + this.referencesError + ", isDataValid=" + this.isDataValid + ")";
    }

    public CreateAddressFormState(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, boolean z) {
        this.aliasError = num;
        this.addressError = num2;
        this.postcodeError = num3;
        this.stateError = num4;
        this.cityError = num5;
        this.suburbError = num6;
        this.referencesError = num7;
        this.isDataValid = z;
    }

    public /* synthetic */ CreateAddressFormState(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : num3, (i & 8) != 0 ? null : num4, (i & 16) != 0 ? null : num5, (i & 32) != 0 ? null : num6, (i & 64) == 0 ? num7 : null, (i & 128) != 0 ? false : z);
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
