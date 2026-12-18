package com.dynatrace.agent.view;

import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: ViewSummary.kt */
/* loaded from: classes.dex */
public final class ViewSummary {
    public static final ViewSummaryKeys ViewSummaryKeys = new ViewSummaryKeys(null);
    private final long duration;
    private final int errorCount;
    private final int errorExceptionCount;
    private final int errorHttp4xxCount;
    private final int errorHttp5xxCount;
    private final int errorHttpOtherCount;
    private final int errorRequestOtherCount;
    private final JSONObject fields;
    private final boolean hasCrash;
    private final long startTime;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ViewSummary)) {
            return false;
        }
        ViewSummary viewSummary = (ViewSummary) obj;
        return this.startTime == viewSummary.startTime && this.duration == viewSummary.duration && this.errorCount == viewSummary.errorCount && this.errorExceptionCount == viewSummary.errorExceptionCount && this.errorHttp4xxCount == viewSummary.errorHttp4xxCount && this.errorHttp5xxCount == viewSummary.errorHttp5xxCount && this.errorHttpOtherCount == viewSummary.errorHttpOtherCount && this.errorRequestOtherCount == viewSummary.errorRequestOtherCount && this.hasCrash == viewSummary.hasCrash && Intrinsics.areEqual(this.fields, viewSummary.fields);
    }

    public int hashCode() {
        int hashCode = ((((((((((((((((Long.hashCode(this.startTime) * 31) + Long.hashCode(this.duration)) * 31) + Integer.hashCode(this.errorCount)) * 31) + Integer.hashCode(this.errorExceptionCount)) * 31) + Integer.hashCode(this.errorHttp4xxCount)) * 31) + Integer.hashCode(this.errorHttp5xxCount)) * 31) + Integer.hashCode(this.errorHttpOtherCount)) * 31) + Integer.hashCode(this.errorRequestOtherCount)) * 31) + Boolean.hashCode(this.hasCrash)) * 31;
        JSONObject jSONObject = this.fields;
        return hashCode + (jSONObject == null ? 0 : jSONObject.hashCode());
    }

    public String toString() {
        return "ViewSummary(startTime=" + this.startTime + ", duration=" + this.duration + ", errorCount=" + this.errorCount + ", errorExceptionCount=" + this.errorExceptionCount + ", errorHttp4xxCount=" + this.errorHttp4xxCount + ", errorHttp5xxCount=" + this.errorHttp5xxCount + ", errorHttpOtherCount=" + this.errorHttpOtherCount + ", errorRequestOtherCount=" + this.errorRequestOtherCount + ", hasCrash=" + this.hasCrash + ", fields=" + this.fields + ')';
    }

    public ViewSummary(long j, long j2, int i, int i2, int i3, int i4, int i5, int i6, boolean z, JSONObject jSONObject) {
        this.startTime = j;
        this.duration = j2;
        this.errorCount = i;
        this.errorExceptionCount = i2;
        this.errorHttp4xxCount = i3;
        this.errorHttp5xxCount = i4;
        this.errorHttpOtherCount = i5;
        this.errorRequestOtherCount = i6;
        this.hasCrash = z;
        this.fields = jSONObject;
    }

    public final JSONObject toJson() {
        JSONObject put = new JSONObject().put("start_time", this.startTime).put("duration", this.duration).put("characteristics.has_view_summary", true).put("error.count", this.errorCount).put("error.exception_count", this.errorExceptionCount).put("error.http_4xx_count", this.errorHttp4xxCount).put("error.http_5xx_count", this.errorHttp5xxCount).put("error.http_other_count", this.errorHttpOtherCount).put("error.request_other_count", this.errorRequestOtherCount).put("error.has_crash", this.hasCrash);
        JSONObject jSONObject = this.fields;
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(keys, "keys(...)");
            while (keys.hasNext()) {
                String next = keys.next();
                if (!put.has(next)) {
                    put.put(next, jSONObject.get(next));
                }
            }
        }
        Intrinsics.checkNotNull(put);
        return put;
    }

    /* compiled from: ViewSummary.kt */
    /* loaded from: classes.dex */
    public static final class ViewSummaryKeys {
        public /* synthetic */ ViewSummaryKeys(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private ViewSummaryKeys() {
        }
    }
}
