package io.sentry;

import O2.R6;
import io.sentry.protocol.SentryId;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class SentryMetricsEvent implements T {

    /* renamed from: H, reason: collision with root package name */
    public SentryId f8699H;

    /* renamed from: L, reason: collision with root package name */
    public SpanId f8700L;

    /* renamed from: M, reason: collision with root package name */
    public Double f8701M;

    /* renamed from: Q, reason: collision with root package name */
    public String f8702Q;

    /* renamed from: X, reason: collision with root package name */
    public String f8703X;

    /* renamed from: Y, reason: collision with root package name */
    public String f8704Y;

    /* renamed from: Z, reason: collision with root package name */
    public Double f8705Z;

    /* renamed from: a0, reason: collision with root package name */
    public Map f8706a0;

    /* renamed from: b0, reason: collision with root package name */
    public HashMap f8707b0;

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        objectWriter.H("timestamp").v(iLogger, R6.a(this.f8701M.doubleValue()));
        objectWriter.H("type").q(this.f8704Y);
        objectWriter.H("name").q(this.f8702Q);
        objectWriter.H("value").k(this.f8705Z);
        objectWriter.H("trace_id").v(iLogger, this.f8699H);
        if (this.f8700L != null) {
            objectWriter.H("span_id").v(iLogger, this.f8700L);
        }
        if (this.f8703X != null) {
            objectWriter.H("unit").v(iLogger, this.f8703X);
        }
        if (this.f8706a0 != null) {
            objectWriter.H("attributes").v(iLogger, this.f8706a0);
        }
        HashMap hashMap = this.f8707b0;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                objectWriter.H(str).v(iLogger, this.f8707b0.get(str));
            }
        }
        objectWriter.f();
    }
}
