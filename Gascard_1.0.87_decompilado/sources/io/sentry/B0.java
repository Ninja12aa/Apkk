package io.sentry;

import io.sentry.protocol.SentryId;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class B0 implements T {

    /* renamed from: H, reason: collision with root package name */
    public SentryId f8474H;

    /* renamed from: L, reason: collision with root package name */
    public ConcurrentHashMap f8475L;

    public B0(SentryId sentryId) {
        this.f8474H = sentryId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B0)) {
            return false;
        }
        return this.f8474H.equals(((B0) obj).f8474H);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8474H});
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        objectWriter.H("profiler_id").v(iLogger, this.f8474H);
        ConcurrentHashMap concurrentHashMap = this.f8475L;
        if (concurrentHashMap != null) {
            for (K k6 : concurrentHashMap.keySet()) {
                objectWriter.H(k6).v(iLogger, this.f8475L.get(k6));
            }
        }
        objectWriter.f();
    }
}
