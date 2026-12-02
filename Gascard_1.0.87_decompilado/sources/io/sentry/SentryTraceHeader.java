package io.sentry;

import B.AbstractC0025m0;
import io.sentry.protocol.SentryId;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class SentryTraceHeader {
    private static final Pattern SENTRY_TRACEPARENT_HEADER_REGEX = Pattern.compile("^[ \\t]*([0-9a-f]{32})-([0-9a-f]{16})(-[01])?[ \\t]*$", 2);
    public static final String SENTRY_TRACE_HEADER = "sentry-trace";
    private final Boolean sampled;
    private final SpanId spanId;
    private final SentryId traceId;

    public SentryTraceHeader(SentryId sentryId, SpanId spanId, Boolean bool) {
        this.traceId = sentryId;
        this.spanId = spanId;
        this.sampled = bool;
    }

    public String getName() {
        return SENTRY_TRACE_HEADER;
    }

    public SpanId getSpanId() {
        return this.spanId;
    }

    public SentryId getTraceId() {
        return this.traceId;
    }

    public String getValue() {
        String str;
        Boolean bool = this.sampled;
        if (bool != null) {
            SentryId sentryId = this.traceId;
            SpanId spanId = this.spanId;
            if (bool.booleanValue()) {
                str = "1";
            } else {
                str = "0";
            }
            return sentryId + "-" + spanId + "-" + str;
        }
        return this.traceId + "-" + this.spanId;
    }

    public Boolean isSampled() {
        return this.sampled;
    }

    public SentryTraceHeader(String str) {
        Matcher matcher = SENTRY_TRACEPARENT_HEADER_REGEX.matcher(str);
        if (matcher.matches()) {
            this.traceId = new SentryId(matcher.group(1));
            this.spanId = new SpanId(matcher.group(2));
            String group = matcher.group(3);
            this.sampled = group != null ? Boolean.valueOf("1".equals(group.substring(1))) : null;
            return;
        }
        throw new Exception(AbstractC0025m0.C("sentry-trace header does not conform to expected format: ", str), null);
    }
}
