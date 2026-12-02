package com.easytrip.user.core.models.mytrips;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TagItemObject.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b-\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0099\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u0012J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0007HÆ\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010-\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0007HÆ\u0003J¦\u0001\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u00103J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u00010\u0003HÖ\u0003J\t\u00107\u001a\u00020\u0005HÖ\u0001J\t\u00108\u001a\u00020\u0007HÖ\u0001R\u001a\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017¨\u00069"}, d2 = {"Lcom/easytrip/user/core/models/mytrips/TagItemObject;", "Ljava/io/Serializable;", "remoteStatus", "", "tagId", "", "tagPan", "", "maxSpending", "spendingPeriod", "vehicleClass", "vehicleMake", "vehicleModel", "vehicleColour", "vehiclePlate", "vehicleAlias", "status", "prettyName", "(Ljava/lang/Object;ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMaxSpending", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPrettyName", "()Ljava/lang/String;", "getRemoteStatus", "()Ljava/lang/Object;", "getSpendingPeriod", "getStatus", "getTagId", "()I", "getTagPan", "getVehicleAlias", "getVehicleClass", "getVehicleColour", "getVehicleMake", "getVehicleModel", "getVehiclePlate", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Object;ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/easytrip/user/core/models/mytrips/TagItemObject;", "equals", "", "other", "hashCode", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TagItemObject implements Serializable {

    @SerializedName("MaxSpending")
    private final Integer maxSpending;

    @SerializedName("PrettyName")
    private final String prettyName;

    @SerializedName("RemoteStatus")
    private final Object remoteStatus;

    @SerializedName("SpendingPeriod")
    private final String spendingPeriod;

    @SerializedName("Status")
    private final String status;

    @SerializedName("TagId")
    private final int tagId;

    @SerializedName("TagPan")
    private final String tagPan;

    @SerializedName("VehicleAlias")
    private final String vehicleAlias;

    @SerializedName("VehicleClass")
    private final String vehicleClass;

    @SerializedName("VehicleColour")
    private final String vehicleColour;

    @SerializedName("VehicleMake")
    private final String vehicleMake;

    @SerializedName("VehicleModel")
    private final String vehicleModel;

    @SerializedName("VehiclePlate")
    private final String vehiclePlate;

    /* renamed from: component1, reason: from getter */
    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    /* renamed from: component10, reason: from getter */
    public final String getVehiclePlate() {
        return this.vehiclePlate;
    }

    /* renamed from: component11, reason: from getter */
    public final String getVehicleAlias() {
        return this.vehicleAlias;
    }

    /* renamed from: component12, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* renamed from: component13, reason: from getter */
    public final String getPrettyName() {
        return this.prettyName;
    }

    /* renamed from: component2, reason: from getter */
    public final int getTagId() {
        return this.tagId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTagPan() {
        return this.tagPan;
    }

    /* renamed from: component4, reason: from getter */
    public final Integer getMaxSpending() {
        return this.maxSpending;
    }

    /* renamed from: component5, reason: from getter */
    public final String getSpendingPeriod() {
        return this.spendingPeriod;
    }

    /* renamed from: component6, reason: from getter */
    public final String getVehicleClass() {
        return this.vehicleClass;
    }

    /* renamed from: component7, reason: from getter */
    public final String getVehicleMake() {
        return this.vehicleMake;
    }

    /* renamed from: component8, reason: from getter */
    public final String getVehicleModel() {
        return this.vehicleModel;
    }

    /* renamed from: component9, reason: from getter */
    public final String getVehicleColour() {
        return this.vehicleColour;
    }

    public final TagItemObject copy(Object remoteStatus, int tagId, String tagPan, Integer maxSpending, String spendingPeriod, String vehicleClass, String vehicleMake, String vehicleModel, String vehicleColour, String vehiclePlate, String vehicleAlias, String status, String prettyName) {
        Intrinsics.checkNotNullParameter(tagPan, "tagPan");
        return new TagItemObject(remoteStatus, tagId, tagPan, maxSpending, spendingPeriod, vehicleClass, vehicleMake, vehicleModel, vehicleColour, vehiclePlate, vehicleAlias, status, prettyName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TagItemObject)) {
            return false;
        }
        TagItemObject tagItemObject = (TagItemObject) other;
        return Intrinsics.areEqual(this.remoteStatus, tagItemObject.remoteStatus) && this.tagId == tagItemObject.tagId && Intrinsics.areEqual(this.tagPan, tagItemObject.tagPan) && Intrinsics.areEqual(this.maxSpending, tagItemObject.maxSpending) && Intrinsics.areEqual(this.spendingPeriod, tagItemObject.spendingPeriod) && Intrinsics.areEqual(this.vehicleClass, tagItemObject.vehicleClass) && Intrinsics.areEqual(this.vehicleMake, tagItemObject.vehicleMake) && Intrinsics.areEqual(this.vehicleModel, tagItemObject.vehicleModel) && Intrinsics.areEqual(this.vehicleColour, tagItemObject.vehicleColour) && Intrinsics.areEqual(this.vehiclePlate, tagItemObject.vehiclePlate) && Intrinsics.areEqual(this.vehicleAlias, tagItemObject.vehicleAlias) && Intrinsics.areEqual(this.status, tagItemObject.status) && Intrinsics.areEqual(this.prettyName, tagItemObject.prettyName);
    }

    public int hashCode() {
        Object obj = this.remoteStatus;
        int hashCode = (((((obj == null ? 0 : obj.hashCode()) * 31) + this.tagId) * 31) + this.tagPan.hashCode()) * 31;
        Integer num = this.maxSpending;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.spendingPeriod;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.vehicleClass;
        int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.vehicleMake;
        int hashCode5 = (hashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.vehicleModel;
        int hashCode6 = (hashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.vehicleColour;
        int hashCode7 = (hashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.vehiclePlate;
        int hashCode8 = (hashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.vehicleAlias;
        int hashCode9 = (hashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.status;
        int hashCode10 = (hashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.prettyName;
        return hashCode10 + (str9 != null ? str9.hashCode() : 0);
    }

    public String toString() {
        return "TagItemObject(remoteStatus=" + this.remoteStatus + ", tagId=" + this.tagId + ", tagPan=" + this.tagPan + ", maxSpending=" + this.maxSpending + ", spendingPeriod=" + this.spendingPeriod + ", vehicleClass=" + this.vehicleClass + ", vehicleMake=" + this.vehicleMake + ", vehicleModel=" + this.vehicleModel + ", vehicleColour=" + this.vehicleColour + ", vehiclePlate=" + this.vehiclePlate + ", vehicleAlias=" + this.vehicleAlias + ", status=" + this.status + ", prettyName=" + this.prettyName + ")";
    }

    public TagItemObject(Object obj, int i, String tagPan, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        Intrinsics.checkNotNullParameter(tagPan, "tagPan");
        this.remoteStatus = obj;
        this.tagId = i;
        this.tagPan = tagPan;
        this.maxSpending = num;
        this.spendingPeriod = str;
        this.vehicleClass = str2;
        this.vehicleMake = str3;
        this.vehicleModel = str4;
        this.vehicleColour = str5;
        this.vehiclePlate = str6;
        this.vehicleAlias = str7;
        this.status = str8;
        this.prettyName = str9;
    }

    public /* synthetic */ TagItemObject(Object obj, int i, String str, Integer num, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : obj, i, str, (i2 & 8) != 0 ? null : num, (i2 & 16) != 0 ? null : str2, (i2 & 32) != 0 ? null : str3, (i2 & 64) != 0 ? null : str4, (i2 & 128) != 0 ? null : str5, (i2 & 256) != 0 ? null : str6, (i2 & 512) != 0 ? null : str7, (i2 & 1024) != 0 ? null : str8, (i2 & 2048) != 0 ? null : str9, (i2 & 4096) != 0 ? null : str10);
    }

    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    public final int getTagId() {
        return this.tagId;
    }

    public final String getTagPan() {
        return this.tagPan;
    }

    public final Integer getMaxSpending() {
        return this.maxSpending;
    }

    public final String getSpendingPeriod() {
        return this.spendingPeriod;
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

    public final String getPrettyName() {
        return this.prettyName;
    }
}
