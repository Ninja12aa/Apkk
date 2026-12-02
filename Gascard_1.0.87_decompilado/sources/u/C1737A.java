package u;

import B.C0012g;
import B.E0;
import B.InterfaceC0026n;
import B.L0;
import H.AbstractC0089n;
import H.AbstractC0112z;
import H.C0071e;
import H.C0075g;
import H.C0085l;
import H.C0086l0;
import H.C0087m;
import H.C0097r0;
import H.C0111y0;
import H.F0;
import H.G0;
import H.InterfaceC0106w;
import H.J0;
import H.M0;
import H.P0;
import H.T0;
import H.W0;
import H.Y0;
import O2.AbstractC0161a6;
import O2.AbstractC0379w5;
import O2.O0;
import O2.W7;
import android.content.Context;
import android.hardware.camera2.CameraDevice;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraOutputConfigNullPointerQuirk;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraSurfaceCleanupQuirk;
import d3.InterfaceFutureC0908a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import m0.AbstractC1394c;
import p2.C1540b;
import v.C1821a;
import x.AbstractC1880a;
import y.C1912e;
import z.C1931a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1737A implements H.E {

    /* renamed from: A0, reason: collision with root package name */
    public boolean f13084A0;

    /* renamed from: B0, reason: collision with root package name */
    public final V f13085B0;

    /* renamed from: C0, reason: collision with root package name */
    public final w.c f13086C0;

    /* renamed from: D0, reason: collision with root package name */
    public final j0 f13087D0;

    /* renamed from: E0, reason: collision with root package name */
    public final io.sentry.util.q f13088E0;

    /* renamed from: H, reason: collision with root package name */
    public final io.sentry.internal.debugmeta.b f13089H;

    /* renamed from: L, reason: collision with root package name */
    public final v.p f13090L;

    /* renamed from: M, reason: collision with root package name */
    public final J.i f13091M;

    /* renamed from: Q, reason: collision with root package name */
    public final J.c f13092Q;

    /* renamed from: X, reason: collision with root package name */
    public volatile EnumC1763x f13093X = EnumC1763x.INITIALIZED;

    /* renamed from: Y, reason: collision with root package name */
    public final Q3.c f13094Y;

    /* renamed from: Z, reason: collision with root package name */
    public final io.sentry.util.q f13095Z;

    /* renamed from: a0, reason: collision with root package name */
    public final C1752l f13096a0;

    /* renamed from: b0, reason: collision with root package name */
    public final C1765z f13097b0;

    /* renamed from: c0, reason: collision with root package name */
    public final C1738B f13098c0;

    /* renamed from: d0, reason: collision with root package name */
    public CameraDevice f13099d0;

    /* renamed from: e0, reason: collision with root package name */
    public int f13100e0;

    /* renamed from: f0, reason: collision with root package name */
    public T f13101f0;

    /* renamed from: g0, reason: collision with root package name */
    public final AtomicInteger f13102g0;
    public InterfaceFutureC0908a h0;

    /* renamed from: i0, reason: collision with root package name */
    public a0.i f13103i0;

    /* renamed from: j0, reason: collision with root package name */
    public final LinkedHashMap f13104j0;

    /* renamed from: k0, reason: collision with root package name */
    public int f13105k0;

    /* renamed from: l0, reason: collision with root package name */
    public final C1761v f13106l0;

    /* renamed from: m0, reason: collision with root package name */
    public final C1931a f13107m0;

    /* renamed from: n0, reason: collision with root package name */
    public final H.M f13108n0;

    /* renamed from: o0, reason: collision with root package name */
    public final B.C f13109o0;

    /* renamed from: p0, reason: collision with root package name */
    public final boolean f13110p0;

    /* renamed from: q0, reason: collision with root package name */
    public final boolean f13111q0;

    /* renamed from: r0, reason: collision with root package name */
    public boolean f13112r0;

    /* renamed from: s0, reason: collision with root package name */
    public boolean f13113s0;
    public boolean t0;

    /* renamed from: u0, reason: collision with root package name */
    public f0 f13114u0;

    /* renamed from: v0, reason: collision with root package name */
    public final f0 f13115v0;

    /* renamed from: w0, reason: collision with root package name */
    public final l3.q f13116w0;

    /* renamed from: x0, reason: collision with root package name */
    public final HashSet f13117x0;

    /* renamed from: y0, reason: collision with root package name */
    public InterfaceC0106w f13118y0;

    /* renamed from: z0, reason: collision with root package name */
    public final Object f13119z0;

    /* JADX WARN: Type inference failed for: r15v0, types: [u.f0, java.lang.Object] */
    public C1737A(Context context, v.p pVar, String str, C1738B c1738b, C1931a c1931a, H.M m6, Executor executor, Handler handler, V v6, long j, B.C c6) {
        Q3.c cVar = new Q3.c(8);
        this.f13094Y = cVar;
        this.f13100e0 = 0;
        this.f13102g0 = new AtomicInteger(0);
        this.f13104j0 = new LinkedHashMap();
        this.f13105k0 = 0;
        this.f13112r0 = false;
        this.f13113s0 = false;
        this.t0 = true;
        this.f13117x0 = new HashSet();
        this.f13118y0 = AbstractC0112z.f1382a;
        this.f13119z0 = new Object();
        this.f13084A0 = false;
        this.f13088E0 = new io.sentry.util.q(this);
        this.f13090L = pVar;
        this.f13107m0 = c1931a;
        this.f13108n0 = m6;
        J.c cVar2 = new J.c(handler);
        this.f13092Q = cVar2;
        J.i iVar = new J.i(executor);
        this.f13091M = iVar;
        this.f13097b0 = new C1765z(this, iVar, cVar2, j);
        this.f13089H = new io.sentry.internal.debugmeta.b(str);
        ((androidx.lifecycle.D) cVar.f3867L).i(new C0086l0(H.D.CLOSED));
        io.sentry.util.q qVar = new io.sentry.util.q(m6);
        this.f13095Z = qVar;
        ?? obj = new Object();
        obj.f13240L = new Object();
        obj.f13241M = new LinkedHashSet();
        obj.f13242Q = new LinkedHashSet();
        obj.f13243X = new LinkedHashSet();
        obj.f13244Y = new L((f0) obj);
        obj.f13239H = iVar;
        this.f13115v0 = obj;
        this.f13085B0 = v6;
        this.f13109o0 = c6;
        try {
            v.i b6 = pVar.b(str);
            C1752l c1752l = new C1752l(b6, cVar2, iVar, new io.flutter.plugins.googlemaps.r(this), c1738b.f13128i);
            this.f13096a0 = c1752l;
            this.f13098c0 = c1738b;
            c1738b.r(c1752l);
            c1738b.f13127h.m((androidx.lifecycle.D) qVar.f10418M);
            this.f13086C0 = w.c.d(b6);
            this.f13101f0 = A();
            this.f13116w0 = new l3.q(iVar, cVar2, handler, obj, c1738b.f13128i, AbstractC1880a.f13997a);
            C0111y0 c0111y0 = c1738b.f13128i;
            this.f13110p0 = c0111y0.a(LegacyCameraOutputConfigNullPointerQuirk.class) || c0111y0.a(CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk.class);
            this.f13111q0 = c1738b.f13128i.a(LegacyCameraSurfaceCleanupQuirk.class);
            C1761v c1761v = new C1761v(this, str);
            this.f13106l0 = c1761v;
            io.flutter.plugin.editing.a aVar = new io.flutter.plugin.editing.a(15, this);
            synchronized (m6.f1196b) {
                AbstractC1394c.f("Camera is already registered: " + this, !m6.f1199e.containsKey(this));
                m6.f1199e.put(this, new H.L(iVar, aVar, c1761v));
            }
            pVar.f13676a.x(iVar, c1761v);
            this.f13087D0 = new j0(context, str, pVar, new io.sentry.hints.j(17), D.b.f733a);
        } catch (C1821a e5) {
            throw new Exception(e5);
        }
    }

    public static String w(int i6) {
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        if (i6 != 4) {
                            if (i6 != 5) {
                                return "UNKNOWN ERROR";
                            }
                            return "ERROR_CAMERA_SERVICE";
                        }
                        return "ERROR_CAMERA_DEVICE";
                    }
                    return "ERROR_CAMERA_DISABLED";
                }
                return "ERROR_MAX_CAMERAS_IN_USE";
            }
            return "ERROR_CAMERA_IN_USE";
        }
        return "ERROR_NONE";
    }

    public static String x(f0 f0Var) {
        StringBuilder sb = new StringBuilder("MeteringRepeating");
        f0Var.getClass();
        sb.append(f0Var.hashCode());
        return sb.toString();
    }

    public static String y(L0 l02) {
        return l02.g() + l02.hashCode();
    }

    public final T A() {
        T t6;
        synchronized (this.f13119z0) {
            try {
                B.C c6 = this.f13109o0;
                if (c6 != null) {
                    C0075g c0075g = A.g.f17a;
                    if (c6.f96H.h(A.g.f17a, null) != null) {
                        throw new ClassCastException();
                    }
                }
                t6 = new T(this.f13086C0, this.f13098c0.f13128i, false);
            } catch (Throwable th) {
                throw th;
            }
        }
        return t6;
    }

    public final void B(boolean z3) {
        if (!z3) {
            this.f13097b0.f13423e.f9423b = -1L;
        }
        this.f13097b0.a();
        this.f13088E0.p();
        u("Opening camera.", null);
        E(EnumC1763x.OPENING);
        try {
            this.f13090L.f13676a.w(this.f13098c0.f13120a, this.f13091M, t());
        } catch (SecurityException e5) {
            u("Unable to open camera due to " + e5.getMessage(), null);
            E(EnumC1763x.REOPENING);
            this.f13097b0.b();
        } catch (RuntimeException e6) {
            u("Unexpected error occurred when opening camera.", e6);
            F(EnumC1763x.OPENING_WITH_ERROR, new C0012g(6, null), true);
        } catch (C1821a e7) {
            u("Unable to open camera due to " + e7.getMessage(), null);
            if (e7.f13643H != 10001) {
                io.sentry.util.q qVar = this.f13088E0;
                if (((C1737A) qVar.f10418M).f13093X != EnumC1763x.OPENING) {
                    ((C1737A) qVar.f10418M).u("Don't need the onError timeout handler.", null);
                    return;
                }
                ((C1737A) qVar.f10418M).u("Camera waiting for onError.", null);
                qVar.p();
                qVar.f10417L = new e3.m(qVar);
                return;
            }
            F(EnumC1763x.INITIALIZED, new C0012g(7, e7), true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x013e, code lost:
    
        E1.x.a("StreamUseCaseUtil", "populateSurfaceToStreamUseCaseMapping() - streamUseCaseMap = " + r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        boolean z3;
        if (this.f13093X == EnumC1763x.OPENED) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC1394c.f(null, z3);
        F0 D4 = this.f13089H.D();
        if (!D4.c()) {
            u("Unable to create capture session due to conflicting configurations", null);
            return;
        }
        if (!this.f13108n0.e(this.f13099d0.getId(), this.f13107m0.c(this.f13099d0.getId()))) {
            u("Unable to create capture session in camera operating mode = " + this.f13107m0.b(), null);
            return;
        }
        HashMap hashMap = new HashMap();
        Collection<G0> E6 = this.f13089H.E();
        Collection F6 = this.f13089H.F();
        C0075g c0075g = h0.f13252a;
        G5.i.f("sessionConfigs", E6);
        G5.i.f("useCaseConfigs", F6);
        ArrayList arrayList = new ArrayList(F6);
        Iterator it = E6.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            G0 g02 = (G0) it.next();
            if (g02.f1167g.f1220b.f1367H.containsKey(c0075g) && g02.b().size() != 1) {
                E1.x.c("StreamUseCaseUtil", String.format("SessionConfig has stream use case but also contains %d surfaces, abort populateSurfaceToStreamUseCaseMapping().", Arrays.copyOf(new Object[]{Integer.valueOf(g02.b().size())}, 1)));
                break;
            }
            if (g02.f1167g.f1220b.f1367H.containsKey(c0075g)) {
                int i6 = 0;
                for (G0 g03 : E6) {
                    if (((W0) arrayList.get(i6)).m() == Y0.METERING_REPEATING) {
                        G5.i.e("getSurfaces(...)", g03.b());
                        AbstractC1394c.f("MeteringRepeating should contain a surface", !r11.isEmpty());
                        hashMap.put(g03.b().get(0), 1L);
                    } else if (g03.f1167g.f1220b.f1367H.containsKey(c0075g)) {
                        List b6 = g03.b();
                        G5.i.e("getSurfaces(...)", b6);
                        if (!b6.isEmpty()) {
                            Object obj = g03.b().get(0);
                            Object b7 = g03.f1167g.f1220b.b(c0075g);
                            G5.i.c(b7);
                            hashMap.put(obj, b7);
                        }
                    }
                    i6++;
                }
            }
        }
        T t6 = this.f13101f0;
        synchronized (t6.f13149a) {
            t6.f13160m = hashMap;
        }
        T t7 = this.f13101f0;
        G0 b8 = D4.b();
        CameraDevice cameraDevice = this.f13099d0;
        cameraDevice.getClass();
        l3.q qVar = this.f13116w0;
        InterfaceFutureC0908a m6 = t7.m(b8, cameraDevice, new o0((C0111y0) qVar.f11528X, (C0111y0) qVar.f11529Y, (f0) qVar.f11527Q, (J.i) qVar.f11524H, (J.c) qVar.f11525L, (Handler) qVar.f11526M));
        m6.a(new K.h(m6, 0, new C1760u(this, t7, 1)), this.f13091M);
    }

    public final void D() {
        boolean z3;
        G0 g02;
        List unmodifiableList;
        if (this.f13101f0 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC1394c.f(null, z3);
        u("Resetting Capture Session", null);
        T t6 = this.f13101f0;
        synchronized (t6.f13149a) {
            g02 = t6.f13154f;
        }
        synchronized (t6.f13149a) {
            unmodifiableList = Collections.unmodifiableList(t6.f13150b);
        }
        T A6 = A();
        this.f13101f0 = A6;
        A6.o(g02);
        this.f13101f0.k(unmodifiableList);
        if (this.f13093X.ordinal() != 9) {
            u("Skipping Capture Session state check due to current camera state: " + this.f13093X + " and previous session status: " + t6.i(), null);
        } else if (this.f13110p0 && t6.i()) {
            u("Close camera before creating new session", null);
            E(EnumC1763x.REOPENING_QUIRK);
        }
        if (this.f13111q0 && t6.i()) {
            u("ConfigAndClose is required when close the camera.", null);
            this.f13112r0 = true;
        }
        t6.b();
        InterfaceFutureC0908a n6 = t6.n();
        u("Releasing session in state " + this.f13093X.name(), null);
        this.f13104j0.put(t6, n6);
        n6.a(new K.h(n6, 0, new C1760u(this, t6, 0)), O0.a());
    }

    public final void E(EnumC1763x enumC1763x) {
        F(enumC1763x, null, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F(EnumC1763x enumC1763x, C0012g c0012g, boolean z3) {
        H.D d6;
        H.D d7;
        boolean z4;
        H.L l4;
        int i6;
        HashMap hashMap = null;
        u("Transitioning camera internal state: " + this.f13093X + " --> " + enumC1763x, null);
        boolean z6 = false;
        if (AbstractC0379w5.b()) {
            AbstractC0379w5.c(enumC1763x.ordinal(), "CX:C2State[" + this + "]");
            if (c0012g != null) {
                this.f13105k0++;
            }
            if (this.f13105k0 > 0) {
                String str = "CX:C2StateErrorCode[" + this + "]";
                if (c0012g != null) {
                    i6 = c0012g.f245a;
                } else {
                    i6 = 0;
                }
                AbstractC0379w5.c(i6, str);
            }
        }
        this.f13093X = enumC1763x;
        switch (enumC1763x.ordinal()) {
            case 0:
                d6 = H.D.RELEASED;
                break;
            case 1:
                d6 = H.D.RELEASING;
                break;
            case 2:
                d6 = H.D.CLOSED;
                break;
            case 3:
                d6 = H.D.PENDING_OPEN;
                break;
            case 4:
            case 5:
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                d6 = H.D.CLOSING;
                break;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
            case 8:
                d6 = H.D.OPENING;
                break;
            case 9:
                d6 = H.D.OPEN;
                break;
            case 10:
                d6 = H.D.CONFIGURED;
                break;
            default:
                throw new IllegalStateException("Unknown state: " + enumC1763x);
        }
        H.M m6 = this.f13108n0;
        synchronized (m6.f1196b) {
            try {
                int i7 = m6.f1200f;
                if (d6 == H.D.RELEASED) {
                    H.L l6 = (H.L) m6.f1199e.remove(this);
                    if (l6 != null) {
                        m6.b();
                        d7 = l6.f1191a;
                    } else {
                        d7 = null;
                    }
                } else {
                    H.L l7 = (H.L) m6.f1199e.get(this);
                    AbstractC1394c.e("Cannot update state of camera which has not yet been registered. Register with CameraStateRegistry.registerCamera()", l7);
                    H.D d8 = l7.f1191a;
                    l7.f1191a = d6;
                    H.D d9 = H.D.OPENING;
                    if (d6 == d9) {
                        if (d6 != null && d6.a()) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z4 || d8 == d9) {
                            z6 = true;
                        }
                        AbstractC1394c.f("Cannot mark camera as opening until camera was successful at calling CameraStateRegistry.tryOpenCamera()", z6);
                    }
                    if (d8 != d6) {
                        H.M.c(this, d6);
                        m6.b();
                    }
                    d7 = d8;
                }
                if (d7 != d6) {
                    if (m6.f1198d.b() == 2 && d6 == H.D.CONFIGURED) {
                        String c6 = m6.f1198d.c(m().d());
                        if (c6 != null) {
                            l4 = m6.a(c6);
                            if (i7 >= 1 && m6.f1200f > 0) {
                                hashMap = new HashMap();
                                for (Map.Entry entry : m6.f1199e.entrySet()) {
                                    if (((H.L) entry.getValue()).f1191a == H.D.PENDING_OPEN) {
                                        hashMap.put((InterfaceC0026n) entry.getKey(), (H.L) entry.getValue());
                                    }
                                }
                            } else if (d6 == H.D.PENDING_OPEN && m6.f1200f > 0) {
                                hashMap = new HashMap();
                                hashMap.put(this, (H.L) m6.f1199e.get(this));
                            }
                            if (hashMap != null && !z3) {
                                hashMap.remove(this);
                            }
                            if (hashMap != null) {
                                for (H.L l8 : hashMap.values()) {
                                    l8.getClass();
                                    try {
                                        l8.f1192b.execute(new A.d(7, l8.f1194d));
                                    } catch (RejectedExecutionException e5) {
                                        E1.x.d("CameraStateRegistry", "Unable to notify camera to open.", e5);
                                    }
                                }
                            }
                            if (l4 != null) {
                                try {
                                    l4.f1192b.execute(new A.d(8, l4.f1193c));
                                } catch (RejectedExecutionException e6) {
                                    E1.x.d("CameraStateRegistry", "Unable to notify camera to configure.", e6);
                                }
                            }
                        }
                    }
                    l4 = null;
                    if (i7 >= 1) {
                    }
                    if (d6 == H.D.PENDING_OPEN) {
                        hashMap = new HashMap();
                        hashMap.put(this, (H.L) m6.f1199e.get(this));
                    }
                    if (hashMap != null) {
                        hashMap.remove(this);
                    }
                    if (hashMap != null) {
                    }
                    if (l4 != null) {
                    }
                }
            } finally {
            }
        }
        ((androidx.lifecycle.D) this.f13094Y.f3867L).i(new C0086l0(d6));
        this.f13095Z.B(d6, c0012g);
    }

    public final ArrayList G(ArrayList arrayList) {
        G0 g02;
        Size size;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            L0 l02 = (L0) it.next();
            boolean z3 = this.t0;
            String y2 = y(l02);
            Class<?> cls = l02.getClass();
            if (z3) {
                g02 = l02.f156n;
            } else {
                g02 = l02.f157o;
            }
            G0 g03 = g02;
            W0 w02 = l02.f150g;
            C0085l c0085l = l02.f151h;
            ArrayList arrayList3 = null;
            if (c0085l != null) {
                size = c0085l.f1338a;
            } else {
                size = null;
            }
            if (l02.c() != null) {
                arrayList3 = T.e.H(l02);
            }
            arrayList2.add(new C1742b(y2, cls, g03, w02, size, c0085l, arrayList3));
        }
        return arrayList2;
    }

    public final void H(ArrayList arrayList) {
        boolean z3;
        Size size;
        boolean isEmpty = this.f13089H.E().isEmpty();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        Rational rational = null;
        while (true) {
            z3 = true;
            if (!it.hasNext()) {
                break;
            }
            C1742b c1742b = (C1742b) it.next();
            if (!this.f13089H.L(c1742b.f13209a)) {
                io.sentry.internal.debugmeta.b bVar = this.f13089H;
                String str = c1742b.f13209a;
                G0 g02 = c1742b.f13211c;
                W0 w02 = c1742b.f13212d;
                C0085l c0085l = c1742b.f13214f;
                List list = c1742b.f13215g;
                LinkedHashMap linkedHashMap = (LinkedHashMap) bVar.f9934M;
                T0 t0 = (T0) linkedHashMap.get(str);
                if (t0 == null) {
                    t0 = new T0(g02, w02, c0085l, list);
                    linkedHashMap.put(str, t0);
                }
                t0.f1232e = true;
                bVar.R(str, g02, w02, c0085l, list);
                arrayList2.add(c1742b.f13209a);
                if (c1742b.f13210b == B.t0.class && (size = c1742b.f13213e) != null) {
                    rational = new Rational(size.getWidth(), size.getHeight());
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            u("Use cases [" + TextUtils.join(", ", arrayList2) + "] now ATTACHED", null);
            if (isEmpty) {
                this.f13096a0.u(true);
                C1752l c1752l = this.f13096a0;
                synchronized (c1752l.f13291d) {
                    c1752l.f13303q++;
                }
            }
            q();
            M();
            L();
            K();
            D();
            EnumC1763x enumC1763x = this.f13093X;
            EnumC1763x enumC1763x2 = EnumC1763x.OPENED;
            if (enumC1763x == enumC1763x2) {
                C();
            } else {
                int ordinal = this.f13093X.ordinal();
                if (ordinal != 2 && ordinal != 3 && ordinal != 4) {
                    if (ordinal != 5) {
                        u("open() ignored due to being in state: " + this.f13093X, null);
                    } else {
                        E(EnumC1763x.REOPENING);
                        if (!this.f13104j0.isEmpty() && !this.f13113s0 && this.f13100e0 == 0) {
                            if (this.f13099d0 == null) {
                                z3 = false;
                            }
                            AbstractC1394c.f("Camera Device should be open if session close is not complete", z3);
                            E(enumC1763x2);
                            C();
                        }
                    }
                } else {
                    I(false);
                }
            }
            if (rational != null) {
                this.f13096a0.f13295h.f13187e = rational;
            }
        }
    }

    public final void I(boolean z3) {
        u("Attempting to force open the camera.", null);
        if (!this.f13108n0.d(this)) {
            u("No cameras available. Waiting for available camera before opening camera.", null);
            E(EnumC1763x.PENDING_OPEN);
        } else {
            B(z3);
        }
    }

    public final void J(boolean z3) {
        u("Attempting to open the camera.", null);
        if (this.f13106l0.f13401b && this.f13108n0.d(this)) {
            B(z3);
        } else {
            u("No cameras available. Waiting for available camera before opening camera.", null);
            E(EnumC1763x.PENDING_OPEN);
        }
    }

    public final void K() {
        F0 B6 = this.f13089H.B();
        boolean c6 = B6.c();
        C1752l c1752l = this.f13096a0;
        if (c6) {
            int i6 = B6.b().f1167g.f1221c;
            c1752l.f13310x = i6;
            c1752l.f13295h.f13194m = i6;
            c1752l.f13301o.getClass();
            B6.a(c1752l.o());
            this.f13101f0.o(B6.b());
            return;
        }
        c1752l.f13310x = 1;
        c1752l.f13295h.f13194m = 1;
        c1752l.f13301o.getClass();
        this.f13101f0.o(c1752l.o());
    }

    public final void L() {
        if (R4.s.a(this.f13098c0.f13121b)) {
            F0 B6 = this.f13089H.B();
            if (B6.c()) {
                int intValue = ((Integer) B6.b().f1167g.a().getUpper()).intValue();
                C1752l c1752l = this.f13096a0;
                if (intValue > 30) {
                    c1752l.v(true);
                } else {
                    c1752l.v(false);
                }
            }
        }
    }

    public final void M() {
        Iterator it = this.f13089H.F().iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= ((Boolean) ((W0) it.next()).h(W0.f1238B, Boolean.FALSE)).booleanValue();
        }
        C1540b c1540b = this.f13096a0.f13299m;
        if (c1540b.f12350a != z3 && z3) {
            c1540b.c();
        }
        c1540b.f12350a = z3;
    }

    @Override // H.E
    public final void b(InterfaceC0106w interfaceC0106w) {
        if (interfaceC0106w == null) {
            interfaceC0106w = AbstractC0112z.f1382a;
        }
        interfaceC0106w.o();
        this.f13118y0 = interfaceC0106w;
        synchronized (this.f13119z0) {
        }
    }

    @Override // B.K0
    public final void c(L0 l02) {
        G0 g02;
        ArrayList H6;
        String y2 = y(l02);
        if (this.t0) {
            g02 = l02.f156n;
        } else {
            g02 = l02.f157o;
        }
        G0 g03 = g02;
        W0 w02 = l02.f150g;
        C0085l c0085l = l02.f151h;
        if (l02.c() == null) {
            H6 = null;
        } else {
            H6 = T.e.H(l02);
        }
        this.f13091M.execute(new RunnableC1755o(this, y2, g03, w02, c0085l, H6, 1));
    }

    @Override // H.E
    public final void d(boolean z3) {
        this.f13091M.execute(new A.b(this, z3, 1));
    }

    @Override // B.K0
    public final void e(L0 l02) {
        this.f13091M.execute(new U1.y(this, 28, y(l02)));
    }

    @Override // H.E
    public final void f(Collection collection) {
        C1752l c1752l = this.f13096a0;
        ArrayList arrayList = new ArrayList(collection);
        if (arrayList.isEmpty()) {
            return;
        }
        synchronized (c1752l.f13291d) {
            c1752l.f13303q++;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        HashSet hashSet = this.f13117x0;
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            L0 l02 = (L0) it.next();
            String y2 = y(l02);
            if (!hashSet.contains(y2)) {
                hashSet.add(y2);
                l02.u();
                l02.s();
            }
        }
        try {
            this.f13091M.execute(new RunnableC1756p(this, new ArrayList(G(arrayList)), 1));
        } catch (RejectedExecutionException e5) {
            u("Unable to attach use cases.", e5);
            c1752l.m();
        }
    }

    @Override // H.E
    public final void h(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        if (arrayList2.isEmpty()) {
            return;
        }
        ArrayList arrayList3 = new ArrayList(G(arrayList2));
        Iterator it = new ArrayList(arrayList2).iterator();
        while (it.hasNext()) {
            L0 l02 = (L0) it.next();
            String y2 = y(l02);
            HashSet hashSet = this.f13117x0;
            if (hashSet.contains(y2)) {
                l02.v();
                hashSet.remove(y2);
            }
        }
        this.f13091M.execute(new RunnableC1756p(this, arrayList3, 0));
    }

    @Override // B.K0
    public final void i(L0 l02) {
        G0 g02;
        ArrayList H6;
        String y2 = y(l02);
        if (this.t0) {
            g02 = l02.f156n;
        } else {
            g02 = l02.f157o;
        }
        G0 g03 = g02;
        W0 w02 = l02.f150g;
        C0085l c0085l = l02.f151h;
        if (l02.c() == null) {
            H6 = null;
        } else {
            H6 = T.e.H(l02);
        }
        this.f13091M.execute(new RunnableC1755o(this, y2, g03, w02, c0085l, H6, 0));
    }

    @Override // H.E
    public final void j() {
        this.f13091M.execute(new RunnableC1757q(this, 0));
    }

    @Override // H.E
    public final void l(boolean z3) {
        this.t0 = z3;
    }

    @Override // H.E
    public final H.C m() {
        return this.f13098c0;
    }

    @Override // H.E
    public final H.B n() {
        return this.f13096a0;
    }

    @Override // B.K0
    public final void o(L0 l02) {
        G0 g02;
        ArrayList H6;
        if (this.t0) {
            g02 = l02.f156n;
        } else {
            g02 = l02.f157o;
        }
        G0 g03 = g02;
        W0 w02 = l02.f150g;
        C0085l c0085l = l02.f151h;
        if (l02.c() == null) {
            H6 = null;
        } else {
            H6 = T.e.H(l02);
        }
        this.f13091M.execute(new RunnableC1755o(this, y(l02), g03, w02, c0085l, H6, 2));
    }

    @Override // H.E
    public final InterfaceC0106w p() {
        return this.f13118y0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c0, code lost:
    
        if (r1 == false) goto L85;
     */
    /* JADX WARN: Type inference failed for: r2v9, types: [u.f0, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q() {
        boolean L3;
        boolean z3;
        int i6;
        Size size;
        boolean z4;
        io.sentry.internal.debugmeta.b bVar = this.f13089H;
        F0 D4 = bVar.D();
        LinkedHashMap linkedHashMap = (LinkedHashMap) bVar.f9934M;
        G0 b6 = D4.b();
        int size2 = Collections.unmodifiableList(b6.f1167g.f1219a).size();
        int size3 = b6.b().size();
        f0 f0Var = this.f13114u0;
        boolean z6 = false;
        if (f0Var == null) {
            L3 = false;
        } else {
            L3 = bVar.L(x(f0Var));
        }
        if (L3) {
            if (size2 == 1 && size3 != 1) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (z4 || z(this.f13114u0)) {
                if (this.f13114u0 != null) {
                    StringBuilder sb = new StringBuilder("MeteringRepeating");
                    this.f13114u0.getClass();
                    sb.append(this.f13114u0.hashCode());
                    String sb2 = sb.toString();
                    if (linkedHashMap.containsKey(sb2)) {
                        T0 t0 = (T0) linkedHashMap.get(sb2);
                        t0.f1232e = false;
                        if (!t0.f1233f) {
                            linkedHashMap.remove(sb2);
                        }
                    }
                    StringBuilder sb3 = new StringBuilder("MeteringRepeating");
                    this.f13114u0.getClass();
                    sb3.append(this.f13114u0.hashCode());
                    String sb4 = sb3.toString();
                    if (linkedHashMap.containsKey(sb4)) {
                        T0 t02 = (T0) linkedHashMap.get(sb4);
                        t02.f1233f = false;
                        if (!t02.f1232e) {
                            linkedHashMap.remove(sb4);
                        }
                    }
                    f0 f0Var2 = this.f13114u0;
                    f0Var2.getClass();
                    E1.x.a("MeteringRepeating", "MeteringRepeating clear!");
                    E0 e02 = (E0) f0Var2.f13239H;
                    if (e02 != null) {
                        e02.a();
                    }
                    f0Var2.f13239H = null;
                    this.f13114u0 = null;
                }
            }
            z6 = true;
        } else {
            if (size2 == 0 && size3 > 0) {
                if (this.f13114u0 == null) {
                    v.i iVar = this.f13098c0.f13121b;
                    C1754n c1754n = new C1754n(this, 2);
                    ?? obj = new Object();
                    C1912e c1912e = new C1912e();
                    Size size4 = null;
                    obj.f13244Y = null;
                    obj.f13241M = new e0();
                    obj.f13243X = c1754n;
                    Size[] b7 = iVar.c().b(34);
                    int i7 = 0;
                    if (b7 == null) {
                        E1.x.c("MeteringRepeating", "Can not get output size list.");
                        size = new Size(0, 0);
                    } else {
                        if (c1912e.f14095a != null && "Huawei".equalsIgnoreCase(Build.BRAND) && "mha-l29".equalsIgnoreCase(Build.MODEL)) {
                            ArrayList arrayList = new ArrayList();
                            for (Size size5 : b7) {
                                if (C1912e.f14094c.compare(size5, C1912e.f14093b) >= 0) {
                                    arrayList.add(size5);
                                }
                            }
                            b7 = (Size[]) arrayList.toArray(new Size[0]);
                        }
                        List asList = Arrays.asList(b7);
                        Collections.sort(asList, new C0097r0(8));
                        Size e5 = this.f13085B0.e();
                        long min = Math.min(e5.getWidth() * e5.getHeight(), 307200L);
                        int length = b7.length;
                        int i8 = 0;
                        while (true) {
                            if (i8 < length) {
                                Size size6 = b7[i8];
                                long j = min;
                                long width = size6.getWidth() * size6.getHeight();
                                if (width == j) {
                                    size = size6;
                                    break;
                                }
                                if (width > j) {
                                    if (size4 != null) {
                                        size = size4;
                                    } else {
                                        i6 = 0;
                                    }
                                } else {
                                    i8++;
                                    size4 = size6;
                                    min = j;
                                    i7 = 0;
                                }
                            } else {
                                i6 = i7;
                                break;
                            }
                        }
                        size = (Size) asList.get(i6);
                    }
                    obj.f13242Q = size;
                    E1.x.a("MeteringRepeating", "MeteringSession SurfaceTexture size: " + size);
                    obj.f13240L = obj.f();
                    this.f13114u0 = obj;
                }
                if (z(this.f13114u0)) {
                    z6 = false;
                } else {
                    f0 f0Var3 = this.f13114u0;
                    if (f0Var3 != null) {
                        String x6 = x(f0Var3);
                        f0 f0Var4 = this.f13114u0;
                        G0 g02 = (G0) f0Var4.f13240L;
                        e0 e0Var = (e0) f0Var4.f13241M;
                        Y0 y02 = Y0.METERING_REPEATING;
                        List singletonList = Collections.singletonList(y02);
                        LinkedHashMap linkedHashMap2 = (LinkedHashMap) bVar.f9934M;
                        T0 t03 = (T0) linkedHashMap2.get(x6);
                        if (t03 == null) {
                            t03 = new T0(g02, e0Var, null, singletonList);
                            linkedHashMap2.put(x6, t03);
                        }
                        t03.f1232e = true;
                        bVar.R(x6, g02, e0Var, null, singletonList);
                        f0 f0Var5 = this.f13114u0;
                        G0 g03 = (G0) f0Var5.f13240L;
                        e0 e0Var2 = (e0) f0Var5.f13241M;
                        List singletonList2 = Collections.singletonList(y02);
                        LinkedHashMap linkedHashMap3 = (LinkedHashMap) bVar.f9934M;
                        T0 t04 = (T0) linkedHashMap3.get(x6);
                        if (t04 == null) {
                            t04 = new T0(g03, e0Var2, null, singletonList2);
                            linkedHashMap3.put(x6, t04);
                        }
                        z3 = true;
                        t04.f1233f = true;
                    } else {
                        z3 = true;
                    }
                }
            } else {
                z3 = true;
            }
            z6 = z3;
        }
        this.f13096a0.f13308v = z6;
        if (!z6) {
            E1.x.c("Camera2CameraImpl", "The repeating surface is missing, CameraControl and ImageCapture may encounter issues due to the absence of repeating surface. Please add a UseCase (Preview or ImageAnalysis) that can provide a repeating surface for CameraControl and ImageCapture to function properly.");
        }
    }

    public final void r() {
        boolean z3;
        ArrayList<H.S> arrayList;
        int intValue;
        if (this.f13093X != EnumC1763x.CLOSING && this.f13093X != EnumC1763x.RELEASING && (this.f13093X != EnumC1763x.REOPENING || this.f13100e0 == 0)) {
            z3 = false;
        } else {
            z3 = true;
        }
        AbstractC1394c.f("closeCamera should only be called in a CLOSING, RELEASING or REOPENING (with error) state. Current state: " + this.f13093X + " (error: " + w(this.f13100e0) + ")", z3);
        D();
        T t6 = this.f13101f0;
        synchronized (t6.f13149a) {
            try {
                if (!t6.f13150b.isEmpty()) {
                    arrayList = new ArrayList(t6.f13150b);
                    t6.f13150b.clear();
                } else {
                    arrayList = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayList != null) {
            for (H.S s6 : arrayList) {
                for (AbstractC0089n abstractC0089n : s6.f1222d) {
                    Object obj = s6.f1224f.f1216a.get("CAPTURE_CONFIG_ID_KEY");
                    if (obj == null) {
                        intValue = -1;
                    } else {
                        intValue = ((Integer) obj).intValue();
                    }
                    abstractC0089n.a(intValue);
                }
            }
        }
    }

    @Override // H.E
    public final InterfaceFutureC0908a release() {
        return AbstractC0161a6.a(new C1754n(this, 1));
    }

    public final void s() {
        boolean z3;
        if (this.f13093X != EnumC1763x.RELEASING && this.f13093X != EnumC1763x.CLOSING) {
            z3 = false;
        } else {
            z3 = true;
        }
        AbstractC1394c.f(null, z3);
        AbstractC1394c.f(null, this.f13104j0.isEmpty());
        if (!this.f13112r0) {
            v();
            return;
        }
        if (this.f13113s0) {
            u("Ignored since configAndClose is processing", null);
            return;
        }
        if (!this.f13106l0.f13401b) {
            this.f13112r0 = false;
            v();
            u("Ignore configAndClose and finish the close flow directly since camera is unavailable.", null);
        } else {
            u("Open camera to configAndClose", null);
            a0.m a6 = AbstractC0161a6.a(new C1754n(this, 0));
            this.f13113s0 = true;
            a6.f5390L.a(new RunnableC1757q(this, 1), this.f13091M);
        }
    }

    public final CameraDevice.StateCallback t() {
        ArrayList arrayList = new ArrayList(this.f13089H.D().b().f1163c);
        arrayList.add((L) this.f13115v0.f13244Y);
        arrayList.add(this.f13097b0);
        return W7.a(arrayList);
    }

    public final String toString() {
        return String.format(Locale.US, "Camera@%x[id=%s]", Integer.valueOf(hashCode()), this.f13098c0.f13120a);
    }

    public final void u(String str, Throwable th) {
        E1.x.b("Camera2CameraImpl", "{" + toString() + "} " + str, th);
    }

    public final void v() {
        boolean z3;
        if (this.f13093X != EnumC1763x.RELEASING && this.f13093X != EnumC1763x.CLOSING) {
            z3 = false;
        } else {
            z3 = true;
        }
        AbstractC1394c.f(null, z3);
        AbstractC1394c.f(null, this.f13104j0.isEmpty());
        this.f13099d0 = null;
        if (this.f13093X == EnumC1763x.CLOSING) {
            E(EnumC1763x.INITIALIZED);
            return;
        }
        v.p pVar = this.f13090L;
        pVar.f13676a.A(this.f13106l0);
        E(EnumC1763x.RELEASED);
        a0.i iVar = this.f13103i0;
        if (iVar != null) {
            iVar.a(null);
            this.f13103i0 = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean z(f0 f0Var) {
        int i6;
        int i7;
        boolean z3;
        B.C c6;
        f0Var.getClass();
        ArrayList arrayList = new ArrayList();
        synchronized (this.f13119z0) {
            try {
                i6 = 0;
                if (this.f13107m0.b() == 2) {
                    i7 = 1;
                } else {
                    i7 = 0;
                }
            } finally {
            }
        }
        io.sentry.internal.debugmeta.b bVar = this.f13089H;
        bVar.getClass();
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) bVar.f9934M).entrySet()) {
            if (((T0) entry.getValue()).f1232e) {
                arrayList2.add((T0) entry.getValue());
            }
        }
        for (T0 t0 : Collections.unmodifiableCollection(arrayList2)) {
            List list = t0.f1231d;
            if (list == null || list.get(i6) != Y0.METERING_REPEATING) {
                if (t0.f1230c == null || t0.f1231d == null) {
                    z3 = true;
                    E1.x.m("Camera2CameraImpl", "Invalid stream spec or capture types in " + t0);
                    break;
                }
                G0 g02 = t0.f1228a;
                W0 w02 = t0.f1229b;
                for (H.Y y2 : g02.b()) {
                    j0 j0Var = this.f13087D0;
                    int A6 = w02.A();
                    Size size = y2.f1263h;
                    J0 j = w02.j();
                    C0087m l4 = j0Var.l(A6);
                    M0 m02 = M0.CAPTURE_SESSION_TABLES;
                    J0 j02 = P0.f1203e;
                    P0 b6 = O2.G0.b(A6, size, l4, i7, m02, j);
                    int A7 = w02.A();
                    Size size2 = y2.f1263h;
                    C0085l c0085l = t0.f1230c;
                    B.E e5 = c0085l.f1340c;
                    List list2 = t0.f1231d;
                    H.U u6 = c0085l.f1343f;
                    int i8 = c0085l.f1341d;
                    Range range = c0085l.f1342e;
                    Boolean bool = (Boolean) w02.h(W0.f1237A, Boolean.FALSE);
                    Objects.requireNonNull(bool);
                    arrayList.add(new C0071e(b6, A7, size2, e5, list2, u6, i8, range, bool.booleanValue()));
                    i6 = i6;
                }
            }
        }
        boolean z4 = i6;
        z3 = true;
        HashMap hashMap = new HashMap();
        hashMap.put((e0) f0Var.f13241M, Collections.singletonList((Size) f0Var.f13242Q));
        try {
            this.f13087D0.j(i7, arrayList, hashMap, false, false, false);
            u("Surface combination with metering repeating supported!", null);
            c6 = this.f13109o0;
        } catch (IllegalArgumentException e6) {
            u("Surface combination with metering repeating  not supported!", e6);
        }
        if (c6 == null || ((Boolean) c6.f96H.h(B.C.f95f0, Boolean.TRUE)).booleanValue()) {
            return z4;
        }
        return z3;
    }
}
