package io.sentry.protocol;

import B.AbstractC0025m0;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.T;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Request implements T {

    /* renamed from: H, reason: collision with root package name */
    public String f10023H;

    /* renamed from: L, reason: collision with root package name */
    public String f10024L;

    /* renamed from: M, reason: collision with root package name */
    public String f10025M;

    /* renamed from: Q, reason: collision with root package name */
    public Object f10026Q;

    /* renamed from: X, reason: collision with root package name */
    public String f10027X;

    /* renamed from: Y, reason: collision with root package name */
    public ConcurrentHashMap f10028Y;

    /* renamed from: Z, reason: collision with root package name */
    public ConcurrentHashMap f10029Z;

    /* renamed from: a0, reason: collision with root package name */
    public Long f10030a0;

    /* renamed from: b0, reason: collision with root package name */
    public ConcurrentHashMap f10031b0;

    /* renamed from: c0, reason: collision with root package name */
    public String f10032c0;

    /* renamed from: d0, reason: collision with root package name */
    public String f10033d0;

    /* renamed from: e0, reason: collision with root package name */
    public ConcurrentHashMap f10034e0;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && Request.class == obj.getClass()) {
                Request request = (Request) obj;
                if (io.sentry.util.a.h(this.f10023H, request.f10023H) && io.sentry.util.a.h(this.f10024L, request.f10024L) && io.sentry.util.a.h(this.f10025M, request.f10025M) && io.sentry.util.a.h(this.f10027X, request.f10027X) && io.sentry.util.a.h(this.f10028Y, request.f10028Y) && io.sentry.util.a.h(this.f10029Z, request.f10029Z) && io.sentry.util.a.h(this.f10030a0, request.f10030a0) && io.sentry.util.a.h(this.f10032c0, request.f10032c0) && io.sentry.util.a.h(this.f10033d0, request.f10033d0)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f10023H, this.f10024L, this.f10025M, this.f10027X, this.f10028Y, this.f10029Z, this.f10030a0, this.f10032c0, this.f10033d0});
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        if (this.f10023H != null) {
            objectWriter.H("url").q(this.f10023H);
        }
        if (this.f10024L != null) {
            objectWriter.H("method").q(this.f10024L);
        }
        if (this.f10025M != null) {
            objectWriter.H("query_string").q(this.f10025M);
        }
        if (this.f10026Q != null) {
            objectWriter.H("data").v(iLogger, this.f10026Q);
        }
        if (this.f10027X != null) {
            objectWriter.H("cookies").q(this.f10027X);
        }
        if (this.f10028Y != null) {
            objectWriter.H("headers").v(iLogger, this.f10028Y);
        }
        if (this.f10029Z != null) {
            objectWriter.H("env").v(iLogger, this.f10029Z);
        }
        if (this.f10031b0 != null) {
            objectWriter.H("other").v(iLogger, this.f10031b0);
        }
        if (this.f10032c0 != null) {
            objectWriter.H("fragment").v(iLogger, this.f10032c0);
        }
        if (this.f10030a0 != null) {
            objectWriter.H("body_size").v(iLogger, this.f10030a0);
        }
        if (this.f10033d0 != null) {
            objectWriter.H("api_target").v(iLogger, this.f10033d0);
        }
        ConcurrentHashMap concurrentHashMap = this.f10034e0;
        if (concurrentHashMap != null) {
            for (K k6 : concurrentHashMap.keySet()) {
                AbstractC0025m0.z(this.f10034e0, k6, objectWriter, k6, iLogger);
            }
        }
        objectWriter.f();
    }
}
