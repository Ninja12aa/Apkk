package io.sentry;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public interface ILogger {
    void C(SentryLevel sentryLevel, Throwable th, String str, Object... objArr);

    void E(SentryLevel sentryLevel, String str, Throwable th);

    void r(SentryLevel sentryLevel, String str, Object... objArr);

    boolean x(SentryLevel sentryLevel);
}
