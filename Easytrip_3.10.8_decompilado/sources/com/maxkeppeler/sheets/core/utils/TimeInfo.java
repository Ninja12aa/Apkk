package com.maxkeppeler.sheets.core.utils;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: TimeExt.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/maxkeppeler/sheets/core/utils/TimeInfo;", "", "days", "", "hours", "minutes", "seconds", "(JJJJ)V", "getDays", "()J", "getHours", "getMinutes", "getSeconds", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "core"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public final /* data */ class TimeInfo {
    private final long days;
    private final long hours;
    private final long minutes;
    private final long seconds;

    public TimeInfo() {
        this(0L, 0L, 0L, 0L, 15, null);
    }

    /* renamed from: component1, reason: from getter */
    public final long getDays() {
        return this.days;
    }

    /* renamed from: component2, reason: from getter */
    public final long getHours() {
        return this.hours;
    }

    /* renamed from: component3, reason: from getter */
    public final long getMinutes() {
        return this.minutes;
    }

    /* renamed from: component4, reason: from getter */
    public final long getSeconds() {
        return this.seconds;
    }

    public final TimeInfo copy(long days, long hours, long minutes, long seconds) {
        return new TimeInfo(days, hours, minutes, seconds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeInfo)) {
            return false;
        }
        TimeInfo timeInfo = (TimeInfo) other;
        return this.days == timeInfo.days && this.hours == timeInfo.hours && this.minutes == timeInfo.minutes && this.seconds == timeInfo.seconds;
    }

    public int hashCode() {
        return (((((UByte$$ExternalSyntheticBackport0.m(this.days) * 31) + UByte$$ExternalSyntheticBackport0.m(this.hours)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.minutes)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.seconds);
    }

    public TimeInfo(long j, long j2, long j3, long j4) {
        this.days = j;
        this.hours = j2;
        this.minutes = j3;
        this.seconds = j4;
    }

    public final long getDays() {
        return this.days;
    }

    public final long getHours() {
        return this.hours;
    }

    public final long getMinutes() {
        return this.minutes;
    }

    public /* synthetic */ TimeInfo(long j, long j2, long j3, long j4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? 0L : j2, (i & 4) != 0 ? 0L : j3, (i & 8) == 0 ? j4 : 0L);
    }

    public final long getSeconds() {
        return this.seconds;
    }

    public String toString() {
        return "Time(days=" + this.days + ", hours=" + this.hours + ", minutes=" + this.minutes + ", seconds=" + this.seconds + ')';
    }
}
