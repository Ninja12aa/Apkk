package io.sentry.protocol;

import B.AbstractC0025m0;
import O2.R6;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryEvent;
import io.sentry.T;
import io.sentry.TracesSamplingDecision;
import io.sentry.h1;
import io.sentry.s1;
import io.sentry.u1;
import io.sentry.w1;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class SentryTransaction extends SentryBaseEvent implements T {

    /* renamed from: H, reason: collision with root package name */
    public String f10042H;

    /* renamed from: L, reason: collision with root package name */
    public Double f10043L;

    /* renamed from: M, reason: collision with root package name */
    public Double f10044M;

    /* renamed from: Q, reason: collision with root package name */
    public final ArrayList f10045Q;

    /* renamed from: X, reason: collision with root package name */
    public final HashMap f10046X;

    /* renamed from: Y, reason: collision with root package name */
    public h1 f10047Y;

    /* renamed from: Z, reason: collision with root package name */
    public ConcurrentHashMap f10048Z;

    public SentryTransaction(ArrayList arrayList, HashMap hashMap, h1 h1Var) {
        Double valueOf = Double.valueOf(0.0d);
        ArrayList arrayList2 = new ArrayList();
        this.f10045Q = arrayList2;
        HashMap hashMap2 = new HashMap();
        this.f10046X = hashMap2;
        this.f10042H = "";
        this.f10043L = valueOf;
        this.f10044M = null;
        arrayList2.addAll(arrayList);
        hashMap2.putAll(hashMap);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.f10046X.putAll(((q) it.next()).f10185e0);
        }
        this.f10047Y = h1Var;
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        if (this.f10042H != null) {
            objectWriter.H(SentryEvent.JsonKeys.TRANSACTION).q(this.f10042H);
        }
        objectWriter.H("start_timestamp").v(iLogger, R6.a(this.f10043L.doubleValue()));
        if (this.f10044M != null) {
            objectWriter.H("timestamp").v(iLogger, R6.a(this.f10044M.doubleValue()));
        }
        ArrayList arrayList = this.f10045Q;
        if (!arrayList.isEmpty()) {
            objectWriter.H("spans").v(iLogger, arrayList);
        }
        objectWriter.H("type").q(SentryEvent.JsonKeys.TRANSACTION);
        HashMap hashMap = this.f10046X;
        if (!hashMap.isEmpty()) {
            objectWriter.H("measurements").v(iLogger, hashMap);
        }
        objectWriter.H("transaction_info").v(iLogger, this.f10047Y);
        new SentryBaseEvent.Serializer().serialize(this, objectWriter, iLogger);
        ConcurrentHashMap concurrentHashMap = this.f10048Z;
        if (concurrentHashMap != null) {
            for (K k6 : concurrentHashMap.keySet()) {
                AbstractC0025m0.z(this.f10048Z, k6, objectWriter, k6, iLogger);
            }
        }
        objectWriter.f();
    }

    public SentryTransaction(s1 s1Var) {
        super(s1Var.f10315a);
        this.f10045Q = new ArrayList();
        this.f10046X = new HashMap();
        u1 u1Var = s1Var.f10316b;
        this.f10043L = Double.valueOf(u1Var.f10380a.e() / 1.0E9d);
        this.f10044M = Double.valueOf(u1Var.f10380a.d(u1Var.f10381b) / 1.0E9d);
        this.f10042H = s1Var.f10319e;
        Iterator it = s1Var.f10317c.iterator();
        while (it.hasNext()) {
            u1 u1Var2 = (u1) it.next();
            Boolean bool = Boolean.TRUE;
            TracesSamplingDecision tracesSamplingDecision = u1Var2.f10382c.f10464Q;
            if (bool.equals(tracesSamplingDecision == null ? null : tracesSamplingDecision.f8746a)) {
                this.f10045Q.add(new q(u1Var2));
            }
        }
        Contexts contexts = getContexts();
        contexts.m(s1Var.f10329p);
        w1 w1Var = u1Var.f10382c;
        ConcurrentHashMap concurrentHashMap = u1Var.j;
        w1 w1Var2 = new w1(w1Var.f10461H, w1Var.f10462L, w1Var.f10463M, w1Var.f10465X, w1Var.f10466Y, w1Var.f10464Q, w1Var.f10467Z, w1Var.f10469b0);
        Iterator it2 = w1Var.f10468a0.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            setTag((String) entry.getKey(), (String) entry.getValue());
        }
        if (concurrentHashMap != null) {
            for (Map.Entry entry2 : concurrentHashMap.entrySet()) {
                String str = (String) entry2.getKey();
                Object value = entry2.getValue();
                if (str != null) {
                    if (value == null) {
                        w1Var2.f10470c0.remove(str);
                    } else {
                        w1Var2.f10470c0.put(str, value);
                    }
                }
            }
        }
        FeatureFlags featureFlags = w1Var.f10474g0.getFeatureFlags();
        if (featureFlags != null) {
            for (g gVar : featureFlags.f10006H) {
                String str2 = "flag.evaluation." + gVar.f10111H;
                Boolean valueOf = Boolean.valueOf(gVar.f10112L);
                if (str2 != null) {
                    w1Var2.f10470c0.put(str2, valueOf);
                }
            }
        }
        contexts.x(w1Var2);
        this.f10047Y = new h1(1, s1Var.f10327n.apiName());
    }
}
