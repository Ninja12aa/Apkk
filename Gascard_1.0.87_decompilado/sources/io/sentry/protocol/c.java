package io.sentry.protocol;

import B.AbstractC0025m0;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.T;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements T {

    /* renamed from: H, reason: collision with root package name */
    public Long f10063H;

    /* renamed from: L, reason: collision with root package name */
    public Double f10064L;

    /* renamed from: M, reason: collision with root package name */
    public Long f10065M;

    /* renamed from: Q, reason: collision with root package name */
    public Double f10066Q;

    /* renamed from: X, reason: collision with root package name */
    public Long f10067X;

    /* renamed from: Y, reason: collision with root package name */
    public Double f10068Y;

    /* renamed from: Z, reason: collision with root package name */
    public Long f10069Z;

    /* renamed from: a0, reason: collision with root package name */
    public Long f10070a0;

    /* renamed from: b0, reason: collision with root package name */
    public Long f10071b0;

    /* renamed from: c0, reason: collision with root package name */
    public Long f10072c0;

    /* renamed from: d0, reason: collision with root package name */
    public Long f10073d0;

    /* renamed from: e0, reason: collision with root package name */
    public ConcurrentHashMap f10074e0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            c cVar = (c) obj;
            if (io.sentry.util.a.h(this.f10063H, cVar.f10063H) && io.sentry.util.a.h(this.f10064L, cVar.f10064L) && io.sentry.util.a.h(this.f10065M, cVar.f10065M) && io.sentry.util.a.h(this.f10066Q, cVar.f10066Q) && io.sentry.util.a.h(this.f10067X, cVar.f10067X) && io.sentry.util.a.h(this.f10068Y, cVar.f10068Y) && io.sentry.util.a.h(this.f10069Z, cVar.f10069Z) && io.sentry.util.a.h(this.f10070a0, cVar.f10070a0) && io.sentry.util.a.h(this.f10071b0, cVar.f10071b0) && io.sentry.util.a.h(this.f10072c0, cVar.f10072c0) && io.sentry.util.a.h(this.f10073d0, cVar.f10073d0)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f10063H, this.f10064L, this.f10065M, this.f10066Q, this.f10067X, this.f10068Y, this.f10069Z, this.f10070a0, this.f10071b0, this.f10072c0, this.f10073d0});
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        if (this.f10063H != null) {
            objectWriter.H("gc.total_count").k(this.f10063H);
        }
        if (this.f10064L != null) {
            objectWriter.H("gc.total_time").k(this.f10064L);
        }
        if (this.f10065M != null) {
            objectWriter.H("gc.blocking_count").k(this.f10065M);
        }
        if (this.f10066Q != null) {
            objectWriter.H("gc.blocking_time").k(this.f10066Q);
        }
        if (this.f10067X != null) {
            objectWriter.H("gc.pre_oome_count").k(this.f10067X);
        }
        if (this.f10068Y != null) {
            objectWriter.H("gc.waiting_time").k(this.f10068Y);
        }
        if (this.f10069Z != null) {
            objectWriter.H("memory.free").k(this.f10069Z);
        }
        if (this.f10070a0 != null) {
            objectWriter.H("memory.free_until_gc").k(this.f10070a0);
        }
        if (this.f10071b0 != null) {
            objectWriter.H("memory.free_until_oome").k(this.f10071b0);
        }
        if (this.f10072c0 != null) {
            objectWriter.H("memory.total").k(this.f10072c0);
        }
        if (this.f10073d0 != null) {
            objectWriter.H("memory.max").k(this.f10073d0);
        }
        ConcurrentHashMap concurrentHashMap = this.f10074e0;
        if (concurrentHashMap != null) {
            for (K k6 : concurrentHashMap.keySet()) {
                AbstractC0025m0.z(this.f10074e0, k6, objectWriter, k6, iLogger);
            }
        }
        objectWriter.f();
    }
}
