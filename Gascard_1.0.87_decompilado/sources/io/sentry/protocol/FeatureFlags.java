package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.T;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class FeatureFlags implements T {

    /* renamed from: H, reason: collision with root package name */
    public final List f10006H;

    /* renamed from: L, reason: collision with root package name */
    public ConcurrentHashMap f10007L;

    public FeatureFlags(List list) {
        this.f10006H = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && FeatureFlags.class == obj.getClass()) {
            return io.sentry.util.a.h(this.f10006H, ((FeatureFlags) obj).f10006H);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f10006H});
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        objectWriter.H("values").v(iLogger, this.f10006H);
        ConcurrentHashMap concurrentHashMap = this.f10007L;
        if (concurrentHashMap != null) {
            for (K k6 : concurrentHashMap.keySet()) {
                objectWriter.H(k6).v(iLogger, this.f10007L.get(k6));
            }
        }
        objectWriter.f();
    }
}
