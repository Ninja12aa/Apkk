package com.easytrip.user.core.models.myroute.calculateroute;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TurnByTurnActionsObject.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003JJ\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000eR\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0013\u0010\u000e¨\u0006 "}, d2 = {"Lcom/easytrip/user/core/models/myroute/calculateroute/TurnByTurnActionsObject;", "", "action", "", TypedValues.TransitionType.S_DURATION, "", "length", TypedValues.CycleType.S_WAVE_OFFSET, "nextRoad", "Lcom/easytrip/user/core/models/myroute/calculateroute/NextRoadObject;", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/easytrip/user/core/models/myroute/calculateroute/NextRoadObject;)V", "getAction", "()Ljava/lang/String;", "getDuration", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLength", "getNextRoad", "()Lcom/easytrip/user/core/models/myroute/calculateroute/NextRoadObject;", "getOffset", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/easytrip/user/core/models/myroute/calculateroute/NextRoadObject;)Lcom/easytrip/user/core/models/myroute/calculateroute/TurnByTurnActionsObject;", "equals", "", "other", "hashCode", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TurnByTurnActionsObject {

    @SerializedName("action")
    private final String action;

    @SerializedName(TypedValues.TransitionType.S_DURATION)
    private final Integer duration;

    @SerializedName("length")
    private final Integer length;

    @SerializedName("nextRoad")
    private final NextRoadObject nextRoad;

    @SerializedName(TypedValues.CycleType.S_WAVE_OFFSET)
    private final Integer offset;

    public static /* synthetic */ TurnByTurnActionsObject copy$default(TurnByTurnActionsObject turnByTurnActionsObject, String str, Integer num, Integer num2, Integer num3, NextRoadObject nextRoadObject, int i, Object obj) {
        if ((i & 1) != 0) {
            str = turnByTurnActionsObject.action;
        }
        if ((i & 2) != 0) {
            num = turnByTurnActionsObject.duration;
        }
        Integer num4 = num;
        if ((i & 4) != 0) {
            num2 = turnByTurnActionsObject.length;
        }
        Integer num5 = num2;
        if ((i & 8) != 0) {
            num3 = turnByTurnActionsObject.offset;
        }
        Integer num6 = num3;
        if ((i & 16) != 0) {
            nextRoadObject = turnByTurnActionsObject.nextRoad;
        }
        return turnByTurnActionsObject.copy(str, num4, num5, num6, nextRoadObject);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getDuration() {
        return this.duration;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getLength() {
        return this.length;
    }

    /* renamed from: component4, reason: from getter */
    public final Integer getOffset() {
        return this.offset;
    }

    /* renamed from: component5, reason: from getter */
    public final NextRoadObject getNextRoad() {
        return this.nextRoad;
    }

    public final TurnByTurnActionsObject copy(String action, Integer duration, Integer length, Integer offset, NextRoadObject nextRoad) {
        return new TurnByTurnActionsObject(action, duration, length, offset, nextRoad);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TurnByTurnActionsObject)) {
            return false;
        }
        TurnByTurnActionsObject turnByTurnActionsObject = (TurnByTurnActionsObject) other;
        return Intrinsics.areEqual(this.action, turnByTurnActionsObject.action) && Intrinsics.areEqual(this.duration, turnByTurnActionsObject.duration) && Intrinsics.areEqual(this.length, turnByTurnActionsObject.length) && Intrinsics.areEqual(this.offset, turnByTurnActionsObject.offset) && Intrinsics.areEqual(this.nextRoad, turnByTurnActionsObject.nextRoad);
    }

    public int hashCode() {
        String str = this.action;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.duration;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.length;
        int hashCode3 = (hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.offset;
        int hashCode4 = (hashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        NextRoadObject nextRoadObject = this.nextRoad;
        return hashCode4 + (nextRoadObject != null ? nextRoadObject.hashCode() : 0);
    }

    public String toString() {
        return "TurnByTurnActionsObject(action=" + this.action + ", duration=" + this.duration + ", length=" + this.length + ", offset=" + this.offset + ", nextRoad=" + this.nextRoad + ")";
    }

    public TurnByTurnActionsObject(String str, Integer num, Integer num2, Integer num3, NextRoadObject nextRoadObject) {
        this.action = str;
        this.duration = num;
        this.length = num2;
        this.offset = num3;
        this.nextRoad = nextRoadObject;
    }

    public final String getAction() {
        return this.action;
    }

    public final Integer getDuration() {
        return this.duration;
    }

    public final Integer getLength() {
        return this.length;
    }

    public final Integer getOffset() {
        return this.offset;
    }

    public final NextRoadObject getNextRoad() {
        return this.nextRoad;
    }
}
