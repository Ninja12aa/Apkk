package io.constructor.data.model.browse;

import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import io.constructor.data.model.common.FilterFacet;
import io.constructor.data.model.common.FilterGroup;
import io.constructor.data.model.common.FilterSortOption;
import io.constructor.data.model.common.RefinedContent;
import io.constructor.data.model.common.Result;
import io.constructor.data.model.common.ResultSources;
import io.flutter.BuildConfig;
import java.io.Serializable;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.h;

/* JADX INFO: compiled from: BrowseResponseInner.kt */
/* JADX INFO: loaded from: classes3.dex */
@JsonClass(generateAdapter = BuildConfig.RELEASE)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0001\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0001\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\u0010\b\u0001\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005\u0012\u0010\b\u0003\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005\u0012\b\b\u0001\u0010\r\u001a\u00020\u000e\u0012\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u0010\b\u0001\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0005¢\u0006\u0002\u0010\u0013J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005HÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u000eHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u0011\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0005HÆ\u0003J\u0085\u0001\u0010(\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0003\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\u0010\b\u0003\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00052\u0010\b\u0003\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00052\b\b\u0003\u0010\r\u001a\u00020\u000e2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0010\b\u0003\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0005HÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\t\u0010-\u001a\u00020\u000eHÖ\u0001J\t\u0010.\u001a\u00020/HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0019\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017¨\u00060"}, d2 = {"Lio/constructor/data/model/browse/BrowseResponseInner;", "Ljava/io/Serializable;", "collection", "Lio/constructor/data/model/browse/Collection;", "facets", "", "Lio/constructor/data/model/common/FilterFacet;", "groups", "Lio/constructor/data/model/common/FilterGroup;", "results", "Lio/constructor/data/model/common/Result;", "filterSortOptions", "Lio/constructor/data/model/common/FilterSortOption;", "resultCount", "", "resultSources", "Lio/constructor/data/model/common/ResultSources;", "refinedContent", "Lio/constructor/data/model/common/RefinedContent;", "(Lio/constructor/data/model/browse/Collection;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILio/constructor/data/model/common/ResultSources;Ljava/util/List;)V", "getCollection", "()Lio/constructor/data/model/browse/Collection;", "getFacets", "()Ljava/util/List;", "getFilterSortOptions", "getGroups", "getRefinedContent", "getResultCount", "()I", "getResultSources", "()Lio/constructor/data/model/common/ResultSources;", "getResults", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "toString", "", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class BrowseResponseInner implements Serializable {

    @Nullable
    private final Collection collection;

    @Nullable
    private final List<FilterFacet> facets;

    @Nullable
    private final List<FilterSortOption> filterSortOptions;

    @Nullable
    private final List<FilterGroup> groups;

    @Nullable
    private final List<RefinedContent> refinedContent;
    private final int resultCount;

    @Nullable
    private final ResultSources resultSources;

    @Nullable
    private final List<Result> results;

    public BrowseResponseInner(@Json(name = "collection") @Nullable Collection collection, @Json(name = "facets") @Nullable List<FilterFacet> list, @Json(name = "groups") @Nullable List<FilterGroup> list2, @Json(name = "results") @Nullable List<Result> list3, @Json(name = "sort_options") @Nullable List<FilterSortOption> list4, @Json(name = "total_num_results") int i10, @Json(name = "result_sources") @Nullable ResultSources resultSources, @Json(name = "refined_content") @Nullable List<RefinedContent> list5) {
        this.collection = collection;
        this.facets = list;
        this.groups = list2;
        this.results = list3;
        this.filterSortOptions = list4;
        this.resultCount = i10;
        this.resultSources = resultSources;
        this.refinedContent = list5;
    }

    public /* synthetic */ BrowseResponseInner(Collection collection, List list, List list2, List list3, List list4, int i10, ResultSources resultSources, List list5, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(collection, list, list2, list3, (i11 & 16) != 0 ? null : list4, i10, resultSources, list5);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Collection getCollection() {
        return this.collection;
    }

    @Nullable
    public final List<FilterFacet> component2() {
        return this.facets;
    }

    @Nullable
    public final List<FilterGroup> component3() {
        return this.groups;
    }

    @Nullable
    public final List<Result> component4() {
        return this.results;
    }

    @Nullable
    public final List<FilterSortOption> component5() {
        return this.filterSortOptions;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getResultCount() {
        return this.resultCount;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ResultSources getResultSources() {
        return this.resultSources;
    }

    @Nullable
    public final List<RefinedContent> component8() {
        return this.refinedContent;
    }

    @NotNull
    public final BrowseResponseInner copy(@Json(name = "collection") @Nullable Collection collection, @Json(name = "facets") @Nullable List<FilterFacet> facets, @Json(name = "groups") @Nullable List<FilterGroup> groups, @Json(name = "results") @Nullable List<Result> results, @Json(name = "sort_options") @Nullable List<FilterSortOption> filterSortOptions, @Json(name = "total_num_results") int resultCount, @Json(name = "result_sources") @Nullable ResultSources resultSources, @Json(name = "refined_content") @Nullable List<RefinedContent> refinedContent) {
        return new BrowseResponseInner(collection, facets, groups, results, filterSortOptions, resultCount, resultSources, refinedContent);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BrowseResponseInner)) {
            return false;
        }
        BrowseResponseInner browseResponseInner = (BrowseResponseInner) other;
        return Intrinsics.a(this.collection, browseResponseInner.collection) && Intrinsics.a(this.facets, browseResponseInner.facets) && Intrinsics.a(this.groups, browseResponseInner.groups) && Intrinsics.a(this.results, browseResponseInner.results) && Intrinsics.a(this.filterSortOptions, browseResponseInner.filterSortOptions) && this.resultCount == browseResponseInner.resultCount && Intrinsics.a(this.resultSources, browseResponseInner.resultSources) && Intrinsics.a(this.refinedContent, browseResponseInner.refinedContent);
    }

    @Nullable
    public final Collection getCollection() {
        return this.collection;
    }

    @Nullable
    public final List<FilterFacet> getFacets() {
        return this.facets;
    }

    @Nullable
    public final List<FilterSortOption> getFilterSortOptions() {
        return this.filterSortOptions;
    }

    @Nullable
    public final List<FilterGroup> getGroups() {
        return this.groups;
    }

    @Nullable
    public final List<RefinedContent> getRefinedContent() {
        return this.refinedContent;
    }

    public final int getResultCount() {
        return this.resultCount;
    }

    @Nullable
    public final ResultSources getResultSources() {
        return this.resultSources;
    }

    @Nullable
    public final List<Result> getResults() {
        return this.results;
    }

    public int hashCode() {
        Collection collection = this.collection;
        int iHashCode = (collection == null ? 0 : collection.hashCode()) * 31;
        List<FilterFacet> list = this.facets;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<FilterGroup> list2 = this.groups;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Result> list3 = this.results;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<FilterSortOption> list4 = this.filterSortOptions;
        int iE = h.e(this.resultCount, (iHashCode4 + (list4 == null ? 0 : list4.hashCode())) * 31, 31);
        ResultSources resultSources = this.resultSources;
        int iHashCode5 = (iE + (resultSources == null ? 0 : resultSources.hashCode())) * 31;
        List<RefinedContent> list5 = this.refinedContent;
        return iHashCode5 + (list5 != null ? list5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BrowseResponseInner(collection=" + this.collection + ", facets=" + this.facets + ", groups=" + this.groups + ", results=" + this.results + ", filterSortOptions=" + this.filterSortOptions + ", resultCount=" + this.resultCount + ", resultSources=" + this.resultSources + ", refinedContent=" + this.refinedContent + ")";
    }
}
