package io.constructor.data.model.browse;

import B.l;
import Dc.a;
import androidx.datastore.preferences.protobuf.C1443e;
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
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.h;
import p183l7.i;

/* JADX INFO: compiled from: BrowseResultClickRequestBody.kt */
/* JADX INFO: loaded from: classes3.dex */
@JsonClass(generateAdapter = BuildConfig.RELEASE)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b4\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001Bß\u0001\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\b\b\u0001\u0010\t\u001a\u00020\u0003\u0012\b\b\u0001\u0010\n\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u000b\u001a\u00020\b\u0012\b\b\u0001\u0010\f\u001a\u00020\u0003\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0001\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000f\u0012\u0016\b\u0001\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011\u0012\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u001aJ\t\u00105\u001a\u00020\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000fHÆ\u0003J\u0017\u00108\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011HÆ\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0002\u0010!J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010;\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010B\u001a\u00020\bHÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\bHÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003Jè\u0001\u0010G\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0007\u001a\u00020\b2\b\b\u0003\u0010\t\u001a\u00020\u00032\b\b\u0003\u0010\n\u001a\u00020\u00032\b\b\u0003\u0010\u000b\u001a\u00020\b2\b\b\u0003\u0010\f\u001a\u00020\u00032\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000f2\u0016\b\u0003\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00112\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010HJ\u0013\u0010I\u001a\u00020\u00132\b\u0010J\u001a\u0004\u0018\u00010KHÖ\u0003J\t\u0010L\u001a\u00020\bHÖ\u0001J\t\u0010M\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u001f\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010$R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010$R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010$R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010$R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010$R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b-\u0010,R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010$R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010$R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010$R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010$R\u0019\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000f¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010$¨\u0006N"}, d2 = {"Lio/constructor/data/model/browse/BrowseResultClickRequestBody;", "Ljava/io/Serializable;", "filterName", "", "filterValue", "item_id", "variation_id", "resultPositionOnPage", "", "c", "i", "s", Constants.KEY, "ui", "us", "", "analyticsTags", "", "beacon", "", "section", "_dt", "", "resultId", "slCampaignId", "slCampaignOwner", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "get_dt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAnalyticsTags", "()Ljava/util/Map;", "getBeacon", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getC", "()Ljava/lang/String;", "getFilterName", "getFilterValue", "getI", "getItem_id", "getKey", "getResultId", "getResultPositionOnPage", "()I", "getS", "getSection", "getSlCampaignId", "getSlCampaignOwner", "getUi", "getUs", "()Ljava/util/List;", "getVariation_id", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/constructor/data/model/browse/BrowseResultClickRequestBody;", "equals", "other", "", "hashCode", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class BrowseResultClickRequestBody implements Serializable {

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

    @NotNull
    private final String item_id;

    @NotNull
    private final String key;

    @Nullable
    private final String resultId;
    private final int resultPositionOnPage;
    private final int s;

    @Nullable
    private final String section;

    @Nullable
    private final String slCampaignId;

    @Nullable
    private final String slCampaignOwner;

    @Nullable
    private final String ui;

    @NotNull
    private final List<String> us;

    @Nullable
    private final String variation_id;

    public BrowseResultClickRequestBody(@Json(name = "filter_name") @NotNull String filterName, @Json(name = "filter_value") @NotNull String filterValue, @Json(name = "item_id") @NotNull String item_id, @Json(name = "variation_id") @Nullable String str, @Json(name = "result_position_on_page") int i10, @Json(name = "c") @NotNull String c10, @Json(name = "i") @NotNull String i11, @Json(name = "s") int i12, @Json(name = Constants.KEY) @NotNull String key, @Json(name = "ui") @Nullable String str2, @Json(name = "us") @NotNull List<String> us, @Json(name = "analytics_tags") @Nullable Map<String, String> map, @Json(name = "beacon") @Nullable Boolean bool, @Json(name = "section") @Nullable String str3, @Json(name = "_dt") @Nullable Long l9, @Json(name = "result_id") @Nullable String str4, @Json(name = "sl_campaign_id") @Nullable String str5, @Json(name = "sl_campaign_owner") @Nullable String str6) {
        Intrinsics.checkNotNullParameter(filterName, "filterName");
        Intrinsics.checkNotNullParameter(filterValue, "filterValue");
        Intrinsics.checkNotNullParameter(item_id, "item_id");
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(i11, "i");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(us, "us");
        this.filterName = filterName;
        this.filterValue = filterValue;
        this.item_id = item_id;
        this.variation_id = str;
        this.resultPositionOnPage = i10;
        this.c = c10;
        this.i = i11;
        this.s = i12;
        this.key = key;
        this.ui = str2;
        this.us = us;
        this.analyticsTags = map;
        this.beacon = bool;
        this.section = str3;
        this._dt = l9;
        this.resultId = str4;
        this.slCampaignId = str5;
        this.slCampaignOwner = str6;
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

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getResultId() {
        return this.resultId;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getSlCampaignId() {
        return this.slCampaignId;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getSlCampaignOwner() {
        return this.slCampaignOwner;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFilterValue() {
        return this.filterValue;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getItem_id() {
        return this.item_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVariation_id() {
        return this.variation_id;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getResultPositionOnPage() {
        return this.resultPositionOnPage;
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
    public final BrowseResultClickRequestBody copy(@Json(name = "filter_name") @NotNull String filterName, @Json(name = "filter_value") @NotNull String filterValue, @Json(name = "item_id") @NotNull String item_id, @Json(name = "variation_id") @Nullable String variation_id, @Json(name = "result_position_on_page") int resultPositionOnPage, @Json(name = "c") @NotNull String c10, @Json(name = "i") @NotNull String i10, @Json(name = "s") int s10, @Json(name = Constants.KEY) @NotNull String key, @Json(name = "ui") @Nullable String ui, @Json(name = "us") @NotNull List<String> us, @Json(name = "analytics_tags") @Nullable Map<String, String> analyticsTags, @Json(name = "beacon") @Nullable Boolean beacon, @Json(name = "section") @Nullable String section, @Json(name = "_dt") @Nullable Long _dt, @Json(name = "result_id") @Nullable String resultId, @Json(name = "sl_campaign_id") @Nullable String slCampaignId, @Json(name = "sl_campaign_owner") @Nullable String slCampaignOwner) {
        Intrinsics.checkNotNullParameter(filterName, "filterName");
        Intrinsics.checkNotNullParameter(filterValue, "filterValue");
        Intrinsics.checkNotNullParameter(item_id, "item_id");
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(i10, "i");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(us, "us");
        return new BrowseResultClickRequestBody(filterName, filterValue, item_id, variation_id, resultPositionOnPage, c10, i10, s10, key, ui, us, analyticsTags, beacon, section, _dt, resultId, slCampaignId, slCampaignOwner);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BrowseResultClickRequestBody)) {
            return false;
        }
        BrowseResultClickRequestBody browseResultClickRequestBody = (BrowseResultClickRequestBody) other;
        return Intrinsics.a(this.filterName, browseResultClickRequestBody.filterName) && Intrinsics.a(this.filterValue, browseResultClickRequestBody.filterValue) && Intrinsics.a(this.item_id, browseResultClickRequestBody.item_id) && Intrinsics.a(this.variation_id, browseResultClickRequestBody.variation_id) && this.resultPositionOnPage == browseResultClickRequestBody.resultPositionOnPage && Intrinsics.a(this.c, browseResultClickRequestBody.c) && Intrinsics.a(this.i, browseResultClickRequestBody.i) && this.s == browseResultClickRequestBody.s && Intrinsics.a(this.key, browseResultClickRequestBody.key) && Intrinsics.a(this.ui, browseResultClickRequestBody.ui) && Intrinsics.a(this.us, browseResultClickRequestBody.us) && Intrinsics.a(this.analyticsTags, browseResultClickRequestBody.analyticsTags) && Intrinsics.a(this.beacon, browseResultClickRequestBody.beacon) && Intrinsics.a(this.section, browseResultClickRequestBody.section) && Intrinsics.a(this._dt, browseResultClickRequestBody._dt) && Intrinsics.a(this.resultId, browseResultClickRequestBody.resultId) && Intrinsics.a(this.slCampaignId, browseResultClickRequestBody.slCampaignId) && Intrinsics.a(this.slCampaignOwner, browseResultClickRequestBody.slCampaignOwner);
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

    @NotNull
    public final String getItem_id() {
        return this.item_id;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    @Nullable
    public final String getResultId() {
        return this.resultId;
    }

    public final int getResultPositionOnPage() {
        return this.resultPositionOnPage;
    }

    public final int getS() {
        return this.s;
    }

    @Nullable
    public final String getSection() {
        return this.section;
    }

    @Nullable
    public final String getSlCampaignId() {
        return this.slCampaignId;
    }

    @Nullable
    public final String getSlCampaignOwner() {
        return this.slCampaignOwner;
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
    public final String getVariation_id() {
        return this.variation_id;
    }

    @Nullable
    public final Long get_dt() {
        return this._dt;
    }

    public int hashCode() {
        int iA = i.a(i.a(this.filterName.hashCode() * 31, 31, this.filterValue), 31, this.item_id);
        String str = this.variation_id;
        int iA2 = i.a(h.e(this.s, i.a(i.a(h.e(this.resultPositionOnPage, (iA + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.c), 31, this.i), 31), 31, this.key);
        String str2 = this.ui;
        int iH = a.h((iA2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.us);
        Map<String, String> map = this.analyticsTags;
        int iHashCode = (iH + (map == null ? 0 : map.hashCode())) * 31;
        Boolean bool = this.beacon;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.section;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l9 = this._dt;
        int iHashCode4 = (iHashCode3 + (l9 == null ? 0 : l9.hashCode())) * 31;
        String str4 = this.resultId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.slCampaignId;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.slCampaignOwner;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.filterName;
        String str2 = this.filterValue;
        String str3 = this.item_id;
        String str4 = this.variation_id;
        int i10 = this.resultPositionOnPage;
        String str5 = this.c;
        String str6 = this.i;
        int i11 = this.s;
        String str7 = this.key;
        String str8 = this.ui;
        List<String> list = this.us;
        Map<String, String> map = this.analyticsTags;
        Boolean bool = this.beacon;
        String str9 = this.section;
        Long l9 = this._dt;
        String str10 = this.resultId;
        String str11 = this.slCampaignId;
        String str12 = this.slCampaignOwner;
        StringBuilder sbM = l.m("BrowseResultClickRequestBody(filterName=", str, ", filterValue=", str2, ", item_id=");
        a.q(sbM, str3, ", variation_id=", str4, ", resultPositionOnPage=");
        sbM.append(i10);
        sbM.append(", c=");
        sbM.append(str5);
        sbM.append(", i=");
        sbM.append(str6);
        sbM.append(", s=");
        sbM.append(i11);
        sbM.append(", key=");
        a.q(sbM, str7, ", ui=", str8, ", us=");
        sbM.append(list);
        sbM.append(", analyticsTags=");
        sbM.append(map);
        sbM.append(", beacon=");
        sbM.append(bool);
        sbM.append(", section=");
        sbM.append(str9);
        sbM.append(", _dt=");
        sbM.append(l9);
        sbM.append(", resultId=");
        sbM.append(str10);
        sbM.append(", slCampaignId=");
        return C1443e.o(sbM, str11, ", slCampaignOwner=", str12, ")");
    }
}
