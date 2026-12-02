package io.sentry;

import com.zendesk.service.HttpConstants;

/* loaded from: classes2.dex */
public enum SpanStatus {
    OK(200, 299),
    CANCELLED(499),
    INTERNAL_ERROR(500),
    UNKNOWN(500),
    UNKNOWN_ERROR(500),
    INVALID_ARGUMENT(400),
    DEADLINE_EXCEEDED(HttpConstants.HTTP_GATEWAY_TIMEOUT),
    NOT_FOUND(HttpConstants.HTTP_NOT_FOUND),
    ALREADY_EXISTS(HttpConstants.HTTP_CONFLICT),
    PERMISSION_DENIED(HttpConstants.HTTP_FORBIDDEN),
    RESOURCE_EXHAUSTED(429),
    FAILED_PRECONDITION(400),
    ABORTED(HttpConstants.HTTP_CONFLICT),
    OUT_OF_RANGE(400),
    UNIMPLEMENTED(HttpConstants.HTTP_NOT_IMPLEMENTED),
    UNAVAILABLE(HttpConstants.HTTP_UNAVAILABLE),
    DATA_LOSS(500),
    UNAUTHENTICATED(HttpConstants.HTTP_UNAUTHORIZED);

    private final int maxHttpStatusCode;
    private final int minHttpStatusCode;

    SpanStatus(int i) {
        this.minHttpStatusCode = i;
        this.maxHttpStatusCode = i;
    }

    SpanStatus(int i, int i2) {
        this.minHttpStatusCode = i;
        this.maxHttpStatusCode = i2;
    }

    public static SpanStatus fromHttpStatusCode(int i) {
        for (SpanStatus spanStatus : values()) {
            if (spanStatus.matches(i)) {
                return spanStatus;
            }
        }
        return null;
    }

    public static SpanStatus fromHttpStatusCode(Integer num, SpanStatus spanStatus) {
        SpanStatus fromHttpStatusCode = num != null ? fromHttpStatusCode(num.intValue()) : spanStatus;
        return fromHttpStatusCode != null ? fromHttpStatusCode : spanStatus;
    }

    private boolean matches(int i) {
        return i >= this.minHttpStatusCode && i <= this.maxHttpStatusCode;
    }
}
