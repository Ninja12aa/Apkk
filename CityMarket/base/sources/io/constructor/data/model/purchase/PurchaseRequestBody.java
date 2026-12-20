package io.constructor.data.model.purchase;

import Dc.a;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import io.flutter.BuildConfig;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: PurchaseRequestBody.kt */
/* JADX INFO: loaded from: classes3.dex */
@JsonClass(generateAdapter = BuildConfig.RELEASE)
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b(\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B«\u0001\u0012\u0010\b\u0001\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0001\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003\u0012\u0016\b\u0001\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0010\u0012\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0002\u0010\u0016J\u0011\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u00100\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u00101\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0002\u0010\u0018J\t\u00102\u001a\u00020\u0006HÆ\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010'J\u000b\u00104\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010*J\u000b\u00107\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003HÆ\u0003J\u0017\u00109\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0010HÆ\u0003J´\u0001\u0010:\u001a\u00020\u00002\u0010\b\u0003\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00062\u0010\b\u0003\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00032\u0016\b\u0003\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00102\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÆ\u0001¢\u0006\u0002\u0010;J\u0013\u0010<\u001a\u00020\u00132\b\u0010=\u001a\u0004\u0018\u00010>HÖ\u0003J\t\u0010?\u001a\u00020\fHÖ\u0001J\t\u0010@\u001a\u00020\u0006HÖ\u0001R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u001f\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b$\u0010 R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b%\u0010 R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010+\u001a\u0004\b)\u0010*R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b,\u0010 R\u0019\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010#¨\u0006A"}, d2 = {"Lio/constructor/data/model/purchase/PurchaseRequestBody;", "Ljava/io/Serializable;", "items", "", "Lio/constructor/data/model/purchase/PurchaseItem;", "orderId", "", "revenue", "", "c", "i", "s", "", "ui", "us", "analyticsTags", "", Constants.KEY, "beacon", "", "_dt", "", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Long;)V", "get_dt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAnalyticsTags", "()Ljava/util/Map;", "getBeacon", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getC", "()Ljava/lang/String;", "getI", "getItems", "()Ljava/util/List;", "getKey", "getOrderId", "getRevenue", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getS", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getUi", "getUs", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Long;)Lio/constructor/data/model/purchase/PurchaseRequestBody;", "equals", "other", "", "hashCode", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class PurchaseRequestBody implements Serializable {

    @Nullable
    private final Long _dt;

    @Nullable
    private final Map<String, String> analyticsTags;

    @Nullable
    private final Boolean beacon;

    @Nullable
    private final String c;

    @Nullable
    private final String i;

    @Nullable
    private final List<PurchaseItem> items;

    @Nullable
    private final String key;

    @NotNull
    private final String orderId;

    @Nullable
    private final Double revenue;

    @Nullable
    private final Integer s;

    @Nullable
    private final String ui;

    @NotNull
    private final List<String> us;

    public PurchaseRequestBody(@Json(name = "items") @Nullable List<PurchaseItem> list, @Json(name = "order_id") @NotNull String orderId, @Json(name = "revenue") @Nullable Double d10, @Json(name = "c") @Nullable String str, @Json(name = "i") @Nullable String str2, @Json(name = "s") @Nullable Integer num, @Json(name = "ui") @Nullable String str3, @Json(name = "us") @NotNull List<String> us, @Json(name = "analytics_tags") @Nullable Map<String, String> map, @Json(name = Constants.KEY) @Nullable String str4, @Json(name = "beacon") @Nullable Boolean bool, @Json(name = "_dt") @Nullable Long l9) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(us, "us");
        this.items = list;
        this.orderId = orderId;
        this.revenue = d10;
        this.c = str;
        this.i = str2;
        this.s = num;
        this.ui = str3;
        this.us = us;
        this.analyticsTags = map;
        this.key = str4;
        this.beacon = bool;
        this._dt = l9;
    }

    @Nullable
    public final List<PurchaseItem> component1() {
        return this.items;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getBeacon() {
        return this.beacon;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Long get_dt() {
        return this._dt;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getRevenue() {
        return this.revenue;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getC() {
        return this.c;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getI() {
        return this.i;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getS() {
        return this.s;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getUi() {
        return this.ui;
    }

    @NotNull
    public final List<String> component8() {
        return this.us;
    }

    @Nullable
    public final Map<String, String> component9() {
        return this.analyticsTags;
    }

    @NotNull
    public final PurchaseRequestBody copy(@Json(name = "items") @Nullable List<PurchaseItem> items, @Json(name = "order_id") @NotNull String orderId, @Json(name = "revenue") @Nullable Double revenue, @Json(name = "c") @Nullable String c10, @Json(name = "i") @Nullable String i10, @Json(name = "s") @Nullable Integer s10, @Json(name = "ui") @Nullable String ui, @Json(name = "us") @NotNull List<String> us, @Json(name = "analytics_tags") @Nullable Map<String, String> analyticsTags, @Json(name = Constants.KEY) @Nullable String key, @Json(name = "beacon") @Nullable Boolean beacon, @Json(name = "_dt") @Nullable Long _dt) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(us, "us");
        return new PurchaseRequestBody(items, orderId, revenue, c10, i10, s10, ui, us, analyticsTags, key, beacon, _dt);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PurchaseRequestBody)) {
            return false;
        }
        PurchaseRequestBody purchaseRequestBody = (PurchaseRequestBody) other;
        return Intrinsics.a(this.items, purchaseRequestBody.items) && Intrinsics.a(this.orderId, purchaseRequestBody.orderId) && Intrinsics.a(this.revenue, purchaseRequestBody.revenue) && Intrinsics.a(this.c, purchaseRequestBody.c) && Intrinsics.a(this.i, purchaseRequestBody.i) && Intrinsics.a(this.s, purchaseRequestBody.s) && Intrinsics.a(this.ui, purchaseRequestBody.ui) && Intrinsics.a(this.us, purchaseRequestBody.us) && Intrinsics.a(this.analyticsTags, purchaseRequestBody.analyticsTags) && Intrinsics.a(this.key, purchaseRequestBody.key) && Intrinsics.a(this.beacon, purchaseRequestBody.beacon) && Intrinsics.a(this._dt, purchaseRequestBody._dt);
    }

    @Nullable
    public final Map<String, String> getAnalyticsTags() {
        return this.analyticsTags;
    }

    @Nullable
    public final Boolean getBeacon() {
        return this.beacon;
    }

    @Nullable
    public final String getC() {
        return this.c;
    }

    @Nullable
    public final String getI() {
        return this.i;
    }

    @Nullable
    public final List<PurchaseItem> getItems() {
        return this.items;
    }

    @Nullable
    public final String getKey() {
        return this.key;
    }

    @NotNull
    public final String getOrderId() {
        return this.orderId;
    }

    @Nullable
    public final Double getRevenue() {
        return this.revenue;
    }

    @Nullable
    public final Integer getS() {
        return this.s;
    }

    @Nullable
    public final String getUi() {
        return this.ui;
    }

    @NotNull
    public final List<String> getUs() {
        return this.us;
    }

    @Nullable
    public final Long get_dt() {
        return this._dt;
    }

    public int hashCode() {
        List<PurchaseItem> list = this.items;
        int iA = i.a((list == null ? 0 : list.hashCode()) * 31, 31, this.orderId);
        Double d10 = this.revenue;
        int iHashCode = (iA + (d10 == null ? 0 : d10.hashCode())) * 31;
        String str = this.c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.i;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.s;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.ui;
        int iH = a.h((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.us);
        Map<String, String> map = this.analyticsTags;
        int iHashCode5 = (iH + (map == null ? 0 : map.hashCode())) * 31;
        String str4 = this.key;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.beacon;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l9 = this._dt;
        return iHashCode7 + (l9 != null ? l9.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PurchaseRequestBody(items=" + this.items + ", orderId=" + this.orderId + ", revenue=" + this.revenue + ", c=" + this.c + ", i=" + this.i + ", s=" + this.s + ", ui=" + this.ui + ", us=" + this.us + ", analyticsTags=" + this.analyticsTags + ", key=" + this.key + ", beacon=" + this.beacon + ", _dt=" + this._dt + ")";
    }
}
