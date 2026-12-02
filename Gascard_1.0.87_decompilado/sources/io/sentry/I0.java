package io.sentry;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public interface I0 {
    static boolean G(String str, ILogger iLogger) {
        if (str != null && !str.isEmpty()) {
            return true;
        }
        iLogger.r(SentryLevel.INFO, "No cached dir path is defined in options.", new Object[0]);
        return false;
    }

    U1.B J(IScopes iScopes, SentryOptions sentryOptions);
}
