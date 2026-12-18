package com.dynatrace.android.agent.mixed;

import com.dynatrace.agent.events.TraceparentHeader;
import com.dynatrace.agent.events.TracestateHeader;

/* loaded from: classes.dex */
public final class WebRequestTraceContextInitializer {
    public static TraceInitializationResult initialize(String str, String str2) {
        String traceparentId;
        String calculateTracestateHeader;
        String calculateTracestateHeader2;
        WebRequestTraceContext webRequestTraceContext = new WebRequestTraceContext();
        if (str != null) {
            TraceparentHeader parse = TraceparentHeader.Companion.parse(str);
            if (parse == null) {
                webRequestTraceContext.setInvalidContext();
                calculateTracestateHeader2 = null;
            } else {
                String traceId = parse.getTraceId();
                String parentId = parse.getParentId();
                webRequestTraceContext.setExternalContext(traceId, parentId);
                calculateTracestateHeader2 = TracestateHeader.INSTANCE.calculateTracestateHeader(str2, parentId);
            }
            calculateTracestateHeader = calculateTracestateHeader2;
            traceparentId = null;
        } else {
            webRequestTraceContext.setInternalContext();
            traceparentId = webRequestTraceContext.getTraceparentId();
            calculateTracestateHeader = TracestateHeader.INSTANCE.calculateTracestateHeader(str2, webRequestTraceContext.getSpanId());
        }
        return new TraceInitializationResult(webRequestTraceContext, traceparentId, calculateTracestateHeader);
    }

    /* loaded from: classes.dex */
    public static class TraceInitializationResult {
        private final WebRequestTraceContext context;
        private final String traceparent;
        private final String tracestate;

        private TraceInitializationResult(WebRequestTraceContext webRequestTraceContext, String str, String str2) {
            this.context = webRequestTraceContext;
            this.traceparent = str;
            this.tracestate = str2;
        }

        public WebRequestTraceContext getContext() {
            return this.context;
        }

        public String getTraceparent() {
            return this.traceparent;
        }

        public String getTracestate() {
            return this.tracestate;
        }
    }
}
