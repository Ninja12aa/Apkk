package com.easytrip.user.core.models.recharges;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PointsOfSaleData.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\u0010\tJ\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0003J/\u0010\u0010\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0007HÖ\u0001R\"\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/easytrip/user/core/models/recharges/PointsOfSaleData;", "", "pointsOfSale", "", "Lcom/easytrip/user/core/models/recharges/PointsOfSaleObject;", "pointsOfRecharge", "", "", "Lcom/easytrip/user/core/models/recharges/PointsOfRechargeObject;", "(Ljava/util/List;Ljava/util/Map;)V", "getPointsOfRecharge", "()Ljava/util/Map;", "getPointsOfSale", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PointsOfSaleData {

    @SerializedName("points-of-recharge")
    private final Map<String, PointsOfRechargeObject> pointsOfRecharge;

    @SerializedName("points-of-sale")
    private final List<PointsOfSaleObject> pointsOfSale;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PointsOfSaleData copy$default(PointsOfSaleData pointsOfSaleData, List list, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            list = pointsOfSaleData.pointsOfSale;
        }
        if ((i & 2) != 0) {
            map = pointsOfSaleData.pointsOfRecharge;
        }
        return pointsOfSaleData.copy(list, map);
    }

    public final List<PointsOfSaleObject> component1() {
        return this.pointsOfSale;
    }

    public final Map<String, PointsOfRechargeObject> component2() {
        return this.pointsOfRecharge;
    }

    public final PointsOfSaleData copy(List<PointsOfSaleObject> pointsOfSale, Map<String, PointsOfRechargeObject> pointsOfRecharge) {
        Intrinsics.checkNotNullParameter(pointsOfSale, "pointsOfSale");
        Intrinsics.checkNotNullParameter(pointsOfRecharge, "pointsOfRecharge");
        return new PointsOfSaleData(pointsOfSale, pointsOfRecharge);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PointsOfSaleData)) {
            return false;
        }
        PointsOfSaleData pointsOfSaleData = (PointsOfSaleData) other;
        return Intrinsics.areEqual(this.pointsOfSale, pointsOfSaleData.pointsOfSale) && Intrinsics.areEqual(this.pointsOfRecharge, pointsOfSaleData.pointsOfRecharge);
    }

    public int hashCode() {
        return (this.pointsOfSale.hashCode() * 31) + this.pointsOfRecharge.hashCode();
    }

    public String toString() {
        return "PointsOfSaleData(pointsOfSale=" + this.pointsOfSale + ", pointsOfRecharge=" + this.pointsOfRecharge + ")";
    }

    public PointsOfSaleData(List<PointsOfSaleObject> pointsOfSale, Map<String, PointsOfRechargeObject> pointsOfRecharge) {
        Intrinsics.checkNotNullParameter(pointsOfSale, "pointsOfSale");
        Intrinsics.checkNotNullParameter(pointsOfRecharge, "pointsOfRecharge");
        this.pointsOfSale = pointsOfSale;
        this.pointsOfRecharge = pointsOfRecharge;
    }

    public final List<PointsOfSaleObject> getPointsOfSale() {
        return this.pointsOfSale;
    }

    public final Map<String, PointsOfRechargeObject> getPointsOfRecharge() {
        return this.pointsOfRecharge;
    }
}
