package io.sentry.protocol;

import B.AbstractC0025m0;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.T;
import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Geo implements T {

    /* renamed from: H, reason: collision with root package name */
    public String f10015H;

    /* renamed from: L, reason: collision with root package name */
    public String f10016L;

    /* renamed from: M, reason: collision with root package name */
    public String f10017M;

    /* renamed from: Q, reason: collision with root package name */
    public ConcurrentHashMap f10018Q;

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        if (this.f10015H != null) {
            objectWriter.H("city").q(this.f10015H);
        }
        if (this.f10016L != null) {
            objectWriter.H("country_code").q(this.f10016L);
        }
        if (this.f10017M != null) {
            objectWriter.H("region").q(this.f10017M);
        }
        ConcurrentHashMap concurrentHashMap = this.f10018Q;
        if (concurrentHashMap != null) {
            for (K k6 : concurrentHashMap.keySet()) {
                AbstractC0025m0.z(this.f10018Q, k6, objectWriter, k6, iLogger);
            }
        }
        objectWriter.f();
    }
}
