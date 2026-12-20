package io.constructor.data.model.tracking;

import Dc.a;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import io.constructor.data.model.common.ResultsImpressionItem;
import io.flutter.BuildConfig;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.h;
import p183l7.i;

/* JADX INFO: compiled from: ResultsImpressionViewRequestBody.kt */
/* JADX INFO: loaded from: classes3.dex */
@JsonClass(generateAdapter = BuildConfig.RELEASE)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b&\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u00ad\u0001\u0012\u000e\b\u0001\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0016\b\u0001\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n\u0012\b\b\u0003\u0010\u000b\u001a\u00020\f\u0012\b\b\u0001\u0010\r\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0006\u0012\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0001\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003\u0012\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0002\u0010\u0016J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0006HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003HÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u00100\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0017\u00103\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\nHÆ\u0003J\t\u00104\u001a\u00020\fHÆ\u0003J\t\u00105\u001a\u00020\u0006HÆ\u0003J\t\u00106\u001a\u00020\u0006HÆ\u0003J\t\u00107\u001a\u00020\u0010HÆ\u0003J¶\u0001\u00108\u001a\u00020\u00002\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00062\u0016\b\u0003\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n2\b\b\u0003\u0010\u000b\u001a\u00020\f2\b\b\u0003\u0010\r\u001a\u00020\u00062\b\b\u0003\u0010\u000e\u001a\u00020\u00062\b\b\u0003\u0010\u000f\u001a\u00020\u00102\b\b\u0003\u0010\u0011\u001a\u00020\u00062\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0010\b\u0003\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00032\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÆ\u0001¢\u0006\u0002\u00109J\u0013\u0010:\u001a\u00020\f2\b\u0010;\u001a\u0004\u0018\u00010<HÖ\u0003J\t\u0010=\u001a\u00020\u0010HÖ\u0001J\t\u0010>\u001a\u00020\u0006HÖ\u0001R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u001f\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0011\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001fR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001fR\u0019\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010$¨\u0006?"}, d2 = {"Lio/constructor/data/model/tracking/ResultsImpressionViewRequestBody;", "Ljava/io/Serializable;", "items", "", "Lio/constructor/data/model/common/ResultsImpressionItem;", "searchTerm", "", "filterName", "filterValue", "analyticsTags", "", "beacon", "", "c", "i", "s", "", Constants.KEY, "ui", "us", "_dt", "", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;ZLjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Long;)V", "get_dt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAnalyticsTags", "()Ljava/util/Map;", "getBeacon", "()Z", "getC", "()Ljava/lang/String;", "getFilterName", "getFilterValue", "getI", "getItems", "()Ljava/util/List;", "getKey", "getS", "()I", "getSearchTerm", "getUi", "getUs", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;ZLjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Long;)Lio/constructor/data/model/tracking/ResultsImpressionViewRequestBody;", "equals", "other", "", "hashCode", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class ResultsImpressionViewRequestBody implements Serializable {

    @Nullable
    private final Long _dt;

    @Nullable
    private final Map<String, String> analyticsTags;
    private final boolean beacon;

    @NotNull
    private final String c;

    @Nullable
    private final String filterName;

    @Nullable
    private final String filterValue;

    @NotNull
    private final String i;

    @NotNull
    private final List<ResultsImpressionItem> items;

    @NotNull
    private final String key;
    private final int s;

    @Nullable
    private final String searchTerm;

    @Nullable
    private final String ui;

    @NotNull
    private final List<String> us;

    public ResultsImpressionViewRequestBody(@Json(name = "items") @NotNull List<ResultsImpressionItem> items, @Json(name = "search_term") @Nullable String str, @Json(name = "filter_name") @Nullable String str2, @Json(name = "filter_value") @Nullable String str3, @Json(name = "analytics_tags") @Nullable Map<String, String> map, @Json(name = "beacon") boolean z10, @Json(name = "c") @NotNull String c10, @Json(name = "i") @NotNull String i10, @Json(name = "s") int i11, @Json(name = Constants.KEY) @NotNull String key, @Json(name = "ui") @Nullable String str4, @Json(name = "us") @NotNull List<String> us, @Json(name = "_dt") @Nullable Long l9) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(i10, "i");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(us, "us");
        this.items = items;
        this.searchTerm = str;
        this.filterName = str2;
        this.filterValue = str3;
        this.analyticsTags = map;
        this.beacon = z10;
        this.c = c10;
        this.i = i10;
        this.s = i11;
        this.key = key;
        this.ui = str4;
        this.us = us;
        this._dt = l9;
    }

    public /* synthetic */ ResultsImpressionViewRequestBody(List list, String str, String str2, String str3, Map map, boolean z10, String str4, String str5, int i10, String str6, String str7, List list2, Long l9, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, str, str2, str3, map, (i11 & 32) != 0 ? true : z10, str4, str5, i10, str6, str7, list2, l9);
    }

    @NotNull
    public final List<ResultsImpressionItem> component1() {
        return this.items;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getUi() {
        return this.ui;
    }

    @NotNull
    public final List<String> component12() {
        return this.us;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Long get_dt() {
        return this._dt;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSearchTerm() {
        return this.searchTerm;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFilterName() {
        return this.filterName;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFilterValue() {
        return this.filterValue;
    }

    @Nullable
    public final Map<String, String> component5() {
        return this.analyticsTags;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getBeacon() {
        return this.beacon;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getC() {
        return this.c;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getI() {
        return this.i;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getS() {
        return this.s;
    }

    @NotNull
    public final ResultsImpressionViewRequestBody copy(@Json(name = "items") @NotNull List<ResultsImpressionItem> items, @Json(name = "search_term") @Nullable String searchTerm, @Json(name = "filter_name") @Nullable String filterName, @Json(name = "filter_value") @Nullable String filterValue, @Json(name = "analytics_tags") @Nullable Map<String, String> analyticsTags, @Json(name = "beacon") boolean beacon, @Json(name = "c") @NotNull String c10, @Json(name = "i") @NotNull String i10, @Json(name = "s") int s10, @Json(name = Constants.KEY) @NotNull String key, @Json(name = "ui") @Nullable String ui, @Json(name = "us") @NotNull List<String> us, @Json(name = "_dt") @Nullable Long _dt) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(i10, "i");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(us, "us");
        return new ResultsImpressionViewRequestBody(items, searchTerm, filterName, filterValue, analyticsTags, beacon, c10, i10, s10, key, ui, us, _dt);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResultsImpressionViewRequestBody)) {
            return false;
        }
        ResultsImpressionViewRequestBody resultsImpressionViewRequestBody = (ResultsImpressionViewRequestBody) other;
        return Intrinsics.a(this.items, resultsImpressionViewRequestBody.items) && Intrinsics.a(this.searchTerm, resultsImpressionViewRequestBody.searchTerm) && Intrinsics.a(this.filterName, resultsImpressionViewRequestBody.filterName) && Intrinsics.a(this.filterValue, resultsImpressionViewRequestBody.filterValue) && Intrinsics.a(this.analyticsTags, resultsImpressionViewRequestBody.analyticsTags) && this.beacon == resultsImpressionViewRequestBody.beacon && Intrinsics.a(this.c, resultsImpressionViewRequestBody.c) && Intrinsics.a(this.i, resultsImpressionViewRequestBody.i) && this.s == resultsImpressionViewRequestBody.s && Intrinsics.a(this.key, resultsImpressionViewRequestBody.key) && Intrinsics.a(this.ui, resultsImpressionViewRequestBody.ui) && Intrinsics.a(this.us, resultsImpressionViewRequestBody.us) && Intrinsics.a(this._dt, resultsImpressionViewRequestBody._dt);
    }

    @Nullable
    public final Map<String, String> getAnalyticsTags() {
        return this.analyticsTags;
    }

    public final boolean getBeacon() {
        return this.beacon;
    }

    @NotNull
    public final String getC() {
        return this.c;
    }

    @Nullable
    public final String getFilterName() {
        return this.filterName;
    }

    @Nullable
    public final String getFilterValue() {
        return this.filterValue;
    }

    @NotNull
    public final String getI() {
        return this.i;
    }

    @NotNull
    public final List<ResultsImpressionItem> getItems() {
        return this.items;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    public final int getS() {
        return this.s;
    }

    @Nullable
    public final String getSearchTerm() {
        return this.searchTerm;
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
    public final Long get_dt() {
        return this._dt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /* JADX WARN: Type inference failed for: r2v13, types: [int] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v28 */
    public int hashCode() {
        int iHashCode = this.items.hashCode() * 31;
        String str = this.searchTerm;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.filterName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.filterValue;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Map<String, String> map = this.analyticsTags;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        boolean z10 = this.beacon;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        int iA = i.a(h.e(this.s, i.a(i.a((iHashCode5 + r10) * 31, 31, this.c), 31, this.i), 31), 31, this.key);
        String str4 = this.ui;
        int iH = a.h((iA + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.us);
        Long l9 = this._dt;
        return iH + (l9 != null ? l9.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        List<ResultsImpressionItem> list = this.items;
        String str = this.searchTerm;
        String str2 = this.filterName;
        String str3 = this.filterValue;
        Map<String, String> map = this.analyticsTags;
        boolean z10 = this.beacon;
        String str4 = this.c;
        String str5 = this.i;
        int i10 = this.s;
        String str6 = this.key;
        String str7 = this.ui;
        List<String> list2 = this.us;
        Long l9 = this._dt;
        StringBuilder sb2 = new StringBuilder("ResultsImpressionViewRequestBody(items=");
        sb2.append(list);
        sb2.append(", searchTerm=");
        sb2.append(str);
        sb2.append(", filterName=");
        a.q(sb2, str2, ", filterValue=", str3, ", analyticsTags=");
        sb2.append(map);
        sb2.append(", beacon=");
        sb2.append(z10);
        sb2.append(", c=");
        a.q(sb2, str4, ", i=", str5, ", s=");
        sb2.append(i10);
        sb2.append(", key=");
        sb2.append(str6);
        sb2.append(", ui=");
        sb2.append(str7);
        sb2.append(", us=");
        sb2.append(list2);
        sb2.append(", _dt=");
        sb2.append(l9);
        sb2.append(")");
        return sb2.toString();
    }
}
