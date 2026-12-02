package com.easytrip.user.core.models.myroute.calculateroute;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ActionsObject.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\fHÆ\u0003Jn\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0005HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0015\u0010\u0012R\u001a\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0016\u0010\u0012R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000f¨\u0006)"}, d2 = {"Lcom/easytrip/user/core/models/myroute/calculateroute/ActionsObject;", "", "action", "", TypedValues.TransitionType.S_DURATION, "", "length", "instruction", TypedValues.CycleType.S_WAVE_OFFSET, HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, SDKConstants.PARAM_DEBUG_MESSAGE_SEVERITY, "position", "Lcom/easytrip/user/core/models/myroute/calculateroute/PositionObject;", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/easytrip/user/core/models/myroute/calculateroute/PositionObject;)V", "getAction", "()Ljava/lang/String;", "getDirection", "getDuration", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getInstruction", "getLength", "getOffset", "getPosition", "()Lcom/easytrip/user/core/models/myroute/calculateroute/PositionObject;", "getSeverity", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/easytrip/user/core/models/myroute/calculateroute/PositionObject;)Lcom/easytrip/user/core/models/myroute/calculateroute/ActionsObject;", "equals", "", "other", "hashCode", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ActionsObject {

    @SerializedName("action")
    private final String action;

    @SerializedName(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION)
    private final String direction;

    @SerializedName(TypedValues.TransitionType.S_DURATION)
    private final Integer duration;

    @SerializedName("instruction")
    private final String instruction;

    @SerializedName("length")
    private final Integer length;

    @SerializedName(TypedValues.CycleType.S_WAVE_OFFSET)
    private final Integer offset;

    @SerializedName("position")
    private final PositionObject position;

    @SerializedName(SDKConstants.PARAM_DEBUG_MESSAGE_SEVERITY)
    private final String severity;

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
    public final String getInstruction() {
        return this.instruction;
    }

    /* renamed from: component5, reason: from getter */
    public final Integer getOffset() {
        return this.offset;
    }

    /* renamed from: component6, reason: from getter */
    public final String getDirection() {
        return this.direction;
    }

    /* renamed from: component7, reason: from getter */
    public final String getSeverity() {
        return this.severity;
    }

    /* renamed from: component8, reason: from getter */
    public final PositionObject getPosition() {
        return this.position;
    }

    public final ActionsObject copy(String action, Integer duration, Integer length, String instruction, Integer offset, String direction, String severity, PositionObject position) {
        return new ActionsObject(action, duration, length, instruction, offset, direction, severity, position);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActionsObject)) {
            return false;
        }
        ActionsObject actionsObject = (ActionsObject) other;
        return Intrinsics.areEqual(this.action, actionsObject.action) && Intrinsics.areEqual(this.duration, actionsObject.duration) && Intrinsics.areEqual(this.length, actionsObject.length) && Intrinsics.areEqual(this.instruction, actionsObject.instruction) && Intrinsics.areEqual(this.offset, actionsObject.offset) && Intrinsics.areEqual(this.direction, actionsObject.direction) && Intrinsics.areEqual(this.severity, actionsObject.severity) && Intrinsics.areEqual(this.position, actionsObject.position);
    }

    public int hashCode() {
        String str = this.action;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.duration;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.length;
        int hashCode3 = (hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.instruction;
        int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num3 = this.offset;
        int hashCode5 = (hashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str3 = this.direction;
        int hashCode6 = (hashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.severity;
        int hashCode7 = (hashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        PositionObject positionObject = this.position;
        return hashCode7 + (positionObject != null ? positionObject.hashCode() : 0);
    }

    public String toString() {
        return "ActionsObject(action=" + this.action + ", duration=" + this.duration + ", length=" + this.length + ", instruction=" + this.instruction + ", offset=" + this.offset + ", direction=" + this.direction + ", severity=" + this.severity + ", position=" + this.position + ")";
    }

    public ActionsObject(String str, Integer num, Integer num2, String str2, Integer num3, String str3, String str4, PositionObject positionObject) {
        this.action = str;
        this.duration = num;
        this.length = num2;
        this.instruction = str2;
        this.offset = num3;
        this.direction = str3;
        this.severity = str4;
        this.position = positionObject;
    }

    public /* synthetic */ ActionsObject(String str, Integer num, Integer num2, String str2, Integer num3, String str3, String str4, PositionObject positionObject, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, num, num2, str2, num3, (i & 32) != 0 ? null : str3, str4, positionObject);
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

    public final String getInstruction() {
        return this.instruction;
    }

    public final Integer getOffset() {
        return this.offset;
    }

    public final String getDirection() {
        return this.direction;
    }

    public final String getSeverity() {
        return this.severity;
    }

    public final PositionObject getPosition() {
        return this.position;
    }
}
