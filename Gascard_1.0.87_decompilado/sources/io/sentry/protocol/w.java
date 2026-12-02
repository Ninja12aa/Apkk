package io.sentry.protocol;

import B.AbstractC0025m0;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.T;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class w implements T {

    /* renamed from: H, reason: collision with root package name */
    public String[] f10224H;

    /* renamed from: L, reason: collision with root package name */
    public ConcurrentHashMap f10225L;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && w.class == obj.getClass()) {
            return Arrays.equals(this.f10224H, ((w) obj).f10224H);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f10224H);
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        if (this.f10224H != null) {
            objectWriter.H("active_profiles").v(iLogger, this.f10224H);
        }
        ConcurrentHashMap concurrentHashMap = this.f10225L;
        if (concurrentHashMap != null) {
            for (K k6 : concurrentHashMap.keySet()) {
                AbstractC0025m0.z(this.f10225L, k6, objectWriter, k6, iLogger);
            }
        }
        objectWriter.f();
    }
}
