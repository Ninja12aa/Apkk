package com.easytrip.user.core.models;

import com.google.common.net.HttpHeaders;
import com.google.gson.annotations.SerializedName;
import com.stripe.android.paymentsheet.viewmodels.BaseSheetViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Latest.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u000fHÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\nHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0001HÆ\u0003Jq\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016¨\u00061"}, d2 = {"Lcom/easytrip/user/core/models/Latest;", "", "passageID", "", "passageTime", "tollCompany", "plaza", "via", "tagPan", BaseSheetViewModel.SAVE_AMOUNT, "", "tagItem", "Lcom/easytrip/user/core/models/TagItem;", "remoteStatus", "formatted", "Lcom/easytrip/user/core/models/LatestFormatted;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLcom/easytrip/user/core/models/TagItem;Ljava/lang/Object;Lcom/easytrip/user/core/models/LatestFormatted;)V", "getAmount", "()J", "getFormatted", "()Lcom/easytrip/user/core/models/LatestFormatted;", "getPassageID", "()Ljava/lang/String;", "getPassageTime", "getPlaza", "getRemoteStatus", "()Ljava/lang/Object;", "getTagItem", "()Lcom/easytrip/user/core/models/TagItem;", "getTagPan", "getTollCompany", "getVia", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class Latest {

    @SerializedName("Amount")
    private final long amount;
    private final LatestFormatted formatted;

    @SerializedName("PassageId")
    private final String passageID;

    @SerializedName("PassageTime")
    private final String passageTime;

    @SerializedName("Plaza")
    private final String plaza;

    @SerializedName("RemoteStatus")
    private final Object remoteStatus;

    @SerializedName("TagItem")
    private final TagItem tagItem;

    @SerializedName("TagPan")
    private final String tagPan;

    @SerializedName("TollCompany")
    private final String tollCompany;

    @SerializedName(HttpHeaders.VIA)
    private final String via;

    /* renamed from: component1, reason: from getter */
    public final String getPassageID() {
        return this.passageID;
    }

    /* renamed from: component10, reason: from getter */
    public final LatestFormatted getFormatted() {
        return this.formatted;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPassageTime() {
        return this.passageTime;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTollCompany() {
        return this.tollCompany;
    }

    /* renamed from: component4, reason: from getter */
    public final String getPlaza() {
        return this.plaza;
    }

    /* renamed from: component5, reason: from getter */
    public final String getVia() {
        return this.via;
    }

    /* renamed from: component6, reason: from getter */
    public final String getTagPan() {
        return this.tagPan;
    }

    /* renamed from: component7, reason: from getter */
    public final long getAmount() {
        return this.amount;
    }

    /* renamed from: component8, reason: from getter */
    public final TagItem getTagItem() {
        return this.tagItem;
    }

    /* renamed from: component9, reason: from getter */
    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    public final Latest copy(String passageID, String passageTime, String tollCompany, String plaza, String via, String tagPan, long amount, TagItem tagItem, Object remoteStatus, LatestFormatted formatted) {
        Intrinsics.checkNotNullParameter(passageID, "passageID");
        Intrinsics.checkNotNullParameter(passageTime, "passageTime");
        Intrinsics.checkNotNullParameter(tollCompany, "tollCompany");
        Intrinsics.checkNotNullParameter(plaza, "plaza");
        Intrinsics.checkNotNullParameter(via, "via");
        Intrinsics.checkNotNullParameter(tagPan, "tagPan");
        Intrinsics.checkNotNullParameter(formatted, "formatted");
        return new Latest(passageID, passageTime, tollCompany, plaza, via, tagPan, amount, tagItem, remoteStatus, formatted);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Latest)) {
            return false;
        }
        Latest latest = (Latest) other;
        return Intrinsics.areEqual(this.passageID, latest.passageID) && Intrinsics.areEqual(this.passageTime, latest.passageTime) && Intrinsics.areEqual(this.tollCompany, latest.tollCompany) && Intrinsics.areEqual(this.plaza, latest.plaza) && Intrinsics.areEqual(this.via, latest.via) && Intrinsics.areEqual(this.tagPan, latest.tagPan) && this.amount == latest.amount && Intrinsics.areEqual(this.tagItem, latest.tagItem) && Intrinsics.areEqual(this.remoteStatus, latest.remoteStatus) && Intrinsics.areEqual(this.formatted, latest.formatted);
    }

    public int hashCode() {
        int hashCode = ((((((((((((this.passageID.hashCode() * 31) + this.passageTime.hashCode()) * 31) + this.tollCompany.hashCode()) * 31) + this.plaza.hashCode()) * 31) + this.via.hashCode()) * 31) + this.tagPan.hashCode()) * 31) + Balance$$ExternalSyntheticBackport0.m(this.amount)) * 31;
        TagItem tagItem = this.tagItem;
        int hashCode2 = (hashCode + (tagItem == null ? 0 : tagItem.hashCode())) * 31;
        Object obj = this.remoteStatus;
        return ((hashCode2 + (obj != null ? obj.hashCode() : 0)) * 31) + this.formatted.hashCode();
    }

    public String toString() {
        return "Latest(passageID=" + this.passageID + ", passageTime=" + this.passageTime + ", tollCompany=" + this.tollCompany + ", plaza=" + this.plaza + ", via=" + this.via + ", tagPan=" + this.tagPan + ", amount=" + this.amount + ", tagItem=" + this.tagItem + ", remoteStatus=" + this.remoteStatus + ", formatted=" + this.formatted + ")";
    }

    public Latest(String passageID, String passageTime, String tollCompany, String plaza, String via, String tagPan, long j, TagItem tagItem, Object obj, LatestFormatted formatted) {
        Intrinsics.checkNotNullParameter(passageID, "passageID");
        Intrinsics.checkNotNullParameter(passageTime, "passageTime");
        Intrinsics.checkNotNullParameter(tollCompany, "tollCompany");
        Intrinsics.checkNotNullParameter(plaza, "plaza");
        Intrinsics.checkNotNullParameter(via, "via");
        Intrinsics.checkNotNullParameter(tagPan, "tagPan");
        Intrinsics.checkNotNullParameter(formatted, "formatted");
        this.passageID = passageID;
        this.passageTime = passageTime;
        this.tollCompany = tollCompany;
        this.plaza = plaza;
        this.via = via;
        this.tagPan = tagPan;
        this.amount = j;
        this.tagItem = tagItem;
        this.remoteStatus = obj;
        this.formatted = formatted;
    }

    public /* synthetic */ Latest(String str, String str2, String str3, String str4, String str5, String str6, long j, TagItem tagItem, Object obj, LatestFormatted latestFormatted, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, j, (i & 128) != 0 ? null : tagItem, (i & 256) != 0 ? null : obj, latestFormatted);
    }

    public final String getPassageID() {
        return this.passageID;
    }

    public final String getPassageTime() {
        return this.passageTime;
    }

    public final String getTollCompany() {
        return this.tollCompany;
    }

    public final String getPlaza() {
        return this.plaza;
    }

    public final String getVia() {
        return this.via;
    }

    public final String getTagPan() {
        return this.tagPan;
    }

    public final long getAmount() {
        return this.amount;
    }

    public final TagItem getTagItem() {
        return this.tagItem;
    }

    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    public final LatestFormatted getFormatted() {
        return this.formatted;
    }
}
