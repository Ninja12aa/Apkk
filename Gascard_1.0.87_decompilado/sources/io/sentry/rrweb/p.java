package io.sentry.rrweb;

import B.AbstractC0025m0;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.T;
import io.sentry.rrweb.RRWebEvent;
import io.sentry.rrweb.RRWebOptionsEvent;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class p extends RRWebEvent implements T {

    /* renamed from: H, reason: collision with root package name */
    public String f10292H;

    /* renamed from: L, reason: collision with root package name */
    public int f10293L;

    /* renamed from: M, reason: collision with root package name */
    public long f10294M;

    /* renamed from: Q, reason: collision with root package name */
    public long f10295Q;

    /* renamed from: X, reason: collision with root package name */
    public String f10296X;

    /* renamed from: Y, reason: collision with root package name */
    public String f10297Y;

    /* renamed from: Z, reason: collision with root package name */
    public int f10298Z;

    /* renamed from: a0, reason: collision with root package name */
    public int f10299a0;

    /* renamed from: b0, reason: collision with root package name */
    public int f10300b0;

    /* renamed from: c0, reason: collision with root package name */
    public String f10301c0;

    /* renamed from: d0, reason: collision with root package name */
    public int f10302d0;

    /* renamed from: e0, reason: collision with root package name */
    public int f10303e0;

    /* renamed from: f0, reason: collision with root package name */
    public int f10304f0;

    /* renamed from: g0, reason: collision with root package name */
    public HashMap f10305g0;
    public ConcurrentHashMap h0;

    /* renamed from: i0, reason: collision with root package name */
    public ConcurrentHashMap f10306i0;

    public p() {
        super(RRWebEventType.Custom);
        this.f10296X = "h264";
        this.f10297Y = "mp4";
        this.f10301c0 = "constant";
        this.f10292H = "video";
    }

    @Override // io.sentry.rrweb.RRWebEvent
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        p pVar = (p) obj;
        if (this.f10293L == pVar.f10293L && this.f10294M == pVar.f10294M && this.f10295Q == pVar.f10295Q && this.f10298Z == pVar.f10298Z && this.f10299a0 == pVar.f10299a0 && this.f10300b0 == pVar.f10300b0 && this.f10302d0 == pVar.f10302d0 && this.f10303e0 == pVar.f10303e0 && this.f10304f0 == pVar.f10304f0 && io.sentry.util.a.h(this.f10292H, pVar.f10292H) && io.sentry.util.a.h(this.f10296X, pVar.f10296X) && io.sentry.util.a.h(this.f10297Y, pVar.f10297Y) && io.sentry.util.a.h(this.f10301c0, pVar.f10301c0)) {
            return true;
        }
        return false;
    }

    @Override // io.sentry.rrweb.RRWebEvent
    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(super.hashCode()), this.f10292H, Integer.valueOf(this.f10293L), Long.valueOf(this.f10294M), Long.valueOf(this.f10295Q), this.f10296X, this.f10297Y, Integer.valueOf(this.f10298Z), Integer.valueOf(this.f10299a0), Integer.valueOf(this.f10300b0), this.f10301c0, Integer.valueOf(this.f10302d0), Integer.valueOf(this.f10303e0), Integer.valueOf(this.f10304f0)});
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        new RRWebEvent.Serializer().serialize(this, objectWriter, iLogger);
        objectWriter.H("data");
        objectWriter.d();
        objectWriter.H(RRWebEvent.JsonKeys.TAG).q(this.f10292H);
        objectWriter.H(RRWebOptionsEvent.JsonKeys.PAYLOAD);
        objectWriter.d();
        objectWriter.H("segmentId").h(this.f10293L);
        objectWriter.H("size").h(this.f10294M);
        objectWriter.H("duration").h(this.f10295Q);
        objectWriter.H("encoding").q(this.f10296X);
        objectWriter.H("container").q(this.f10297Y);
        objectWriter.H("height").h(this.f10298Z);
        objectWriter.H("width").h(this.f10299a0);
        objectWriter.H("frameCount").h(this.f10300b0);
        objectWriter.H("frameRate").h(this.f10302d0);
        objectWriter.H("frameRateType").q(this.f10301c0);
        objectWriter.H("left").h(this.f10303e0);
        objectWriter.H("top").h(this.f10304f0);
        ConcurrentHashMap concurrentHashMap = this.h0;
        if (concurrentHashMap != null) {
            for (K k6 : concurrentHashMap.keySet()) {
                AbstractC0025m0.z(this.h0, k6, objectWriter, k6, iLogger);
            }
        }
        objectWriter.f();
        ConcurrentHashMap concurrentHashMap2 = this.f10306i0;
        if (concurrentHashMap2 != null) {
            for (K k7 : concurrentHashMap2.keySet()) {
                AbstractC0025m0.z(this.f10306i0, k7, objectWriter, k7, iLogger);
            }
        }
        objectWriter.f();
        HashMap hashMap = this.f10305g0;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                Object obj = this.f10305g0.get(str);
                objectWriter.H(str);
                objectWriter.v(iLogger, obj);
            }
        }
        objectWriter.f();
    }
}
