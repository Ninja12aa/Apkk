package io.sentry;

import M1.C0153z;
import O2.C0182c7;
import O2.C0227h2;
import O2.C0231h6;
import O2.C0248j3;
import O2.C0269l4;
import O2.C0280m5;
import O2.C6;
import O2.D7;
import O2.G1;
import O2.I2;
import O2.K3;
import O2.M4;
import O2.N5;
import O2.R6;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.camera2.CameraDevice;
import android.os.Build;
import android.os.Handler;
import android.widget.TextView;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedSurfaceCombinationsQuirk;
import io.sentry.android.core.C1129q;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.util.LazyEvaluator;
import java.io.File;
import java.net.InetAddress;
import java.net.URI;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Currency;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerArray;
import kotlin.jvm.functions.Function2;
import n.C1427j;
import n.InterfaceC1442x;
import s0.InterfaceC1650h;
import s4.C1669a;
import s4.C1670b;
import s4.C1671c;
import s4.C1672d;
import t4.InterfaceC1721a;
import x.AbstractC1880a;
import x5.AbstractC1907g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1174q implements IVersionDetector, I0, ObjectWriter, m.m, InterfaceC1442x, r3.i, K.c, InterfaceC1721a, InterfaceC1650h {

    /* renamed from: H, reason: collision with root package name */
    public final Object f10241H;

    public /* synthetic */ C1174q(Object obj) {
        this.f10241H = obj;
    }

    public static Boolean R(String str, List list, List list2) {
        if (str != null && !str.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (str.startsWith((String) it.next())) {
                    return Boolean.TRUE;
                }
            }
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                if (str.startsWith((String) it2.next())) {
                    return Boolean.FALSE;
                }
            }
            return null;
        }
        return Boolean.TRUE;
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter A(Boolean bool) {
        S(bool);
        return this;
    }

    @Override // r3.i
    public Object B(String str) {
        r3.k kVar = (r3.k) this.f10241H;
        String[] strArr = {"GmsCore_OpenSSL", "AndroidOpenSSL"};
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < 2; i6++) {
            Provider provider = Security.getProvider(strArr[i6]);
            if (provider != null) {
                arrayList.add(provider);
            }
        }
        Iterator it = arrayList.iterator();
        Exception exc = null;
        while (it.hasNext()) {
            try {
                return kVar.c(str, (Provider) it.next());
            } catch (Exception e5) {
                if (exc == null) {
                    exc = e5;
                }
            }
        }
        return kVar.c(str, null);
    }

    @Override // K.c
    public void C(Throwable th) {
        synchronized (((u.T) this.f10241H).f13149a) {
            try {
                ((u.T) this.f10241H).f13152d.p();
                int ordinal = ((u.T) this.f10241H).j.ordinal();
                if ((ordinal == 4 || ordinal == 5 || ordinal == 6) && !(th instanceof CancellationException)) {
                    E1.x.n("CaptureSession", "Opening session with fail " + ((u.T) this.f10241H).j, th);
                    ((u.T) this.f10241H).e();
                }
            } finally {
            }
        }
    }

    @Override // io.sentry.ObjectWriter
    public String D() {
        return null;
    }

    @Override // t4.InterfaceC1721a
    public C0153z E() {
        C0231h6 c0231h6 = ((D7) this.f10241H).f2360a0;
        if (c0231h6 != null) {
            return new C0153z(c0231h6.f2944H, c0231h6.f2945L, false);
        }
        return null;
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter H(String str) {
        ((ArrayDeque) this.f10241H).add(str);
        return this;
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter I(boolean z3) {
        S(Boolean.valueOf(z3));
        return this;
    }

    @Override // io.sentry.I0
    public U1.B J(IScopes iScopes, SentryOptions sentryOptions) {
        io.sentry.util.a.s("Scopes are required", iScopes);
        io.sentry.util.a.s("SentryOptions is required", sentryOptions);
        String cacheDirPath = ((C1129q) this.f10241H).f9395L.getCacheDirPath();
        if (cacheDirPath != null && I0.G(cacheDirPath, sentryOptions.getLogger())) {
            return new U1.B(sentryOptions.getLogger(), cacheDirPath, new C1187x(iScopes, sentryOptions.getSerializer(), sentryOptions.getLogger(), sentryOptions.getFlushTimeoutMillis(), sentryOptions.getMaxQueueSize()), new File(cacheDirPath));
        }
        sentryOptions.getLogger().r(SentryLevel.ERROR, "No cache dir path is defined in options.", new Object[0]);
        return null;
    }

    @Override // t4.InterfaceC1721a
    public s4.f K() {
        C0182c7 c0182c7 = ((D7) this.f10241H).f2361b0;
        if (c0182c7 != null) {
            return new s4.f(c0182c7.f2776H, c0182c7.f2778M, c0182c7.f2777L);
        }
        return null;
    }

    @Override // s0.InterfaceC1650h
    public S5.d M() {
        return ((InterfaceC1650h) this.f10241H).M();
    }

    @Override // t4.InterfaceC1721a
    public n.H0 N() {
        n.H0 h0;
        Object arrayList;
        C0248j3 c0248j3 = ((D7) this.f10241H).f2365f0;
        if (c0248j3 == null) {
            return null;
        }
        C0280m5 c0280m5 = c0248j3.f2955H;
        if (c0280m5 == null) {
            h0 = null;
        } else {
            h0 = new n.H0(c0280m5.f3000H, c0280m5.f3001L, c0280m5.f3002M, c0280m5.f3003Q, c0280m5.f3004X, c0280m5.f3005Y, c0280m5.f3006Z);
        }
        String str = c0248j3.f2956L;
        String str2 = c0248j3.f2957M;
        N5[] n5Arr = c0248j3.f2958Q;
        ArrayList arrayList2 = new ArrayList();
        if (n5Arr != null) {
            for (N5 n52 : n5Arr) {
                if (n52 != null) {
                    arrayList2.add(new s4.e(n52.f2524L, n52.f2523H));
                }
            }
        }
        C0269l4[] c0269l4Arr = c0248j3.f2959X;
        ArrayList arrayList3 = new ArrayList();
        if (c0269l4Arr != null) {
            for (C0269l4 c0269l4 : c0269l4Arr) {
                if (c0269l4 != null) {
                    arrayList3.add(new C1671c(c0269l4.f2979H, c0269l4.f2980L, c0269l4.f2981M, c0269l4.f2982Q));
                }
            }
        }
        String[] strArr = c0248j3.f2960Y;
        if (strArr != null) {
            arrayList = Arrays.asList(strArr);
        } else {
            arrayList = new ArrayList();
        }
        G1[] g1Arr = c0248j3.f2961Z;
        ArrayList arrayList4 = new ArrayList();
        if (g1Arr != null) {
            for (G1 g1 : g1Arr) {
                if (g1 != null) {
                    arrayList4.add(new C1669a(g1.f2390H, g1.f2391L));
                }
            }
        }
        return new n.H0(h0, str, str2, arrayList2, arrayList3, arrayList, arrayList4);
    }

    public void P(io.sentry.android.core.W w6) {
        ((io.sentry.android.core.Q) this.f10241H).getClass();
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 26 && i6 <= 28) {
            String callingPackage = w6.getCallingPackage();
            String packageName = w6.getContext().getPackageName();
            if (callingPackage == null || !callingPackage.equals(packageName)) {
                throw new SecurityException("Provider does not allow for granting of Uri permissions");
            }
        }
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [io.sentry.protocol.r, java.lang.Object] */
    public ArrayList Q(StackTraceElement[] stackTraceElementArr, boolean z3) {
        if (stackTraceElementArr != null && stackTraceElementArr.length > 0) {
            ArrayList arrayList = new ArrayList();
            for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                if (stackTraceElement != null) {
                    String className = stackTraceElement.getClassName();
                    if (z3 || !className.startsWith("io.sentry.") || className.startsWith("io.sentry.samples.") || className.startsWith("io.sentry.mobile.")) {
                        ?? obj = new Object();
                        SentryOptions sentryOptions = (SentryOptions) this.f10241H;
                        obj.f10197d0 = R(className, sentryOptions.getInAppIncludes(), sentryOptions.getInAppExcludes());
                        obj.f10192Y = className;
                        obj.f10191X = stackTraceElement.getMethodName();
                        obj.f10190Q = stackTraceElement.getFileName();
                        if (stackTraceElement.getLineNumber() >= 0) {
                            obj.f10193Z = Integer.valueOf(stackTraceElement.getLineNumber());
                        }
                        obj.f10199f0 = Boolean.valueOf(stackTraceElement.isNativeMethod());
                        arrayList.add(obj);
                        if (arrayList.size() >= 100) {
                            break;
                        }
                    }
                }
            }
            Collections.reverse(arrayList);
            return arrayList;
        }
        return null;
    }

    public void S(Object obj) {
        ArrayDeque arrayDeque = (ArrayDeque) this.f10241H;
        Object peekLast = arrayDeque.peekLast();
        if (peekLast instanceof List) {
            ((List) peekLast).add(obj);
            return;
        }
        if (peekLast instanceof String) {
            String str = (String) arrayDeque.removeLast();
            Object peekLast2 = arrayDeque.peekLast();
            if (peekLast2 != null) {
                if (peekLast2 instanceof Map) {
                    ((Map) peekLast2).put(str, obj);
                    return;
                }
                throw new IllegalStateException("Stack element is not a Map.");
            }
            throw new IllegalStateException("Stack is empty.");
        }
        throw new IllegalStateException("Invalid stack state, expected array or string on top");
    }

    public void T(ILogger iLogger, Collection collection) {
        ArrayDeque arrayDeque = (ArrayDeque) this.f10241H;
        arrayDeque.add(new ArrayList());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            V(iLogger, it.next());
        }
        S(arrayDeque.removeLast());
    }

    public void U(ILogger iLogger, Map map) {
        ArrayDeque arrayDeque = (ArrayDeque) this.f10241H;
        arrayDeque.addLast(new HashMap());
        for (Object obj : map.keySet()) {
            if (obj instanceof String) {
                arrayDeque.add((String) obj);
                V(iLogger, map.get(obj));
            }
        }
        S(arrayDeque.removeLast());
    }

    public void V(ILogger iLogger, Object obj) {
        if (obj == null) {
            S(null);
            return;
        }
        if (obj instanceof Character) {
            S(Character.toString(((Character) obj).charValue()));
            return;
        }
        if (obj instanceof String) {
            S((String) obj);
            return;
        }
        if (obj instanceof Boolean) {
            S((Boolean) obj);
            return;
        }
        if (obj instanceof Number) {
            S((Number) obj);
            return;
        }
        if (obj instanceof Date) {
            try {
                S(R6.d(((Date) obj).getTime()));
                return;
            } catch (Exception e5) {
                iLogger.E(SentryLevel.ERROR, "Error when serializing Date", e5);
                S(null);
                return;
            }
        }
        if (obj instanceof TimeZone) {
            try {
                S(((TimeZone) obj).getID());
                return;
            } catch (Exception e6) {
                iLogger.E(SentryLevel.ERROR, "Error when serializing TimeZone", e6);
                S(null);
                return;
            }
        }
        if (obj instanceof T) {
            ((T) obj).serialize(this, iLogger);
            return;
        }
        if (obj instanceof Collection) {
            T(iLogger, (Collection) obj);
            return;
        }
        if (obj.getClass().isArray()) {
            T(iLogger, Arrays.asList((Object[]) obj));
            return;
        }
        if (obj instanceof Map) {
            U(iLogger, (Map) obj);
            return;
        }
        if (obj instanceof Locale) {
            S(obj.toString());
            return;
        }
        if (obj instanceof AtomicIntegerArray) {
            T(iLogger, io.sentry.util.e.a((AtomicIntegerArray) obj));
            return;
        }
        if (obj instanceof AtomicBoolean) {
            S(Boolean.valueOf(((AtomicBoolean) obj).get()));
            return;
        }
        if (obj instanceof URI) {
            S(obj.toString());
            return;
        }
        if (obj instanceof InetAddress) {
            S(obj.toString());
            return;
        }
        if (obj instanceof UUID) {
            S(obj.toString());
            return;
        }
        if (obj instanceof Currency) {
            S(obj.toString());
            return;
        }
        if (obj instanceof Calendar) {
            U(iLogger, io.sentry.util.e.b((Calendar) obj));
        } else if (obj.getClass().isEnum()) {
            S(obj.toString());
        } else {
            iLogger.r(SentryLevel.WARNING, "Failed serializing unknown object.", obj);
        }
    }

    @Override // t4.InterfaceC1721a
    public s4.e a() {
        N5 n52 = ((D7) this.f10241H).f2359Z;
        if (n52 != null) {
            return new s4.e(n52.f2524L, n52.f2523H);
        }
        return null;
    }

    @Override // m.m
    public void b(m.h hVar, boolean z3) {
        if (hVar instanceof m.r) {
            ((m.r) hVar).f11700v.j().c(false);
        }
        m.m mVar = ((C1427j) this.f10241H).f11946X;
        if (mVar != null) {
            mVar.b(hVar, z3);
        }
    }

    @Override // K.c, b3.f
    public /* bridge */ /* synthetic */ void c(Object obj) {
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter d() {
        ((ArrayDeque) this.f10241H).addLast(new HashMap());
        return this;
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter f() {
        S(((ArrayDeque) this.f10241H).removeLast());
        return this;
    }

    @Override // s0.InterfaceC1650h
    public Object g(Function2 function2, AbstractC1907g abstractC1907g) {
        return ((InterfaceC1650h) this.f10241H).g(new v0.b(function2, null, 0), abstractC1907g);
    }

    @Override // t4.InterfaceC1721a
    public int getFormat() {
        return ((D7) this.f10241H).f2353H;
    }

    @Override // t4.InterfaceC1721a
    public C0153z getUrl() {
        C6 c6 = ((D7) this.f10241H).f2362c0;
        if (c6 != null) {
            return new C0153z(c6.f2330H, c6.f2331L, false);
        }
        return null;
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter h(long j) {
        S(Long.valueOf(j));
        return this;
    }

    @Override // t4.InterfaceC1721a
    public C1670b i() {
        K3 k32 = ((D7) this.f10241H).f2366g0;
        if (k32 == null) {
            return null;
        }
        return new C1670b(k32.f2458H, k32.f2459L, k32.f2460M, k32.f2461Q, k32.f2462X, k32.f2463Y, k32.f2464Z, k32.f2465a0, k32.f2466b0, k32.f2467c0, k32.f2468d0, k32.f2469e0, k32.f2470f0, k32.f2471g0);
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter k(Number number) {
        S(number);
        return this;
    }

    @Override // t4.InterfaceC1721a
    public String l() {
        return ((D7) this.f10241H).f2355M;
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter m(double d6) {
        S(Double.valueOf(d6));
        return this;
    }

    @Override // io.sentry.IVersionDetector
    public boolean n() {
        return C1149d1.d().c(((SentryAndroidOptions) this.f10241H).getFatalLogger());
    }

    @Override // t4.InterfaceC1721a
    public Rect o() {
        D7 d7 = (D7) this.f10241H;
        if (d7.f2357X != null) {
            int i6 = 0;
            int i7 = Integer.MIN_VALUE;
            int i8 = Integer.MAX_VALUE;
            int i9 = Integer.MAX_VALUE;
            int i10 = Integer.MIN_VALUE;
            while (true) {
                Point[] pointArr = d7.f2357X;
                if (i6 < pointArr.length) {
                    Point point = pointArr[i6];
                    i8 = Math.min(i8, point.x);
                    i7 = Math.max(i7, point.x);
                    i9 = Math.min(i9, point.y);
                    i10 = Math.max(i10, point.y);
                    i6++;
                } else {
                    return new Rect(i8, i9, i7, i10);
                }
            }
        } else {
            return null;
        }
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter q(String str) {
        S(str);
        return this;
    }

    @Override // t4.InterfaceC1721a
    public byte[] r() {
        return ((D7) this.f10241H).h0;
    }

    @Override // t4.InterfaceC1721a
    public String s() {
        return ((D7) this.f10241H).f2354L;
    }

    @Override // t4.InterfaceC1721a
    public n.H0 t() {
        U3.f fVar;
        I2 i22 = ((D7) this.f10241H).f2364e0;
        U3.f fVar2 = null;
        if (i22 == null) {
            return null;
        }
        String str = i22.f2416H;
        String str2 = i22.f2417L;
        String str3 = i22.f2418M;
        String str4 = i22.f2419Q;
        String str5 = i22.f2420X;
        C0227h2 c0227h2 = i22.f2421Y;
        if (c0227h2 == null) {
            fVar = null;
        } else {
            fVar = new U3.f(c0227h2.f2940a0, 3);
        }
        C0227h2 c0227h22 = i22.f2422Z;
        if (c0227h22 != null) {
            fVar2 = new U3.f(c0227h22.f2940a0, 3);
        }
        return new n.H0(str, str2, str3, str4, str5, fVar, fVar2);
    }

    @Override // t4.InterfaceC1721a
    public int u() {
        return ((D7) this.f10241H).f2356Q;
    }

    @Override // io.sentry.ObjectWriter
    public /* bridge */ /* synthetic */ ObjectWriter v(ILogger iLogger, Object obj) {
        V(iLogger, obj);
        return this;
    }

    @Override // t4.InterfaceC1721a
    public Point[] w() {
        return ((D7) this.f10241H).f2357X;
    }

    @Override // t4.InterfaceC1721a
    public C1671c x() {
        C0269l4 c0269l4 = ((D7) this.f10241H).f2358Y;
        if (c0269l4 != null) {
            return new C1671c(c0269l4.f2979H, c0269l4.f2980L, c0269l4.f2981M, c0269l4.f2982Q);
        }
        return null;
    }

    @Override // m.m
    public boolean y(m.h hVar) {
        C1427j c1427j = (C1427j) this.f10241H;
        if (hVar == c1427j.f11944M) {
            return false;
        }
        ((m.r) hVar).f11701w.getClass();
        c1427j.getClass();
        m.m mVar = c1427j.f11946X;
        if (mVar == null) {
            return false;
        }
        return mVar.y(hVar);
    }

    @Override // t4.InterfaceC1721a
    public C1672d z() {
        M4 m42 = ((D7) this.f10241H).f2363d0;
        if (m42 != null) {
            return new C1672d(m42.f2493H, m42.f2494L);
        }
        return null;
    }

    public C1174q(int i6) {
        switch (i6) {
            case 4:
                this.f10241H = new LazyEvaluator(new io.sentry.android.core.p0(7));
                return;
            case 18:
                this.f10241H = (ExtraSupportedSurfaceCombinationsQuirk) AbstractC1880a.f13997a.b(ExtraSupportedSurfaceCombinationsQuirk.class);
                return;
            default:
                this.f10241H = new io.sentry.android.core.Q(C1153f0.f9885H);
                return;
        }
    }

    public C1174q(CameraDevice cameraDevice, Handler handler) {
        if (Build.VERSION.SDK_INT >= 28) {
            cameraDevice.getClass();
            this.f10241H = new v.k(cameraDevice, null);
        } else {
            this.f10241H = new v.k(cameraDevice, new v.m(handler));
        }
    }

    public C1174q(HashMap hashMap) {
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f10241H = arrayDeque;
        arrayDeque.addLast(hashMap);
    }

    public C1174q(TextView textView) {
        this.f10241H = new y0.g(textView);
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter p() {
        return this;
    }

    @Override // n.InterfaceC1442x
    public void F(int i6) {
    }

    @Override // io.sentry.ObjectWriter
    public void O(String str) {
    }

    @Override // io.sentry.ObjectWriter
    public void e(boolean z3) {
    }

    @Override // n.InterfaceC1442x
    public void j(int i6) {
    }

    @Override // n.InterfaceC1442x
    public void L(int i6, float f2) {
    }
}
