package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.T;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class SentryException implements T {

    /* renamed from: H, reason: collision with root package name */
    public String f10035H;

    /* renamed from: L, reason: collision with root package name */
    public String f10036L;

    /* renamed from: M, reason: collision with root package name */
    public String f10037M;

    /* renamed from: Q, reason: collision with root package name */
    public Long f10038Q;

    /* renamed from: X, reason: collision with root package name */
    public t f10039X;

    /* renamed from: Y, reason: collision with root package name */
    public k f10040Y;

    /* renamed from: Z, reason: collision with root package name */
    public HashMap f10041Z;

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        if (this.f10035H != null) {
            objectWriter.H("type").q(this.f10035H);
        }
        if (this.f10036L != null) {
            objectWriter.H("value").q(this.f10036L);
        }
        if (this.f10037M != null) {
            objectWriter.H("module").q(this.f10037M);
        }
        if (this.f10038Q != null) {
            objectWriter.H("thread_id").k(this.f10038Q);
        }
        if (this.f10039X != null) {
            objectWriter.H("stacktrace").v(iLogger, this.f10039X);
        }
        if (this.f10040Y != null) {
            objectWriter.H("mechanism").v(iLogger, this.f10040Y);
        }
        HashMap hashMap = this.f10041Z;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                objectWriter.H(str).v(iLogger, this.f10041Z.get(str));
            }
        }
        objectWriter.f();
    }
}
