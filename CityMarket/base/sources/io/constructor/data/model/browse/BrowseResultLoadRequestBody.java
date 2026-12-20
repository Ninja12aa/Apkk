package io.constructor.data.model.browse;

import B.l;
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

/* JADX INFO: compiled from: BrowseResultLoadRequestBody.kt */
/* JADX INFO: loaded from: classes3.dex */
@JsonClass(generateAdapter = BuildConfig.RELEASE)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b+\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BÁ\u0001\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0001\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\t\u0012\b\b\u0001\u0010\n\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\f\u001a\u00020\u0003\u0012\b\b\u0001\u0010\r\u001a\u00020\t\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0001\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0006\u0012\u0016\b\u0001\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0012\u0012\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0002\u0010\u0018J\t\u00100\u001a\u00020\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0006HÆ\u0003J\u0017\u00103\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0012HÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0002\u0010\u001aJ\t\u00107\u001a\u00020\u0003HÆ\u0003J\u0011\u00108\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\t\u00109\u001a\u00020\tHÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\tHÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003JÊ\u0001\u0010?\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\u0010\b\u0003\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\b\u0003\u0010\b\u001a\u00020\t2\b\b\u0003\u0010\n\u001a\u00020\u00032\b\b\u0003\u0010\u000b\u001a\u00020\u00032\b\b\u0003\u0010\f\u001a\u00020\u00032\b\b\u0003\u0010\r\u001a\u00020\t2\b\b\u0003\u0010\u000e\u001a\u00020\u00032\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00062\u0016\b\u0003\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00122\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÆ\u0001¢\u0006\u0002\u0010@J\u0013\u0010A\u001a\u00020\u00142\b\u0010B\u001a\u0004\u0018\u00010CHÖ\u0003J\t\u0010D\u001a\u00020\tHÖ\u0001J\t\u0010E\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u001f\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\"R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\"R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\r\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\"R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\"R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\"R\u0019\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b/\u0010'¨\u0006F"}, d2 = {"Lio/constructor/data/model/browse/BrowseResultLoadRequestBody;", "Ljava/io/Serializable;", "filterName", "", "filterValue", "items", "", "Lio/constructor/data/model/common/TrackingItem;", "resultCount", "", "url", "c", "i", "s", Constants.KEY, "ui", "us", "analyticsTags", "", "beacon", "", "section", "_dt", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;)V", "get_dt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAnalyticsTags", "()Ljava/util/Map;", "getBeacon", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getC", "()Ljava/lang/String;", "getFilterName", "getFilterValue", "getI", "getItems", "()Ljava/util/List;", "getKey", "getResultCount", "()I", "getS", "getSection", "getUi", "getUrl", "getUs", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;)Lio/constructor/data/model/browse/BrowseResultLoadRequestBody;", "equals", "other", "", "hashCode", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class BrowseResultLoadRequestBody implements Serializable {

    @Nullable
    private final Long _dt;

    @Nullable
    private final Map<String, String> analyticsTags;

    @Nullable
    private final Boolean beacon;

    @NotNull
    private final String c;

    @NotNull
    private final String filterName;

    @NotNull
    private final String filterValue;

    @NotNull
    private final String i;

    @Nullable
    private final List<TrackingItem> items;

    @NotNull
    private final String key;
    private final int resultCount;
    private final int s;

    @Nullable
    private final String section;

    @Nullable
    private final String ui;

    @NotNull
    private final String url;

    @NotNull
    private final List<String> us;

    public BrowseResultLoadRequestBody(@Json(name = "filter_name") @NotNull String filterName, @Json(name = "filter_value") @NotNull String filterValue, @Json(name = "items") @Nullable List<TrackingItem> list, @Json(name = "result_count") int i10, @Json(name = "url") @NotNull String url, @Json(name = "c") @NotNull String c10, @Json(name = "i") @NotNull String i11, @Json(name = "s") int i12, @Json(name = Constants.KEY) @NotNull String key, @Json(name = "ui") @Nullable String str, @Json(name = "us") @NotNull List<String> us, @Json(name = "analytics_tags") @Nullable Map<String, String> map, @Json(name = "beacon") @Nullable Boolean bool, @Json(name = "section") @Nullable String str2, @Json(name = "_dt") @Nullable Long l9) {
        Intrinsics.checkNotNullParameter(filterName, "filterName");
        Intrinsics.checkNotNullParameter(filterValue, "filterValue");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(i11, "i");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(us, "us");
        this.filterName = filterName;
        this.filterValue = filterValue;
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
    public final String getFilterName() {
        return this.filterName;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getUi() {
        return this.ui;
    }

    @NotNull
    public final List<String> component11() {
        return this.us;
    }

    @Nullable
    public final Map<String, String> component12() {
        return this.analyticsTags;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Boolean getBeacon() {
        return this.beacon;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getSection() {
        return this.section;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Long get_dt() {
        return this._dt;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFilterValue() {
        return this.filterValue;
    }

    @Nullable
    public final List<TrackingItem> component3() {
        return this.items;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getResultCount() {
        return this.resultCount;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getC() {
        return this.c;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getI() {
        return this.i;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getS() {
        return this.s;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    @NotNull
    public final BrowseResultLoadRequestBody copy(@Json(name = "filter_name") @NotNull String filterName, @Json(name = "filter_value") @NotNull String filterValue, @Json(name = "items") @Nullable List<TrackingItem> items, @Json(name = "result_count") int resultCount, @Json(name = "url") @NotNull String url, @Json(name = "c") @NotNull String c10, @Json(name = "i") @NotNull String i10, @Json(name = "s") int s10, @Json(name = Constants.KEY) @NotNull String key, @Json(name = "ui") @Nullable String ui, @Json(name = "us") @NotNull List<String> us, @Json(name = "analytics_tags") @Nullable Map<String, String> analyticsTags, @Json(name = "beacon") @Nullable Boolean beacon, @Json(name = "section") @Nullable String section, @Json(name = "_dt") @Nullable Long _dt) {
        Intrinsics.checkNotNullParameter(filterName, "filterName");
        Intrinsics.checkNotNullParameter(filterValue, "filterValue");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(i10, "i");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(us, "us");
        return new BrowseResultLoadRequestBody(filterName, filterValue, items, resultCount, url, c10, i10, s10, key, ui, us, analyticsTags, beacon, section, _dt);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BrowseResultLoadRequestBody)) {
            return false;
        }
        BrowseResultLoadRequestBody browseResultLoadRequestBody = (BrowseResultLoadRequestBody) other;
        return Intrinsics.a(this.filterName, browseResultLoadRequestBody.filterName) && Intrinsics.a(this.filterValue, browseResultLoadRequestBody.filterValue) && Intrinsics.a(this.items, browseResultLoadRequestBody.items) && this.resultCount == browseResultLoadRequestBody.resultCount && Intrinsics.a(this.url, browseResultLoadRequestBody.url) && Intrinsics.a(this.c, browseResultLoadRequestBody.c) && Intrinsics.a(this.i, browseResultLoadRequestBody.i) && this.s == browseResultLoadRequestBody.s && Intrinsics.a(this.key, browseResultLoadRequestBody.key) && Intrinsics.a(this.ui, browseResultLoadRequestBody.ui) && Intrinsics.a(this.us, browseResultLoadRequestBody.us) && Intrinsics.a(this.analyticsTags, browseResultLoadRequestBody.analyticsTags) && Intrinsics.a(this.beacon, browseResultLoadRequestBody.beacon) && Intrinsics.a(this.section, browseResultLoadRequestBody.section) && Intrinsics.a(this._dt, browseResultLoadRequestBody._dt);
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
    public final String getFilterName() {
        return this.filterName;
    }

    @NotNull
    public final String getFilterValue() {
        return this.filterValue;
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
        int iA = i.a(this.filterName.hashCode() * 31, 31, this.filterValue);
        List<TrackingItem> list = this.items;
        int iA2 = i.a(h.e(this.s, i.a(i.a(i.a(h.e(this.resultCount, (iA + (list == null ? 0 : list.hashCode())) * 31, 31), 31, this.url), 31, this.c), 31, this.i), 31), 31, this.key);
        String str = this.ui;
        int iH = a.h((iA2 + (str == null ? 0 : str.hashCode())) * 31, 31, this.us);
        Map<String, String> map = this.analyticsTags;
        int iHashCode = (iH + (map == null ? 0 : map.hashCode())) * 31;
        Boolean bool = this.beacon;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.section;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l9 = this._dt;
        return iHashCode3 + (l9 != null ? l9.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.filterName;
        String str2 = this.filterValue;
        List<TrackingItem> list = this.items;
        int i10 = this.resultCount;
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
        StringBuilder sbM = l.m("BrowseResultLoadRequestBody(filterName=", str, ", filterValue=", str2, ", items=");
        sbM.append(list);
        sbM.append(", resultCount=");
        sbM.append(i10);
        sbM.append(", url=");
        a.q(sbM, str3, ", c=", str4, ", i=");
        sbM.append(str5);
        sbM.append(", s=");
        sbM.append(i11);
        sbM.append(", key=");
        a.q(sbM, str6, ", ui=", str7, ", us=");
        sbM.append(list2);
        sbM.append(", analyticsTags=");
        sbM.append(map);
        sbM.append(", beacon=");
        sbM.append(bool);
        sbM.append(", section=");
        sbM.append(str8);
        sbM.append(", _dt=");
        sbM.append(l9);
        sbM.append(")");
        return sbM.toString();
    }
}
