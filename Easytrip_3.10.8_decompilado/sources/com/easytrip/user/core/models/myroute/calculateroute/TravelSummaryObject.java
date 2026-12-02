package com.easytrip.user.core.models.myroute.calculateroute;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TravelSummaryObject.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\tJ2\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/easytrip/user/core/models/myroute/calculateroute/TravelSummaryObject;", "", TypedValues.TransitionType.S_DURATION, "", "length", "baseDuration", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getBaseDuration", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDuration", "()Ljava/lang/String;", "getLength", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/easytrip/user/core/models/myroute/calculateroute/TravelSummaryObject;", "equals", "", "other", "hashCode", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TravelSummaryObject {

    @SerializedName("baseDuration")
    private final Integer baseDuration;

    @SerializedName(TypedValues.TransitionType.S_DURATION)
    private final String duration;

    @SerializedName("length")
    private final String length;

    public static /* synthetic */ TravelSummaryObject copy$default(TravelSummaryObject travelSummaryObject, String str, String str2, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = travelSummaryObject.duration;
        }
        if ((i & 2) != 0) {
            str2 = travelSummaryObject.length;
        }
        if ((i & 4) != 0) {
            num = travelSummaryObject.baseDuration;
        }
        return travelSummaryObject.copy(str, str2, num);
    }

    /* renamed from: component1, reason: from getter */
    public final String getDuration() {
        return this.duration;
    }

    /* renamed from: component2, reason: from getter */
    public final String getLength() {
        return this.length;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getBaseDuration() {
        return this.baseDuration;
    }

    public final TravelSummaryObject copy(String duration, String length, Integer baseDuration) {
        return new TravelSummaryObject(duration, length, baseDuration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelSummaryObject)) {
            return false;
        }
        TravelSummaryObject travelSummaryObject = (TravelSummaryObject) other;
        return Intrinsics.areEqual(this.duration, travelSummaryObject.duration) && Intrinsics.areEqual(this.length, travelSummaryObject.length) && Intrinsics.areEqual(this.baseDuration, travelSummaryObject.baseDuration);
    }

    public int hashCode() {
        String str = this.duration;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.length;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.baseDuration;
        return hashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "TravelSummaryObject(duration=" + this.duration + ", length=" + this.length + ", baseDuration=" + this.baseDuration + ")";
    }

    public TravelSummaryObject(String str, String str2, Integer num) {
        this.duration = str;
        this.length = str2;
        this.baseDuration = num;
    }

    public final String getDuration() {
        return this.duration;
    }

    public final String getLength() {
        return this.length;
    }

    public final Integer getBaseDuration() {
        return this.baseDuration;
    }
}
