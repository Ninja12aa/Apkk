package com.easytrip.user.core.models.mytrips;

import com.google.common.net.HttpHeaders;
import com.google.gson.annotations.SerializedName;
import com.stripe.android.paymentsheet.viewmodels.BaseSheetViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AddDisputeRequest.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003JY\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006$"}, d2 = {"Lcom/easytrip/user/core/models/mytrips/AddDisputeRequest;", "", "passageTime", "", "tollCompany", "plaza", "via", "tagPan", BaseSheetViewModel.SAVE_AMOUNT, "vehicleClass", "reason", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAmount", "()Ljava/lang/String;", "getPassageTime", "getPlaza", "getReason", "getTagPan", "getTollCompany", "getVehicleClass", "getVia", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class AddDisputeRequest {

    @SerializedName("Amount")
    private final String amount;

    @SerializedName("PassageTime")
    private final String passageTime;

    @SerializedName("Plaza")
    private final String plaza;

    @SerializedName("reason")
    private final String reason;

    @SerializedName("TagPan")
    private final String tagPan;

    @SerializedName("TollCompany")
    private final String tollCompany;

    @SerializedName("VehicleClass")
    private final String vehicleClass;

    @SerializedName(HttpHeaders.VIA)
    private final String via;

    /* renamed from: component1, reason: from getter */
    public final String getPassageTime() {
        return this.passageTime;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTollCompany() {
        return this.tollCompany;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPlaza() {
        return this.plaza;
    }

    /* renamed from: component4, reason: from getter */
    public final String getVia() {
        return this.via;
    }

    /* renamed from: component5, reason: from getter */
    public final String getTagPan() {
        return this.tagPan;
    }

    /* renamed from: component6, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* renamed from: component7, reason: from getter */
    public final String getVehicleClass() {
        return this.vehicleClass;
    }

    /* renamed from: component8, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    public final AddDisputeRequest copy(String passageTime, String tollCompany, String plaza, String via, String tagPan, String amount, String vehicleClass, String reason) {
        Intrinsics.checkNotNullParameter(passageTime, "passageTime");
        Intrinsics.checkNotNullParameter(tollCompany, "tollCompany");
        Intrinsics.checkNotNullParameter(plaza, "plaza");
        Intrinsics.checkNotNullParameter(via, "via");
        Intrinsics.checkNotNullParameter(tagPan, "tagPan");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(vehicleClass, "vehicleClass");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return new AddDisputeRequest(passageTime, tollCompany, plaza, via, tagPan, amount, vehicleClass, reason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddDisputeRequest)) {
            return false;
        }
        AddDisputeRequest addDisputeRequest = (AddDisputeRequest) other;
        return Intrinsics.areEqual(this.passageTime, addDisputeRequest.passageTime) && Intrinsics.areEqual(this.tollCompany, addDisputeRequest.tollCompany) && Intrinsics.areEqual(this.plaza, addDisputeRequest.plaza) && Intrinsics.areEqual(this.via, addDisputeRequest.via) && Intrinsics.areEqual(this.tagPan, addDisputeRequest.tagPan) && Intrinsics.areEqual(this.amount, addDisputeRequest.amount) && Intrinsics.areEqual(this.vehicleClass, addDisputeRequest.vehicleClass) && Intrinsics.areEqual(this.reason, addDisputeRequest.reason);
    }

    public int hashCode() {
        return (((((((((((((this.passageTime.hashCode() * 31) + this.tollCompany.hashCode()) * 31) + this.plaza.hashCode()) * 31) + this.via.hashCode()) * 31) + this.tagPan.hashCode()) * 31) + this.amount.hashCode()) * 31) + this.vehicleClass.hashCode()) * 31) + this.reason.hashCode();
    }

    public String toString() {
        return "AddDisputeRequest(passageTime=" + this.passageTime + ", tollCompany=" + this.tollCompany + ", plaza=" + this.plaza + ", via=" + this.via + ", tagPan=" + this.tagPan + ", amount=" + this.amount + ", vehicleClass=" + this.vehicleClass + ", reason=" + this.reason + ")";
    }

    public AddDisputeRequest(String passageTime, String tollCompany, String plaza, String via, String tagPan, String amount, String vehicleClass, String reason) {
        Intrinsics.checkNotNullParameter(passageTime, "passageTime");
        Intrinsics.checkNotNullParameter(tollCompany, "tollCompany");
        Intrinsics.checkNotNullParameter(plaza, "plaza");
        Intrinsics.checkNotNullParameter(via, "via");
        Intrinsics.checkNotNullParameter(tagPan, "tagPan");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(vehicleClass, "vehicleClass");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.passageTime = passageTime;
        this.tollCompany = tollCompany;
        this.plaza = plaza;
        this.via = via;
        this.tagPan = tagPan;
        this.amount = amount;
        this.vehicleClass = vehicleClass;
        this.reason = reason;
    }

    public final String getPassageTime() {
        return this.passageTime;
    }

    public final String getTollCompany() {
        return this.tollCompany;
    }

    public final String getPlaza() {
        return this.plaza;
    }

    public final String getVia() {
        return this.via;
    }

    public final String getTagPan() {
        return this.tagPan;
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getVehicleClass() {
        return this.vehicleClass;
    }

    public final String getReason() {
        return this.reason;
    }
}
