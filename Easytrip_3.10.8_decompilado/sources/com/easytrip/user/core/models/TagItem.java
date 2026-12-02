package com.easytrip.user.core.models;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TagItem.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b*\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0011J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010)\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u0098\u0001\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÆ\u0001¢\u0006\u0002\u00100J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u00020\u0007HÖ\u0001J\t\u00105\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0016\u0010\u000f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016¨\u00066"}, d2 = {"Lcom/easytrip/user/core/models/TagItem;", "", "tagID", "", "tagPan", "", "maxSpending", "", "spendingPeriod", "vehicleClass", "vehicleMake", "vehicleModel", "vehicleColour", "vehiclePlate", "vehicleAlias", "status", "remoteStatus", "(JLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "getMaxSpending", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRemoteStatus", "()Ljava/lang/Object;", "getSpendingPeriod", "getStatus", "()Ljava/lang/String;", "getTagID", "()J", "getTagPan", "getVehicleAlias", "getVehicleClass", "getVehicleColour", "getVehicleMake", "getVehicleModel", "getVehiclePlate", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(JLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Lcom/easytrip/user/core/models/TagItem;", "equals", "", "other", "hashCode", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TagItem {

    @SerializedName("MaxSpending")
    private final Integer maxSpending;

    @SerializedName("RemoteStatus")
    private final Object remoteStatus;

    @SerializedName("SpendingPeriod")
    private final Object spendingPeriod;

    @SerializedName("Status")
    private final String status;

    @SerializedName("TagId")
    private final long tagID;

    @SerializedName("TagPan")
    private final String tagPan;

    @SerializedName("VehicleAlias")
    private final String vehicleAlias;

    @SerializedName("VehicleClass")
    private final Object vehicleClass;

    @SerializedName("VehicleColour")
    private final Object vehicleColour;

    @SerializedName("VehicleMake")
    private final Object vehicleMake;

    @SerializedName("VehicleModel")
    private final Object vehicleModel;

    @SerializedName("VehiclePlate")
    private final Object vehiclePlate;

    /* renamed from: component1, reason: from getter */
    public final long getTagID() {
        return this.tagID;
    }

    /* renamed from: component10, reason: from getter */
    public final String getVehicleAlias() {
        return this.vehicleAlias;
    }

    /* renamed from: component11, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* renamed from: component12, reason: from getter */
    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTagPan() {
        return this.tagPan;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getMaxSpending() {
        return this.maxSpending;
    }

    /* renamed from: component4, reason: from getter */
    public final Object getSpendingPeriod() {
        return this.spendingPeriod;
    }

    /* renamed from: component5, reason: from getter */
    public final Object getVehicleClass() {
        return this.vehicleClass;
    }

    /* renamed from: component6, reason: from getter */
    public final Object getVehicleMake() {
        return this.vehicleMake;
    }

    /* renamed from: component7, reason: from getter */
    public final Object getVehicleModel() {
        return this.vehicleModel;
    }

    /* renamed from: component8, reason: from getter */
    public final Object getVehicleColour() {
        return this.vehicleColour;
    }

    /* renamed from: component9, reason: from getter */
    public final Object getVehiclePlate() {
        return this.vehiclePlate;
    }

    public final TagItem copy(long tagID, String tagPan, Integer maxSpending, Object spendingPeriod, Object vehicleClass, Object vehicleMake, Object vehicleModel, Object vehicleColour, Object vehiclePlate, String vehicleAlias, String status, Object remoteStatus) {
        Intrinsics.checkNotNullParameter(tagPan, "tagPan");
        Intrinsics.checkNotNullParameter(status, "status");
        return new TagItem(tagID, tagPan, maxSpending, spendingPeriod, vehicleClass, vehicleMake, vehicleModel, vehicleColour, vehiclePlate, vehicleAlias, status, remoteStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TagItem)) {
            return false;
        }
        TagItem tagItem = (TagItem) other;
        return this.tagID == tagItem.tagID && Intrinsics.areEqual(this.tagPan, tagItem.tagPan) && Intrinsics.areEqual(this.maxSpending, tagItem.maxSpending) && Intrinsics.areEqual(this.spendingPeriod, tagItem.spendingPeriod) && Intrinsics.areEqual(this.vehicleClass, tagItem.vehicleClass) && Intrinsics.areEqual(this.vehicleMake, tagItem.vehicleMake) && Intrinsics.areEqual(this.vehicleModel, tagItem.vehicleModel) && Intrinsics.areEqual(this.vehicleColour, tagItem.vehicleColour) && Intrinsics.areEqual(this.vehiclePlate, tagItem.vehiclePlate) && Intrinsics.areEqual(this.vehicleAlias, tagItem.vehicleAlias) && Intrinsics.areEqual(this.status, tagItem.status) && Intrinsics.areEqual(this.remoteStatus, tagItem.remoteStatus);
    }

    public int hashCode() {
        int m = ((Balance$$ExternalSyntheticBackport0.m(this.tagID) * 31) + this.tagPan.hashCode()) * 31;
        Integer num = this.maxSpending;
        int hashCode = (m + (num == null ? 0 : num.hashCode())) * 31;
        Object obj = this.spendingPeriod;
        int hashCode2 = (hashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.vehicleClass;
        int hashCode3 = (hashCode2 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.vehicleMake;
        int hashCode4 = (hashCode3 + (obj3 == null ? 0 : obj3.hashCode())) * 31;
        Object obj4 = this.vehicleModel;
        int hashCode5 = (hashCode4 + (obj4 == null ? 0 : obj4.hashCode())) * 31;
        Object obj5 = this.vehicleColour;
        int hashCode6 = (hashCode5 + (obj5 == null ? 0 : obj5.hashCode())) * 31;
        Object obj6 = this.vehiclePlate;
        int hashCode7 = (hashCode6 + (obj6 == null ? 0 : obj6.hashCode())) * 31;
        String str = this.vehicleAlias;
        int hashCode8 = (((hashCode7 + (str == null ? 0 : str.hashCode())) * 31) + this.status.hashCode()) * 31;
        Object obj7 = this.remoteStatus;
        return hashCode8 + (obj7 != null ? obj7.hashCode() : 0);
    }

    public String toString() {
        return "TagItem(tagID=" + this.tagID + ", tagPan=" + this.tagPan + ", maxSpending=" + this.maxSpending + ", spendingPeriod=" + this.spendingPeriod + ", vehicleClass=" + this.vehicleClass + ", vehicleMake=" + this.vehicleMake + ", vehicleModel=" + this.vehicleModel + ", vehicleColour=" + this.vehicleColour + ", vehiclePlate=" + this.vehiclePlate + ", vehicleAlias=" + this.vehicleAlias + ", status=" + this.status + ", remoteStatus=" + this.remoteStatus + ")";
    }

    public TagItem(long j, String tagPan, Integer num, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, String str, String status, Object obj7) {
        Intrinsics.checkNotNullParameter(tagPan, "tagPan");
        Intrinsics.checkNotNullParameter(status, "status");
        this.tagID = j;
        this.tagPan = tagPan;
        this.maxSpending = num;
        this.spendingPeriod = obj;
        this.vehicleClass = obj2;
        this.vehicleMake = obj3;
        this.vehicleModel = obj4;
        this.vehicleColour = obj5;
        this.vehiclePlate = obj6;
        this.vehicleAlias = str;
        this.status = status;
        this.remoteStatus = obj7;
    }

    public /* synthetic */ TagItem(long j, String str, Integer num, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, String str2, String str3, Object obj7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : obj, (i & 16) != 0 ? null : obj2, (i & 32) != 0 ? null : obj3, (i & 64) != 0 ? null : obj4, (i & 128) != 0 ? null : obj5, (i & 256) != 0 ? null : obj6, (i & 512) != 0 ? null : str2, str3, (i & 2048) != 0 ? null : obj7);
    }

    public final long getTagID() {
        return this.tagID;
    }

    public final String getTagPan() {
        return this.tagPan;
    }

    public final Integer getMaxSpending() {
        return this.maxSpending;
    }

    public final Object getSpendingPeriod() {
        return this.spendingPeriod;
    }

    public final Object getVehicleClass() {
        return this.vehicleClass;
    }

    public final Object getVehicleMake() {
        return this.vehicleMake;
    }

    public final Object getVehicleModel() {
        return this.vehicleModel;
    }

    public final Object getVehicleColour() {
        return this.vehicleColour;
    }

    public final Object getVehiclePlate() {
        return this.vehiclePlate;
    }

    public final String getVehicleAlias() {
        return this.vehicleAlias;
    }

    public final String getStatus() {
        return this.status;
    }

    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }
}
