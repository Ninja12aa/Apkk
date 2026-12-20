package io.constructor.data.model.conversion;

import B.l;
import Dc.a;
import com.medallia.digital.mobilesdk.S0;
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
import p183l7.h;
import p183l7.i;

/* JADX INFO: compiled from: ConversionRequestBody.kt */
/* JADX INFO: loaded from: classes3.dex */
@JsonClass(generateAdapter = BuildConfig.RELEASE)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b0\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001Bß\u0001\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\f\u001a\u00020\u0003\u0012\b\b\u0001\u0010\r\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0001\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0013\u0012\u0016\b\u0001\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0015\u0012\n\b\u0001\u0010\u0016\u001a\u0004\u0018\u00010\n\u0012\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\u0002\u0010\u001aJ\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u000fHÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0013HÆ\u0003J\u0017\u0010:\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0015HÆ\u0003J\u0010\u0010;\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010!J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010=\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0002\u0010\u001cJ\t\u0010>\u001a\u00020\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010C\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010!J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003Jè\u0001\u0010F\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\f\u001a\u00020\u00032\b\b\u0003\u0010\r\u001a\u00020\u00032\b\b\u0003\u0010\u000e\u001a\u00020\u000f2\b\b\u0003\u0010\u0010\u001a\u00020\u00032\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00132\u0016\b\u0003\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00152\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÆ\u0001¢\u0006\u0002\u0010GJ\u0013\u0010H\u001a\u00020\n2\b\u0010I\u001a\u0004\u0018\u00010JHÖ\u0003J\t\u0010K\u001a\u00020\u000fHÖ\u0001J\t\u0010L\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u001f\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\u0016\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010$R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010$R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b\t\u0010!R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010$R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010$R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010$R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010$R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010$R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010$R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010$R\u0019\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0013¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010$¨\u0006M"}, d2 = {"Lio/constructor/data/model/conversion/ConversionRequestBody;", "Ljava/io/Serializable;", "searchTerm", "", "itemID", "variationId", "itemName", "revenue", "conversionType", "isCustomType", "", "displayName", "c", "i", "s", "", Constants.KEY, "ui", "us", "", "analyticsTags", "", "beacon", "section", "_dt", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;)V", "get_dt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAnalyticsTags", "()Ljava/util/Map;", "getBeacon", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getC", "()Ljava/lang/String;", "getConversionType", "getDisplayName", "getI", "getItemID", "getItemName", "getKey", "getRevenue", "getS", "()I", "getSearchTerm", "getSection", "getUi", "getUs", "()Ljava/util/List;", "getVariationId", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;)Lio/constructor/data/model/conversion/ConversionRequestBody;", "equals", "other", "", "hashCode", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class ConversionRequestBody implements Serializable {

    @Nullable
    private final Long _dt;

    @Nullable
    private final Map<String, String> analyticsTags;

    @Nullable
    private final Boolean beacon;

    @NotNull
    private final String c;

    @Nullable
    private final String conversionType;

    @Nullable
    private final String displayName;

    @NotNull
    private final String i;

    @Nullable
    private final Boolean isCustomType;

    @NotNull
    private final String itemID;

    @NotNull
    private final String itemName;

    @NotNull
    private final String key;

    @NotNull
    private final String revenue;
    private final int s;

    @NotNull
    private final String searchTerm;

    @Nullable
    private final String section;

    @Nullable
    private final String ui;

    @NotNull
    private final List<String> us;

    @Nullable
    private final String variationId;

    public ConversionRequestBody(@Json(name = "search_term") @NotNull String searchTerm, @Json(name = "item_id") @NotNull String itemID, @Json(name = "variation_id") @Nullable String str, @Json(name = "item_name") @NotNull String itemName, @Json(name = "revenue") @NotNull String revenue, @Json(name = S0.f24292a) @Nullable String str2, @Json(name = "is_custom_type") @Nullable Boolean bool, @Json(name = "display_name") @Nullable String str3, @Json(name = "c") @NotNull String c10, @Json(name = "i") @NotNull String i10, @Json(name = "s") int i11, @Json(name = Constants.KEY) @NotNull String key, @Json(name = "ui") @Nullable String str4, @Json(name = "us") @NotNull List<String> us, @Json(name = "analytics_tags") @Nullable Map<String, String> map, @Json(name = "beacon") @Nullable Boolean bool2, @Json(name = "section") @Nullable String str5, @Json(name = "_dt") @Nullable Long l9) {
        Intrinsics.checkNotNullParameter(searchTerm, "searchTerm");
        Intrinsics.checkNotNullParameter(itemID, "itemID");
        Intrinsics.checkNotNullParameter(itemName, "itemName");
        Intrinsics.checkNotNullParameter(revenue, "revenue");
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(i10, "i");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(us, "us");
        this.searchTerm = searchTerm;
        this.itemID = itemID;
        this.variationId = str;
        this.itemName = itemName;
        this.revenue = revenue;
        this.conversionType = str2;
        this.isCustomType = bool;
        this.displayName = str3;
        this.c = c10;
        this.i = i10;
        this.s = i11;
        this.key = key;
        this.ui = str4;
        this.us = us;
        this.analyticsTags = map;
        this.beacon = bool2;
        this.section = str5;
        this._dt = l9;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSearchTerm() {
        return this.searchTerm;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getI() {
        return this.i;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getS() {
        return this.s;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getUi() {
        return this.ui;
    }

    @NotNull
    public final List<String> component14() {
        return this.us;
    }

    @Nullable
    public final Map<String, String> component15() {
        return this.analyticsTags;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Boolean getBeacon() {
        return this.beacon;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getSection() {
        return this.section;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Long get_dt() {
        return this._dt;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getItemID() {
        return this.itemID;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVariationId() {
        return this.variationId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getItemName() {
        return this.itemName;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRevenue() {
        return this.revenue;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getConversionType() {
        return this.conversionType;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getIsCustomType() {
        return this.isCustomType;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getC() {
        return this.c;
    }

    @NotNull
    public final ConversionRequestBody copy(@Json(name = "search_term") @NotNull String searchTerm, @Json(name = "item_id") @NotNull String itemID, @Json(name = "variation_id") @Nullable String variationId, @Json(name = "item_name") @NotNull String itemName, @Json(name = "revenue") @NotNull String revenue, @Json(name = S0.f24292a) @Nullable String conversionType, @Json(name = "is_custom_type") @Nullable Boolean isCustomType, @Json(name = "display_name") @Nullable String displayName, @Json(name = "c") @NotNull String c10, @Json(name = "i") @NotNull String i10, @Json(name = "s") int s10, @Json(name = Constants.KEY) @NotNull String key, @Json(name = "ui") @Nullable String ui, @Json(name = "us") @NotNull List<String> us, @Json(name = "analytics_tags") @Nullable Map<String, String> analyticsTags, @Json(name = "beacon") @Nullable Boolean beacon, @Json(name = "section") @Nullable String section, @Json(name = "_dt") @Nullable Long _dt) {
        Intrinsics.checkNotNullParameter(searchTerm, "searchTerm");
        Intrinsics.checkNotNullParameter(itemID, "itemID");
        Intrinsics.checkNotNullParameter(itemName, "itemName");
        Intrinsics.checkNotNullParameter(revenue, "revenue");
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(i10, "i");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(us, "us");
        return new ConversionRequestBody(searchTerm, itemID, variationId, itemName, revenue, conversionType, isCustomType, displayName, c10, i10, s10, key, ui, us, analyticsTags, beacon, section, _dt);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConversionRequestBody)) {
            return false;
        }
        ConversionRequestBody conversionRequestBody = (ConversionRequestBody) other;
        return Intrinsics.a(this.searchTerm, conversionRequestBody.searchTerm) && Intrinsics.a(this.itemID, conversionRequestBody.itemID) && Intrinsics.a(this.variationId, conversionRequestBody.variationId) && Intrinsics.a(this.itemName, conversionRequestBody.itemName) && Intrinsics.a(this.revenue, conversionRequestBody.revenue) && Intrinsics.a(this.conversionType, conversionRequestBody.conversionType) && Intrinsics.a(this.isCustomType, conversionRequestBody.isCustomType) && Intrinsics.a(this.displayName, conversionRequestBody.displayName) && Intrinsics.a(this.c, conversionRequestBody.c) && Intrinsics.a(this.i, conversionRequestBody.i) && this.s == conversionRequestBody.s && Intrinsics.a(this.key, conversionRequestBody.key) && Intrinsics.a(this.ui, conversionRequestBody.ui) && Intrinsics.a(this.us, conversionRequestBody.us) && Intrinsics.a(this.analyticsTags, conversionRequestBody.analyticsTags) && Intrinsics.a(this.beacon, conversionRequestBody.beacon) && Intrinsics.a(this.section, conversionRequestBody.section) && Intrinsics.a(this._dt, conversionRequestBody._dt);
    }

    @Nullable
    public final Map<String, String> getAnalyticsTags() {
        return this.analyticsTags;
    }

    @Nullable
    public final Boolean getBeacon() {
        return this.beacon;
    }

    @NotNull
    public final String getC() {
        return this.c;
    }

    @Nullable
    public final String getConversionType() {
        return this.conversionType;
    }

    @Nullable
    public final String getDisplayName() {
        return this.displayName;
    }

    @NotNull
    public final String getI() {
        return this.i;
    }

    @NotNull
    public final String getItemID() {
        return this.itemID;
    }

    @NotNull
    public final String getItemName() {
        return this.itemName;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    @NotNull
    public final String getRevenue() {
        return this.revenue;
    }

    public final int getS() {
        return this.s;
    }

    @NotNull
    public final String getSearchTerm() {
        return this.searchTerm;
    }

    @Nullable
    public final String getSection() {
        return this.section;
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
    public final String getVariationId() {
        return this.variationId;
    }

    @Nullable
    public final Long get_dt() {
        return this._dt;
    }

    public int hashCode() {
        int iA = i.a(this.searchTerm.hashCode() * 31, 31, this.itemID);
        String str = this.variationId;
        int iA2 = i.a(i.a((iA + (str == null ? 0 : str.hashCode())) * 31, 31, this.itemName), 31, this.revenue);
        String str2 = this.conversionType;
        int iHashCode = (iA2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.isCustomType;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.displayName;
        int iA3 = i.a(h.e(this.s, i.a(i.a((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.c), 31, this.i), 31), 31, this.key);
        String str4 = this.ui;
        int iH = a.h((iA3 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.us);
        Map<String, String> map = this.analyticsTags;
        int iHashCode3 = (iH + (map == null ? 0 : map.hashCode())) * 31;
        Boolean bool2 = this.beacon;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str5 = this.section;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l9 = this._dt;
        return iHashCode5 + (l9 != null ? l9.hashCode() : 0);
    }

    @Nullable
    public final Boolean isCustomType() {
        return this.isCustomType;
    }

    @NotNull
    public String toString() {
        String str = this.searchTerm;
        String str2 = this.itemID;
        String str3 = this.variationId;
        String str4 = this.itemName;
        String str5 = this.revenue;
        String str6 = this.conversionType;
        Boolean bool = this.isCustomType;
        String str7 = this.displayName;
        String str8 = this.c;
        String str9 = this.i;
        int i10 = this.s;
        String str10 = this.key;
        String str11 = this.ui;
        List<String> list = this.us;
        Map<String, String> map = this.analyticsTags;
        Boolean bool2 = this.beacon;
        String str12 = this.section;
        Long l9 = this._dt;
        StringBuilder sbM = l.m("ConversionRequestBody(searchTerm=", str, ", itemID=", str2, ", variationId=");
        a.q(sbM, str3, ", itemName=", str4, ", revenue=");
        a.q(sbM, str5, ", conversionType=", str6, ", isCustomType=");
        sbM.append(bool);
        sbM.append(", displayName=");
        sbM.append(str7);
        sbM.append(", c=");
        a.q(sbM, str8, ", i=", str9, ", s=");
        sbM.append(i10);
        sbM.append(", key=");
        sbM.append(str10);
        sbM.append(", ui=");
        sbM.append(str11);
        sbM.append(", us=");
        sbM.append(list);
        sbM.append(", analyticsTags=");
        sbM.append(map);
        sbM.append(", beacon=");
        sbM.append(bool2);
        sbM.append(", section=");
        sbM.append(str12);
        sbM.append(", _dt=");
        sbM.append(l9);
        sbM.append(")");
        return sbM.toString();
    }
}
