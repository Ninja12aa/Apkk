package io.sentry.profilemeasurements;

import B.AbstractC0025m0;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.T;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a implements T {

    /* renamed from: H, reason: collision with root package name */
    public ConcurrentHashMap f9994H;

    /* renamed from: L, reason: collision with root package name */
    public String f9995L;

    /* renamed from: M, reason: collision with root package name */
    public Collection f9996M;

    public a(String str, AbstractCollection abstractCollection) {
        this.f9995L = str;
        this.f9996M = abstractCollection;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (io.sentry.util.a.h(this.f9994H, aVar.f9994H) && this.f9995L.equals(aVar.f9995L) && new ArrayList(this.f9996M).equals(new ArrayList(aVar.f9996M))) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f9994H, this.f9995L, this.f9996M});
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        objectWriter.H("unit").v(iLogger, this.f9995L);
        objectWriter.H("values").v(iLogger, this.f9996M);
        ConcurrentHashMap concurrentHashMap = this.f9994H;
        if (concurrentHashMap != null) {
            for (K k6 : concurrentHashMap.keySet()) {
                AbstractC0025m0.z(this.f9994H, k6, objectWriter, k6, iLogger);
            }
        }
        objectWriter.f();
    }
}
