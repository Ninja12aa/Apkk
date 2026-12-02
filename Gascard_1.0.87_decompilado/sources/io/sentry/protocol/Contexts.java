package io.sentry.protocol;

import io.sentry.B0;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.T;
import io.sentry.util.AutoClosableReentrantLock;
import io.sentry.w1;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class Contexts implements T {

    /* renamed from: H, reason: collision with root package name */
    public final ConcurrentHashMap f10001H = new ConcurrentHashMap();

    /* renamed from: L, reason: collision with root package name */
    public final AutoClosableReentrantLock f10002L = new Object();

    /* JADX WARN: Type inference failed for: r0v1, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    public Contexts() {
    }

    public void a() {
        this.f10001H.clear();
    }

    public boolean b(Object obj) {
        if (obj == null) {
            return false;
        }
        return this.f10001H.containsKey(obj);
    }

    public Set c() {
        return this.f10001H.entrySet();
    }

    public Object d(Object obj) {
        if (obj == null) {
            return null;
        }
        return this.f10001H.get(obj);
    }

    public a e() {
        return (a) y(a.class, "app");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Contexts) {
            return this.f10001H.equals(((Contexts) obj).f10001H);
        }
        return false;
    }

    public f f() {
        return (f) y(f.class, "device");
    }

    public FeatureFlags g() {
        return (FeatureFlags) y(FeatureFlags.class, "flags");
    }

    public l h() {
        return (l) y(l.class, "os");
    }

    public final int hashCode() {
        return this.f10001H.hashCode();
    }

    public o i() {
        return (o) y(o.class, "runtime");
    }

    public w1 j() {
        return (w1) y(w1.class, "trace");
    }

    public Enumeration k() {
        return this.f10001H.keys();
    }

    public Object l(String str, Object obj) {
        if (str == null) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.f10001H;
        if (obj == null) {
            return concurrentHashMap.remove(str);
        }
        return concurrentHashMap.put(str, obj);
    }

    public void m(Contexts contexts) {
        if (contexts == null) {
            return;
        }
        this.f10001H.putAll(contexts.f10001H);
    }

    public Object n(Object obj) {
        if (obj == null) {
            return null;
        }
        return this.f10001H.remove(obj);
    }

    public void o(a aVar) {
        l("app", aVar);
    }

    public void p(d dVar) {
        l("browser", dVar);
    }

    public void q(f fVar) {
        l("device", fVar);
    }

    public void r(FeatureFlags featureFlags) {
        l("flags", featureFlags);
    }

    public void s(i iVar) {
        l("gpu", iVar);
    }

    @Override // io.sentry.T
    public void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        String[] strArr;
        objectWriter.d();
        Enumeration k6 = k();
        int size = this.f10001H.size();
        if (size == 0) {
            strArr = io.sentry.util.a.f10395a;
        } else {
            strArr = new String[size];
        }
        int i6 = 0;
        while (k6.hasMoreElements()) {
            if (i6 == strArr.length) {
                strArr = (String[]) Arrays.copyOf(strArr, strArr.length + 1);
            }
            strArr[i6] = (String) k6.nextElement();
            i6++;
        }
        if (i6 != strArr.length) {
            strArr = (String[]) Arrays.copyOf(strArr, i6);
        }
        Arrays.sort(strArr);
        for (String str : strArr) {
            Object d6 = d(str);
            if (d6 != null) {
                objectWriter.H(str).v(iLogger, d6);
            }
        }
        objectWriter.f();
    }

    public void t(l lVar) {
        l("os", lVar);
    }

    public void u(m mVar) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f10002L;
        autoClosableReentrantLock.a();
        try {
            l("response", mVar);
            autoClosableReentrantLock.close();
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public void v(o oVar) {
        l("runtime", oVar);
    }

    public void w(w wVar) {
        l("spring", wVar);
    }

    public void x(w1 w1Var) {
        io.sentry.util.a.s("traceContext is required", w1Var);
        l("trace", w1Var);
    }

    public final Object y(Class cls, String str) {
        Object d6 = d(str);
        if (cls.isInstance(d6)) {
            return cls.cast(d6);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Object, io.sentry.B0] */
    /* JADX WARN: Type inference failed for: r0v12, types: [io.sentry.protocol.i, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Object, io.sentry.protocol.Feedback] */
    /* JADX WARN: Type inference failed for: r0v14, types: [io.sentry.protocol.o, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.lang.Object, io.sentry.protocol.l] */
    /* JADX WARN: Type inference failed for: r0v16, types: [io.sentry.protocol.f, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v17, types: [io.sentry.protocol.d, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v18, types: [io.sentry.protocol.a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v7, types: [io.sentry.protocol.c, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object, io.sentry.protocol.w] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object, io.sentry.protocol.m] */
    public Contexts(Contexts contexts) {
        for (Map.Entry entry : contexts.c()) {
            if (entry != null) {
                Object value = entry.getValue();
                if ("app".equals(entry.getKey()) && (value instanceof a)) {
                    a aVar = (a) value;
                    ?? obj = new Object();
                    obj.f10055Z = aVar.f10055Z;
                    obj.f10049H = aVar.f10049H;
                    obj.f10053X = aVar.f10053X;
                    obj.f10050L = aVar.f10050L;
                    obj.f10054Y = aVar.f10054Y;
                    obj.f10052Q = aVar.f10052Q;
                    obj.f10051M = aVar.f10051M;
                    obj.f10056a0 = io.sentry.util.a.p(aVar.f10056a0);
                    obj.f10059d0 = aVar.f10059d0;
                    List list = aVar.f10057b0;
                    obj.f10057b0 = list != null ? new ArrayList(list) : null;
                    obj.f10058c0 = aVar.f10058c0;
                    obj.f10060e0 = aVar.f10060e0;
                    obj.f10061f0 = aVar.f10061f0;
                    obj.f10062g0 = io.sentry.util.a.p(aVar.f10062g0);
                    o(obj);
                } else if ("browser".equals(entry.getKey()) && (value instanceof d)) {
                    d dVar = (d) value;
                    ?? obj2 = new Object();
                    obj2.f10075H = dVar.f10075H;
                    obj2.f10076L = dVar.f10076L;
                    obj2.f10077M = io.sentry.util.a.p(dVar.f10077M);
                    p(obj2);
                } else if ("device".equals(entry.getKey()) && (value instanceof f)) {
                    f fVar = (f) value;
                    ?? obj3 = new Object();
                    obj3.f10080H = fVar.f10080H;
                    obj3.f10081L = fVar.f10081L;
                    obj3.f10082M = fVar.f10082M;
                    obj3.f10083Q = fVar.f10083Q;
                    obj3.f10084X = fVar.f10084X;
                    obj3.f10085Y = fVar.f10085Y;
                    obj3.f10088b0 = fVar.f10088b0;
                    obj3.f10089c0 = fVar.f10089c0;
                    obj3.f10090d0 = fVar.f10090d0;
                    obj3.f10091e0 = fVar.f10091e0;
                    obj3.f10092f0 = fVar.f10092f0;
                    obj3.f10093g0 = fVar.f10093g0;
                    obj3.h0 = fVar.h0;
                    obj3.f10094i0 = fVar.f10094i0;
                    obj3.f10095j0 = fVar.f10095j0;
                    obj3.f10096k0 = fVar.f10096k0;
                    obj3.f10097l0 = fVar.f10097l0;
                    obj3.f10098m0 = fVar.f10098m0;
                    obj3.f10099n0 = fVar.f10099n0;
                    obj3.f10100o0 = fVar.f10100o0;
                    obj3.f10101p0 = fVar.f10101p0;
                    obj3.f10102q0 = fVar.f10102q0;
                    obj3.f10103r0 = fVar.f10103r0;
                    obj3.t0 = fVar.t0;
                    obj3.f10106v0 = fVar.f10106v0;
                    obj3.f10107w0 = fVar.f10107w0;
                    obj3.f10087a0 = fVar.f10087a0;
                    String[] strArr = fVar.f10086Z;
                    obj3.f10086Z = strArr != null ? (String[]) strArr.clone() : null;
                    obj3.f10105u0 = fVar.f10105u0;
                    TimeZone timeZone = fVar.f10104s0;
                    obj3.f10104s0 = timeZone != null ? (TimeZone) timeZone.clone() : null;
                    obj3.f10108x0 = fVar.f10108x0;
                    obj3.f10109y0 = fVar.f10109y0;
                    obj3.f10110z0 = fVar.f10110z0;
                    obj3.f10078A0 = fVar.f10078A0;
                    obj3.f10079B0 = io.sentry.util.a.p(fVar.f10079B0);
                    q(obj3);
                } else if ("os".equals(entry.getKey()) && (value instanceof l)) {
                    l lVar = (l) value;
                    ?? obj4 = new Object();
                    obj4.f10139H = lVar.f10139H;
                    obj4.f10140L = lVar.f10140L;
                    obj4.f10141M = lVar.f10141M;
                    obj4.f10142Q = lVar.f10142Q;
                    obj4.f10143X = lVar.f10143X;
                    obj4.f10144Y = lVar.f10144Y;
                    obj4.f10145Z = io.sentry.util.a.p(lVar.f10145Z);
                    t(obj4);
                } else if ("runtime".equals(entry.getKey()) && (value instanceof o)) {
                    o oVar = (o) value;
                    ?? obj5 = new Object();
                    obj5.f10157H = oVar.f10157H;
                    obj5.f10158L = oVar.f10158L;
                    obj5.f10159M = oVar.f10159M;
                    obj5.f10160Q = io.sentry.util.a.p(oVar.f10160Q);
                    v(obj5);
                } else if ("feedback".equals(entry.getKey()) && (value instanceof Feedback)) {
                    Feedback feedback = (Feedback) value;
                    ?? obj6 = new Object();
                    obj6.f10008H = feedback.f10008H;
                    obj6.f10009L = feedback.f10009L;
                    obj6.f10010M = feedback.f10010M;
                    obj6.f10011Q = feedback.f10011Q;
                    obj6.f10012X = feedback.f10012X;
                    obj6.f10013Y = feedback.f10013Y;
                    obj6.f10014Z = io.sentry.util.a.p(feedback.f10014Z);
                    l("feedback", obj6);
                } else if ("gpu".equals(entry.getKey()) && (value instanceof i)) {
                    i iVar = (i) value;
                    ?? obj7 = new Object();
                    obj7.f10114H = iVar.f10114H;
                    obj7.f10115L = iVar.f10115L;
                    obj7.f10116M = iVar.f10116M;
                    obj7.f10117Q = iVar.f10117Q;
                    obj7.f10118X = iVar.f10118X;
                    obj7.f10119Y = iVar.f10119Y;
                    obj7.f10120Z = iVar.f10120Z;
                    obj7.f10121a0 = iVar.f10121a0;
                    obj7.f10122b0 = iVar.f10122b0;
                    obj7.f10123c0 = io.sentry.util.a.p(iVar.f10123c0);
                    s(obj7);
                } else if ("trace".equals(entry.getKey()) && (value instanceof w1)) {
                    x(new w1((w1) value));
                } else if ("profile".equals(entry.getKey()) && (value instanceof B0)) {
                    B0 b02 = (B0) value;
                    ?? obj8 = new Object();
                    obj8.f8474H = b02.f8474H;
                    ConcurrentHashMap p6 = io.sentry.util.a.p(b02.f8475L);
                    if (p6 != null) {
                        obj8.f8475L = p6;
                    }
                    l("profile", obj8);
                } else if ("response".equals(entry.getKey()) && (value instanceof m)) {
                    m mVar = (m) value;
                    ?? obj9 = new Object();
                    obj9.f10146H = mVar.f10146H;
                    obj9.f10147L = io.sentry.util.a.p(mVar.f10147L);
                    obj9.f10151Y = io.sentry.util.a.p(mVar.f10151Y);
                    obj9.f10148M = mVar.f10148M;
                    obj9.f10149Q = mVar.f10149Q;
                    obj9.f10150X = mVar.f10150X;
                    u(obj9);
                } else if ("spring".equals(entry.getKey()) && (value instanceof w)) {
                    w wVar = (w) value;
                    ?? obj10 = new Object();
                    obj10.f10224H = wVar.f10224H;
                    obj10.f10225L = io.sentry.util.a.p(wVar.f10225L);
                    w(obj10);
                } else if ("art".equals(entry.getKey()) && (value instanceof c)) {
                    c cVar = (c) value;
                    ?? obj11 = new Object();
                    obj11.f10063H = cVar.f10063H;
                    obj11.f10064L = cVar.f10064L;
                    obj11.f10065M = cVar.f10065M;
                    obj11.f10066Q = cVar.f10066Q;
                    obj11.f10067X = cVar.f10067X;
                    obj11.f10068Y = cVar.f10068Y;
                    obj11.f10069Z = cVar.f10069Z;
                    obj11.f10070a0 = cVar.f10070a0;
                    obj11.f10071b0 = cVar.f10071b0;
                    obj11.f10072c0 = cVar.f10072c0;
                    obj11.f10073d0 = cVar.f10073d0;
                    obj11.f10074e0 = io.sentry.util.a.p(cVar.f10074e0);
                    l("art", obj11);
                } else {
                    l((String) entry.getKey(), value);
                }
            }
        }
    }
}
