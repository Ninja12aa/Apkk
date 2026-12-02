package io.flutter.plugins.googlemaps;

import B0.RunnableC0042e;
import M1.C0153z;
import O2.AbstractC0242i7;
import O2.AbstractC0293n8;
import O2.N8;
import O2.O8;
import O2.P8;
import O2.Q8;
import O2.R8;
import O2.S8;
import O2.T8;
import O2.U8;
import O2.V8;
import O2.W8;
import O2.X8;
import O2.Y8;
import O2.Z8;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import io.sentry.Breadcrumb;
import io.sentry.C1149d1;
import io.sentry.C1174q;
import io.sentry.IVersionDetector;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.cache.PersistingScopeObserver;
import io.sentry.protocol.SentryException;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.URL;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.jar.Attributes;
import java.util.jar.Manifest;
import m0.AbstractC1394c;
import n.AbstractC1433n;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s0.C1646d;
import s4.C1669a;
import s4.C1670b;
import s4.C1671c;
import s4.C1672d;
import s5.C1677e;
import t4.InterfaceC1721a;
import u1.C1776k;
import w0.C1863i;
import w0.InterfaceC1862h;
import w0.ThreadFactoryC1855a;
import x.AbstractC1880a;
import x2.C1885a;
import x2.C1887c;
import y0.C1917e;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class r implements InterfaceC1092t, W4.m, IVersionDetector, io.sentry.cache.tape.d, b3.d, r3.i, K.c, InterfaceC1721a, InterfaceC1862h, u2.p {

    /* renamed from: L, reason: collision with root package name */
    public static r f8261L;

    /* renamed from: H, reason: collision with root package name */
    public Object f8262H;

    public /* synthetic */ r(Object obj) {
        this.f8262H = obj;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, io.sentry.protocol.SentryException] */
    public static SentryException G(Throwable th, io.sentry.protocol.k kVar, Long l4, List list, boolean z3) {
        String str;
        Package r02 = th.getClass().getPackage();
        String name = th.getClass().getName();
        ?? obj = new Object();
        String message = th.getMessage();
        if (r02 != null) {
            name = name.replace(r02.getName() + ".", "");
        }
        if (r02 != null) {
            str = r02.getName();
        } else {
            str = null;
        }
        if (list != null && !list.isEmpty()) {
            io.sentry.protocol.t tVar = new io.sentry.protocol.t(list);
            if (z3) {
                tVar.f10210M = Boolean.TRUE;
            }
            obj.f10039X = tVar;
        }
        obj.f10038Q = l4;
        obj.f10035H = name;
        obj.f10040Y = kVar;
        obj.f10037M = str;
        obj.f10036L = message;
        return obj;
    }

    public static ArrayList H(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < jSONArray.length(); i6++) {
            Object obj = jSONArray.get(i6);
            if (obj instanceof JSONArray) {
                obj = H((JSONArray) obj);
            } else if (obj instanceof JSONObject) {
                obj = I((JSONObject) obj);
            }
            arrayList.add(obj);
        }
        return arrayList;
    }

    public static HashMap I(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            Object obj = jSONObject.get(next);
            if (obj instanceof JSONArray) {
                obj = H((JSONArray) obj);
            } else if (obj instanceof JSONObject) {
                obj = I((JSONObject) obj);
            }
            hashMap.put(next, obj);
        }
        return hashMap;
    }

    public static Long L(String str) {
        String trim = str.trim();
        try {
            if (trim.endsWith("GB")) {
                return Long.valueOf(Long.parseLong(trim.substring(0, trim.length() - 2)) * 1073741824);
            }
            if (trim.endsWith("MB")) {
                return Long.valueOf(Long.parseLong(trim.substring(0, trim.length() - 2)) * SentryOptions.MAX_EVENT_SIZE_BYTES);
            }
            if (trim.endsWith("KB")) {
                return Long.valueOf(Long.parseLong(trim.substring(0, trim.length() - 2)) * 1024);
            }
            if (trim.endsWith("B")) {
                return Long.valueOf(Long.parseLong(trim.substring(0, trim.length() - 1)));
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static Double M(String str) {
        String trim = str.trim();
        if (trim.equals("0")) {
            return Double.valueOf(0.0d);
        }
        if (trim.endsWith("ms")) {
            return Double.valueOf(Double.parseDouble(trim.substring(0, trim.length() - 2)));
        }
        if (trim.endsWith("ns")) {
            return Double.valueOf(Double.parseDouble(trim.substring(0, trim.length() - 2)) / 1000000.0d);
        }
        if (trim.endsWith("us")) {
            return Double.valueOf(Double.parseDouble(trim.substring(0, trim.length() - 2)) / 1000.0d);
        }
        if (trim.endsWith("s")) {
            return Double.valueOf(Double.parseDouble(trim.substring(0, trim.length() - 1)) * 1000.0d);
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [io.flutter.plugins.googlemaps.r, java.lang.Object] */
    public static r y() {
        if (f8261L == null) {
            f8261L = new Object();
        }
        return f8261L;
    }

    public KeyListener A(KeyListener keyListener) {
        if (!(keyListener instanceof NumberKeyListener)) {
            ((io.sentry.util.q) ((r) this.f8262H).f8262H).getClass();
            if (keyListener instanceof C1917e) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            if (keyListener instanceof NumberKeyListener) {
                return keyListener;
            }
            return new C1917e(keyListener);
        }
        return keyListener;
    }

    @Override // r3.i
    public Object B(String str) {
        String[] strArr = {"GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt"};
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < 3; i6++) {
            Provider provider = Security.getProvider(strArr[i6]);
            if (provider != null) {
                arrayList.add(provider);
            }
        }
        Iterator it = arrayList.iterator();
        Exception exc = null;
        while (it.hasNext()) {
            try {
                return ((r3.k) this.f8262H).c(str, (Provider) it.next());
            } catch (Exception e5) {
                if (exc == null) {
                    exc = e5;
                }
            }
        }
        throw new GeneralSecurityException("No good Provider found.", exc);
    }

    @Override // K.c
    public void C(Throwable th) {
        u.o0 o0Var;
        u.o0 o0Var2 = (u.o0) this.f8262H;
        synchronized (o0Var2.f13340a) {
            try {
                List list = o0Var2.f13349k;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((H.Y) it.next()).b();
                    }
                    o0Var2.f13349k = null;
                }
            } finally {
            }
        }
        o0Var2.f13359u.f();
        u.f0 f0Var = o0Var2.f13341b;
        Iterator it2 = f0Var.k().iterator();
        while (it2.hasNext() && (o0Var = (u.o0) it2.next()) != o0Var2) {
            synchronized (o0Var.f13340a) {
                try {
                    List list2 = o0Var.f13349k;
                    if (list2 != null) {
                        Iterator it3 = list2.iterator();
                        while (it3.hasNext()) {
                            ((H.Y) it3.next()).b();
                        }
                        o0Var.f13349k = null;
                    }
                } finally {
                }
            }
            o0Var.f13359u.f();
        }
        synchronized (f0Var.f13240L) {
            ((LinkedHashSet) f0Var.f13243X).remove(o0Var2);
        }
    }

    public io.sentry.protocol.c D() {
        if (((io.sentry.protocol.c) this.f8262H) == null) {
            this.f8262H = new Object();
        }
        return (io.sentry.protocol.c) this.f8262H;
    }

    @Override // t4.InterfaceC1721a
    public C0153z E() {
        W8 w8 = ((Z8) this.f8262H).f2732b0;
        if (w8 != null) {
            return new C0153z(w8.f2680H, w8.f2681L, false);
        }
        return null;
    }

    public SharedPreferences F() {
        if (((SharedPreferences) this.f8262H) == null) {
            this.f8262H = AbstractC0242i7.f2952a.getSharedPreferences("io.flutter.plugins.firebase.messaging", 0);
        }
        return (SharedPreferences) this.f8262H;
    }

    public void J(String str, Bundle bundle) {
        t1.s sVar = t1.s.f12996a;
        if (t1.J.c()) {
            ((C1776k) this.f8262H).g(str, bundle);
        }
    }

    @Override // t4.InterfaceC1721a
    public s4.f K() {
        Y8 y8 = ((Z8) this.f8262H).f2733c0;
        if (y8 != null) {
            return new s4.f(y8.f2707H, y8.f2709M, y8.f2708L);
        }
        return null;
    }

    @Override // t4.InterfaceC1721a
    public n.H0 N() {
        n.H0 h0;
        Object arrayList;
        Q8 q8 = ((Z8) this.f8262H).f2737g0;
        if (q8 == null) {
            return null;
        }
        U8 u8 = q8.f2573H;
        if (u8 == null) {
            h0 = null;
        } else {
            h0 = new n.H0(u8.f2654H, u8.f2655L, u8.f2656M, u8.f2657Q, u8.f2658X, u8.f2659Y, u8.f2660Z);
        }
        String str = q8.f2574L;
        String str2 = q8.f2575M;
        V8[] v8Arr = q8.f2576Q;
        ArrayList arrayList2 = new ArrayList();
        if (v8Arr != null) {
            for (V8 v8 : v8Arr) {
                if (v8 != null) {
                    arrayList2.add(new s4.e(v8.f2670L, v8.f2669H));
                }
            }
        }
        S8[] s8Arr = q8.f2577X;
        ArrayList arrayList3 = new ArrayList();
        if (s8Arr != null) {
            for (S8 s8 : s8Arr) {
                if (s8 != null) {
                    arrayList3.add(new C1671c(s8.f2628H, s8.f2629L, s8.f2630M, s8.f2631Q));
                }
            }
        }
        String[] strArr = q8.f2578Y;
        if (strArr != null) {
            arrayList = Arrays.asList(strArr);
        } else {
            arrayList = new ArrayList();
        }
        N8[] n8Arr = q8.f2579Z;
        ArrayList arrayList4 = new ArrayList();
        if (n8Arr != null) {
            for (N8 n8 : n8Arr) {
                if (n8 != null) {
                    arrayList4.add(new C1669a(n8.f2525H, n8.f2526L));
                }
            }
        }
        return new n.H0(h0, str, str2, arrayList2, arrayList3, arrayList, arrayList4);
    }

    public void O(String str) {
        F().edit().remove(str).apply();
        String string = F().getString("notification_ids", "");
        if (!string.isEmpty()) {
            F().edit().putString("notification_ids", string.replace(str.concat(","), "")).apply();
        }
    }

    public void P(boolean z3) {
        y0.h hVar = (y0.h) ((io.sentry.util.q) ((r) this.f8262H).f8262H).f10418M;
        if (hVar.f14113M != z3) {
            if (hVar.f14112L != null) {
                C1863i a6 = C1863i.a();
                n.q0 q0Var = hVar.f14112L;
                a6.getClass();
                AbstractC1394c.e("initCallback cannot be null", q0Var);
                ReentrantReadWriteLock reentrantReadWriteLock = a6.f13882a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    a6.f13883b.remove(q0Var);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            hVar.f14113M = z3;
            if (z3) {
                y0.h.a(hVar.f14111H, C1863i.a().b());
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0032, code lost:
    
        if (r7.f12664a > ((s0.C1646d) r3).f12664a) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Q(s0.X x6) {
        Object obj;
        Object obj2;
        G5.i.f("newState", x6);
        S5.s sVar = (S5.s) this.f8262H;
        do {
            sVar.getClass();
            Object obj3 = S5.s.f4144X.get(sVar);
            obj = T5.j.f4281a;
            obj2 = obj3;
            if (obj3 == obj) {
                obj2 = null;
            }
            Object obj4 = (s0.X) obj2;
            if (!(obj4 instanceof s0.P) && !G5.i.a(obj4, s0.Y.f12665b)) {
                if (!(obj4 instanceof C1646d)) {
                    if (!(obj4 instanceof s0.M)) {
                        if (obj4 instanceof s0.O) {
                            throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        }
                        throw new C1677e();
                    }
                }
                if (obj2 == null) {
                    obj2 = obj;
                }
                if (obj4 != null) {
                    obj = obj4;
                }
            }
            obj4 = x6;
            if (obj2 == null) {
            }
            if (obj4 != null) {
            }
        } while (!sVar.b(obj2, obj));
    }

    @Override // t4.InterfaceC1721a
    public s4.e a() {
        V8 v8 = ((Z8) this.f8262H).f2731a0;
        if (v8 != null) {
            return new s4.e(v8.f2670L, v8.f2669H);
        }
        return null;
    }

    @Override // u2.p
    public void accept(Object obj, Object obj2) {
        b3.j jVar = (b3.j) obj2;
        C1885a c1885a = (C1885a) ((C1887c) obj).q();
        v2.m mVar = (v2.m) this.f8262H;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(c1885a.f1416g);
        I2.a.c(obtain, mVar);
        try {
            c1885a.f1415f.transact(1, obtain, null, 1);
            obtain.recycle();
            jVar.b(null);
        } catch (Throwable th) {
            obtain.recycle();
            throw th;
        }
    }

    @Override // w0.InterfaceC1862h
    public void b(AbstractC0293n8 abstractC0293n8) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC1855a("EmojiCompatInitializer"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new RunnableC0042e(this, abstractC0293n8, threadPoolExecutor, 19));
    }

    @Override // K.c, b3.f
    public /* bridge */ /* synthetic */ void c(Object obj) {
    }

    @Override // io.sentry.cache.tape.d
    public void d(Comparable comparable, OutputStream outputStream) {
        Breadcrumb breadcrumb = (Breadcrumb) comparable;
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, PersistingScopeObserver.f9802f));
        try {
            ((PersistingScopeObserver) this.f8262H).f9805a.getSerializer().b(breadcrumb, bufferedWriter);
            bufferedWriter.close();
        } catch (Throwable th) {
            try {
                bufferedWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1092t
    public void e(int i6) {
        ((g4.b) this.f8262H).f7618b = i6;
        if (10 <= i6 && i6 < 51) {
        } else {
            throw new IllegalArgumentException("Radius not within bounds.");
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1092t
    public void f(ArrayList arrayList) {
        g4.b bVar = (g4.b) this.f8262H;
        bVar.getClass();
        bVar.f7617a = arrayList;
        if (!arrayList.isEmpty()) {
        } else {
            throw new IllegalArgumentException("No input points.");
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1092t
    public void g(M4.j jVar) {
        g4.b bVar = (g4.b) this.f8262H;
        bVar.getClass();
        bVar.f7619c = jVar;
    }

    @Override // t4.InterfaceC1721a
    public int getFormat() {
        return ((Z8) this.f8262H).f2724H;
    }

    @Override // t4.InterfaceC1721a
    public C0153z getUrl() {
        X8 x8 = ((Z8) this.f8262H).f2734d0;
        if (x8 != null) {
            return new C0153z(x8.f2686H, x8.f2687L, false);
        }
        return null;
    }

    @Override // b3.d
    public void h(b3.i iVar) {
        ((CountDownLatch) this.f8262H).countDown();
    }

    @Override // t4.InterfaceC1721a
    public C1670b i() {
        R8 r8 = ((Z8) this.f8262H).h0;
        if (r8 != null) {
            return new C1670b(r8.f2595H, r8.f2596L, r8.f2597M, r8.f2598Q, r8.f2599X, r8.f2600Y, r8.f2601Z, r8.f2602a0, r8.f2603b0, r8.f2604c0, r8.f2605d0, r8.f2606e0, r8.f2607f0, r8.f2608g0);
        }
        return null;
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1092t
    public void j(double d6) {
        ((g4.b) this.f8262H).f7621e = d6;
    }

    @Override // io.sentry.cache.tape.d
    public Object k(byte[] bArr) {
        SentryAndroidOptions sentryAndroidOptions = ((PersistingScopeObserver) this.f8262H).f9805a;
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr), PersistingScopeObserver.f9802f));
            try {
                Breadcrumb breadcrumb = (Breadcrumb) sentryAndroidOptions.getSerializer().a(bufferedReader, Breadcrumb.class);
                bufferedReader.close();
                return breadcrumb;
            } finally {
            }
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().C(SentryLevel.ERROR, th, "Error reading entity from scope cache", new Object[0]);
            return null;
        }
    }

    @Override // t4.InterfaceC1721a
    public String l() {
        return ((Z8) this.f8262H).f2725L;
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1092t
    public void m(double d6) {
        ((g4.b) this.f8262H).f7620d = d6;
        if (0.0d <= d6 && d6 <= 1.0d) {
        } else {
            throw new IllegalArgumentException("Opacity must be in range [0, 1]");
        }
    }

    @Override // io.sentry.IVersionDetector
    public boolean n() {
        if (io.sentry.internal.a.f9927c == null) {
            AutoClosableReentrantLock autoClosableReentrantLock = io.sentry.internal.a.f9928d;
            autoClosableReentrantLock.a();
            try {
                if (io.sentry.internal.a.f9927c == null) {
                    io.sentry.internal.a.f9927c = new io.sentry.internal.a();
                }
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
        io.sentry.internal.a aVar = io.sentry.internal.a.f9927c;
        if (!aVar.f9929a) {
            try {
                AutoClosableReentrantLock autoClosableReentrantLock2 = aVar.f9930b;
                autoClosableReentrantLock2.a();
                try {
                    if (!aVar.f9929a) {
                        Enumeration<URL> resources = ClassLoader.getSystemClassLoader().getResources("META-INF/MANIFEST.MF");
                        while (resources.hasMoreElements()) {
                            try {
                                Attributes mainAttributes = new Manifest(resources.nextElement().openStream()).getMainAttributes();
                                if (mainAttributes != null) {
                                    String value = mainAttributes.getValue("Sentry-Opentelemetry-SDK-Name");
                                    String value2 = mainAttributes.getValue("Implementation-Version");
                                    String value3 = mainAttributes.getValue("Sentry-SDK-Name");
                                    String value4 = mainAttributes.getValue("Sentry-SDK-Package-Name");
                                    if (value != null && value2 != null) {
                                        String value5 = mainAttributes.getValue("Sentry-Opentelemetry-Version-Name");
                                        if (value5 != null) {
                                            C1149d1.d().b("maven:io.opentelemetry:opentelemetry-sdk", value5);
                                            C1149d1.d().a("OpenTelemetry");
                                        }
                                        String value6 = mainAttributes.getValue("Sentry-Opentelemetry-Javaagent-Version-Name");
                                        if (value6 != null) {
                                            C1149d1.d().b("maven:io.opentelemetry.javaagent:opentelemetry-javaagent", value6);
                                            C1149d1.d().a("OpenTelemetry-Agent");
                                        }
                                        if (value.equals("sentry.java.opentelemetry.agentless")) {
                                            C1149d1.d().a("OpenTelemetry-Agentless");
                                        }
                                        if (value.equals("sentry.java.opentelemetry.agentless-spring")) {
                                            C1149d1.d().a("OpenTelemetry-Agentless-Spring");
                                        }
                                    }
                                    if (value3 != null && value2 != null && value4 != null && value3.startsWith("sentry.java")) {
                                        C1149d1.d().b(value4, value2);
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                    autoClosableReentrantLock2.close();
                } finally {
                }
            } catch (IOException unused2) {
            } catch (Throwable th3) {
                aVar.f9929a = true;
                throw th3;
            }
            aVar.f9929a = true;
        }
        return C1149d1.d().c(((SentryOptions) this.f8262H).getFatalLogger());
    }

    @Override // t4.InterfaceC1721a
    public Rect o() {
        Point[] pointArr = ((Z8) this.f8262H).f2728X;
        if (pointArr != null) {
            int i6 = Integer.MIN_VALUE;
            int i7 = Integer.MAX_VALUE;
            int i8 = Integer.MAX_VALUE;
            int i9 = Integer.MIN_VALUE;
            for (Point point : pointArr) {
                i7 = Math.min(i7, point.x);
                i6 = Math.max(i6, point.x);
                i8 = Math.min(i8, point.y);
                i9 = Math.max(i9, point.y);
            }
            return new Rect(i7, i8, i6, i9);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void p(Throwable th, AtomicInteger atomicInteger, HashSet hashSet, ArrayDeque arrayDeque, String str) {
        Thread currentThread;
        io.sentry.protocol.k kVar;
        boolean z3;
        Long l4;
        int i6 = atomicInteger.get();
        String str2 = str;
        while (th != null && hashSet.add(th)) {
            if (str2 == null) {
                str2 = "chained";
            }
            if (th instanceof io.sentry.exception.a) {
                io.sentry.exception.a aVar = (io.sentry.exception.a) th;
                io.sentry.protocol.k kVar2 = aVar.f9880H;
                Throwable th2 = aVar.f9881L;
                currentThread = aVar.f9882M;
                z3 = aVar.f9883Q;
                th = th2;
                kVar = kVar2;
            } else {
                Object obj = new Object();
                currentThread = Thread.currentThread();
                kVar = obj;
                z3 = false;
            }
            ArrayList Q6 = ((C1174q) this.f8262H).Q(th.getStackTrace(), Boolean.FALSE.equals(kVar.f10131Q));
            if (currentThread != null) {
                l4 = Long.valueOf(currentThread.getId());
            } else {
                l4 = null;
            }
            SentryException G4 = G(th, kVar, l4, Q6, z3);
            ArrayDeque arrayDeque2 = arrayDeque;
            arrayDeque2.addFirst(G4);
            if (kVar.f10128H == null) {
                kVar.f10128H = str2;
            }
            if (atomicInteger.get() >= 0) {
                kVar.f10136b0 = Integer.valueOf(i6);
            }
            i6 = atomicInteger.incrementAndGet();
            kVar.f10135a0 = Integer.valueOf(i6);
            Throwable[] suppressed = th.getSuppressed();
            if (suppressed != null && suppressed.length > 0) {
                int length = suppressed.length;
                int i7 = 0;
                while (i7 < length) {
                    p(suppressed[i7], atomicInteger, hashSet, arrayDeque2, "suppressed");
                    i7++;
                    arrayDeque2 = arrayDeque;
                }
            }
            th = th.getCause();
            str2 = null;
        }
    }

    public s0.X q() {
        S5.s sVar = (S5.s) this.f8262H;
        sVar.getClass();
        Object obj = S5.s.f4144X.get(sVar);
        if (obj == T5.j.f4281a) {
            obj = null;
        }
        return (s0.X) obj;
    }

    @Override // t4.InterfaceC1721a
    public byte[] r() {
        return ((Z8) this.f8262H).f2727Q;
    }

    @Override // t4.InterfaceC1721a
    public String s() {
        return ((Z8) this.f8262H).f2726M;
    }

    @Override // t4.InterfaceC1721a
    public n.H0 t() {
        U3.f fVar;
        P8 p8 = ((Z8) this.f8262H).f2736f0;
        U3.f fVar2 = null;
        if (p8 == null) {
            return null;
        }
        String str = p8.f2561H;
        String str2 = p8.f2562L;
        String str3 = p8.f2563M;
        String str4 = p8.f2564Q;
        String str5 = p8.f2565X;
        O8 o8 = p8.f2566Y;
        if (o8 == null) {
            fVar = null;
        } else {
            fVar = new U3.f(o8.f2541a0, 3);
        }
        O8 o82 = p8.f2567Z;
        if (o82 != null) {
            fVar2 = new U3.f(o82.f2541a0, 3);
        }
        return new n.H0(str, str2, str3, str4, str5, fVar, fVar2);
    }

    @Override // t4.InterfaceC1721a
    public int u() {
        return ((Z8) this.f8262H).f2729Y;
    }

    public HashMap v(String str) {
        String string = F().getString(str, null);
        if (string != null) {
            try {
                HashMap hashMap = new HashMap(1);
                HashMap I4 = I(new JSONObject(string));
                I4.put("to", str);
                hashMap.put("message", I4);
                return hashMap;
            } catch (JSONException e5) {
                e5.printStackTrace();
            }
        }
        return null;
    }

    @Override // t4.InterfaceC1721a
    public Point[] w() {
        return ((Z8) this.f8262H).f2728X;
    }

    @Override // t4.InterfaceC1721a
    public C1671c x() {
        S8 s8 = ((Z8) this.f8262H).f2730Z;
        if (s8 == null) {
            return null;
        }
        return new C1671c(s8.f2628H, s8.f2629L, s8.f2630M, s8.f2631Q);
    }

    @Override // t4.InterfaceC1721a
    public C1672d z() {
        T8 t8 = ((Z8) this.f8262H).f2735e0;
        if (t8 != null) {
            return new C1672d(t8.f2645H, t8.f2646L);
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object, g4.b] */
    public r(int i6) {
        switch (i6) {
            case 13:
                this.f8262H = new S5.s(s0.Y.f12665b);
                return;
            case 22:
                this.f8262H = (ExtraCroppingQuirk) AbstractC1880a.f13997a.b(ExtraCroppingQuirk.class);
                return;
            default:
                ?? obj = new Object();
                obj.f7618b = 20;
                obj.f7619c = g4.d.f7624d0;
                obj.f7620d = 0.7d;
                this.f8262H = obj;
                return;
        }
    }

    public r(Context context, int i6) {
        switch (i6) {
            case 20:
                this.f8262H = context.getApplicationContext();
                return;
            default:
                this.f8262H = new C1776k(context, (String) null);
                return;
        }
    }

    public r(AbstractC1433n abstractC1433n, int i6) {
        switch (i6) {
            case 23:
                this.f8262H = new io.sentry.util.q(abstractC1433n);
                return;
            default:
                this.f8262H = new r(abstractC1433n, 23);
                return;
        }
    }
}
