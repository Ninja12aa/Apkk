package com.easytrip.user.core.models.mytrips;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountTagInsideTagGet.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b*\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bq\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0007\u0012\u0006\u0010\u0010\u001a\u00020\u0007¢\u0006\u0002\u0010\u0011J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010*\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010+\u001a\u00020\u0007HÆ\u0003J\t\u0010,\u001a\u00020\u0007HÆ\u0003J\t\u0010-\u001a\u00020\u0007HÆ\u0003J\t\u0010.\u001a\u00020\u0007HÆ\u0003J\u008c\u0001\u0010/\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u00100J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0003HÖ\u0003J\t\u00104\u001a\u00020\u0005HÖ\u0001J\t\u00105\u001a\u00020\u0007HÖ\u0001R\u001a\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0010\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0016\u0010\u000f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0016\u0010\n\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0016\u0010\r\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0016\u0010\u000b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0016\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018R\u0016\u0010\u000e\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018¨\u00066"}, d2 = {"Lcom/easytrip/user/core/models/mytrips/AccountTagInsideTagGet;", "Ljava/io/Serializable;", "remoteStatus", "", "tagId", "", "tagPan", "", "maxSpending", "spendingPeriod", "vehicleClass", "vehicleMake", "vehicleModel", "vehicleColour", "vehiclePlate", "vehicleAlias", "status", "(Ljava/lang/Object;ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMaxSpending", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRemoteStatus", "()Ljava/lang/Object;", "getSpendingPeriod", "()Ljava/lang/String;", "getStatus", "getTagId", "()I", "getTagPan", "getVehicleAlias", "getVehicleClass", "getVehicleColour", "getVehicleMake", "getVehicleModel", "getVehiclePlate", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Object;ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/easytrip/user/core/models/mytrips/AccountTagInsideTagGet;", "equals", "", "other", "hashCode", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class AccountTagInsideTagGet implements Serializable {

    @SerializedName("MaxSpending")
    private final Integer maxSpending;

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

    public final AccountTagInsideTagGet copy(Object remoteStatus, int tagId, String tagPan, Integer maxSpending, String spendingPeriod, String vehicleClass, String vehicleMake, String vehicleModel, String vehicleColour, String vehiclePlate, String vehicleAlias, String status) {
        Intrinsics.checkNotNullParameter(tagPan, "tagPan");
        Intrinsics.checkNotNullParameter(vehicleClass, "vehicleClass");
        Intrinsics.checkNotNullParameter(vehicleMake, "vehicleMake");
        Intrinsics.checkNotNullParameter(vehicleModel, "vehicleModel");
        Intrinsics.checkNotNullParameter(vehicleColour, "vehicleColour");
        Intrinsics.checkNotNullParameter(vehiclePlate, "vehiclePlate");
        Intrinsics.checkNotNullParameter(vehicleAlias, "vehicleAlias");
        Intrinsics.checkNotNullParameter(status, "status");
        return new AccountTagInsideTagGet(remoteStatus, tagId, tagPan, maxSpending, spendingPeriod, vehicleClass, vehicleMake, vehicleModel, vehicleColour, vehiclePlate, vehicleAlias, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountTagInsideTagGet)) {
            return false;
        }
        AccountTagInsideTagGet accountTagInsideTagGet = (AccountTagInsideTagGet) other;
        return Intrinsics.areEqual(this.remoteStatus, accountTagInsideTagGet.remoteStatus) && this.tagId == accountTagInsideTagGet.tagId && Intrinsics.areEqual(this.tagPan, accountTagInsideTagGet.tagPan) && Intrinsics.areEqual(this.maxSpending, accountTagInsideTagGet.maxSpending) && Intrinsics.areEqual(this.spendingPeriod, accountTagInsideTagGet.spendingPeriod) && Intrinsics.areEqual(this.vehicleClass, accountTagInsideTagGet.vehicleClass) && Intrinsics.areEqual(this.vehicleMake, accountTagInsideTagGet.vehicleMake) && Intrinsics.areEqual(this.vehicleModel, accountTagInsideTagGet.vehicleModel) && Intrinsics.areEqual(this.vehicleColour, accountTagInsideTagGet.vehicleColour) && Intrinsics.areEqual(this.vehiclePlate, accountTagInsideTagGet.vehiclePlate) && Intrinsics.areEqual(this.vehicleAlias, accountTagInsideTagGet.vehicleAlias) && Intrinsics.areEqual(this.status, accountTagInsideTagGet.status);
    }

    public int hashCode() {
        Object obj = this.remoteStatus;
        int hashCode = (((((obj == null ? 0 : obj.hashCode()) * 31) + this.tagId) * 31) + this.tagPan.hashCode()) * 31;
        Integer num = this.maxSpending;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.spendingPeriod;
        return ((((((((((((((hashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.vehicleClass.hashCode()) * 31) + this.vehicleMake.hashCode()) * 31) + this.vehicleModel.hashCode()) * 31) + this.vehicleColour.hashCode()) * 31) + this.vehiclePlate.hashCode()) * 31) + this.vehicleAlias.hashCode()) * 31) + this.status.hashCode();
    }

    public String toString() {
        return "AccountTagInsideTagGet(remoteStatus=" + this.remoteStatus + ", tagId=" + this.tagId + ", tagPan=" + this.tagPan + ", maxSpending=" + this.maxSpending + ", spendingPeriod=" + this.spendingPeriod + ", vehicleClass=" + this.vehicleClass + ", vehicleMake=" + this.vehicleMake + ", vehicleModel=" + this.vehicleModel + ", vehicleColour=" + this.vehicleColour + ", vehiclePlate=" + this.vehiclePlate + ", vehicleAlias=" + this.vehicleAlias + ", status=" + this.status + ")";
    }

    public AccountTagInsideTagGet(Object obj, int i, String tagPan, Integer num, String str, String vehicleClass, String vehicleMake, String vehicleModel, String vehicleColour, String vehiclePlate, String vehicleAlias, String status) {
        Intrinsics.checkNotNullParameter(tagPan, "tagPan");
        Intrinsics.checkNotNullParameter(vehicleClass, "vehicleClass");
        Intrinsics.checkNotNullParameter(vehicleMake, "vehicleMake");
        Intrinsics.checkNotNullParameter(vehicleModel, "vehicleModel");
        Intrinsics.checkNotNullParameter(vehicleColour, "vehicleColour");
        Intrinsics.checkNotNullParameter(vehiclePlate, "vehiclePlate");
        Intrinsics.checkNotNullParameter(vehicleAlias, "vehicleAlias");
        Intrinsics.checkNotNullParameter(status, "status");
        this.remoteStatus = obj;
        this.tagId = i;
        this.tagPan = tagPan;
        this.maxSpending = num;
        this.spendingPeriod = str;
        this.vehicleClass = vehicleClass;
        this.vehicleMake = vehicleMake;
        this.vehicleModel = vehicleModel;
        this.vehicleColour = vehicleColour;
        this.vehiclePlate = vehiclePlate;
        this.vehicleAlias = vehicleAlias;
        this.status = status;
    }

    public /* synthetic */ AccountTagInsideTagGet(Object obj, int i, String str, Integer num, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : obj, i, str, (i2 & 8) != 0 ? null : num, (i2 & 16) != 0 ? null : str2, str3, str4, str5, str6, str7, str8, str9);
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
}
