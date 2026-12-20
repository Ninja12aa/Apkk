package io.constructor.data.model.common;

import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import io.flutter.BuildConfig;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: Result.kt */
/* JADX INFO: loaded from: classes3.dex */
@JsonClass(generateAdapter = BuildConfig.RELEASE)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001By\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0001\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0001\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0005\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0001\u0010\f\u001a\u00020\u0006\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0016\b\u0001\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\u0010¢\u0006\u0002\u0010\u0011J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u0014J\u0017\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\u0010HÆ\u0003J\u0082\u0001\u0010)\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0003\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00052\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0003\u0010\f\u001a\u00020\u00062\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0016\b\u0003\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\u0010HÆ\u0001¢\u0006\u0002\u0010*J\u0013\u0010+\u001a\u00020\u000e2\b\u0010,\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\r\u0010\u0014R\u001f\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00060"}, d2 = {"Lio/constructor/data/model/common/Result;", "Ljava/io/Serializable;", "data", "Lio/constructor/data/model/common/ResultData;", "matchedTerms", "", "", "variations", "variationsMap", "", "strategy", "Lio/constructor/data/model/common/RecommendationStrategy;", "value", "isSlotted", "", "labels", "", "(Lio/constructor/data/model/common/ResultData;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Lio/constructor/data/model/common/RecommendationStrategy;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/Map;)V", "getData", "()Lio/constructor/data/model/common/ResultData;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getLabels", "()Ljava/util/Map;", "getMatchedTerms", "()Ljava/util/List;", "getStrategy", "()Lio/constructor/data/model/common/RecommendationStrategy;", "getValue", "()Ljava/lang/String;", "getVariations", "getVariationsMap", "()Ljava/lang/Object;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Lio/constructor/data/model/common/ResultData;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Lio/constructor/data/model/common/RecommendationStrategy;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/Map;)Lio/constructor/data/model/common/Result;", "equals", "other", "hashCode", "", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class Result implements Serializable {

    @NotNull
    private final ResultData data;

    @Nullable
    private final Boolean isSlotted;

    @Nullable
    private final Map<String, Object> labels;

    @Nullable
    private final List<String> matchedTerms;

    @Nullable
    private final RecommendationStrategy strategy;

    @NotNull
    private final String value;

    @Nullable
    private final List<Result> variations;

    @Nullable
    private final Object variationsMap;

    public Result(@Json(name = "data") @NotNull ResultData data, @Json(name = "matched_terms") @Nullable List<String> list, @Json(name = "variations") @Nullable List<Result> list2, @Json(name = "variations_map") @Nullable Object obj, @Json(name = "strategy") @Nullable RecommendationStrategy recommendationStrategy, @Json(name = "value") @NotNull String value, @Json(name = "is_slotted") @Nullable Boolean bool, @Json(name = "labels") @Nullable Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(value, "value");
        this.data = data;
        this.matchedTerms = list;
        this.variations = list2;
        this.variationsMap = obj;
        this.strategy = recommendationStrategy;
        this.value = value;
        this.isSlotted = bool;
        this.labels = map;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ResultData getData() {
        return this.data;
    }

    @Nullable
    public final List<String> component2() {
        return this.matchedTerms;
    }

    @Nullable
    public final List<Result> component3() {
        return this.variations;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Object getVariationsMap() {
        return this.variationsMap;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final RecommendationStrategy getStrategy() {
        return this.strategy;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getIsSlotted() {
        return this.isSlotted;
    }

    @Nullable
    public final Map<String, Object> component8() {
        return this.labels;
    }

    @NotNull
    public final Result copy(@Json(name = "data") @NotNull ResultData data, @Json(name = "matched_terms") @Nullable List<String> matchedTerms, @Json(name = "variations") @Nullable List<Result> variations, @Json(name = "variations_map") @Nullable Object variationsMap, @Json(name = "strategy") @Nullable RecommendationStrategy strategy, @Json(name = "value") @NotNull String value, @Json(name = "is_slotted") @Nullable Boolean isSlotted, @Json(name = "labels") @Nullable Map<String, ? extends Object> labels) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(value, "value");
        return new Result(data, matchedTerms, variations, variationsMap, strategy, value, isSlotted, labels);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Result)) {
            return false;
        }
        Result result = (Result) other;
        return Intrinsics.a(this.data, result.data) && Intrinsics.a(this.matchedTerms, result.matchedTerms) && Intrinsics.a(this.variations, result.variations) && Intrinsics.a(this.variationsMap, result.variationsMap) && Intrinsics.a(this.strategy, result.strategy) && Intrinsics.a(this.value, result.value) && Intrinsics.a(this.isSlotted, result.isSlotted) && Intrinsics.a(this.labels, result.labels);
    }

    @NotNull
    public final ResultData getData() {
        return this.data;
    }

    @Nullable
    public final Map<String, Object> getLabels() {
        return this.labels;
    }

    @Nullable
    public final List<String> getMatchedTerms() {
        return this.matchedTerms;
    }

    @Nullable
    public final RecommendationStrategy getStrategy() {
        return this.strategy;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    @Nullable
    public final List<Result> getVariations() {
        return this.variations;
    }

    @Nullable
    public final Object getVariationsMap() {
        return this.variationsMap;
    }

    public int hashCode() {
        int iHashCode = this.data.hashCode() * 31;
        List<String> list = this.matchedTerms;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<Result> list2 = this.variations;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Object obj = this.variationsMap;
        int iHashCode4 = (iHashCode3 + (obj == null ? 0 : obj.hashCode())) * 31;
        RecommendationStrategy recommendationStrategy = this.strategy;
        int iA = i.a((iHashCode4 + (recommendationStrategy == null ? 0 : recommendationStrategy.hashCode())) * 31, 31, this.value);
        Boolean bool = this.isSlotted;
        int iHashCode5 = (iA + (bool == null ? 0 : bool.hashCode())) * 31;
        Map<String, Object> map = this.labels;
        return iHashCode5 + (map != null ? map.hashCode() : 0);
    }

    @Nullable
    public final Boolean isSlotted() {
        return this.isSlotted;
    }

    @NotNull
    public String toString() {
        return "Result(data=" + this.data + ", matchedTerms=" + this.matchedTerms + ", variations=" + this.variations + ", variationsMap=" + this.variationsMap + ", strategy=" + this.strategy + ", value=" + this.value + ", isSlotted=" + this.isSlotted + ", labels=" + this.labels + ")";
    }
}
