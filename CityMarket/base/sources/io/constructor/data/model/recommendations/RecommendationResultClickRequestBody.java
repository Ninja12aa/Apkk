package io.constructor.data.model.recommendations;

import B.l;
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
import p183l7.h;
import p183l7.i;

/* JADX INFO: compiled from: RecommendationResultClickRequestBody.kt */
/* JADX INFO: loaded from: classes3.dex */
@JsonClass(generateAdapter = BuildConfig.RELEASE)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b8\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001Bÿ\u0001\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\t\u0012\b\b\u0001\u0010\r\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u000f\u001a\u00020\t\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0001\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0013\u0012\u0016\b\u0001\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0015\u0012\n\b\u0001\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0001\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\u0010\b\u0001\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013¢\u0006\u0002\u0010\u001cJ\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\tHÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010A\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0013HÆ\u0003J\u0017\u0010B\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0015HÆ\u0003J\u0010\u0010C\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0002\u0010#J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010E\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0002\u0010\u001eJ\t\u0010F\u001a\u00020\u0003HÆ\u0003J\u0011\u0010G\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010K\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010L\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010M\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010N\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010+J\u0088\u0002\u0010O\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\t2\b\b\u0003\u0010\r\u001a\u00020\u00032\b\b\u0003\u0010\u000e\u001a\u00020\u00032\b\b\u0003\u0010\u000f\u001a\u00020\t2\b\b\u0003\u0010\u0010\u001a\u00020\u00032\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00132\u0016\b\u0003\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00152\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0010\b\u0003\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013HÆ\u0001¢\u0006\u0002\u0010PJ\u0013\u0010Q\u001a\u00020\u00172\b\u0010R\u001a\u0004\u0018\u00010SHÖ\u0003J\t\u0010T\u001a\u00020\tHÖ\u0001J\t\u0010U\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u001f\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010&R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010&R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010,\u001a\u0004\b*\u0010+R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010&R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010,\u001a\u0004\b.\u0010+R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010&R\u0015\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010,\u001a\u0004\b0\u0010+R\u0015\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010,\u001a\u0004\b1\u0010+R\u0011\u0010\u000f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010&R\u0019\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010&R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010&R\u0019\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0013¢\u0006\b\n\u0000\u001a\u0004\b9\u00106R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010&¨\u0006V"}, d2 = {"Lio/constructor/data/model/recommendations/RecommendationResultClickRequestBody;", "Ljava/io/Serializable;", "podId", "", "strategyId", "itemId", "variationId", "resultId", "numResultsPerPage", "", "resultPage", "resultCount", "resultPositionOnPage", "c", "i", "s", Constants.KEY, "ui", "us", "", "analyticsTags", "", "beacon", "", "section", "_dt", "", "seedItemIds", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;)V", "get_dt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAnalyticsTags", "()Ljava/util/Map;", "getBeacon", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getC", "()Ljava/lang/String;", "getI", "getItemId", "getKey", "getNumResultsPerPage", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPodId", "getResultCount", "getResultId", "getResultPage", "getResultPositionOnPage", "getS", "()I", "getSection", "getSeedItemIds", "()Ljava/util/List;", "getStrategyId", "getUi", "getUs", "getVariationId", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;)Lio/constructor/data/model/recommendations/RecommendationResultClickRequestBody;", "equals", "other", "", "hashCode", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class RecommendationResultClickRequestBody implements Serializable {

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

    @NotNull
    private final String itemId;

    @NotNull
    private final String key;

    @Nullable
    private final Integer numResultsPerPage;

    @NotNull
    private final String podId;

    @Nullable
    private final Integer resultCount;

    @Nullable
    private final String resultId;

    @Nullable
    private final Integer resultPage;

    @Nullable
    private final Integer resultPositionOnPage;
    private final int s;

    @Nullable
    private final String section;

    @Nullable
    private final List<String> seedItemIds;

    @NotNull
    private final String strategyId;

    @Nullable
    private final String ui;

    @NotNull
    private final List<String> us;

    @Nullable
    private final String variationId;

    public RecommendationResultClickRequestBody(@Json(name = "pod_id") @NotNull String podId, @Json(name = "strategy_id") @NotNull String strategyId, @Json(name = "item_id") @NotNull String itemId, @Json(name = "variation_id") @Nullable String str, @Json(name = "result_id") @Nullable String str2, @Json(name = "num_results_per_page") @Nullable Integer num, @Json(name = "result_page") @Nullable Integer num2, @Json(name = "result_count") @Nullable Integer num3, @Json(name = "result_position_on_page") @Nullable Integer num4, @Json(name = "c") @NotNull String c10, @Json(name = "i") @NotNull String i10, @Json(name = "s") int i11, @Json(name = Constants.KEY) @NotNull String key, @Json(name = "ui") @Nullable String str3, @Json(name = "us") @NotNull List<String> us, @Json(name = "analytics_tags") @Nullable Map<String, String> map, @Json(name = "beacon") @Nullable Boolean bool, @Json(name = "section") @Nullable String str4, @Json(name = "_dt") @Nullable Long l9, @Json(name = "seed_item_ids") @Nullable List<String> list) {
        Intrinsics.checkNotNullParameter(podId, "podId");
        Intrinsics.checkNotNullParameter(strategyId, "strategyId");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(i10, "i");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(us, "us");
        this.podId = podId;
        this.strategyId = strategyId;
        this.itemId = itemId;
        this.variationId = str;
        this.resultId = str2;
        this.numResultsPerPage = num;
        this.resultPage = num2;
        this.resultCount = num3;
        this.resultPositionOnPage = num4;
        this.c = c10;
        this.i = i10;
        this.s = i11;
        this.key = key;
        this.ui = str3;
        this.us = us;
        this.analyticsTags = map;
        this.beacon = bool;
        this.section = str4;
        this._dt = l9;
        this.seedItemIds = list;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPodId() {
        return this.podId;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getC() {
        return this.c;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getI() {
        return this.i;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getS() {
        return this.s;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getUi() {
        return this.ui;
    }

    @NotNull
    public final List<String> component15() {
        return this.us;
    }

    @Nullable
    public final Map<String, String> component16() {
        return this.analyticsTags;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Boolean getBeacon() {
        return this.beacon;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getSection() {
        return this.section;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Long get_dt() {
        return this._dt;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStrategyId() {
        return this.strategyId;
    }

    @Nullable
    public final List<String> component20() {
        return this.seedItemIds;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVariationId() {
        return this.variationId;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getResultId() {
        return this.resultId;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getNumResultsPerPage() {
        return this.numResultsPerPage;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getResultPage() {
        return this.resultPage;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getResultCount() {
        return this.resultCount;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getResultPositionOnPage() {
        return this.resultPositionOnPage;
    }

    @NotNull
    public final RecommendationResultClickRequestBody copy(@Json(name = "pod_id") @NotNull String podId, @Json(name = "strategy_id") @NotNull String strategyId, @Json(name = "item_id") @NotNull String itemId, @Json(name = "variation_id") @Nullable String variationId, @Json(name = "result_id") @Nullable String resultId, @Json(name = "num_results_per_page") @Nullable Integer numResultsPerPage, @Json(name = "result_page") @Nullable Integer resultPage, @Json(name = "result_count") @Nullable Integer resultCount, @Json(name = "result_position_on_page") @Nullable Integer resultPositionOnPage, @Json(name = "c") @NotNull String c10, @Json(name = "i") @NotNull String i10, @Json(name = "s") int s10, @Json(name = Constants.KEY) @NotNull String key, @Json(name = "ui") @Nullable String ui, @Json(name = "us") @NotNull List<String> us, @Json(name = "analytics_tags") @Nullable Map<String, String> analyticsTags, @Json(name = "beacon") @Nullable Boolean beacon, @Json(name = "section") @Nullable String section, @Json(name = "_dt") @Nullable Long _dt, @Json(name = "seed_item_ids") @Nullable List<String> seedItemIds) {
        Intrinsics.checkNotNullParameter(podId, "podId");
        Intrinsics.checkNotNullParameter(strategyId, "strategyId");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(i10, "i");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(us, "us");
        return new RecommendationResultClickRequestBody(podId, strategyId, itemId, variationId, resultId, numResultsPerPage, resultPage, resultCount, resultPositionOnPage, c10, i10, s10, key, ui, us, analyticsTags, beacon, section, _dt, seedItemIds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommendationResultClickRequestBody)) {
            return false;
        }
        RecommendationResultClickRequestBody recommendationResultClickRequestBody = (RecommendationResultClickRequestBody) other;
        return Intrinsics.a(this.podId, recommendationResultClickRequestBody.podId) && Intrinsics.a(this.strategyId, recommendationResultClickRequestBody.strategyId) && Intrinsics.a(this.itemId, recommendationResultClickRequestBody.itemId) && Intrinsics.a(this.variationId, recommendationResultClickRequestBody.variationId) && Intrinsics.a(this.resultId, recommendationResultClickRequestBody.resultId) && Intrinsics.a(this.numResultsPerPage, recommendationResultClickRequestBody.numResultsPerPage) && Intrinsics.a(this.resultPage, recommendationResultClickRequestBody.resultPage) && Intrinsics.a(this.resultCount, recommendationResultClickRequestBody.resultCount) && Intrinsics.a(this.resultPositionOnPage, recommendationResultClickRequestBody.resultPositionOnPage) && Intrinsics.a(this.c, recommendationResultClickRequestBody.c) && Intrinsics.a(this.i, recommendationResultClickRequestBody.i) && this.s == recommendationResultClickRequestBody.s && Intrinsics.a(this.key, recommendationResultClickRequestBody.key) && Intrinsics.a(this.ui, recommendationResultClickRequestBody.ui) && Intrinsics.a(this.us, recommendationResultClickRequestBody.us) && Intrinsics.a(this.analyticsTags, recommendationResultClickRequestBody.analyticsTags) && Intrinsics.a(this.beacon, recommendationResultClickRequestBody.beacon) && Intrinsics.a(this.section, recommendationResultClickRequestBody.section) && Intrinsics.a(this._dt, recommendationResultClickRequestBody._dt) && Intrinsics.a(this.seedItemIds, recommendationResultClickRequestBody.seedItemIds);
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

    @NotNull
    public final String getItemId() {
        return this.itemId;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    @Nullable
    public final Integer getNumResultsPerPage() {
        return this.numResultsPerPage;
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

    @Nullable
    public final Integer getResultPositionOnPage() {
        return this.resultPositionOnPage;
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

    @NotNull
    public final String getStrategyId() {
        return this.strategyId;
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
        int iA = i.a(i.a(this.podId.hashCode() * 31, 31, this.strategyId), 31, this.itemId);
        String str = this.variationId;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.resultId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.numResultsPerPage;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.resultPage;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.resultCount;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.resultPositionOnPage;
        int iA2 = i.a(h.e(this.s, i.a(i.a((iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31, 31, this.c), 31, this.i), 31), 31, this.key);
        String str3 = this.ui;
        int iH = a.h((iA2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.us);
        Map<String, String> map = this.analyticsTags;
        int iHashCode6 = (iH + (map == null ? 0 : map.hashCode())) * 31;
        Boolean bool = this.beacon;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.section;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l9 = this._dt;
        int iHashCode9 = (iHashCode8 + (l9 == null ? 0 : l9.hashCode())) * 31;
        List<String> list = this.seedItemIds;
        return iHashCode9 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.podId;
        String str2 = this.strategyId;
        String str3 = this.itemId;
        String str4 = this.variationId;
        String str5 = this.resultId;
        Integer num = this.numResultsPerPage;
        Integer num2 = this.resultPage;
        Integer num3 = this.resultCount;
        Integer num4 = this.resultPositionOnPage;
        String str6 = this.c;
        String str7 = this.i;
        int i10 = this.s;
        String str8 = this.key;
        String str9 = this.ui;
        List<String> list = this.us;
        Map<String, String> map = this.analyticsTags;
        Boolean bool = this.beacon;
        String str10 = this.section;
        Long l9 = this._dt;
        List<String> list2 = this.seedItemIds;
        StringBuilder sbM = l.m("RecommendationResultClickRequestBody(podId=", str, ", strategyId=", str2, ", itemId=");
        a.q(sbM, str3, ", variationId=", str4, ", resultId=");
        sbM.append(str5);
        sbM.append(", numResultsPerPage=");
        sbM.append(num);
        sbM.append(", resultPage=");
        sbM.append(num2);
        sbM.append(", resultCount=");
        sbM.append(num3);
        sbM.append(", resultPositionOnPage=");
        sbM.append(num4);
        sbM.append(", c=");
        sbM.append(str6);
        sbM.append(", i=");
        sbM.append(str7);
        sbM.append(", s=");
        sbM.append(i10);
        sbM.append(", key=");
        a.q(sbM, str8, ", ui=", str9, ", us=");
        sbM.append(list);
        sbM.append(", analyticsTags=");
        sbM.append(map);
        sbM.append(", beacon=");
        sbM.append(bool);
        sbM.append(", section=");
        sbM.append(str10);
        sbM.append(", _dt=");
        sbM.append(l9);
        sbM.append(", seedItemIds=");
        sbM.append(list2);
        sbM.append(")");
        return sbM.toString();
    }
}
