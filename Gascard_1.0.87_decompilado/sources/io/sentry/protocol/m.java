package io.sentry.protocol;

import B.AbstractC0025m0;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.T;
import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class m implements T {

    /* renamed from: H, reason: collision with root package name */
    public String f10146H;

    /* renamed from: L, reason: collision with root package name */
    public ConcurrentHashMap f10147L;

    /* renamed from: M, reason: collision with root package name */
    public Integer f10148M;

    /* renamed from: Q, reason: collision with root package name */
    public Long f10149Q;

    /* renamed from: X, reason: collision with root package name */
    public Object f10150X;

    /* renamed from: Y, reason: collision with root package name */
    public ConcurrentHashMap f10151Y;

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        if (this.f10146H != null) {
            objectWriter.H("cookies").q(this.f10146H);
        }
        if (this.f10147L != null) {
            objectWriter.H("headers").v(iLogger, this.f10147L);
        }
        if (this.f10148M != null) {
            objectWriter.H("status_code").v(iLogger, this.f10148M);
        }
        if (this.f10149Q != null) {
            objectWriter.H("body_size").v(iLogger, this.f10149Q);
        }
        if (this.f10150X != null) {
            objectWriter.H("data").v(iLogger, this.f10150X);
        }
        ConcurrentHashMap concurrentHashMap = this.f10151Y;
        if (concurrentHashMap != null) {
            for (K k6 : concurrentHashMap.keySet()) {
                AbstractC0025m0.z(this.f10151Y, k6, objectWriter, k6, iLogger);
            }
        }
        objectWriter.f();
    }
}
