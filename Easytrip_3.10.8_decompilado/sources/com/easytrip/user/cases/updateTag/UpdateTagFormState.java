package com.easytrip.user.cases.updateTag;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UpdateTagFormState.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Bc\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003Jl\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0012\u0010\u000fR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0013\u0010\u000fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0014\u0010\u000fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0015\u0010\u000fR\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0016\u0010\u000f¨\u0006&"}, d2 = {"Lcom/easytrip/user/cases/updateTag/UpdateTagFormState;", "", "vehicleAliasError", "", "tagPanError", "vehicleClassError", "vehicleMakeError", "vehicleModelError", "vehicleColorError", "vehiclePlateError", "isDataValid", "", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Z)V", "()Z", "getTagPanError", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getVehicleAliasError", "getVehicleClassError", "getVehicleColorError", "getVehicleMakeError", "getVehicleModelError", "getVehiclePlateError", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Z)Lcom/easytrip/user/cases/updateTag/UpdateTagFormState;", "equals", "other", "hashCode", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class UpdateTagFormState {
    private final boolean isDataValid;
    private final Integer tagPanError;
    private final Integer vehicleAliasError;
    private final Integer vehicleClassError;
    private final Integer vehicleColorError;
    private final Integer vehicleMakeError;
    private final Integer vehicleModelError;
    private final Integer vehiclePlateError;

    public UpdateTagFormState() {
        this(null, null, null, null, null, null, null, false, 255, null);
    }

    /* renamed from: component1, reason: from getter */
    public final Integer getVehicleAliasError() {
        return this.vehicleAliasError;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getTagPanError() {
        return this.tagPanError;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getVehicleClassError() {
        return this.vehicleClassError;
    }

    /* renamed from: component4, reason: from getter */
    public final Integer getVehicleMakeError() {
        return this.vehicleMakeError;
    }

    /* renamed from: component5, reason: from getter */
    public final Integer getVehicleModelError() {
        return this.vehicleModelError;
    }

    /* renamed from: component6, reason: from getter */
    public final Integer getVehicleColorError() {
        return this.vehicleColorError;
    }

    /* renamed from: component7, reason: from getter */
    public final Integer getVehiclePlateError() {
        return this.vehiclePlateError;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getIsDataValid() {
        return this.isDataValid;
    }

    public final UpdateTagFormState copy(Integer vehicleAliasError, Integer tagPanError, Integer vehicleClassError, Integer vehicleMakeError, Integer vehicleModelError, Integer vehicleColorError, Integer vehiclePlateError, boolean isDataValid) {
        return new UpdateTagFormState(vehicleAliasError, tagPanError, vehicleClassError, vehicleMakeError, vehicleModelError, vehicleColorError, vehiclePlateError, isDataValid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateTagFormState)) {
            return false;
        }
        UpdateTagFormState updateTagFormState = (UpdateTagFormState) other;
        return Intrinsics.areEqual(this.vehicleAliasError, updateTagFormState.vehicleAliasError) && Intrinsics.areEqual(this.tagPanError, updateTagFormState.tagPanError) && Intrinsics.areEqual(this.vehicleClassError, updateTagFormState.vehicleClassError) && Intrinsics.areEqual(this.vehicleMakeError, updateTagFormState.vehicleMakeError) && Intrinsics.areEqual(this.vehicleModelError, updateTagFormState.vehicleModelError) && Intrinsics.areEqual(this.vehicleColorError, updateTagFormState.vehicleColorError) && Intrinsics.areEqual(this.vehiclePlateError, updateTagFormState.vehiclePlateError) && this.isDataValid == updateTagFormState.isDataValid;
    }

    public int hashCode() {
        Integer num = this.vehicleAliasError;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.tagPanError;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.vehicleClassError;
        int hashCode3 = (hashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.vehicleMakeError;
        int hashCode4 = (hashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.vehicleModelError;
        int hashCode5 = (hashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.vehicleColorError;
        int hashCode6 = (hashCode5 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.vehiclePlateError;
        return ((hashCode6 + (num7 != null ? num7.hashCode() : 0)) * 31) + Balance$$ExternalSyntheticBackport0.m(this.isDataValid);
    }

    public String toString() {
        return "UpdateTagFormState(vehicleAliasError=" + this.vehicleAliasError + ", tagPanError=" + this.tagPanError + ", vehicleClassError=" + this.vehicleClassError + ", vehicleMakeError=" + this.vehicleMakeError + ", vehicleModelError=" + this.vehicleModelError + ", vehicleColorError=" + this.vehicleColorError + ", vehiclePlateError=" + this.vehiclePlateError + ", isDataValid=" + this.isDataValid + ")";
    }

    public UpdateTagFormState(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, boolean z) {
        this.vehicleAliasError = num;
        this.tagPanError = num2;
        this.vehicleClassError = num3;
        this.vehicleMakeError = num4;
        this.vehicleModelError = num5;
        this.vehicleColorError = num6;
        this.vehiclePlateError = num7;
        this.isDataValid = z;
    }

    public /* synthetic */ UpdateTagFormState(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : num3, (i & 8) != 0 ? null : num4, (i & 16) != 0 ? null : num5, (i & 32) != 0 ? null : num6, (i & 64) == 0 ? num7 : null, (i & 128) != 0 ? false : z);
    }

    public final Integer getVehicleAliasError() {
        return this.vehicleAliasError;
    }

    public final Integer getTagPanError() {
        return this.tagPanError;
    }

    public final Integer getVehicleClassError() {
        return this.vehicleClassError;
    }

    public final Integer getVehicleMakeError() {
        return this.vehicleMakeError;
    }

    public final Integer getVehicleModelError() {
        return this.vehicleModelError;
    }

    public final Integer getVehicleColorError() {
        return this.vehicleColorError;
    }

    public final Integer getVehiclePlateError() {
        return this.vehiclePlateError;
    }

    public final boolean isDataValid() {
        return this.isDataValid;
    }
}
