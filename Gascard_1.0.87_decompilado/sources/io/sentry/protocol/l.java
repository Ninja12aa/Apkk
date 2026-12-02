package io.sentry.protocol;

import B.AbstractC0025m0;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.T;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l implements T {

    /* renamed from: H, reason: collision with root package name */
    public String f10139H;

    /* renamed from: L, reason: collision with root package name */
    public String f10140L;

    /* renamed from: M, reason: collision with root package name */
    public String f10141M;

    /* renamed from: Q, reason: collision with root package name */
    public String f10142Q;

    /* renamed from: X, reason: collision with root package name */
    public String f10143X;

    /* renamed from: Y, reason: collision with root package name */
    public Boolean f10144Y;

    /* renamed from: Z, reason: collision with root package name */
    public ConcurrentHashMap f10145Z;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l.class == obj.getClass()) {
            l lVar = (l) obj;
            if (io.sentry.util.a.h(this.f10139H, lVar.f10139H) && io.sentry.util.a.h(this.f10140L, lVar.f10140L) && io.sentry.util.a.h(this.f10141M, lVar.f10141M) && io.sentry.util.a.h(this.f10142Q, lVar.f10142Q) && io.sentry.util.a.h(this.f10143X, lVar.f10143X) && io.sentry.util.a.h(this.f10144Y, lVar.f10144Y)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f10139H, this.f10140L, this.f10141M, this.f10142Q, this.f10143X, this.f10144Y});
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        if (this.f10139H != null) {
            objectWriter.H("name").q(this.f10139H);
        }
        if (this.f10140L != null) {
            objectWriter.H("version").q(this.f10140L);
        }
        if (this.f10141M != null) {
            objectWriter.H("raw_description").q(this.f10141M);
        }
        if (this.f10142Q != null) {
            objectWriter.H("build").q(this.f10142Q);
        }
        if (this.f10143X != null) {
            objectWriter.H("kernel_version").q(this.f10143X);
        }
        if (this.f10144Y != null) {
            objectWriter.H("rooted").A(this.f10144Y);
        }
        ConcurrentHashMap concurrentHashMap = this.f10145Z;
        if (concurrentHashMap != null) {
            for (K k6 : concurrentHashMap.keySet()) {
                AbstractC0025m0.z(this.f10145Z, k6, objectWriter, k6, iLogger);
            }
        }
        objectWriter.f();
    }
}
