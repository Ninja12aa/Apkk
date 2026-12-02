package com.easytrip.user.core.models;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DashboardData.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\b\u0086\b\u0018\u00002\u00020\u0001Bu\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0002\u0010\u0016J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010/\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u0018J\t\u00103\u001a\u00020\u000eHÆ\u0003J\t\u00104\u001a\u00020\u0011HÆ\u0003J\t\u00105\u001a\u00020\u0013HÆ\u0003J\u0086\u0001\u00106\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÆ\u0001¢\u0006\u0002\u00107J\u0013\u00108\u001a\u00020\u00132\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020\u000eHÖ\u0001J\t\u0010;\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0016\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0016\u0010\u0012\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+¨\u0006<"}, d2 = {"Lcom/easytrip/user/core/models/DashboardData;", "", "notice", "", "balance", "Lcom/easytrip/user/core/models/Balance;", "banners", "", "Lcom/easytrip/user/core/models/Banner;", "latestTrips", "Lcom/easytrip/user/core/models/LatestTrips;", "latestRecharge", "Lcom/easytrip/user/core/models/LatestRecharge;", "activeTags", "", "tagCount", "consumption", "Lcom/easytrip/user/core/models/ConsumptionData;", "type", "", "nextStep", "Lcom/easytrip/user/core/models/NextStep;", "(Ljava/lang/String;Lcom/easytrip/user/core/models/Balance;Ljava/util/List;Lcom/easytrip/user/core/models/LatestTrips;Lcom/easytrip/user/core/models/LatestRecharge;Ljava/lang/Integer;ILcom/easytrip/user/core/models/ConsumptionData;ZLcom/easytrip/user/core/models/NextStep;)V", "getActiveTags", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBalance", "()Lcom/easytrip/user/core/models/Balance;", "getBanners", "()Ljava/util/List;", "getConsumption", "()Lcom/easytrip/user/core/models/ConsumptionData;", "getLatestRecharge", "()Lcom/easytrip/user/core/models/LatestRecharge;", "getLatestTrips", "()Lcom/easytrip/user/core/models/LatestTrips;", "getNextStep", "()Lcom/easytrip/user/core/models/NextStep;", "getNotice", "()Ljava/lang/String;", "getTagCount", "()I", "getType", "()Z", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Lcom/easytrip/user/core/models/Balance;Ljava/util/List;Lcom/easytrip/user/core/models/LatestTrips;Lcom/easytrip/user/core/models/LatestRecharge;Ljava/lang/Integer;ILcom/easytrip/user/core/models/ConsumptionData;ZLcom/easytrip/user/core/models/NextStep;)Lcom/easytrip/user/core/models/DashboardData;", "equals", "other", "hashCode", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class DashboardData {

    @SerializedName("active-tags")
    private final Integer activeTags;
    private final Balance balance;
    private final List<Banner> banners;
    private final ConsumptionData consumption;

    @SerializedName("last-recharge")
    private final LatestRecharge latestRecharge;

    @SerializedName("latest-trips")
    private final LatestTrips latestTrips;

    @SerializedName("next_step")
    private final NextStep nextStep;
    private final String notice;

    @SerializedName("tag_count")
    private final int tagCount;

    @SerializedName("type")
    private final boolean type;

    /* renamed from: component1, reason: from getter */
    public final String getNotice() {
        return this.notice;
    }

    /* renamed from: component10, reason: from getter */
    public final NextStep getNextStep() {
        return this.nextStep;
    }

    /* renamed from: component2, reason: from getter */
    public final Balance getBalance() {
        return this.balance;
    }

    public final List<Banner> component3() {
        return this.banners;
    }

    /* renamed from: component4, reason: from getter */
    public final LatestTrips getLatestTrips() {
        return this.latestTrips;
    }

    /* renamed from: component5, reason: from getter */
    public final LatestRecharge getLatestRecharge() {
        return this.latestRecharge;
    }

    /* renamed from: component6, reason: from getter */
    public final Integer getActiveTags() {
        return this.activeTags;
    }

    /* renamed from: component7, reason: from getter */
    public final int getTagCount() {
        return this.tagCount;
    }

    /* renamed from: component8, reason: from getter */
    public final ConsumptionData getConsumption() {
        return this.consumption;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getType() {
        return this.type;
    }

    public final DashboardData copy(String notice, Balance balance, List<Banner> banners, LatestTrips latestTrips, LatestRecharge latestRecharge, Integer activeTags, int tagCount, ConsumptionData consumption, boolean type, NextStep nextStep) {
        Intrinsics.checkNotNullParameter(consumption, "consumption");
        return new DashboardData(notice, balance, banners, latestTrips, latestRecharge, activeTags, tagCount, consumption, type, nextStep);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DashboardData)) {
            return false;
        }
        DashboardData dashboardData = (DashboardData) other;
        return Intrinsics.areEqual(this.notice, dashboardData.notice) && Intrinsics.areEqual(this.balance, dashboardData.balance) && Intrinsics.areEqual(this.banners, dashboardData.banners) && Intrinsics.areEqual(this.latestTrips, dashboardData.latestTrips) && Intrinsics.areEqual(this.latestRecharge, dashboardData.latestRecharge) && Intrinsics.areEqual(this.activeTags, dashboardData.activeTags) && this.tagCount == dashboardData.tagCount && Intrinsics.areEqual(this.consumption, dashboardData.consumption) && this.type == dashboardData.type && Intrinsics.areEqual(this.nextStep, dashboardData.nextStep);
    }

    public int hashCode() {
        String str = this.notice;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Balance balance = this.balance;
        int hashCode2 = (hashCode + (balance == null ? 0 : balance.hashCode())) * 31;
        List<Banner> list = this.banners;
        int hashCode3 = (hashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        LatestTrips latestTrips = this.latestTrips;
        int hashCode4 = (hashCode3 + (latestTrips == null ? 0 : latestTrips.hashCode())) * 31;
        LatestRecharge latestRecharge = this.latestRecharge;
        int hashCode5 = (hashCode4 + (latestRecharge == null ? 0 : latestRecharge.hashCode())) * 31;
        Integer num = this.activeTags;
        int hashCode6 = (((((((hashCode5 + (num == null ? 0 : num.hashCode())) * 31) + this.tagCount) * 31) + this.consumption.hashCode()) * 31) + Balance$$ExternalSyntheticBackport0.m(this.type)) * 31;
        NextStep nextStep = this.nextStep;
        return hashCode6 + (nextStep != null ? nextStep.hashCode() : 0);
    }

    public String toString() {
        return "DashboardData(notice=" + this.notice + ", balance=" + this.balance + ", banners=" + this.banners + ", latestTrips=" + this.latestTrips + ", latestRecharge=" + this.latestRecharge + ", activeTags=" + this.activeTags + ", tagCount=" + this.tagCount + ", consumption=" + this.consumption + ", type=" + this.type + ", nextStep=" + this.nextStep + ")";
    }

    public DashboardData(String str, Balance balance, List<Banner> list, LatestTrips latestTrips, LatestRecharge latestRecharge, Integer num, int i, ConsumptionData consumption, boolean z, NextStep nextStep) {
        Intrinsics.checkNotNullParameter(consumption, "consumption");
        this.notice = str;
        this.balance = balance;
        this.banners = list;
        this.latestTrips = latestTrips;
        this.latestRecharge = latestRecharge;
        this.activeTags = num;
        this.tagCount = i;
        this.consumption = consumption;
        this.type = z;
        this.nextStep = nextStep;
    }

    public /* synthetic */ DashboardData(String str, Balance balance, List list, LatestTrips latestTrips, LatestRecharge latestRecharge, Integer num, int i, ConsumptionData consumptionData, boolean z, NextStep nextStep, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : balance, (i2 & 4) != 0 ? null : list, (i2 & 8) != 0 ? null : latestTrips, (i2 & 16) != 0 ? null : latestRecharge, (i2 & 32) != 0 ? null : num, i, consumptionData, z, nextStep);
    }

    public final String getNotice() {
        return this.notice;
    }

    public final Balance getBalance() {
        return this.balance;
    }

    public final List<Banner> getBanners() {
        return this.banners;
    }

    public final LatestTrips getLatestTrips() {
        return this.latestTrips;
    }

    public final LatestRecharge getLatestRecharge() {
        return this.latestRecharge;
    }

    public final Integer getActiveTags() {
        return this.activeTags;
    }

    public final int getTagCount() {
        return this.tagCount;
    }

    public final ConsumptionData getConsumption() {
        return this.consumption;
    }

    public final boolean getType() {
        return this.type;
    }

    public final NextStep getNextStep() {
        return this.nextStep;
    }
}
