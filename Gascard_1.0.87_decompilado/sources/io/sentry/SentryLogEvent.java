package io.sentry;

import O2.R6;
import io.sentry.protocol.SentryId;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class SentryLogEvent implements T {

    /* renamed from: H, reason: collision with root package name */
    public SentryId f8691H;

    /* renamed from: L, reason: collision with root package name */
    public SpanId f8692L;

    /* renamed from: M, reason: collision with root package name */
    public Double f8693M;

    /* renamed from: Q, reason: collision with root package name */
    public String f8694Q;

    /* renamed from: X, reason: collision with root package name */
    public i1 f8695X;

    /* renamed from: Y, reason: collision with root package name */
    public Integer f8696Y;

    /* renamed from: Z, reason: collision with root package name */
    public Map f8697Z;

    /* renamed from: a0, reason: collision with root package name */
    public HashMap f8698a0;

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        objectWriter.H("timestamp").v(iLogger, R6.a(this.f8693M.doubleValue()));
        objectWriter.H("trace_id").v(iLogger, this.f8691H);
        if (this.f8692L != null) {
            objectWriter.H("span_id").v(iLogger, this.f8692L);
        }
        objectWriter.H("body").q(this.f8694Q);
        objectWriter.H("level").v(iLogger, this.f8695X);
        if (this.f8696Y != null) {
            objectWriter.H("severity_number").v(iLogger, this.f8696Y);
        }
        if (this.f8697Z != null) {
            objectWriter.H("attributes").v(iLogger, this.f8697Z);
        }
        HashMap hashMap = this.f8698a0;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                objectWriter.H(str).v(iLogger, this.f8698a0.get(str));
            }
        }
        objectWriter.f();
    }
}
