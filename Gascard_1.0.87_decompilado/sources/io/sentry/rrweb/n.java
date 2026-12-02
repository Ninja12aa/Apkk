package io.sentry.rrweb;

import B.AbstractC0025m0;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.T;
import io.sentry.rrweb.RRWebEvent;
import io.sentry.rrweb.RRWebOptionsEvent;
import j$.util.concurrent.ConcurrentHashMap;
import java.math.BigDecimal;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class n extends RRWebEvent implements T {

    /* renamed from: H, reason: collision with root package name */
    public String f10283H;

    /* renamed from: L, reason: collision with root package name */
    public String f10284L;

    /* renamed from: M, reason: collision with root package name */
    public String f10285M;

    /* renamed from: Q, reason: collision with root package name */
    public double f10286Q;

    /* renamed from: X, reason: collision with root package name */
    public double f10287X;

    /* renamed from: Y, reason: collision with root package name */
    public ConcurrentHashMap f10288Y;

    /* renamed from: Z, reason: collision with root package name */
    public HashMap f10289Z;

    /* renamed from: a0, reason: collision with root package name */
    public ConcurrentHashMap f10290a0;

    /* renamed from: b0, reason: collision with root package name */
    public ConcurrentHashMap f10291b0;

    public n() {
        super(RRWebEventType.Custom);
        this.f10283H = "performanceSpan";
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        new RRWebEvent.Serializer().serialize(this, objectWriter, iLogger);
        objectWriter.H("data");
        objectWriter.d();
        objectWriter.H(RRWebEvent.JsonKeys.TAG).q(this.f10283H);
        objectWriter.H(RRWebOptionsEvent.JsonKeys.PAYLOAD);
        objectWriter.d();
        if (this.f10284L != null) {
            objectWriter.H("op").q(this.f10284L);
        }
        if (this.f10285M != null) {
            objectWriter.H("description").q(this.f10285M);
        }
        objectWriter.H("startTimestamp").v(iLogger, BigDecimal.valueOf(this.f10286Q));
        objectWriter.H("endTimestamp").v(iLogger, BigDecimal.valueOf(this.f10287X));
        if (this.f10288Y != null) {
            objectWriter.H("data").v(iLogger, this.f10288Y);
        }
        ConcurrentHashMap concurrentHashMap = this.f10290a0;
        if (concurrentHashMap != null) {
            for (K k6 : concurrentHashMap.keySet()) {
                AbstractC0025m0.z(this.f10290a0, k6, objectWriter, k6, iLogger);
            }
        }
        objectWriter.f();
        ConcurrentHashMap concurrentHashMap2 = this.f10291b0;
        if (concurrentHashMap2 != null) {
            for (K k7 : concurrentHashMap2.keySet()) {
                AbstractC0025m0.z(this.f10291b0, k7, objectWriter, k7, iLogger);
            }
        }
        objectWriter.f();
        HashMap hashMap = this.f10289Z;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                Object obj = this.f10289Z.get(str);
                objectWriter.H(str);
                objectWriter.v(iLogger, obj);
            }
        }
        objectWriter.f();
    }
}
