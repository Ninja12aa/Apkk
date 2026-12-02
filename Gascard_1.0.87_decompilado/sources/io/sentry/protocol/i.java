package io.sentry.protocol;

import B.AbstractC0025m0;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.T;
import io.sentry.protocol.User;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i implements T {

    /* renamed from: H, reason: collision with root package name */
    public String f10114H;

    /* renamed from: L, reason: collision with root package name */
    public Integer f10115L;

    /* renamed from: M, reason: collision with root package name */
    public String f10116M;

    /* renamed from: Q, reason: collision with root package name */
    public String f10117Q;

    /* renamed from: X, reason: collision with root package name */
    public Integer f10118X;

    /* renamed from: Y, reason: collision with root package name */
    public String f10119Y;

    /* renamed from: Z, reason: collision with root package name */
    public Boolean f10120Z;

    /* renamed from: a0, reason: collision with root package name */
    public String f10121a0;

    /* renamed from: b0, reason: collision with root package name */
    public String f10122b0;

    /* renamed from: c0, reason: collision with root package name */
    public ConcurrentHashMap f10123c0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i.class == obj.getClass()) {
            i iVar = (i) obj;
            if (io.sentry.util.a.h(this.f10114H, iVar.f10114H) && io.sentry.util.a.h(this.f10115L, iVar.f10115L) && io.sentry.util.a.h(this.f10116M, iVar.f10116M) && io.sentry.util.a.h(this.f10117Q, iVar.f10117Q) && io.sentry.util.a.h(this.f10118X, iVar.f10118X) && io.sentry.util.a.h(this.f10119Y, iVar.f10119Y) && io.sentry.util.a.h(this.f10120Z, iVar.f10120Z) && io.sentry.util.a.h(this.f10121a0, iVar.f10121a0) && io.sentry.util.a.h(this.f10122b0, iVar.f10122b0)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f10114H, this.f10115L, this.f10116M, this.f10117Q, this.f10118X, this.f10119Y, this.f10120Z, this.f10121a0, this.f10122b0});
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        if (this.f10114H != null) {
            objectWriter.H("name").q(this.f10114H);
        }
        if (this.f10115L != null) {
            objectWriter.H(User.JsonKeys.ID).k(this.f10115L);
        }
        if (this.f10116M != null) {
            objectWriter.H("vendor_id").q(this.f10116M);
        }
        if (this.f10117Q != null) {
            objectWriter.H("vendor_name").q(this.f10117Q);
        }
        if (this.f10118X != null) {
            objectWriter.H("memory_size").k(this.f10118X);
        }
        if (this.f10119Y != null) {
            objectWriter.H("api_type").q(this.f10119Y);
        }
        if (this.f10120Z != null) {
            objectWriter.H("multi_threaded_rendering").A(this.f10120Z);
        }
        if (this.f10121a0 != null) {
            objectWriter.H("version").q(this.f10121a0);
        }
        if (this.f10122b0 != null) {
            objectWriter.H("npot_support").q(this.f10122b0);
        }
        ConcurrentHashMap concurrentHashMap = this.f10123c0;
        if (concurrentHashMap != null) {
            for (K k6 : concurrentHashMap.keySet()) {
                AbstractC0025m0.z(this.f10123c0, k6, objectWriter, k6, iLogger);
            }
        }
        objectWriter.f();
    }
}
