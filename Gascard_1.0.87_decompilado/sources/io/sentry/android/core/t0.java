package io.sentry.android.core;

import io.sentry.EventProcessor;
import io.sentry.Hint;
import io.sentry.ISpan;
import io.sentry.P0;
import io.sentry.SentryEvent;
import io.sentry.SpanId;
import io.sentry.android.core.performance.TimeSpan;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;
import io.sentry.util.AutoClosableReentrantLock;
import io.sentry.w1;
import io.sentry.y1;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class t0 implements EventProcessor {

    /* renamed from: H, reason: collision with root package name */
    public final n.H0 f9412H;

    /* renamed from: L, reason: collision with root package name */
    public final SentryAndroidOptions f9413L;

    /* renamed from: M, reason: collision with root package name */
    public final AutoClosableReentrantLock f9414M = new Object();

    /* JADX WARN: Type inference failed for: r0v0, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    public t0(SentryAndroidOptions sentryAndroidOptions, n.H0 h0) {
        this.f9413L = sentryAndroidOptions;
        this.f9412H = h0;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [io.sentry.android.core.performance.TimeSpan, java.lang.Object] */
    public static void d(io.sentry.android.core.performance.g gVar, io.sentry.android.core.performance.f fVar, SentryTransaction sentryTransaction) {
        SpanId spanId;
        if (fVar == io.sentry.android.core.performance.f.COLD) {
            Contexts contexts = sentryTransaction.getContexts();
            ArrayList arrayList = sentryTransaction.f10045Q;
            w1 j = contexts.j();
            if (j != null) {
                SentryId sentryId = j.f10461H;
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        io.sentry.protocol.q qVar = (io.sentry.protocol.q) it.next();
                        if (qVar.f10179Y.contentEquals("app.start.cold")) {
                            spanId = qVar.f10177Q;
                            break;
                        }
                    } else {
                        spanId = null;
                        break;
                    }
                }
                if (spanId == null && "app.start".equals(j.f10465X)) {
                    spanId = j.f10462L;
                }
                boolean equals = "app.start".equals(j.f10465X);
                ?? obj = new Object();
                TimeSpan timeSpan = gVar.f9373Q;
                long j6 = timeSpan.f9355L;
                long j7 = timeSpan.f9356M;
                long j8 = io.sentry.android.core.performance.g.f9368r0;
                obj.f9354H = "Process Initialization";
                obj.f9355L = j6;
                obj.f9356M = j7;
                obj.f9357Q = j8;
                if (obj.e() && Math.abs(obj.a()) <= 10000) {
                    arrayList.add(h(obj, spanId, sentryId, "process.load", equals));
                }
                ArrayList arrayList2 = new ArrayList(gVar.f9376Z.values());
                Collections.sort(arrayList2);
                if (!arrayList2.isEmpty()) {
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(h((TimeSpan) it2.next(), spanId, sentryId, "contentprovider.load", equals));
                    }
                }
                TimeSpan timeSpan2 = gVar.f9375Y;
                if (timeSpan2.f()) {
                    arrayList.add(h(timeSpan2, spanId, sentryId, "application.load", equals));
                }
            }
        }
    }

    public static boolean e(SentryTransaction sentryTransaction) {
        Iterator it = sentryTransaction.f10045Q.iterator();
        while (it.hasNext()) {
            io.sentry.protocol.q qVar = (io.sentry.protocol.q) it.next();
            if (qVar.f10179Y.contentEquals("app.start.cold") || qVar.f10179Y.contentEquals("app.start.warm")) {
                return true;
            }
        }
        w1 j = sentryTransaction.getContexts().j();
        if (j != null && j.f10465X.equals("app.start")) {
            return true;
        }
        return false;
    }

    public static void f(SentryTransaction sentryTransaction, String str) {
        w1 j = sentryTransaction.getContexts().j();
        if (j != null) {
            j.f10470c0.put("app.vitals.start.type", str);
            Object obj = j.f10470c0.get("app.vitals.start.screen");
            Iterator it = sentryTransaction.f10045Q.iterator();
            while (it.hasNext()) {
                io.sentry.protocol.q qVar = (io.sentry.protocol.q) it.next();
                Map map = qVar.f10184d0;
                if (map == null) {
                    map = new ConcurrentHashMap();
                    qVar.f10184d0 = map;
                }
                map.put("app.vitals.start.type", str);
                if (obj != null) {
                    map.put("app.vitals.start.screen", obj);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00be A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0039 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void g(SentryTransaction sentryTransaction) {
        boolean z3;
        boolean z4;
        Map map;
        Double d6;
        Double d7;
        Object obj;
        ArrayList arrayList = sentryTransaction.f10045Q;
        Iterator it = arrayList.iterator();
        io.sentry.protocol.q qVar = null;
        io.sentry.protocol.q qVar2 = null;
        while (it.hasNext()) {
            io.sentry.protocol.q qVar3 = (io.sentry.protocol.q) it.next();
            if ("ui.load.initial_display".equals(qVar3.f10179Y)) {
                qVar = qVar3;
            } else if ("ui.load.full_display".equals(qVar3.f10179Y)) {
                qVar2 = qVar3;
            }
            if (qVar != null && qVar2 != null) {
                break;
            }
        }
        if (qVar != null || qVar2 != null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                io.sentry.protocol.q qVar4 = (io.sentry.protocol.q) it2.next();
                if (qVar4 != qVar && qVar4 != qVar2) {
                    Map map2 = qVar4.f10184d0;
                    Double d8 = qVar4.f10174H;
                    boolean z6 = false;
                    if (map2 != null && (obj = map2.get("thread.name")) != null && !"main".equals(obj)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (qVar != null) {
                        double doubleValue = d8.doubleValue();
                        if (doubleValue >= qVar.f10174H.doubleValue() && (((d7 = qVar.f10175L) == null || doubleValue <= d7.doubleValue()) && z3)) {
                            z4 = true;
                            if (qVar2 != null) {
                                double doubleValue2 = d8.doubleValue();
                                if (doubleValue2 >= qVar2.f10174H.doubleValue() && ((d6 = qVar2.f10175L) == null || doubleValue2 <= d6.doubleValue())) {
                                    z6 = true;
                                }
                            }
                            if (!z4 || z6) {
                                map = qVar4.f10184d0;
                                if (map == null) {
                                    map = new ConcurrentHashMap();
                                    qVar4.f10184d0 = map;
                                }
                                if (z4) {
                                    map.put("ui.contributes_to_ttid", Boolean.TRUE);
                                }
                                if (!z6) {
                                    map.put("ui.contributes_to_ttfd", Boolean.TRUE);
                                }
                            }
                        }
                    }
                    z4 = false;
                    if (qVar2 != null) {
                    }
                    if (!z4) {
                    }
                    map = qVar4.f10184d0;
                    if (map == null) {
                    }
                    if (z4) {
                    }
                    if (!z6) {
                    }
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, io.sentry.SpanId] */
    public static io.sentry.protocol.q h(TimeSpan timeSpan, SpanId spanId, SentryId sentryId, String str, boolean z3) {
        HashMap hashMap = new HashMap(2);
        hashMap.put("thread.id", Long.valueOf(io.sentry.android.core.internal.util.e.f9265b));
        hashMap.put("thread.name", "main");
        if (!z3) {
            Boolean bool = Boolean.TRUE;
            hashMap.put("ui.contributes_to_ttid", bool);
            hashMap.put("ui.contributes_to_ttfd", bool);
        }
        return new io.sentry.protocol.q(Double.valueOf(timeSpan.f9355L / 1000.0d), Double.valueOf(timeSpan.b() / 1000.0d), sentryId, new Object(), spanId, str, timeSpan.f9354H, y1.OK, "auto.ui", new ConcurrentHashMap(), new ConcurrentHashMap(), hashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x014e A[Catch: all -> 0x0038, TryCatch #3 {all -> 0x0038, blocks: (B:3:0x0009, B:8:0x0015, B:10:0x0021, B:12:0x002c, B:17:0x0041, B:20:0x004e, B:23:0x0056, B:25:0x005e, B:28:0x006e, B:33:0x0084, B:35:0x008b, B:39:0x0098, B:42:0x00af, B:44:0x00b5, B:51:0x00ed, B:54:0x0106, B:56:0x010b, B:60:0x0128, B:61:0x0144, B:63:0x014e, B:64:0x015a, B:67:0x0163, B:69:0x0167, B:70:0x016c, B:73:0x017f, B:75:0x0189, B:79:0x019c, B:82:0x01b0, B:84:0x01aa, B:94:0x01c0, B:93:0x01bd, B:107:0x0136, B:106:0x0133, B:109:0x00cf, B:115:0x00aa, B:125:0x00e0, B:124:0x00dd, B:140:0x0143, B:139:0x0140, B:141:0x0065, B:142:0x0068, B:102:0x012e, B:77:0x0196, B:83:0x01a1, B:37:0x0092, B:111:0x009d, B:114:0x00a6, B:30:0x007b, B:120:0x00d8, B:89:0x01b8, B:59:0x0124, B:135:0x013b), top: B:2:0x0009, inners: #0, #1, #2, #5, #6, #7, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0167 A[Catch: all -> 0x0038, TryCatch #3 {all -> 0x0038, blocks: (B:3:0x0009, B:8:0x0015, B:10:0x0021, B:12:0x002c, B:17:0x0041, B:20:0x004e, B:23:0x0056, B:25:0x005e, B:28:0x006e, B:33:0x0084, B:35:0x008b, B:39:0x0098, B:42:0x00af, B:44:0x00b5, B:51:0x00ed, B:54:0x0106, B:56:0x010b, B:60:0x0128, B:61:0x0144, B:63:0x014e, B:64:0x015a, B:67:0x0163, B:69:0x0167, B:70:0x016c, B:73:0x017f, B:75:0x0189, B:79:0x019c, B:82:0x01b0, B:84:0x01aa, B:94:0x01c0, B:93:0x01bd, B:107:0x0136, B:106:0x0133, B:109:0x00cf, B:115:0x00aa, B:125:0x00e0, B:124:0x00dd, B:140:0x0143, B:139:0x0140, B:141:0x0065, B:142:0x0068, B:102:0x012e, B:77:0x0196, B:83:0x01a1, B:37:0x0092, B:111:0x009d, B:114:0x00a6, B:30:0x007b, B:120:0x00d8, B:89:0x01b8, B:59:0x0124, B:135:0x013b), top: B:2:0x0009, inners: #0, #1, #2, #5, #6, #7, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0161  */
    /* JADX WARN: Type inference failed for: r3v10, types: [io.sentry.protocol.a, java.lang.Object] */
    @Override // io.sentry.EventProcessor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final SentryTransaction b(SentryTransaction sentryTransaction, Hint hint) {
        Map map;
        Map map2;
        boolean z3;
        boolean z4;
        io.sentry.protocol.a e5;
        String str;
        TimeSpan b6;
        boolean z6;
        boolean z7;
        boolean z8;
        String str2;
        P0 r6;
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9414M;
        autoClosableReentrantLock.a();
        try {
            if (!this.f9413L.isTracingEnabled()) {
                autoClosableReentrantLock.close();
                return sentryTransaction;
            }
            io.sentry.android.core.performance.g c6 = io.sentry.android.core.performance.g.c();
            io.sentry.android.core.performance.f fVar = c6.f9370H;
            if (e(sentryTransaction)) {
                w1 j = sentryTransaction.getContexts().j();
                if (j != null && "app.start".equals(j.f10465X)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (j != null && z3 && !j.f10470c0.containsKey("app.vitals.start.screen")) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (c6.g(z4)) {
                    if (z4) {
                        b6 = c6.f9373Q;
                        if (!b6.e() || !b6.f()) {
                            b6 = c6.f9374X;
                        }
                    } else {
                        b6 = c6.b(this.f9413L);
                    }
                    long a6 = b6.a();
                    u.f0 f0Var = c6.f9392q0;
                    AutoClosableReentrantLock autoClosableReentrantLock2 = (AutoClosableReentrantLock) f0Var.f13240L;
                    autoClosableReentrantLock2.a();
                    try {
                        if (((ISpan) f0Var.f13243X) != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        autoClosableReentrantLock2.close();
                        if (z6) {
                            AutoClosableReentrantLock autoClosableReentrantLock3 = (AutoClosableReentrantLock) f0Var.f13240L;
                            autoClosableReentrantLock3.a();
                            try {
                                ISpan iSpan = (ISpan) f0Var.f13243X;
                                if (iSpan != null && iSpan.a() != y1.DEADLINE_EXCEEDED) {
                                    r6 = iSpan.r();
                                    autoClosableReentrantLock3.close();
                                    if (r6 == null && b6.e()) {
                                        long max = Math.max(a6, TimeUnit.NANOSECONDS.toMillis(r6.e()) - b6.f9355L);
                                        if (max != 0) {
                                            z7 = true;
                                        } else {
                                            z7 = false;
                                        }
                                        a6 = max;
                                    } else {
                                        z7 = b6.e();
                                        z8 = false;
                                        a6 = 0;
                                        if (z7) {
                                            if (z8) {
                                                io.sentry.protocol.j jVar = new io.sentry.protocol.j(io.sentry.W.MILLISECOND.apiName(), Float.valueOf((float) a6));
                                                if (fVar == io.sentry.android.core.performance.f.COLD) {
                                                    str2 = "app_start_cold";
                                                } else {
                                                    str2 = "app_start_warm";
                                                }
                                                sentryTransaction.f10046X.put(str2, jVar);
                                            }
                                            d(c6, fVar, sentryTransaction);
                                            c6.f9382f0 = false;
                                            c6.f9376Z.clear();
                                            c6.f9377a0.clear();
                                            u.f0 f0Var2 = c6.f9392q0;
                                            AutoClosableReentrantLock autoClosableReentrantLock4 = (AutoClosableReentrantLock) f0Var2.f13240L;
                                            autoClosableReentrantLock4.a();
                                            map = null;
                                            try {
                                                f0Var2.f13243X = null;
                                                f0Var2.f13244Y = null;
                                                autoClosableReentrantLock4.close();
                                                e5 = sentryTransaction.getContexts().e();
                                                io.sentry.protocol.a aVar = e5;
                                                if (e5 == null) {
                                                    ?? obj = new Object();
                                                    sentryTransaction.getContexts().o(obj);
                                                    aVar = obj;
                                                }
                                                if (fVar != io.sentry.android.core.performance.f.COLD) {
                                                    str = "cold";
                                                } else {
                                                    str = "warm";
                                                }
                                                aVar.f10058c0 = str;
                                                if (z3) {
                                                    f(sentryTransaction, str);
                                                }
                                            } finally {
                                            }
                                        }
                                    }
                                }
                                autoClosableReentrantLock3.close();
                                r6 = null;
                                if (r6 == null) {
                                }
                                z7 = b6.e();
                                z8 = false;
                                a6 = 0;
                                if (z7) {
                                }
                            } finally {
                                try {
                                    autoClosableReentrantLock3.close();
                                    throw th;
                                } catch (Throwable th) {
                                    th.addSuppressed(th);
                                }
                            }
                        } else if (a6 != 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z8 = z7;
                        if (z7) {
                        }
                    } finally {
                        try {
                            autoClosableReentrantLock2.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                }
                map = null;
                e5 = sentryTransaction.getContexts().e();
                io.sentry.protocol.a aVar2 = e5;
                if (e5 == null) {
                }
                if (fVar != io.sentry.android.core.performance.f.COLD) {
                }
                aVar2.f10058c0 = str;
                if (z3) {
                }
            } else {
                map = null;
            }
            g(sentryTransaction);
            SentryId eventId = sentryTransaction.getEventId();
            w1 j6 = sentryTransaction.getContexts().j();
            if (eventId != null && j6 != null && j6.f10465X.contentEquals("ui.load")) {
                n.H0 h0 = this.f9412H;
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) h0.f11849M;
                AutoClosableReentrantLock autoClosableReentrantLock5 = (AutoClosableReentrantLock) h0.f11852Y;
                autoClosableReentrantLock5.a();
                try {
                    if (!h0.h()) {
                        autoClosableReentrantLock5.close();
                        map2 = map;
                    } else {
                        Map map3 = (Map) concurrentHashMap.get(eventId);
                        concurrentHashMap.remove(eventId);
                        autoClosableReentrantLock5.close();
                        map2 = map3;
                    }
                    if (map2 != null) {
                        sentryTransaction.f10046X.putAll(map2);
                    }
                } finally {
                }
            }
            autoClosableReentrantLock.close();
            return sentryTransaction;
        } finally {
        }
    }

    @Override // io.sentry.EventProcessor
    public final Long getOrder() {
        return 9000L;
    }

    @Override // io.sentry.EventProcessor
    public final SentryEvent c(SentryEvent sentryEvent, Hint hint) {
        return sentryEvent;
    }
}
