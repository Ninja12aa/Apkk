package io.constructor.data.model.recommendations;

import Dc.a;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import io.constructor.data.model.common.TrackingItem;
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

/* JADX INFO: compiled from: RecommendationResultViewRequestBody.kt */
/* JADX INFO: loaded from: classes3.dex */
@JsonClass(generateAdapter = BuildConfig.RELEASE)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b4\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001Bí\u0001\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0001\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\f\u001a\u00020\u0003\u0012\b\b\u0001\u0010\r\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u000f\u001a\u00020\b\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0001\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005\u0012\u0016\b\u0001\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0014\u0012\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\u0010\b\u0001\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0002\u0010\u001bJ\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\bHÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005HÆ\u0003J\u0017\u0010=\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0014HÆ\u0003J\u0010\u0010>\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010@\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0011\u0010A\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u0011\u0010B\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u0010C\u001a\u00020\bHÆ\u0003J\u0010\u0010D\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010.J\u0010\u0010E\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010.J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003Jö\u0001\u0010J\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0003\u0010\u0007\u001a\u00020\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\f\u001a\u00020\u00032\b\b\u0003\u0010\r\u001a\u00020\u00032\b\b\u0003\u0010\u000e\u001a\u00020\u00032\b\b\u0003\u0010\u000f\u001a\u00020\b2\b\b\u0003\u0010\u0010\u001a\u00020\u00032\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00052\u0016\b\u0003\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00142\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0010\b\u0003\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010KJ\u0013\u0010L\u001a\u00020\u00162\b\u0010M\u001a\u0004\u0018\u00010NHÖ\u0003J\t\u0010O\u001a\u00020\bHÖ\u0001J\t\u0010P\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u001f\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010%R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010%R\u0015\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010/\u001a\u0004\b-\u0010.R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010%R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010/\u001a\u0004\b1\u0010.R\u0011\u0010\u000f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b2\u0010+R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010%R\u0019\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b4\u0010(R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010%R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010%R\u0019\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b7\u0010(¨\u0006Q"}, d2 = {"Lio/constructor/data/model/recommendations/RecommendationResultViewRequestBody;", "Ljava/io/Serializable;", "podId", "", "items", "", "Lio/constructor/data/model/common/TrackingItem;", "numResultsViewed", "", "resultPage", "resultCount", "resultId", "url", "c", "i", "s", Constants.KEY, "ui", "us", "analyticsTags", "", "beacon", "", "section", "_dt", "", "seedItemIds", "(Ljava/lang/String;Ljava/util/List;ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;)V", "get_dt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAnalyticsTags", "()Ljava/util/Map;", "getBeacon", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getC", "()Ljava/lang/String;", "getI", "getItems", "()Ljava/util/List;", "getKey", "getNumResultsViewed", "()I", "getPodId", "getResultCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getResultId", "getResultPage", "getS", "getSection", "getSeedItemIds", "getUi", "getUrl", "getUs", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/util/List;ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;)Lio/constructor/data/model/recommendations/RecommendationResultViewRequestBody;", "equals", "other", "", "hashCode", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class RecommendationResultViewRequestBody implements Serializable {

    @Nullable
    private final Long _dt;

    @Nullable
    private final Map<String, String> analyticsTags;

    @Nullable
    private final Boolean beacon;

    @NotNull
    private final String c;

    @NotNull
    private final String i;

    @Nullable
    private final List<TrackingItem> items;

    @NotNull
    private final String key;
    private final int numResultsViewed;

    @NotNull
    private final String podId;

    @Nullable
    private final Integer resultCount;

    @Nullable
    private final String resultId;

    @Nullable
    private final Integer resultPage;
    private final int s;

    @Nullable
    private final String section;

    @Nullable
    private final List<String> seedItemIds;

    @Nullable
    private final String ui;

    @NotNull
    private final String url;

    @NotNull
    private final List<String> us;

    public RecommendationResultViewRequestBody(@Json(name = "pod_id") @NotNull String podId, @Json(name = "items") @Nullable List<TrackingItem> list, @Json(name = "num_results_viewed") int i10, @Json(name = "result_page") @Nullable Integer num, @Json(name = "result_count") @Nullable Integer num2, @Json(name = "result_id") @Nullable String str, @Json(name = "url") @NotNull String url, @Json(name = "c") @NotNull String c10, @Json(name = "i") @NotNull String i11, @Json(name = "s") int i12, @Json(name = Constants.KEY) @NotNull String key, @Json(name = "ui") @Nullable String str2, @Json(name = "us") @NotNull List<String> us, @Json(name = "analytics_tags") @Nullable Map<String, String> map, @Json(name = "beacon") @Nullable Boolean bool, @Json(name = "section") @Nullable String str3, @Json(name = "_dt") @Nullable Long l9, @Json(name = "seed_item_ids") @Nullable List<String> list2) {
        Intrinsics.checkNotNullParameter(podId, "podId");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(i11, "i");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(us, "us");
        this.podId = podId;
        this.items = list;
        this.numResultsViewed = i10;
        this.resultPage = num;
        this.resultCount = num2;
        this.resultId = str;
        this.url = url;
        this.c = c10;
        this.i = i11;
        this.s = i12;
        this.key = key;
        this.ui = str2;
        this.us = us;
        this.analyticsTags = map;
        this.beacon = bool;
        this.section = str3;
        this._dt = l9;
        this.seedItemIds = list2;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPodId() {
        return this.podId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getS() {
        return this.s;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getUi() {
        return this.ui;
    }

    @NotNull
    public final List<String> component13() {
        return this.us;
    }

    @Nullable
    public final Map<String, String> component14() {
        return this.analyticsTags;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Boolean getBeacon() {
        return this.beacon;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getSection() {
        return this.section;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Long get_dt() {
        return this._dt;
    }

    @Nullable
    public final List<String> component18() {
        return this.seedItemIds;
    }

    @Nullable
    public final List<TrackingItem> component2() {
        return this.items;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getNumResultsViewed() {
        return this.numResultsViewed;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getResultPage() {
        return this.resultPage;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getResultCount() {
        return this.resultCount;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getResultId() {
        return this.resultId;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getC() {
        return this.c;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getI() {
        return this.i;
    }

    @NotNull
    public final RecommendationResultViewRequestBody copy(@Json(name = "pod_id") @NotNull String podId, @Json(name = "items") @Nullable List<TrackingItem> items, @Json(name = "num_results_viewed") int numResultsViewed, @Json(name = "result_page") @Nullable Integer resultPage, @Json(name = "result_count") @Nullable Integer resultCount, @Json(name = "result_id") @Nullable String resultId, @Json(name = "url") @NotNull String url, @Json(name = "c") @NotNull String c10, @Json(name = "i") @NotNull String i10, @Json(name = "s") int s10, @Json(name = Constants.KEY) @NotNull String key, @Json(name = "ui") @Nullable String ui, @Json(name = "us") @NotNull List<String> us, @Json(name = "analytics_tags") @Nullable Map<String, String> analyticsTags, @Json(name = "beacon") @Nullable Boolean beacon, @Json(name = "section") @Nullable String section, @Json(name = "_dt") @Nullable Long _dt, @Json(name = "seed_item_ids") @Nullable List<String> seedItemIds) {
        Intrinsics.checkNotNullParameter(podId, "podId");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(i10, "i");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(us, "us");
        return new RecommendationResultViewRequestBody(podId, items, numResultsViewed, resultPage, resultCount, resultId, url, c10, i10, s10, key, ui, us, analyticsTags, beacon, section, _dt, seedItemIds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommendationResultViewRequestBody)) {
            return false;
        }
        RecommendationResultViewRequestBody recommendationResultViewRequestBody = (RecommendationResultViewRequestBody) other;
        return Intrinsics.a(this.podId, recommendationResultViewRequestBody.podId) && Intrinsics.a(this.items, recommendationResultViewRequestBody.items) && this.numResultsViewed == recommendationResultViewRequestBody.numResultsViewed && Intrinsics.a(this.resultPage, recommendationResultViewRequestBody.resultPage) && Intrinsics.a(this.resultCount, recommendationResultViewRequestBody.resultCount) && Intrinsics.a(this.resultId, recommendationResultViewRequestBody.resultId) && Intrinsics.a(this.url, recommendationResultViewRequestBody.url) && Intrinsics.a(this.c, recommendationResultViewRequestBody.c) && Intrinsics.a(this.i, recommendationResultViewRequestBody.i) && this.s == recommendationResultViewRequestBody.s && Intrinsics.a(this.key, recommendationResultViewRequestBody.key) && Intrinsics.a(this.ui, recommendationResultViewRequestBody.ui) && Intrinsics.a(this.us, recommendationResultViewRequestBody.us) && Intrinsics.a(this.analyticsTags, recommendationResultViewRequestBody.analyticsTags) && Intrinsics.a(this.beacon, recommendationResultViewRequestBody.beacon) && Intrinsics.a(this.section, recommendationResultViewRequestBody.section) && Intrinsics.a(this._dt, recommendationResultViewRequestBody._dt) && Intrinsics.a(this.seedItemIds, recommendationResultViewRequestBody.seedItemIds);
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

    @NotNull
    public final String getI() {
        return this.i;
    }

    @Nullable
    public final List<TrackingItem> getItems() {
        return this.items;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    public final int getNumResultsViewed() {
        return this.numResultsViewed;
    }

    @NotNull
    public final String getPodId() {
        return this.podId;
    }

    @Nullable
    public final Integer getResultCount() {
        return this.resultCount;
    }

    @Nullable
    public final String getResultId() {
        return this.resultId;
    }

    @Nullable
    public final Integer getResultPage() {
        return this.resultPage;
    }

    public final int getS() {
        return this.s;
    }

    @Nullable
    public final String getSection() {
        return this.section;
    }

    @Nullable
    public final List<String> getSeedItemIds() {
        return this.seedItemIds;
    }

    @Nullable
    public final String getUi() {
        return this.ui;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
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
        int iHashCode = this.podId.hashCode() * 31;
        List<TrackingItem> list = this.items;
        int iE = h.e(this.numResultsViewed, (iHashCode + (list == null ? 0 : list.hashCode())) * 31, 31);
        Integer num = this.resultPage;
        int iHashCode2 = (iE + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.resultCount;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.resultId;
        int iA = i.a(h.e(this.s, i.a(i.a(i.a((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31, 31, this.url), 31, this.c), 31, this.i), 31), 31, this.key);
        String str2 = this.ui;
        int iH = a.h((iA + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.us);
        Map<String, String> map = this.analyticsTags;
        int iHashCode4 = (iH + (map == null ? 0 : map.hashCode())) * 31;
        Boolean bool = this.beacon;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.section;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l9 = this._dt;
        int iHashCode7 = (iHashCode6 + (l9 == null ? 0 : l9.hashCode())) * 31;
        List<String> list2 = this.seedItemIds;
        return iHashCode7 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.podId;
        List<TrackingItem> list = this.items;
        int i10 = this.numResultsViewed;
        Integer num = this.resultPage;
        Integer num2 = this.resultCount;
        String str2 = this.resultId;
        String str3 = this.url;
        String str4 = this.c;
        String str5 = this.i;
        int i11 = this.s;
        String str6 = this.key;
        String str7 = this.ui;
        List<String> list2 = this.us;
        Map<String, String> map = this.analyticsTags;
        Boolean bool = this.beacon;
        String str8 = this.section;
        Long l9 = this._dt;
        List<String> list3 = this.seedItemIds;
        StringBuilder sb2 = new StringBuilder("RecommendationResultViewRequestBody(podId=");
        sb2.append(str);
        sb2.append(", items=");
        sb2.append(list);
        sb2.append(", numResultsViewed=");
        sb2.append(i10);
        sb2.append(", resultPage=");
        sb2.append(num);
        sb2.append(", resultCount=");
        sb2.append(num2);
        sb2.append(", resultId=");
        sb2.append(str2);
        sb2.append(", url=");
        a.q(sb2, str3, ", c=", str4, ", i=");
        sb2.append(str5);
        sb2.append(", s=");
        sb2.append(i11);
        sb2.append(", key=");
        a.q(sb2, str6, ", ui=", str7, ", us=");
        sb2.append(list2);
        sb2.append(", analyticsTags=");
        sb2.append(map);
        sb2.append(", beacon=");
        sb2.append(bool);
        sb2.append(", section=");
        sb2.append(str8);
        sb2.append(", _dt=");
        sb2.append(l9);
        sb2.append(", seedItemIds=");
        sb2.append(list3);
        sb2.append(")");
        return sb2.toString();
    }
}
