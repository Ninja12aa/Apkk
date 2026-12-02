package io.sentry;

import B.AbstractC0025m0;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f1 implements T {

    /* renamed from: H, reason: collision with root package name */
    public int f9886H;

    /* renamed from: L, reason: collision with root package name */
    public String f9887L;

    /* renamed from: M, reason: collision with root package name */
    public String f9888M;

    /* renamed from: Q, reason: collision with root package name */
    public String f9889Q;

    /* renamed from: X, reason: collision with root package name */
    public Long f9890X;

    /* renamed from: Y, reason: collision with root package name */
    public ConcurrentHashMap f9891Y;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f1.class == obj.getClass()) {
            return io.sentry.util.a.h(this.f9887L, ((f1) obj).f9887L);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f9887L});
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        objectWriter.H("type").h(this.f9886H);
        if (this.f9887L != null) {
            objectWriter.H("address").q(this.f9887L);
        }
        if (this.f9888M != null) {
            objectWriter.H("package_name").q(this.f9888M);
        }
        if (this.f9889Q != null) {
            objectWriter.H("class_name").q(this.f9889Q);
        }
        if (this.f9890X != null) {
            objectWriter.H("thread_id").k(this.f9890X);
        }
        ConcurrentHashMap concurrentHashMap = this.f9891Y;
        if (concurrentHashMap != null) {
            for (K k6 : concurrentHashMap.keySet()) {
                AbstractC0025m0.z(this.f9891Y, k6, objectWriter, k6, iLogger);
            }
        }
        objectWriter.f();
    }
}
