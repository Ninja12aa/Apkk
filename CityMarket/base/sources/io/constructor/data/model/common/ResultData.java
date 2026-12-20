package io.constructor.data.model.common;

import B.l;
import Dc.a;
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

/* JADX INFO: compiled from: ResultData.kt */
/* JADX INFO: loaded from: classes3.dex */
@JsonClass(generateAdapter = BuildConfig.RELEASE)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0001\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0010\b\u0001\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b\u0012\u0018\b\u0001\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\r¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\bHÆ\u0003J\u0019\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\rHÆ\u0003Jw\u0010#\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0003\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b2\u0018\b\u0003\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\rHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R*\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u0006*"}, d2 = {"Lio/constructor/data/model/common/ResultData;", "Ljava/io/Serializable;", "description", "", "id", "url", "imageUrl", "groups", "", "Lio/constructor/data/model/common/ResultGroup;", "facets", "Lio/constructor/data/model/common/ResultFacet;", "metadata", "", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/Map;)V", "getDescription", "()Ljava/lang/String;", "getFacets", "()Ljava/util/List;", "getGroups", "getId", "getImageUrl", "getMetadata", "()Ljava/util/Map;", "setMetadata", "(Ljava/util/Map;)V", "getUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class ResultData implements Serializable {

    @Nullable
    private final String description;

    @Nullable
    private final List<ResultFacet> facets;

    @Nullable
    private final List<ResultGroup> groups;

    @Nullable
    private final String id;

    @Nullable
    private final String imageUrl;

    @Nullable
    private Map<String, ? extends Object> metadata;

    @Nullable
    private final String url;

    public ResultData(@Json(name = "description") @Nullable String str, @Json(name = "id") @Nullable String str2, @Json(name = "url") @Nullable String str3, @Json(name = "image_url") @Nullable String str4, @Json(name = "groups") @Nullable List<ResultGroup> list, @Json(name = "facets") @Nullable List<ResultFacet> list2, @Json(name = "metadata") @Nullable Map<String, ? extends Object> map) {
        this.description = str;
        this.id = str2;
        this.url = str3;
        this.imageUrl = str4;
        this.groups = list;
        this.facets = list2;
        this.metadata = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ResultData copy$default(ResultData resultData, String str, String str2, String str3, String str4, List list, List list2, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = resultData.description;
        }
        if ((i10 & 2) != 0) {
            str2 = resultData.id;
        }
        String str5 = str2;
        if ((i10 & 4) != 0) {
            str3 = resultData.url;
        }
        String str6 = str3;
        if ((i10 & 8) != 0) {
            str4 = resultData.imageUrl;
        }
        String str7 = str4;
        if ((i10 & 16) != 0) {
            list = resultData.groups;
        }
        List list3 = list;
        if ((i10 & 32) != 0) {
            list2 = resultData.facets;
        }
        List list4 = list2;
        if ((i10 & 64) != 0) {
            map = resultData.metadata;
        }
        return resultData.copy(str, str5, str6, str7, list3, list4, map);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @Nullable
    public final List<ResultGroup> component5() {
        return this.groups;
    }

    @Nullable
    public final List<ResultFacet> component6() {
        return this.facets;
    }

    @Nullable
    public final Map<String, Object> component7() {
        return this.metadata;
    }

    @NotNull
    public final ResultData copy(@Json(name = "description") @Nullable String description, @Json(name = "id") @Nullable String id2, @Json(name = "url") @Nullable String url, @Json(name = "image_url") @Nullable String imageUrl, @Json(name = "groups") @Nullable List<ResultGroup> groups, @Json(name = "facets") @Nullable List<ResultFacet> facets, @Json(name = "metadata") @Nullable Map<String, ? extends Object> metadata) {
        return new ResultData(description, id2, url, imageUrl, groups, facets, metadata);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResultData)) {
            return false;
        }
        ResultData resultData = (ResultData) other;
        return Intrinsics.a(this.description, resultData.description) && Intrinsics.a(this.id, resultData.id) && Intrinsics.a(this.url, resultData.url) && Intrinsics.a(this.imageUrl, resultData.imageUrl) && Intrinsics.a(this.groups, resultData.groups) && Intrinsics.a(this.facets, resultData.facets) && Intrinsics.a(this.metadata, resultData.metadata);
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final List<ResultFacet> getFacets() {
        return this.facets;
    }

    @Nullable
    public final List<ResultGroup> getGroups() {
        return this.groups;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @Nullable
    public final Map<String, Object> getMetadata() {
        return this.metadata;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.description;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.id;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.url;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.imageUrl;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<ResultGroup> list = this.groups;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<ResultFacet> list2 = this.facets;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Map<String, ? extends Object> map = this.metadata;
        return iHashCode6 + (map != null ? map.hashCode() : 0);
    }

    public final void setMetadata(@Nullable Map<String, ? extends Object> map) {
        this.metadata = map;
    }

    @NotNull
    public String toString() {
        String str = this.description;
        String str2 = this.id;
        String str3 = this.url;
        String str4 = this.imageUrl;
        List<ResultGroup> list = this.groups;
        List<ResultFacet> list2 = this.facets;
        Map<String, ? extends Object> map = this.metadata;
        StringBuilder sbM = l.m("ResultData(description=", str, ", id=", str2, ", url=");
        a.q(sbM, str3, ", imageUrl=", str4, ", groups=");
        sbM.append(list);
        sbM.append(", facets=");
        sbM.append(list2);
        sbM.append(", metadata=");
        sbM.append(map);
        sbM.append(")");
        return sbM.toString();
    }
}
