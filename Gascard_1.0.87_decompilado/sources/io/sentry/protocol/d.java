package io.sentry.protocol;

import B.AbstractC0025m0;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.T;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d implements T {

    /* renamed from: H, reason: collision with root package name */
    public String f10075H;

    /* renamed from: L, reason: collision with root package name */
    public String f10076L;

    /* renamed from: M, reason: collision with root package name */
    public ConcurrentHashMap f10077M;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d.class == obj.getClass()) {
            d dVar = (d) obj;
            if (io.sentry.util.a.h(this.f10075H, dVar.f10075H) && io.sentry.util.a.h(this.f10076L, dVar.f10076L)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f10075H, this.f10076L});
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        if (this.f10075H != null) {
            objectWriter.H("name").q(this.f10075H);
        }
        if (this.f10076L != null) {
            objectWriter.H("version").q(this.f10076L);
        }
        ConcurrentHashMap concurrentHashMap = this.f10077M;
        if (concurrentHashMap != null) {
            for (K k6 : concurrentHashMap.keySet()) {
                AbstractC0025m0.z(this.f10077M, k6, objectWriter, k6, iLogger);
            }
        }
        objectWriter.f();
    }
}
