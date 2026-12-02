package io.sentry.protocol;

import B.AbstractC0025m0;
import O2.R6;
import io.sentry.Breadcrumb;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.SentryBaseEvent;
import io.sentry.SpanId;
import io.sentry.T;
import io.sentry.u1;
import io.sentry.w1;
import io.sentry.y1;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class q implements T {

    /* renamed from: H, reason: collision with root package name */
    public final Double f10174H;

    /* renamed from: L, reason: collision with root package name */
    public final Double f10175L;

    /* renamed from: M, reason: collision with root package name */
    public final SentryId f10176M;

    /* renamed from: Q, reason: collision with root package name */
    public final SpanId f10177Q;

    /* renamed from: X, reason: collision with root package name */
    public final SpanId f10178X;

    /* renamed from: Y, reason: collision with root package name */
    public final String f10179Y;

    /* renamed from: Z, reason: collision with root package name */
    public final String f10180Z;

    /* renamed from: a0, reason: collision with root package name */
    public final y1 f10181a0;

    /* renamed from: b0, reason: collision with root package name */
    public final String f10182b0;

    /* renamed from: c0, reason: collision with root package name */
    public final Map f10183c0;

    /* renamed from: d0, reason: collision with root package name */
    public Map f10184d0;

    /* renamed from: e0, reason: collision with root package name */
    public final Map f10185e0;

    /* renamed from: f0, reason: collision with root package name */
    public ConcurrentHashMap f10186f0;

    public q(Double d6, Double d7, SentryId sentryId, SpanId spanId, SpanId spanId2, String str, String str2, y1 y1Var, String str3, Map map, Map map2, Map map3) {
        this.f10174H = d6;
        this.f10175L = d7;
        this.f10176M = sentryId;
        this.f10177Q = spanId;
        this.f10178X = spanId2;
        this.f10179Y = str;
        this.f10180Z = str2;
        this.f10181a0 = y1Var;
        this.f10182b0 = str3;
        this.f10183c0 = map;
        this.f10185e0 = map2;
        this.f10184d0 = map3;
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        objectWriter.H("start_timestamp").v(iLogger, R6.a(this.f10174H.doubleValue()));
        Double d6 = this.f10175L;
        if (d6 != null) {
            objectWriter.H("timestamp").v(iLogger, R6.a(d6.doubleValue()));
        }
        objectWriter.H("trace_id").v(iLogger, this.f10176M);
        objectWriter.H("span_id").v(iLogger, this.f10177Q);
        SpanId spanId = this.f10178X;
        if (spanId != null) {
            objectWriter.H("parent_span_id").v(iLogger, spanId);
        }
        objectWriter.H("op").q(this.f10179Y);
        String str = this.f10180Z;
        if (str != null) {
            objectWriter.H("description").q(str);
        }
        y1 y1Var = this.f10181a0;
        if (y1Var != null) {
            objectWriter.H("status").v(iLogger, y1Var);
        }
        String str2 = this.f10182b0;
        if (str2 != null) {
            objectWriter.H(Breadcrumb.JsonKeys.ORIGIN).v(iLogger, str2);
        }
        Map map = this.f10183c0;
        if (!map.isEmpty()) {
            objectWriter.H(SentryBaseEvent.JsonKeys.TAGS).v(iLogger, map);
        }
        if (this.f10184d0 != null) {
            objectWriter.H("data").v(iLogger, this.f10184d0);
        }
        Map map2 = this.f10185e0;
        if (!map2.isEmpty()) {
            objectWriter.H("measurements").v(iLogger, map2);
        }
        ConcurrentHashMap concurrentHashMap = this.f10186f0;
        if (concurrentHashMap != null) {
            for (K k6 : concurrentHashMap.keySet()) {
                AbstractC0025m0.z(this.f10186f0, k6, objectWriter, k6, iLogger);
            }
        }
        objectWriter.f();
    }

    public q(u1 u1Var) {
        ConcurrentHashMap concurrentHashMap = u1Var.j;
        w1 w1Var = u1Var.f10382c;
        this.f10180Z = w1Var.f10466Y;
        this.f10179Y = w1Var.f10465X;
        this.f10177Q = w1Var.f10462L;
        this.f10178X = w1Var.f10463M;
        this.f10176M = w1Var.f10461H;
        this.f10181a0 = w1Var.f10467Z;
        this.f10182b0 = w1Var.f10469b0;
        ConcurrentHashMap p6 = io.sentry.util.a.p(w1Var.f10468a0);
        this.f10183c0 = p6 == null ? new ConcurrentHashMap() : p6;
        ConcurrentHashMap p7 = io.sentry.util.a.p(u1Var.f10389k);
        this.f10185e0 = p7 == null ? new ConcurrentHashMap() : p7;
        this.f10175L = u1Var.f10381b == null ? null : Double.valueOf(u1Var.f10380a.d(r2) / 1.0E9d);
        this.f10174H = Double.valueOf(u1Var.f10380a.e() / 1.0E9d);
        this.f10184d0 = concurrentHashMap;
        FeatureFlags featureFlags = w1Var.f10474g0.getFeatureFlags();
        if (featureFlags != null) {
            if (this.f10184d0 == null) {
                this.f10184d0 = new HashMap();
            }
            for (g gVar : featureFlags.f10006H) {
                this.f10184d0.put("flag.evaluation." + gVar.f10111H, Boolean.valueOf(gVar.f10112L));
            }
        }
    }
}
