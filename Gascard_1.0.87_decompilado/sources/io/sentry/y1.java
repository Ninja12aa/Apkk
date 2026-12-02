package io.sentry;

import java.util.Locale;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public enum y1 implements T {
    OK(0, 399),
    CANCELLED(499),
    INTERNAL_ERROR(500),
    UNKNOWN(500),
    UNKNOWN_ERROR(500),
    INVALID_ARGUMENT(400),
    DEADLINE_EXCEEDED(504),
    NOT_FOUND(404),
    ALREADY_EXISTS(409),
    PERMISSION_DENIED(403),
    RESOURCE_EXHAUSTED(429),
    FAILED_PRECONDITION(400),
    ABORTED(409),
    OUT_OF_RANGE(400),
    UNIMPLEMENTED(501),
    UNAVAILABLE(503),
    DATA_LOSS(500),
    UNAUTHENTICATED(401);

    private final int maxHttpStatusCode;
    private final int minHttpStatusCode;

    y1(int i6) {
        this.minHttpStatusCode = i6;
        this.maxHttpStatusCode = i6;
    }

    public static y1 fromApiNameSafely(String str) {
        if (str == null) {
            return null;
        }
        try {
            return valueOf(str.toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static y1 fromHttpStatusCode(int i6) {
        for (y1 y1Var : values()) {
            if (y1Var.matches(i6)) {
                return y1Var;
            }
        }
        return null;
    }

    private boolean matches(int i6) {
        if (i6 >= this.minHttpStatusCode && i6 <= this.maxHttpStatusCode) {
            return true;
        }
        return false;
    }

    public String apiName() {
        return name().toLowerCase(Locale.ROOT);
    }

    @Override // io.sentry.T
    public void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.q(apiName());
    }

    public static y1 fromHttpStatusCode(Integer num, y1 y1Var) {
        y1 fromHttpStatusCode = num != null ? fromHttpStatusCode(num.intValue()) : y1Var;
        return fromHttpStatusCode != null ? fromHttpStatusCode : y1Var;
    }

    y1(int i6, int i7) {
        this.minHttpStatusCode = i6;
        this.maxHttpStatusCode = i7;
    }
}
