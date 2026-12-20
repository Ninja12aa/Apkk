package io.constructor.data.model.common;

import B.l;
import com.medallia.digital.mobilesdk.S0;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import io.flutter.BuildConfig;
import io.flutter.plugins.firebase.analytics.Constants;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: FilterFacet.kt */
/* JADX INFO: loaded from: classes3.dex */
@JsonClass(generateAdapter = BuildConfig.RELEASE)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b \n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0016\b\u0001\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0001\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u0018\b\u0001\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006¢\u0006\u0002\u0010\u0012J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u0017\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010'\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0019\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006HÆ\u0003J\u0098\u0001\u0010,\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\u0016\b\u0003\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t2\u0010\b\u0003\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0018\b\u0003\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010-J\u0013\u0010.\u001a\u00020\u00102\b\u0010/\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R!\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016¨\u00063"}, d2 = {"Lio/constructor/data/model/common/FilterFacet;", "Ljava/io/Serializable;", "displayName", "", Constants.NAME, "status", "", "", "min", "", "max", "options", "", "Lio/constructor/data/model/common/FilterFacetOption;", S0.f24292a, "hidden", "", "data", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/Map;)V", "getData", "()Ljava/util/Map;", "getDisplayName", "()Ljava/lang/String;", "getHidden", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getMax", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getMin", "getName", "getOptions", "()Ljava/util/List;", "getStatus", "getType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/Map;)Lio/constructor/data/model/common/FilterFacet;", "equals", "other", "hashCode", "", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class FilterFacet implements Serializable {

    @Nullable
    private final Map<String, Object> data;

    @Nullable
    private final String displayName;

    @Nullable
    private final Boolean hidden;

    @Nullable
    private final Double max;

    @Nullable
    private final Double min;

    @NotNull
    private final String name;

    @Nullable
    private final List<FilterFacetOption> options;

    @Nullable
    private final Map<String, Object> status;

    @Nullable
    private final String type;

    public FilterFacet(@Json(name = "display_name") @Nullable String str, @Json(name = Constants.NAME) @NotNull String name, @Json(name = "status") @Nullable Map<String, ? extends Object> map, @Json(name = "min") @Nullable Double d10, @Json(name = "max") @Nullable Double d11, @Json(name = "options") @Nullable List<FilterFacetOption> list, @Json(name = S0.f24292a) @Nullable String str2, @Json(name = "hidden") @Nullable Boolean bool, @Json(name = "data") @Nullable Map<String, ? extends Object> map2) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.displayName = str;
        this.name = name;
        this.status = map;
        this.min = d10;
        this.max = d11;
        this.options = list;
        this.type = str2;
        this.hidden = bool;
        this.data = map2;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final Map<String, Object> component3() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getMin() {
        return this.min;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getMax() {
        return this.max;
    }

    @Nullable
    public final List<FilterFacetOption> component6() {
        return this.options;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getHidden() {
        return this.hidden;
    }

    @Nullable
    public final Map<String, Object> component9() {
        return this.data;
    }

    @NotNull
    public final FilterFacet copy(@Json(name = "display_name") @Nullable String displayName, @Json(name = Constants.NAME) @NotNull String name, @Json(name = "status") @Nullable Map<String, ? extends Object> status, @Json(name = "min") @Nullable Double min, @Json(name = "max") @Nullable Double max, @Json(name = "options") @Nullable List<FilterFacetOption> options, @Json(name = S0.f24292a) @Nullable String type, @Json(name = "hidden") @Nullable Boolean hidden, @Json(name = "data") @Nullable Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new FilterFacet(displayName, name, status, min, max, options, type, hidden, data);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FilterFacet)) {
            return false;
        }
        FilterFacet filterFacet = (FilterFacet) other;
        return Intrinsics.a(this.displayName, filterFacet.displayName) && Intrinsics.a(this.name, filterFacet.name) && Intrinsics.a(this.status, filterFacet.status) && Intrinsics.a(this.min, filterFacet.min) && Intrinsics.a(this.max, filterFacet.max) && Intrinsics.a(this.options, filterFacet.options) && Intrinsics.a(this.type, filterFacet.type) && Intrinsics.a(this.hidden, filterFacet.hidden) && Intrinsics.a(this.data, filterFacet.data);
    }

    @Nullable
    public final Map<String, Object> getData() {
        return this.data;
    }

    @Nullable
    public final String getDisplayName() {
        return this.displayName;
    }

    @Nullable
    public final Boolean getHidden() {
        return this.hidden;
    }

    @Nullable
    public final Double getMax() {
        return this.max;
    }

    @Nullable
    public final Double getMin() {
        return this.min;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final List<FilterFacetOption> getOptions() {
        return this.options;
    }

    @Nullable
    public final Map<String, Object> getStatus() {
        return this.status;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.displayName;
        int iA = i.a((str == null ? 0 : str.hashCode()) * 31, 31, this.name);
        Map<String, Object> map = this.status;
        int iHashCode = (iA + (map == null ? 0 : map.hashCode())) * 31;
        Double d10 = this.min;
        int iHashCode2 = (iHashCode + (d10 == null ? 0 : d10.hashCode())) * 31;
        Double d11 = this.max;
        int iHashCode3 = (iHashCode2 + (d11 == null ? 0 : d11.hashCode())) * 31;
        List<FilterFacetOption> list = this.options;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.type;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.hidden;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Map<String, Object> map2 = this.data;
        return iHashCode6 + (map2 != null ? map2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.displayName;
        String str2 = this.name;
        Map<String, Object> map = this.status;
        Double d10 = this.min;
        Double d11 = this.max;
        List<FilterFacetOption> list = this.options;
        String str3 = this.type;
        Boolean bool = this.hidden;
        Map<String, Object> map2 = this.data;
        StringBuilder sbM = l.m("FilterFacet(displayName=", str, ", name=", str2, ", status=");
        sbM.append(map);
        sbM.append(", min=");
        sbM.append(d10);
        sbM.append(", max=");
        sbM.append(d11);
        sbM.append(", options=");
        sbM.append(list);
        sbM.append(", type=");
        sbM.append(str3);
        sbM.append(", hidden=");
        sbM.append(bool);
        sbM.append(", data=");
        sbM.append(map2);
        sbM.append(")");
        return sbM.toString();
    }
}
