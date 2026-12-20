package io.constructor.data.model.common;

import B.l;
import androidx.datastore.preferences.protobuf.C1443e;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import io.flutter.BuildConfig;
import java.io.Serializable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TrackingItem.kt */
/* JADX INFO: loaded from: classes3.dex */
@JsonClass(generateAdapter = BuildConfig.RELEASE)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0019"}, d2 = {"Lio/constructor/data/model/common/TrackingItem;", "Ljava/io/Serializable;", "itemId", "", "variationId", "slCampaignId", "slCampaignOwner", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getItemId", "()Ljava/lang/String;", "getSlCampaignId", "getSlCampaignOwner", "getVariationId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class TrackingItem implements Serializable {

    @Nullable
    private final String itemId;

    @Nullable
    private final String slCampaignId;

    @Nullable
    private final String slCampaignOwner;

    @Nullable
    private final String variationId;

    public TrackingItem(@Json(name = "item_id") @Nullable String str, @Json(name = "variation_id") @Nullable String str2, @Json(name = "sl_campaign_id") @Nullable String str3, @Json(name = "sl_campaign_owner") @Nullable String str4) {
        this.itemId = str;
        this.variationId = str2;
        this.slCampaignId = str3;
        this.slCampaignOwner = str4;
    }

    public static /* synthetic */ TrackingItem copy$default(TrackingItem trackingItem, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = trackingItem.itemId;
        }
        if ((i10 & 2) != 0) {
            str2 = trackingItem.variationId;
        }
        if ((i10 & 4) != 0) {
            str3 = trackingItem.slCampaignId;
        }
        if ((i10 & 8) != 0) {
            str4 = trackingItem.slCampaignOwner;
        }
        return trackingItem.copy(str, str2, str3, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVariationId() {
        return this.variationId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSlCampaignId() {
        return this.slCampaignId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSlCampaignOwner() {
        return this.slCampaignOwner;
    }

    @NotNull
    public final TrackingItem copy(@Json(name = "item_id") @Nullable String itemId, @Json(name = "variation_id") @Nullable String variationId, @Json(name = "sl_campaign_id") @Nullable String slCampaignId, @Json(name = "sl_campaign_owner") @Nullable String slCampaignOwner) {
        return new TrackingItem(itemId, variationId, slCampaignId, slCampaignOwner);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrackingItem)) {
            return false;
        }
        TrackingItem trackingItem = (TrackingItem) other;
        return Intrinsics.a(this.itemId, trackingItem.itemId) && Intrinsics.a(this.variationId, trackingItem.variationId) && Intrinsics.a(this.slCampaignId, trackingItem.slCampaignId) && Intrinsics.a(this.slCampaignOwner, trackingItem.slCampaignOwner);
    }

    @Nullable
    public final String getItemId() {
        return this.itemId;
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
        String str = this.itemId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.variationId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.slCampaignId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.slCampaignOwner;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.itemId;
        String str2 = this.variationId;
        return C1443e.o(l.m("TrackingItem(itemId=", str, ", variationId=", str2, ", slCampaignId="), this.slCampaignId, ", slCampaignOwner=", this.slCampaignOwner, ")");
    }
}
