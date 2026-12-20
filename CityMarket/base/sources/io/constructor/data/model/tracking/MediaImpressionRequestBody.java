package io.constructor.data.model.tracking;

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
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.h;
import p183l7.i;

/* JADX INFO: compiled from: MediaImpressionRequestBody.kt */
/* JADX INFO: loaded from: classes3.dex */
@JsonClass(generateAdapter = BuildConfig.RELEASE)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\"\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0016\b\u0001\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\b\b\u0003\u0010\u0007\u001a\u00020\b\u0012\b\b\u0001\u0010\t\u001a\u00020\u0003\u0012\b\b\u0001\u0010\n\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u000b\u001a\u00020\f\u0012\b\b\u0001\u0010\r\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0001\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0010\u0012\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010\u0013J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u0011\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0010HÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010\u0015J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u0017\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\t\u0010+\u001a\u00020\bHÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\fHÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0096\u0001\u00101\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\u0016\b\u0003\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\b\b\u0003\u0010\u0007\u001a\u00020\b2\b\b\u0003\u0010\t\u001a\u00020\u00032\b\b\u0003\u0010\n\u001a\u00020\u00032\b\b\u0003\u0010\u000b\u001a\u00020\f2\b\b\u0003\u0010\r\u001a\u00020\u00032\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00102\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0002\u00102J\u0013\u00103\u001a\u00020\b2\b\u00104\u001a\u0004\u0018\u000105HÖ\u0003J\t\u00106\u001a\u00020\fHÖ\u0001J\t\u00107\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001aR\u0019\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0010¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%¨\u00068"}, d2 = {"Lio/constructor/data/model/tracking/MediaImpressionRequestBody;", "Ljava/io/Serializable;", "bannerAdId", "", "placementId", "analyticsTags", "", "beacon", "", "c", "i", "s", "", Constants.KEY, "ui", "us", "", "_dt", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;ZLjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Long;)V", "get_dt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAnalyticsTags", "()Ljava/util/Map;", "getBannerAdId", "()Ljava/lang/String;", "getBeacon", "()Z", "getC", "getI", "getKey", "getPlacementId", "getS", "()I", "getUi", "getUs", "()Ljava/util/List;", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;ZLjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Long;)Lio/constructor/data/model/tracking/MediaImpressionRequestBody;", "equals", "other", "", "hashCode", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class MediaImpressionRequestBody implements Serializable {

    @Nullable
    private final Long _dt;

    @Nullable
    private final Map<String, String> analyticsTags;

    @NotNull
    private final String bannerAdId;
    private final boolean beacon;

    @NotNull
    private final String c;

    @NotNull
    private final String i;

    @NotNull
    private final String key;

    @NotNull
    private final String placementId;
    private final int s;

    @Nullable
    private final String ui;

    @NotNull
    private final List<String> us;

    public MediaImpressionRequestBody(@Json(name = "banner_ad_id") @NotNull String bannerAdId, @Json(name = "placement_id") @NotNull String placementId, @Json(name = "analytics_tags") @Nullable Map<String, String> map, @Json(name = "beacon") boolean z10, @Json(name = "c") @NotNull String c10, @Json(name = "i") @NotNull String i10, @Json(name = "s") int i11, @Json(name = Constants.KEY) @NotNull String key, @Json(name = "ui") @Nullable String str, @Json(name = "us") @NotNull List<String> us, @Json(name = "_dt") @Nullable Long l9) {
        Intrinsics.checkNotNullParameter(bannerAdId, "bannerAdId");
        Intrinsics.checkNotNullParameter(placementId, "placementId");
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(i10, "i");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(us, "us");
        this.bannerAdId = bannerAdId;
        this.placementId = placementId;
        this.analyticsTags = map;
        this.beacon = z10;
        this.c = c10;
        this.i = i10;
        this.s = i11;
        this.key = key;
        this.ui = str;
        this.us = us;
        this._dt = l9;
    }

    public /* synthetic */ MediaImpressionRequestBody(String str, String str2, Map map, boolean z10, String str3, String str4, int i10, String str5, String str6, List list, Long l9, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, map, (i11 & 8) != 0 ? true : z10, str3, str4, i10, str5, str6, list, l9);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBannerAdId() {
        return this.bannerAdId;
    }

    @NotNull
    public final List<String> component10() {
        return this.us;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Long get_dt() {
        return this._dt;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPlacementId() {
        return this.placementId;
    }

    @Nullable
    public final Map<String, String> component3() {
        return this.analyticsTags;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getBeacon() {
        return this.beacon;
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
    public final MediaImpressionRequestBody copy(@Json(name = "banner_ad_id") @NotNull String bannerAdId, @Json(name = "placement_id") @NotNull String placementId, @Json(name = "analytics_tags") @Nullable Map<String, String> analyticsTags, @Json(name = "beacon") boolean beacon, @Json(name = "c") @NotNull String c10, @Json(name = "i") @NotNull String i10, @Json(name = "s") int s10, @Json(name = Constants.KEY) @NotNull String key, @Json(name = "ui") @Nullable String ui, @Json(name = "us") @NotNull List<String> us, @Json(name = "_dt") @Nullable Long _dt) {
        Intrinsics.checkNotNullParameter(bannerAdId, "bannerAdId");
        Intrinsics.checkNotNullParameter(placementId, "placementId");
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(i10, "i");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(us, "us");
        return new MediaImpressionRequestBody(bannerAdId, placementId, analyticsTags, beacon, c10, i10, s10, key, ui, us, _dt);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaImpressionRequestBody)) {
            return false;
        }
        MediaImpressionRequestBody mediaImpressionRequestBody = (MediaImpressionRequestBody) other;
        return Intrinsics.a(this.bannerAdId, mediaImpressionRequestBody.bannerAdId) && Intrinsics.a(this.placementId, mediaImpressionRequestBody.placementId) && Intrinsics.a(this.analyticsTags, mediaImpressionRequestBody.analyticsTags) && this.beacon == mediaImpressionRequestBody.beacon && Intrinsics.a(this.c, mediaImpressionRequestBody.c) && Intrinsics.a(this.i, mediaImpressionRequestBody.i) && this.s == mediaImpressionRequestBody.s && Intrinsics.a(this.key, mediaImpressionRequestBody.key) && Intrinsics.a(this.ui, mediaImpressionRequestBody.ui) && Intrinsics.a(this.us, mediaImpressionRequestBody.us) && Intrinsics.a(this._dt, mediaImpressionRequestBody._dt);
    }

    @Nullable
    public final Map<String, String> getAnalyticsTags() {
        return this.analyticsTags;
    }

    @NotNull
    public final String getBannerAdId() {
        return this.bannerAdId;
    }

    public final boolean getBeacon() {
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
    public final String getKey() {
        return this.key;
    }

    @NotNull
    public final String getPlacementId() {
        return this.placementId;
    }

    public final int getS() {
        return this.s;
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
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    public int hashCode() {
        int iA = i.a(this.bannerAdId.hashCode() * 31, 31, this.placementId);
        Map<String, String> map = this.analyticsTags;
        int iHashCode = (iA + (map == null ? 0 : map.hashCode())) * 31;
        boolean z10 = this.beacon;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        int iA2 = i.a(h.e(this.s, i.a(i.a((iHashCode + r10) * 31, 31, this.c), 31, this.i), 31), 31, this.key);
        String str = this.ui;
        int iH = a.h((iA2 + (str == null ? 0 : str.hashCode())) * 31, 31, this.us);
        Long l9 = this._dt;
        return iH + (l9 != null ? l9.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.bannerAdId;
        String str2 = this.placementId;
        Map<String, String> map = this.analyticsTags;
        boolean z10 = this.beacon;
        String str3 = this.c;
        String str4 = this.i;
        int i10 = this.s;
        String str5 = this.key;
        String str6 = this.ui;
        List<String> list = this.us;
        Long l9 = this._dt;
        StringBuilder sbM = l.m("MediaImpressionRequestBody(bannerAdId=", str, ", placementId=", str2, ", analyticsTags=");
        sbM.append(map);
        sbM.append(", beacon=");
        sbM.append(z10);
        sbM.append(", c=");
        a.q(sbM, str3, ", i=", str4, ", s=");
        sbM.append(i10);
        sbM.append(", key=");
        sbM.append(str5);
        sbM.append(", ui=");
        sbM.append(str6);
        sbM.append(", us=");
        sbM.append(list);
        sbM.append(", _dt=");
        sbM.append(l9);
        sbM.append(")");
        return sbM.toString();
    }
}
