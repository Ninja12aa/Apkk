package io.constructor.data.model.common;

import B.l;
import Dc.a;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import io.flutter.BuildConfig;
import java.io.Serializable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: ResultsImpressionItem.kt */
/* JADX INFO: loaded from: classes3.dex */
@JsonClass(generateAdapter = BuildConfig.RELEASE)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003JA\u0010\u0014\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001c"}, d2 = {"Lio/constructor/data/model/common/ResultsImpressionItem;", "Ljava/io/Serializable;", "itemId", "", "itemName", "variationId", "slCampaignId", "slCampaignOwner", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getItemId", "()Ljava/lang/String;", "getItemName", "getSlCampaignId", "getSlCampaignOwner", "getVariationId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class ResultsImpressionItem implements Serializable {

    @NotNull
    private final String itemId;

    @NotNull
    private final String itemName;

    @Nullable
    private final String slCampaignId;

    @Nullable
    private final String slCampaignOwner;

    @Nullable
    private final String variationId;

    public ResultsImpressionItem(@Json(name = "item_id") @NotNull String itemId, @Json(name = "item_name") @NotNull String itemName, @Json(name = "variation_id") @Nullable String str, @Json(name = "sl_campaign_id") @Nullable String str2, @Json(name = "sl_campaign_owner") @Nullable String str3) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(itemName, "itemName");
        this.itemId = itemId;
        this.itemName = itemName;
        this.variationId = str;
        this.slCampaignId = str2;
        this.slCampaignOwner = str3;
    }

    public /* synthetic */ ResultsImpressionItem(String str, String str2, String str3, String str4, String str5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5);
    }

    public static /* synthetic */ ResultsImpressionItem copy$default(ResultsImpressionItem resultsImpressionItem, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = resultsImpressionItem.itemId;
        }
        if ((i10 & 2) != 0) {
            str2 = resultsImpressionItem.itemName;
        }
        String str6 = str2;
        if ((i10 & 4) != 0) {
            str3 = resultsImpressionItem.variationId;
        }
        String str7 = str3;
        if ((i10 & 8) != 0) {
            str4 = resultsImpressionItem.slCampaignId;
        }
        String str8 = str4;
        if ((i10 & 16) != 0) {
            str5 = resultsImpressionItem.slCampaignOwner;
        }
        return resultsImpressionItem.copy(str, str6, str7, str8, str5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getItemName() {
        return this.itemName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVariationId() {
        return this.variationId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSlCampaignId() {
        return this.slCampaignId;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSlCampaignOwner() {
        return this.slCampaignOwner;
    }

    @NotNull
    public final ResultsImpressionItem copy(@Json(name = "item_id") @NotNull String itemId, @Json(name = "item_name") @NotNull String itemName, @Json(name = "variation_id") @Nullable String variationId, @Json(name = "sl_campaign_id") @Nullable String slCampaignId, @Json(name = "sl_campaign_owner") @Nullable String slCampaignOwner) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(itemName, "itemName");
        return new ResultsImpressionItem(itemId, itemName, variationId, slCampaignId, slCampaignOwner);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResultsImpressionItem)) {
            return false;
        }
        ResultsImpressionItem resultsImpressionItem = (ResultsImpressionItem) other;
        return Intrinsics.a(this.itemId, resultsImpressionItem.itemId) && Intrinsics.a(this.itemName, resultsImpressionItem.itemName) && Intrinsics.a(this.variationId, resultsImpressionItem.variationId) && Intrinsics.a(this.slCampaignId, resultsImpressionItem.slCampaignId) && Intrinsics.a(this.slCampaignOwner, resultsImpressionItem.slCampaignOwner);
    }

    @NotNull
    public final String getItemId() {
        return this.itemId;
    }

    @NotNull
    public final String getItemName() {
        return this.itemName;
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
    public final String getVariationId() {
        return this.variationId;
    }

    public int hashCode() {
        int iA = i.a(this.itemId.hashCode() * 31, 31, this.itemName);
        String str = this.variationId;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.slCampaignId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.slCampaignOwner;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.itemId;
        String str2 = this.itemName;
        String str3 = this.variationId;
        String str4 = this.slCampaignId;
        String str5 = this.slCampaignOwner;
        StringBuilder sbM = l.m("ResultsImpressionItem(itemId=", str, ", itemName=", str2, ", variationId=");
        a.q(sbM, str3, ", slCampaignId=", str4, ", slCampaignOwner=");
        return p246p8.a.h(str5, ")", sbM);
    }
}
