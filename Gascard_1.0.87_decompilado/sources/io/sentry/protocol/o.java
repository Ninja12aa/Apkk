package io.sentry.protocol;

import B.AbstractC0025m0;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.T;
import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class o implements T {

    /* renamed from: H, reason: collision with root package name */
    public String f10157H;

    /* renamed from: L, reason: collision with root package name */
    public String f10158L;

    /* renamed from: M, reason: collision with root package name */
    public String f10159M;

    /* renamed from: Q, reason: collision with root package name */
    public ConcurrentHashMap f10160Q;

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        if (this.f10157H != null) {
            objectWriter.H("name").q(this.f10157H);
        }
        if (this.f10158L != null) {
            objectWriter.H("version").q(this.f10158L);
        }
        if (this.f10159M != null) {
            objectWriter.H("raw_description").q(this.f10159M);
        }
        ConcurrentHashMap concurrentHashMap = this.f10160Q;
        if (concurrentHashMap != null) {
            for (K k6 : concurrentHashMap.keySet()) {
                AbstractC0025m0.z(this.f10160Q, k6, objectWriter, k6, iLogger);
            }
        }
        objectWriter.f();
    }
}
