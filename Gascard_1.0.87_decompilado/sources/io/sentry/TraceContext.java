package io.sentry;

import B.AbstractC0025m0;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryEvent;
import io.sentry.SentryReplayEvent;
import io.sentry.protocol.SentryId;
import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class TraceContext implements T {

    /* renamed from: H, reason: collision with root package name */
    public final SentryId f8734H;

    /* renamed from: L, reason: collision with root package name */
    public final String f8735L;

    /* renamed from: M, reason: collision with root package name */
    public final String f8736M;

    /* renamed from: Q, reason: collision with root package name */
    public final String f8737Q;

    /* renamed from: X, reason: collision with root package name */
    public final String f8738X;

    /* renamed from: Y, reason: collision with root package name */
    public final String f8739Y;

    /* renamed from: Z, reason: collision with root package name */
    public final String f8740Z;

    /* renamed from: a0, reason: collision with root package name */
    public final String f8741a0;

    /* renamed from: b0, reason: collision with root package name */
    public final String f8742b0;

    /* renamed from: c0, reason: collision with root package name */
    public final SentryId f8743c0;

    /* renamed from: d0, reason: collision with root package name */
    public ConcurrentHashMap f8744d0;

    public TraceContext(SentryId sentryId, String str, String str2, String str3, String str4, String str5, String str6, String str7, SentryId sentryId2, String str8) {
        this.f8734H = sentryId;
        this.f8735L = str;
        this.f8736M = str2;
        this.f8737Q = str3;
        this.f8738X = str4;
        this.f8739Y = str5;
        this.f8740Z = str6;
        this.f8742b0 = str7;
        this.f8743c0 = sentryId2;
        this.f8741a0 = str8;
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        objectWriter.H("trace_id").v(iLogger, this.f8734H);
        objectWriter.H("public_key").q(this.f8735L);
        String str = this.f8736M;
        if (str != null) {
            objectWriter.H("release").q(str);
        }
        String str2 = this.f8737Q;
        if (str2 != null) {
            objectWriter.H(SentryBaseEvent.JsonKeys.ENVIRONMENT).q(str2);
        }
        String str3 = this.f8738X;
        if (str3 != null) {
            objectWriter.H("user_id").q(str3);
        }
        String str4 = this.f8739Y;
        if (str4 != null) {
            objectWriter.H(SentryEvent.JsonKeys.TRANSACTION).q(str4);
        }
        String str5 = this.f8740Z;
        if (str5 != null) {
            objectWriter.H("sample_rate").q(str5);
        }
        String str6 = this.f8741a0;
        if (str6 != null) {
            objectWriter.H("sample_rand").q(str6);
        }
        String str7 = this.f8742b0;
        if (str7 != null) {
            objectWriter.H("sampled").q(str7);
        }
        SentryId sentryId = this.f8743c0;
        if (sentryId != null) {
            objectWriter.H(SentryReplayEvent.JsonKeys.REPLAY_ID).v(iLogger, sentryId);
        }
        ConcurrentHashMap concurrentHashMap = this.f8744d0;
        if (concurrentHashMap != null) {
            for (K k6 : concurrentHashMap.keySet()) {
                AbstractC0025m0.z(this.f8744d0, k6, objectWriter, k6, iLogger);
            }
        }
        objectWriter.f();
    }
}
