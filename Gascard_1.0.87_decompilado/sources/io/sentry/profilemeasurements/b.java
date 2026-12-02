package io.sentry.profilemeasurements;

import B.AbstractC0025m0;
import O2.R6;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.T;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b implements T {

    /* renamed from: H, reason: collision with root package name */
    public ConcurrentHashMap f9997H;

    /* renamed from: L, reason: collision with root package name */
    public double f9998L;

    /* renamed from: M, reason: collision with root package name */
    public String f9999M;

    /* renamed from: Q, reason: collision with root package name */
    public double f10000Q;

    public b(Long l4, Number number, long j) {
        this.f9999M = l4.toString();
        this.f10000Q = number.doubleValue();
        this.f9998L = j / 1.0E9d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && b.class == obj.getClass()) {
                b bVar = (b) obj;
                if (io.sentry.util.a.h(this.f9997H, bVar.f9997H) && this.f9999M.equals(bVar.f9999M) && this.f10000Q == bVar.f10000Q && this.f9998L == bVar.f9998L) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f9997H, this.f9999M, Double.valueOf(this.f10000Q)});
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        objectWriter.H("value").v(iLogger, Double.valueOf(this.f10000Q));
        objectWriter.H("elapsed_since_start_ns").v(iLogger, this.f9999M);
        objectWriter.H("timestamp").v(iLogger, R6.a(this.f9998L));
        ConcurrentHashMap concurrentHashMap = this.f9997H;
        if (concurrentHashMap != null) {
            for (K k6 : concurrentHashMap.keySet()) {
                AbstractC0025m0.z(this.f9997H, k6, objectWriter, k6, iLogger);
            }
        }
        objectWriter.f();
    }
}
