package io.sentry.android.core;

import android.os.FileObserver;
import io.sentry.C1184v0;
import io.sentry.Hint;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import java.io.File;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Y extends FileObserver {

    /* renamed from: a, reason: collision with root package name */
    public final String f9031a;

    /* renamed from: b, reason: collision with root package name */
    public final C1184v0 f9032b;

    /* renamed from: c, reason: collision with root package name */
    public final ILogger f9033c;

    /* renamed from: d, reason: collision with root package name */
    public final long f9034d;

    public Y(String str, C1184v0 c1184v0, ILogger iLogger, long j) {
        super(str);
        this.f9031a = str;
        this.f9032b = c1184v0;
        io.sentry.util.a.s("Logger is required.", iLogger);
        this.f9033c = iLogger;
        this.f9034d = j;
    }

    @Override // android.os.FileObserver
    public final void onEvent(int i6, String str) {
        if (str != null && i6 == 8) {
            SentryLevel sentryLevel = SentryLevel.DEBUG;
            Integer valueOf = Integer.valueOf(i6);
            String str2 = this.f9031a;
            ILogger iLogger = this.f9033c;
            iLogger.r(sentryLevel, "onEvent fired for EnvelopeFileObserver with event type %d on path: %s for file %s.", valueOf, str2, str);
            Hint f2 = io.sentry.util.a.f(new X(this.f9034d, iLogger));
            String str3 = str2 + File.separator + str;
            C1184v0 c1184v0 = this.f9032b;
            c1184v0.getClass();
            io.sentry.util.a.s("Path is required.", str3);
            c1184v0.b(new File(str3), f2);
        }
    }
}
