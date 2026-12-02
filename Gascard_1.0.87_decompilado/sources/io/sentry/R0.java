package io.sentry;

import O2.R6;
import io.sentry.SentryBaseEvent;
import io.sentry.protocol.SdkVersion;
import io.sentry.protocol.SentryId;
import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class R0 implements T {

    /* renamed from: H, reason: collision with root package name */
    public final SentryId f8651H;

    /* renamed from: L, reason: collision with root package name */
    public final SdkVersion f8652L;

    /* renamed from: M, reason: collision with root package name */
    public final TraceContext f8653M;

    /* renamed from: Q, reason: collision with root package name */
    public Date f8654Q;

    /* renamed from: X, reason: collision with root package name */
    public HashMap f8655X;

    public R0(SentryId sentryId, SdkVersion sdkVersion, TraceContext traceContext) {
        this.f8651H = sentryId;
        this.f8652L = sdkVersion;
        this.f8653M = traceContext;
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        SentryId sentryId = this.f8651H;
        if (sentryId != null) {
            objectWriter.H(SentryBaseEvent.JsonKeys.EVENT_ID).v(iLogger, sentryId);
        }
        SdkVersion sdkVersion = this.f8652L;
        if (sdkVersion != null) {
            objectWriter.H(SentryBaseEvent.JsonKeys.SDK).v(iLogger, sdkVersion);
        }
        TraceContext traceContext = this.f8653M;
        if (traceContext != null) {
            objectWriter.H("trace").v(iLogger, traceContext);
        }
        if (this.f8654Q != null) {
            objectWriter.H("sent_at").v(iLogger, R6.c(this.f8654Q));
        }
        HashMap hashMap = this.f8655X;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                Object obj = this.f8655X.get(str);
                objectWriter.H(str);
                objectWriter.v(iLogger, obj);
            }
        }
        objectWriter.f();
    }
}
