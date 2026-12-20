package io.constructor.data.model.autocomplete;

import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import io.constructor.data.model.common.Result;
import io.flutter.BuildConfig;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p246p8.a;

/* JADX INFO: compiled from: AutocompleteResponse.kt */
/* JADX INFO: loaded from: classes3.dex */
@JsonClass(generateAdapter = BuildConfig.RELEASE)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bk\u0012\u001c\b\u0001\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0018\b\u0001\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0003\u0012\u0016\b\u0001\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\rJ\u001d\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0019\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003Jq\u0010\u001c\u001a\u00020\u00002\u001c\b\u0003\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0018\b\u0003\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u00032\u0016\b\u0003\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010 \u001a\u00020\u000bHÖ\u0001J\t\u0010!\u001a\u00020\u0004HÖ\u0001R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R!\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR%\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u001f\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013¨\u0006\""}, d2 = {"Lio/constructor/data/model/autocomplete/AutocompleteResponse;", "Ljava/io/Serializable;", "sections", "", "", "", "Lio/constructor/data/model/common/Result;", "resultId", "request", "", "totalNumResultsPerSection", "", "rawData", "(Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;)V", "getRawData", "()Ljava/lang/String;", "setRawData", "(Ljava/lang/String;)V", "getRequest", "()Ljava/util/Map;", "getResultId", "getSections", "getTotalNumResultsPerSection", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class AutocompleteResponse implements Serializable {

    @Nullable
    private String rawData;

    @Nullable
    private final Map<String, Object> request;

    @Nullable
    private final String resultId;

    @Nullable
    private final Map<String, List<Result>> sections;

    @Nullable
    private final Map<String, Integer> totalNumResultsPerSection;

    /* JADX WARN: Multi-variable type inference failed */
    public AutocompleteResponse(@Json(name = "sections") @Nullable Map<String, ? extends List<Result>> map, @Json(name = "result_id") @Nullable String str, @Json(name = "request") @Nullable Map<String, ? extends Object> map2, @Json(name = "total_num_results_per_section") @Nullable Map<String, Integer> map3, @Nullable String str2) {
        this.sections = map;
        this.resultId = str;
        this.request = map2;
        this.totalNumResultsPerSection = map3;
        this.rawData = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AutocompleteResponse copy$default(AutocompleteResponse autocompleteResponse, Map map, String str, Map map2, Map map3, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            map = autocompleteResponse.sections;
        }
        if ((i10 & 2) != 0) {
            str = autocompleteResponse.resultId;
        }
        String str3 = str;
        if ((i10 & 4) != 0) {
            map2 = autocompleteResponse.request;
        }
        Map map4 = map2;
        if ((i10 & 8) != 0) {
            map3 = autocompleteResponse.totalNumResultsPerSection;
        }
        Map map5 = map3;
        if ((i10 & 16) != 0) {
            str2 = autocompleteResponse.rawData;
        }
        return autocompleteResponse.copy(map, str3, map4, map5, str2);
    }

    @Nullable
    public final Map<String, List<Result>> component1() {
        return this.sections;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getResultId() {
        return this.resultId;
    }

    @Nullable
    public final Map<String, Object> component3() {
        return this.request;
    }

    @Nullable
    public final Map<String, Integer> component4() {
        return this.totalNumResultsPerSection;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRawData() {
        return this.rawData;
    }

    @NotNull
    public final AutocompleteResponse copy(@Json(name = "sections") @Nullable Map<String, ? extends List<Result>> sections, @Json(name = "result_id") @Nullable String resultId, @Json(name = "request") @Nullable Map<String, ? extends Object> request, @Json(name = "total_num_results_per_section") @Nullable Map<String, Integer> totalNumResultsPerSection, @Nullable String rawData) {
        return new AutocompleteResponse(sections, resultId, request, totalNumResultsPerSection, rawData);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AutocompleteResponse)) {
            return false;
        }
        AutocompleteResponse autocompleteResponse = (AutocompleteResponse) other;
        return Intrinsics.a(this.sections, autocompleteResponse.sections) && Intrinsics.a(this.resultId, autocompleteResponse.resultId) && Intrinsics.a(this.request, autocompleteResponse.request) && Intrinsics.a(this.totalNumResultsPerSection, autocompleteResponse.totalNumResultsPerSection) && Intrinsics.a(this.rawData, autocompleteResponse.rawData);
    }

    @Nullable
    public final String getRawData() {
        return this.rawData;
    }

    @Nullable
    public final Map<String, Object> getRequest() {
        return this.request;
    }

    @Nullable
    public final String getResultId() {
        return this.resultId;
    }

    @Nullable
    public final Map<String, List<Result>> getSections() {
        return this.sections;
    }

    @Nullable
    public final Map<String, Integer> getTotalNumResultsPerSection() {
        return this.totalNumResultsPerSection;
    }

    public int hashCode() {
        Map<String, List<Result>> map = this.sections;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        String str = this.resultId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, Object> map2 = this.request;
        int iHashCode3 = (iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, Integer> map3 = this.totalNumResultsPerSection;
        int iHashCode4 = (iHashCode3 + (map3 == null ? 0 : map3.hashCode())) * 31;
        String str2 = this.rawData;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setRawData(@Nullable String str) {
        this.rawData = str;
    }

    @NotNull
    public String toString() {
        Map<String, List<Result>> map = this.sections;
        String str = this.resultId;
        Map<String, Object> map2 = this.request;
        Map<String, Integer> map3 = this.totalNumResultsPerSection;
        String str2 = this.rawData;
        StringBuilder sb2 = new StringBuilder("AutocompleteResponse(sections=");
        sb2.append(map);
        sb2.append(", resultId=");
        sb2.append(str);
        sb2.append(", request=");
        sb2.append(map2);
        sb2.append(", totalNumResultsPerSection=");
        sb2.append(map3);
        sb2.append(", rawData=");
        return a.h(str2, ")", sb2);
    }
}
