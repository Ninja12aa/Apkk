package io.constructor.data.model.browse;

import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import io.constructor.data.model.common.FilterFacet;
import io.flutter.BuildConfig;
import java.io.Serializable;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BrowseFacetsResponseInner.kt */
/* JADX INFO: loaded from: classes3.dex */
@JsonClass(generateAdapter = BuildConfig.RELEASE)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0010\b\u0001\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\u0010\b\u0003\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lio/constructor/data/model/browse/BrowseFacetsResponseInner;", "Ljava/io/Serializable;", "facets", "", "Lio/constructor/data/model/common/FilterFacet;", "resultCount", "", "(Ljava/util/List;I)V", "getFacets", "()Ljava/util/List;", "getResultCount", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class BrowseFacetsResponseInner implements Serializable {

    @Nullable
    private final List<FilterFacet> facets;
    private final int resultCount;

    public BrowseFacetsResponseInner(@Json(name = "facets") @Nullable List<FilterFacet> list, @Json(name = "total_num_results") int i10) {
        this.facets = list;
        this.resultCount = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BrowseFacetsResponseInner copy$default(BrowseFacetsResponseInner browseFacetsResponseInner, List list, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = browseFacetsResponseInner.facets;
        }
        if ((i11 & 2) != 0) {
            i10 = browseFacetsResponseInner.resultCount;
        }
        return browseFacetsResponseInner.copy(list, i10);
    }

    @Nullable
    public final List<FilterFacet> component1() {
        return this.facets;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getResultCount() {
        return this.resultCount;
    }

    @NotNull
    public final BrowseFacetsResponseInner copy(@Json(name = "facets") @Nullable List<FilterFacet> facets, @Json(name = "total_num_results") int resultCount) {
        return new BrowseFacetsResponseInner(facets, resultCount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BrowseFacetsResponseInner)) {
            return false;
        }
        BrowseFacetsResponseInner browseFacetsResponseInner = (BrowseFacetsResponseInner) other;
        return Intrinsics.a(this.facets, browseFacetsResponseInner.facets) && this.resultCount == browseFacetsResponseInner.resultCount;
    }

    @Nullable
    public final List<FilterFacet> getFacets() {
        return this.facets;
    }

    public final int getResultCount() {
        return this.resultCount;
    }

    public int hashCode() {
        List<FilterFacet> list = this.facets;
        return Integer.hashCode(this.resultCount) + ((list == null ? 0 : list.hashCode()) * 31);
    }

    @NotNull
    public String toString() {
        return "BrowseFacetsResponseInner(facets=" + this.facets + ", resultCount=" + this.resultCount + ")";
    }
}
