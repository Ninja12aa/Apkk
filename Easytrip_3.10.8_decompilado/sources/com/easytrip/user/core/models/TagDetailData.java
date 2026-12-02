package com.easytrip.user.core.models;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TagDetailData.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b(\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001By\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0010J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\u008b\u0001\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0016\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0016\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0016\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014¨\u00063"}, d2 = {"Lcom/easytrip/user/core/models/TagDetailData;", "", "id", "", "tagPan", "", "maxSpending", "spendingPeriod", "vehicleClass", "vehicleMake", "vehicleModel", "vehicleColour", "vehiclePlate", "vehicleAlias", "status", "image", "(JLjava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()J", "getImage", "()Ljava/lang/String;", "getMaxSpending", "()Ljava/lang/Object;", "getSpendingPeriod", "getStatus", "getTagPan", "getVehicleAlias", "getVehicleClass", "getVehicleColour", "getVehicleMake", "getVehicleModel", "getVehiclePlate", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TagDetailData {
    private final long id;
    private final String image;

    @SerializedName("max_spending")
    private final Object maxSpending;

    @SerializedName("spending_period")
    private final Object spendingPeriod;
    private final String status;

    @SerializedName("tag_pan")
    private final String tagPan;

    @SerializedName("vehicle_alias")
    private final String vehicleAlias;

    @SerializedName("vehicle_class")
    private final Object vehicleClass;

    @SerializedName("vehicle_colour")
    private final String vehicleColour;

    @SerializedName("vehicle_make")
    private final String vehicleMake;

    @SerializedName("vehicle_model")
    private final String vehicleModel;

    @SerializedName("vehicle_plate")
    private final String vehiclePlate;

    /* renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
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
    public final String getImage() {
        return this.image;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTagPan() {
        return this.tagPan;
    }

    /* renamed from: component3, reason: from getter */
    public final Object getMaxSpending() {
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
    public final String getVehicleMake() {
        return this.vehicleMake;
    }

    /* renamed from: component7, reason: from getter */
    public final String getVehicleModel() {
        return this.vehicleModel;
    }

    /* renamed from: component8, reason: from getter */
    public final String getVehicleColour() {
        return this.vehicleColour;
    }

    /* renamed from: component9, reason: from getter */
    public final String getVehiclePlate() {
        return this.vehiclePlate;
    }

    public final TagDetailData copy(long id, String tagPan, Object maxSpending, Object spendingPeriod, Object vehicleClass, String vehicleMake, String vehicleModel, String vehicleColour, String vehiclePlate, String vehicleAlias, String status, String image) {
        Intrinsics.checkNotNullParameter(tagPan, "tagPan");
        Intrinsics.checkNotNullParameter(vehicleMake, "vehicleMake");
        Intrinsics.checkNotNullParameter(vehicleModel, "vehicleModel");
        Intrinsics.checkNotNullParameter(vehicleColour, "vehicleColour");
        Intrinsics.checkNotNullParameter(vehiclePlate, "vehiclePlate");
        Intrinsics.checkNotNullParameter(status, "status");
        return new TagDetailData(id, tagPan, maxSpending, spendingPeriod, vehicleClass, vehicleMake, vehicleModel, vehicleColour, vehiclePlate, vehicleAlias, status, image);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TagDetailData)) {
            return false;
        }
        TagDetailData tagDetailData = (TagDetailData) other;
        return this.id == tagDetailData.id && Intrinsics.areEqual(this.tagPan, tagDetailData.tagPan) && Intrinsics.areEqual(this.maxSpending, tagDetailData.maxSpending) && Intrinsics.areEqual(this.spendingPeriod, tagDetailData.spendingPeriod) && Intrinsics.areEqual(this.vehicleClass, tagDetailData.vehicleClass) && Intrinsics.areEqual(this.vehicleMake, tagDetailData.vehicleMake) && Intrinsics.areEqual(this.vehicleModel, tagDetailData.vehicleModel) && Intrinsics.areEqual(this.vehicleColour, tagDetailData.vehicleColour) && Intrinsics.areEqual(this.vehiclePlate, tagDetailData.vehiclePlate) && Intrinsics.areEqual(this.vehicleAlias, tagDetailData.vehicleAlias) && Intrinsics.areEqual(this.status, tagDetailData.status) && Intrinsics.areEqual(this.image, tagDetailData.image);
    }

    public int hashCode() {
        int m = ((Balance$$ExternalSyntheticBackport0.m(this.id) * 31) + this.tagPan.hashCode()) * 31;
        Object obj = this.maxSpending;
        int hashCode = (m + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.spendingPeriod;
        int hashCode2 = (hashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.vehicleClass;
        int hashCode3 = (((((((((hashCode2 + (obj3 == null ? 0 : obj3.hashCode())) * 31) + this.vehicleMake.hashCode()) * 31) + this.vehicleModel.hashCode()) * 31) + this.vehicleColour.hashCode()) * 31) + this.vehiclePlate.hashCode()) * 31;
        String str = this.vehicleAlias;
        int hashCode4 = (((hashCode3 + (str == null ? 0 : str.hashCode())) * 31) + this.status.hashCode()) * 31;
        String str2 = this.image;
        return hashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "TagDetailData(id=" + this.id + ", tagPan=" + this.tagPan + ", maxSpending=" + this.maxSpending + ", spendingPeriod=" + this.spendingPeriod + ", vehicleClass=" + this.vehicleClass + ", vehicleMake=" + this.vehicleMake + ", vehicleModel=" + this.vehicleModel + ", vehicleColour=" + this.vehicleColour + ", vehiclePlate=" + this.vehiclePlate + ", vehicleAlias=" + this.vehicleAlias + ", status=" + this.status + ", image=" + this.image + ")";
    }

    public TagDetailData(long j, String tagPan, Object obj, Object obj2, Object obj3, String vehicleMake, String vehicleModel, String vehicleColour, String vehiclePlate, String str, String status, String str2) {
        Intrinsics.checkNotNullParameter(tagPan, "tagPan");
        Intrinsics.checkNotNullParameter(vehicleMake, "vehicleMake");
        Intrinsics.checkNotNullParameter(vehicleModel, "vehicleModel");
        Intrinsics.checkNotNullParameter(vehicleColour, "vehicleColour");
        Intrinsics.checkNotNullParameter(vehiclePlate, "vehiclePlate");
        Intrinsics.checkNotNullParameter(status, "status");
        this.id = j;
        this.tagPan = tagPan;
        this.maxSpending = obj;
        this.spendingPeriod = obj2;
        this.vehicleClass = obj3;
        this.vehicleMake = vehicleMake;
        this.vehicleModel = vehicleModel;
        this.vehicleColour = vehicleColour;
        this.vehiclePlate = vehiclePlate;
        this.vehicleAlias = str;
        this.status = status;
        this.image = str2;
    }

    public /* synthetic */ TagDetailData(long j, String str, Object obj, Object obj2, Object obj3, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, (i & 4) != 0 ? null : obj, (i & 8) != 0 ? null : obj2, (i & 16) != 0 ? null : obj3, str2, str3, str4, str5, (i & 512) != 0 ? null : str6, str7, (i & 2048) != 0 ? null : str8);
    }

    public final long getId() {
        return this.id;
    }

    public final String getTagPan() {
        return this.tagPan;
    }

    public final Object getMaxSpending() {
        return this.maxSpending;
    }

    public final Object getSpendingPeriod() {
        return this.spendingPeriod;
    }

    public final Object getVehicleClass() {
        return this.vehicleClass;
    }

    public final String getVehicleMake() {
        return this.vehicleMake;
    }

    public final String getVehicleModel() {
        return this.vehicleModel;
    }

    public final String getVehicleColour() {
        return this.vehicleColour;
    }

    public final String getVehiclePlate() {
        return this.vehiclePlate;
    }

    public final String getVehicleAlias() {
        return this.vehicleAlias;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getImage() {
        return this.image;
    }
}
