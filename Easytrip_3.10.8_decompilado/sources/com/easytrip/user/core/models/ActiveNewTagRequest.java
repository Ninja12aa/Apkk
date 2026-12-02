package com.easytrip.user.core.models;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ActiveNewTagRequest.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JW\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006!"}, d2 = {"Lcom/easytrip/user/core/models/ActiveNewTagRequest;", "", "vehicleAlias", "", "tagPan", "vehicleClass", "vehicleMake", "vehicleModel", "vehicleColor", "vehiclePlate", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTagPan", "()Ljava/lang/String;", "getVehicleAlias", "getVehicleClass", "getVehicleColor", "getVehicleMake", "getVehicleModel", "getVehiclePlate", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ActiveNewTagRequest {

    @SerializedName("tag_pan")
    private final String tagPan;

    @SerializedName("vehicle_alias")
    private final String vehicleAlias;

    @SerializedName("vehicle_class")
    private final String vehicleClass;

    @SerializedName("vehicle_colour")
    private final String vehicleColor;

    @SerializedName("vehicle_make")
    private final String vehicleMake;

    @SerializedName("vehicle_model")
    private final String vehicleModel;

    @SerializedName("vehicle_plate")
    private final String vehiclePlate;

    public static /* synthetic */ ActiveNewTagRequest copy$default(ActiveNewTagRequest activeNewTagRequest, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = activeNewTagRequest.vehicleAlias;
        }
        if ((i & 2) != 0) {
            str2 = activeNewTagRequest.tagPan;
        }
        String str8 = str2;
        if ((i & 4) != 0) {
            str3 = activeNewTagRequest.vehicleClass;
        }
        String str9 = str3;
        if ((i & 8) != 0) {
            str4 = activeNewTagRequest.vehicleMake;
        }
        String str10 = str4;
        if ((i & 16) != 0) {
            str5 = activeNewTagRequest.vehicleModel;
        }
        String str11 = str5;
        if ((i & 32) != 0) {
            str6 = activeNewTagRequest.vehicleColor;
        }
        String str12 = str6;
        if ((i & 64) != 0) {
            str7 = activeNewTagRequest.vehiclePlate;
        }
        return activeNewTagRequest.copy(str, str8, str9, str10, str11, str12, str7);
    }

    /* renamed from: component1, reason: from getter */
    public final String getVehicleAlias() {
        return this.vehicleAlias;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTagPan() {
        return this.tagPan;
    }

    /* renamed from: component3, reason: from getter */
    public final String getVehicleClass() {
        return this.vehicleClass;
    }

    /* renamed from: component4, reason: from getter */
    public final String getVehicleMake() {
        return this.vehicleMake;
    }

    /* renamed from: component5, reason: from getter */
    public final String getVehicleModel() {
        return this.vehicleModel;
    }

    /* renamed from: component6, reason: from getter */
    public final String getVehicleColor() {
        return this.vehicleColor;
    }

    /* renamed from: component7, reason: from getter */
    public final String getVehiclePlate() {
        return this.vehiclePlate;
    }

    public final ActiveNewTagRequest copy(String vehicleAlias, String tagPan, String vehicleClass, String vehicleMake, String vehicleModel, String vehicleColor, String vehiclePlate) {
        Intrinsics.checkNotNullParameter(vehicleAlias, "vehicleAlias");
        Intrinsics.checkNotNullParameter(tagPan, "tagPan");
        Intrinsics.checkNotNullParameter(vehicleClass, "vehicleClass");
        return new ActiveNewTagRequest(vehicleAlias, tagPan, vehicleClass, vehicleMake, vehicleModel, vehicleColor, vehiclePlate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActiveNewTagRequest)) {
            return false;
        }
        ActiveNewTagRequest activeNewTagRequest = (ActiveNewTagRequest) other;
        return Intrinsics.areEqual(this.vehicleAlias, activeNewTagRequest.vehicleAlias) && Intrinsics.areEqual(this.tagPan, activeNewTagRequest.tagPan) && Intrinsics.areEqual(this.vehicleClass, activeNewTagRequest.vehicleClass) && Intrinsics.areEqual(this.vehicleMake, activeNewTagRequest.vehicleMake) && Intrinsics.areEqual(this.vehicleModel, activeNewTagRequest.vehicleModel) && Intrinsics.areEqual(this.vehicleColor, activeNewTagRequest.vehicleColor) && Intrinsics.areEqual(this.vehiclePlate, activeNewTagRequest.vehiclePlate);
    }

    public int hashCode() {
        int hashCode = ((((this.vehicleAlias.hashCode() * 31) + this.tagPan.hashCode()) * 31) + this.vehicleClass.hashCode()) * 31;
        String str = this.vehicleMake;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.vehicleModel;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.vehicleColor;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.vehiclePlate;
        return hashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "ActiveNewTagRequest(vehicleAlias=" + this.vehicleAlias + ", tagPan=" + this.tagPan + ", vehicleClass=" + this.vehicleClass + ", vehicleMake=" + this.vehicleMake + ", vehicleModel=" + this.vehicleModel + ", vehicleColor=" + this.vehicleColor + ", vehiclePlate=" + this.vehiclePlate + ")";
    }

    public ActiveNewTagRequest(String vehicleAlias, String tagPan, String vehicleClass, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(vehicleAlias, "vehicleAlias");
        Intrinsics.checkNotNullParameter(tagPan, "tagPan");
        Intrinsics.checkNotNullParameter(vehicleClass, "vehicleClass");
        this.vehicleAlias = vehicleAlias;
        this.tagPan = tagPan;
        this.vehicleClass = vehicleClass;
        this.vehicleMake = str;
        this.vehicleModel = str2;
        this.vehicleColor = str3;
        this.vehiclePlate = str4;
    }

    public final String getVehicleAlias() {
        return this.vehicleAlias;
    }

    public final String getTagPan() {
        return this.tagPan;
    }

    public /* synthetic */ ActiveNewTagRequest(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7);
    }

    public final String getVehicleClass() {
        return this.vehicleClass;
    }

    public final String getVehicleMake() {
        return this.vehicleMake;
    }

    public final String getVehicleModel() {
        return this.vehicleModel;
    }

    public final String getVehicleColor() {
        return this.vehicleColor;
    }

    public final String getVehiclePlate() {
        return this.vehiclePlate;
    }
}
