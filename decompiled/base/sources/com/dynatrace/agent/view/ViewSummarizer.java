package com.dynatrace.agent.view;

import com.dynatrace.agent.communication.network.response.JsonExtensionKt;
import com.dynatrace.agent.util.HexGenerator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: ViewSummarizer.kt */
/* loaded from: classes.dex */
public final class ViewSummarizer {
    private long creationTimeMs;
    private int errorCount;
    private int errorExceptionCount;
    private int errorHttp4xxCount;
    private int errorHttp5xxCount;
    private int errorHttpOtherCount;
    private int errorRequestOtherCount;
    private JSONObject fields;
    private boolean hasCrash;
    private ViewContext viewContext;

    public final void resetViewSummary() {
        this.viewContext = null;
        this.fields = null;
        this.creationTimeMs = 0L;
        this.errorCount = 0;
        this.errorExceptionCount = 0;
        this.errorHttp4xxCount = 0;
        this.errorHttp5xxCount = 0;
        this.errorHttpOtherCount = 0;
        this.errorRequestOtherCount = 0;
        this.hasCrash = false;
    }

    public final void openViewSummary(String str, String str2, long j) {
        this.creationTimeMs = j;
        this.viewContext = new ViewContext(HexGenerator.generateRandomHex(8), str, str2);
    }

    public final void openViewSummary(JSONObject fields, long j) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        this.creationTimeMs = j;
        this.fields = fields;
        this.viewContext = new ViewContext(HexGenerator.generateRandomHex(8), JsonExtensionKt.getStringOrNull(fields, "view.name"), JsonExtensionKt.getStringOrNull(fields, "view.detected_name"));
    }

    public final ViewContext obtainViewContext() {
        return this.viewContext;
    }

    public final void incorporateEvent(JSONObject jsonEvent) {
        Intrinsics.checkNotNullParameter(jsonEvent, "jsonEvent");
        boolean optBoolean = jsonEvent.optBoolean("characteristics.has_request");
        boolean optBoolean2 = jsonEvent.optBoolean("characteristics.has_error");
        boolean optBoolean3 = jsonEvent.optBoolean("characteristics.has_exception");
        boolean optBoolean4 = jsonEvent.optBoolean("characteristics.has_failed_request");
        int optInt = jsonEvent.optInt("http.response.status_code", -1);
        this.hasCrash = this.hasCrash || jsonEvent.optBoolean("characteristics.has_crash");
        if (optBoolean3) {
            this.errorExceptionCount++;
        }
        if (optBoolean2) {
            this.errorCount++;
        }
        if (optBoolean) {
            if (400 <= optInt && optInt < 500) {
                this.errorHttp4xxCount++;
                return;
            }
            if (500 <= optInt && optInt < 600) {
                this.errorHttp5xxCount++;
                return;
            }
            if ((optInt >= 0 && optInt < 400) || (600 <= optInt && optInt <= Integer.MAX_VALUE)) {
                if (optBoolean4) {
                    this.errorHttpOtherCount++;
                }
            } else if (optBoolean4 || optBoolean3) {
                this.errorRequestOtherCount++;
            }
        }
    }

    public final ViewSummary generateViewSummary(long j) {
        long j2 = this.creationTimeMs;
        return new ViewSummary(j2, j - j2, this.errorCount, this.errorExceptionCount, this.errorHttp4xxCount, this.errorHttp5xxCount, this.errorHttpOtherCount, this.errorRequestOtherCount, this.hasCrash, this.fields);
    }
}
