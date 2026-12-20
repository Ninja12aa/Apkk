package io.constructor.data.model.search;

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

/* JADX INFO: compiled from: SearchResultLoadRequest.kt */
/* JADX INFO: loaded from: classes3.dex */
@JsonClass(generateAdapter = BuildConfig.RELEASE)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b)\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B·\u0001\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0001\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\b\b\u0001\u0010\t\u001a\u00020\u0003\u0012\b\b\u0001\u0010\n\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\f\u001a\u00020\b\u0012\b\b\u0001\u0010\r\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0001\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005\u0012\u0016\b\u0001\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011\u0012\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0002\u0010\u0017J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\u0011\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005HÆ\u0003J\u0017\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011HÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0011\u00104\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u00105\u001a\u00020\bHÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\bHÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÀ\u0001\u0010<\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0003\u0010\u0007\u001a\u00020\b2\b\b\u0003\u0010\t\u001a\u00020\u00032\b\b\u0003\u0010\n\u001a\u00020\u00032\b\b\u0003\u0010\u000b\u001a\u00020\u00032\b\b\u0003\u0010\f\u001a\u00020\b2\b\b\u0003\u0010\r\u001a\u00020\u00032\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00052\u0016\b\u0003\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00112\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÆ\u0001¢\u0006\u0002\u0010=J\u0013\u0010>\u001a\u00020\u00132\b\u0010?\u001a\u0004\u0018\u00010@HÖ\u0003J\t\u0010A\u001a\u00020\bHÖ\u0001J\t\u0010B\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u001f\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010!R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010!R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010!R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010!R\u0019\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010$¨\u0006C"}, d2 = {"Lio/constructor/data/model/search/SearchResultLoadRequestBody;", "Ljava/io/Serializable;", "searchTerm", "", "items", "", "Lio/constructor/data/model/common/TrackingItem;", "resultCount", "", "url", "c", "i", "s", Constants.KEY, "ui", "us", "analyticsTags", "", "beacon", "", "section", "_dt", "", "(Ljava/lang/String;Ljava/util/List;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;)V", "get_dt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAnalyticsTags", "()Ljava/util/Map;", "getBeacon", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getC", "()Ljava/lang/String;", "getI", "getItems", "()Ljava/util/List;", "getKey", "getResultCount", "()I", "getS", "getSearchTerm", "getSection", "getUi", "getUrl", "getUs", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/util/List;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;)Lio/constructor/data/model/search/SearchResultLoadRequestBody;", "equals", "other", "", "hashCode", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class SearchResultLoadRequestBody implements Serializable {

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
    private final int resultCount;
    private final int s;

    @NotNull
    private final String searchTerm;

    @Nullable
    private final String section;

    @Nullable
    private final String ui;

    @NotNull
    private final String url;

    @NotNull
    private final List<String> us;

    public SearchResultLoadRequestBody(@Json(name = "search_term") @NotNull String searchTerm, @Json(name = "items") @Nullable List<TrackingItem> list, @Json(name = "result_count") int i10, @Json(name = "url") @NotNull String url, @Json(name = "c") @NotNull String c10, @Json(name = "i") @NotNull String i11, @Json(name = "s") int i12, @Json(name = Constants.KEY) @NotNull String key, @Json(name = "ui") @Nullable String str, @Json(name = "us") @NotNull List<String> us, @Json(name = "analytics_tags") @Nullable Map<String, String> map, @Json(name = "beacon") @Nullable Boolean bool, @Json(name = "section") @Nullable String str2, @Json(name = "_dt") @Nullable Long l9) {
        Intrinsics.checkNotNullParameter(searchTerm, "searchTerm");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(i11, "i");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(us, "us");
        this.searchTerm = searchTerm;
        this.items = list;
        this.resultCount = i10;
        this.url = url;
        this.c = c10;
        this.i = i11;
        this.s = i12;
        this.key = key;
        this.ui = str;
        this.us = us;
        this.analyticsTags = map;
        this.beacon = bool;
        this.section = str2;
        this._dt = l9;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSearchTerm() {
        return this.searchTerm;
    }

    @NotNull
    public final List<String> component10() {
        return this.us;
    }

    @Nullable
    public final Map<String, String> component11() {
        return this.analyticsTags;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Boolean getBeacon() {
        return this.beacon;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getSection() {
        return this.section;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Long get_dt() {
        return this._dt;
    }

    @Nullable
    public final List<TrackingItem> component2() {
        return this.items;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getResultCount() {
        return this.resultCount;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getC() {
        return this.c;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getI() {
        return this.i;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getS() {
        return this.s;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getUi() {
        return this.ui;
    }

    @NotNull
    public final SearchResultLoadRequestBody copy(@Json(name = "search_term") @NotNull String searchTerm, @Json(name = "items") @Nullable List<TrackingItem> items, @Json(name = "result_count") int resultCount, @Json(name = "url") @NotNull String url, @Json(name = "c") @NotNull String c10, @Json(name = "i") @NotNull String i10, @Json(name = "s") int s10, @Json(name = Constants.KEY) @NotNull String key, @Json(name = "ui") @Nullable String ui, @Json(name = "us") @NotNull List<String> us, @Json(name = "analytics_tags") @Nullable Map<String, String> analyticsTags, @Json(name = "beacon") @Nullable Boolean beacon, @Json(name = "section") @Nullable String section, @Json(name = "_dt") @Nullable Long _dt) {
        Intrinsics.checkNotNullParameter(searchTerm, "searchTerm");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(i10, "i");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(us, "us");
        return new SearchResultLoadRequestBody(searchTerm, items, resultCount, url, c10, i10, s10, key, ui, us, analyticsTags, beacon, section, _dt);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchResultLoadRequestBody)) {
            return false;
        }
        SearchResultLoadRequestBody searchResultLoadRequestBody = (SearchResultLoadRequestBody) other;
        return Intrinsics.a(this.searchTerm, searchResultLoadRequestBody.searchTerm) && Intrinsics.a(this.items, searchResultLoadRequestBody.items) && this.resultCount == searchResultLoadRequestBody.resultCount && Intrinsics.a(this.url, searchResultLoadRequestBody.url) && Intrinsics.a(this.c, searchResultLoadRequestBody.c) && Intrinsics.a(this.i, searchResultLoadRequestBody.i) && this.s == searchResultLoadRequestBody.s && Intrinsics.a(this.key, searchResultLoadRequestBody.key) && Intrinsics.a(this.ui, searchResultLoadRequestBody.ui) && Intrinsics.a(this.us, searchResultLoadRequestBody.us) && Intrinsics.a(this.analyticsTags, searchResultLoadRequestBody.analyticsTags) && Intrinsics.a(this.beacon, searchResultLoadRequestBody.beacon) && Intrinsics.a(this.section, searchResultLoadRequestBody.section) && Intrinsics.a(this._dt, searchResultLoadRequestBody._dt);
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

    public final int getResultCount() {
        return this.resultCount;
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
        int iHashCode = this.searchTerm.hashCode() * 31;
        List<TrackingItem> list = this.items;
        int iA = i.a(h.e(this.s, i.a(i.a(i.a(h.e(this.resultCount, (iHashCode + (list == null ? 0 : list.hashCode())) * 31, 31), 31, this.url), 31, this.c), 31, this.i), 31), 31, this.key);
        String str = this.ui;
        int iH = a.h((iA + (str == null ? 0 : str.hashCode())) * 31, 31, this.us);
        Map<String, String> map = this.analyticsTags;
        int iHashCode2 = (iH + (map == null ? 0 : map.hashCode())) * 31;
        Boolean bool = this.beacon;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.section;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l9 = this._dt;
        return iHashCode4 + (l9 != null ? l9.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.searchTerm;
        List<TrackingItem> list = this.items;
        int i10 = this.resultCount;
        String str2 = this.url;
        String str3 = this.c;
        String str4 = this.i;
        int i11 = this.s;
        String str5 = this.key;
        String str6 = this.ui;
        List<String> list2 = this.us;
        Map<String, String> map = this.analyticsTags;
        Boolean bool = this.beacon;
        String str7 = this.section;
        Long l9 = this._dt;
        StringBuilder sb2 = new StringBuilder("SearchResultLoadRequestBody(searchTerm=");
        sb2.append(str);
        sb2.append(", items=");
        sb2.append(list);
        sb2.append(", resultCount=");
        sb2.append(i10);
        sb2.append(", url=");
        sb2.append(str2);
        sb2.append(", c=");
        a.q(sb2, str3, ", i=", str4, ", s=");
        sb2.append(i11);
        sb2.append(", key=");
        sb2.append(str5);
        sb2.append(", ui=");
        sb2.append(str6);
        sb2.append(", us=");
        sb2.append(list2);
        sb2.append(", analyticsTags=");
        sb2.append(map);
        sb2.append(", beacon=");
        sb2.append(bool);
        sb2.append(", section=");
        sb2.append(str7);
        sb2.append(", _dt=");
        sb2.append(l9);
        sb2.append(")");
        return sb2.toString();
    }
}
