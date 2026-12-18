package com.dynatrace.android.agent.mixed;

import com.dynatrace.agent.util.HexGenerator;

/* loaded from: classes.dex */
public class WebRequestTraceContext {
    private String hint;
    private String spanId;
    private String traceId;

    public void setInternalContext() {
        this.traceId = HexGenerator.generateRandomHex(16);
        this.spanId = HexGenerator.generateRandomHex(8);
        this.hint = "set";
    }

    public void setExternalContext(String str, String str2) {
        this.traceId = str;
        this.spanId = str2;
        this.hint = "external";
    }

    public void setInvalidContext() {
        this.traceId = null;
        this.spanId = null;
        this.hint = "external";
    }

    public String getTraceparentId() {
        if (this.traceId == null || this.spanId == null) {
            return null;
        }
        return "00-" + this.traceId + "-" + this.spanId + "-01";
    }

    public String getTraceId() {
        return this.traceId;
    }

    public String getSpanId() {
        return this.spanId;
    }

    public String getHint() {
        return this.hint;
    }
}
