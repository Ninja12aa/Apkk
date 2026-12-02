package io.sentry.rrweb;

import B.AbstractC0025m0;
import io.sentry.Breadcrumb;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.SentryLevel;
import io.sentry.T;
import io.sentry.rrweb.RRWebEvent;
import io.sentry.rrweb.RRWebOptionsEvent;
import j$.util.concurrent.ConcurrentHashMap;
import java.math.BigDecimal;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b extends RRWebEvent implements T {

    /* renamed from: H, reason: collision with root package name */
    public String f10251H;

    /* renamed from: L, reason: collision with root package name */
    public double f10252L;

    /* renamed from: M, reason: collision with root package name */
    public String f10253M;

    /* renamed from: Q, reason: collision with root package name */
    public String f10254Q;

    /* renamed from: X, reason: collision with root package name */
    public String f10255X;

    /* renamed from: Y, reason: collision with root package name */
    public SentryLevel f10256Y;

    /* renamed from: Z, reason: collision with root package name */
    public ConcurrentHashMap f10257Z;

    /* renamed from: a0, reason: collision with root package name */
    public HashMap f10258a0;

    /* renamed from: b0, reason: collision with root package name */
    public ConcurrentHashMap f10259b0;

    /* renamed from: c0, reason: collision with root package name */
    public ConcurrentHashMap f10260c0;

    public b() {
        super(RRWebEventType.Custom);
        this.f10251H = "breadcrumb";
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        new RRWebEvent.Serializer().serialize(this, objectWriter, iLogger);
        objectWriter.H("data");
        objectWriter.d();
        objectWriter.H(RRWebEvent.JsonKeys.TAG).q(this.f10251H);
        objectWriter.H(RRWebOptionsEvent.JsonKeys.PAYLOAD);
        objectWriter.d();
        if (this.f10253M != null) {
            objectWriter.H("type").q(this.f10253M);
        }
        objectWriter.H("timestamp").v(iLogger, BigDecimal.valueOf(this.f10252L));
        if (this.f10254Q != null) {
            objectWriter.H(Breadcrumb.JsonKeys.CATEGORY).q(this.f10254Q);
        }
        if (this.f10255X != null) {
            objectWriter.H("message").q(this.f10255X);
        }
        if (this.f10256Y != null) {
            objectWriter.H("level").v(iLogger, this.f10256Y);
        }
        if (this.f10257Z != null) {
            objectWriter.H("data").v(iLogger, this.f10257Z);
        }
        ConcurrentHashMap concurrentHashMap = this.f10259b0;
        if (concurrentHashMap != null) {
            for (K k6 : concurrentHashMap.keySet()) {
                AbstractC0025m0.z(this.f10259b0, k6, objectWriter, k6, iLogger);
            }
        }
        objectWriter.f();
        ConcurrentHashMap concurrentHashMap2 = this.f10260c0;
        if (concurrentHashMap2 != null) {
            for (K k7 : concurrentHashMap2.keySet()) {
                AbstractC0025m0.z(this.f10260c0, k7, objectWriter, k7, iLogger);
            }
        }
        objectWriter.f();
        HashMap hashMap = this.f10258a0;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                Object obj = this.f10258a0.get(str);
                objectWriter.H(str);
                objectWriter.v(iLogger, obj);
            }
        }
        objectWriter.f();
    }
}
