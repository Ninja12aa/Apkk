package u;

import B.C0009c0;
import B.C0016g;
import B.C0034w;
import B.G0;
import D.AbstractC0097o;
import D.AbstractC0118z;
import D.C0069a;
import D.C0073c;
import D.C0091l;
import D.C0093m;
import D.C0096n0;
import D.C0111v0;
import D.C0116y;
import D.InterfaceC0112w;
import D.P0;
import D.Q0;
import D.Y0;
import D.a1;
import D.c1;
import X2.AbstractC0329u;
import X2.K3;
import Y2.AbstractC0563w0;
import android.content.Context;
import android.hardware.camera2.CameraDevice;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraOutputConfigNullPointerQuirk;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraSurfaceCleanupQuirk;
import com.google.common.util.concurrent.ListenableFuture;
import g3.C1346A;
import g3.J1;
import java.util.ArrayList;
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
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import n.C1610n;
import v.C1792a;
import v.C1800i;
import v.C1806o;
import x.AbstractC1845a;

/* renamed from: u.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1785z implements D.F {

    /* renamed from: S, reason: collision with root package name */
    public final C0009c0 f12164S;

    /* renamed from: T, reason: collision with root package name */
    public final C1806o f12165T;

    /* renamed from: U, reason: collision with root package name */
    public final G.k f12166U;

    /* renamed from: V, reason: collision with root package name */
    public final G.e f12167V;

    /* renamed from: W, reason: collision with root package name */
    public final C0009c0 f12168W;

    /* renamed from: X, reason: collision with root package name */
    public final n2.g f12169X;

    /* renamed from: Y, reason: collision with root package name */
    public final C1772l f12170Y;

    /* renamed from: Z, reason: collision with root package name */
    public final C1784y f12171Z;

    /* renamed from: a0, reason: collision with root package name */
    public final C1751C f12172a0;

    /* renamed from: b0, reason: collision with root package name */
    public CameraDevice f12173b0;

    /* renamed from: c0, reason: collision with root package name */
    public int f12174c0;

    /* renamed from: d0, reason: collision with root package name */
    public e0 f12175d0;

    /* renamed from: e0, reason: collision with root package name */
    public final LinkedHashMap f12176e0;

    /* renamed from: f0, reason: collision with root package name */
    public int f12177f0;

    /* renamed from: g0, reason: collision with root package name */
    public final C1778s f12178g0;

    /* renamed from: h0, reason: collision with root package name */
    public final C1610n f12179h0;

    /* renamed from: i0, reason: collision with root package name */
    public final D.K f12180i0;

    /* renamed from: j0, reason: collision with root package name */
    public final boolean f12181j0;

    /* renamed from: k0, reason: collision with root package name */
    public final boolean f12182k0;

    /* renamed from: l0, reason: collision with root package name */
    public boolean f12183l0;
    public boolean m0;

    /* renamed from: n0, reason: collision with root package name */
    public boolean f12184n0;

    /* renamed from: o0, reason: collision with root package name */
    public o0 f12185o0;
    public final o0 p0;
    public final o0 q0;

    /* renamed from: r0, reason: collision with root package name */
    public final HashSet f12186r0;

    /* renamed from: s0, reason: collision with root package name */
    public InterfaceC0112w f12187s0;

    /* renamed from: t0, reason: collision with root package name */
    public final Object f12188t0;

    /* renamed from: u0, reason: collision with root package name */
    public boolean f12189u0;

    /* renamed from: v0, reason: collision with root package name */
    public final f0 f12190v0;

    /* renamed from: w0, reason: collision with root package name */
    public final i1.n f12191w0;

    /* renamed from: x0, reason: collision with root package name */
    public final r0 f12192x0;

    /* renamed from: y0, reason: collision with root package name */
    public final n2.g f12193y0;

    /* renamed from: z0, reason: collision with root package name */
    public volatile int f12194z0 = 3;

    public C1785z(Context context, C1806o c1806o, String str, C1751C c1751c, C1610n c1610n, D.K k6, Executor executor, Handler handler, f0 f0Var, long j) {
        C0009c0 c0009c0 = new C0009c0(10);
        this.f12168W = c0009c0;
        this.f12174c0 = 0;
        new AtomicInteger(0);
        this.f12176e0 = new LinkedHashMap();
        this.f12177f0 = 0;
        this.f12183l0 = false;
        this.m0 = false;
        this.f12184n0 = true;
        this.f12186r0 = new HashSet();
        this.f12187s0 = AbstractC0118z.f1193a;
        this.f12188t0 = new Object();
        this.f12189u0 = false;
        this.f12193y0 = new n2.g(this);
        this.f12165T = c1806o;
        this.f12179h0 = c1610n;
        this.f12180i0 = k6;
        G.e eVar = new G.e(handler);
        this.f12167V = eVar;
        G.k kVar = new G.k(executor);
        this.f12166U = kVar;
        this.f12171Z = new C1784y(this, kVar, eVar, j);
        this.f12164S = new C0009c0(str);
        ((androidx.lifecycle.E) c0009c0.f192T).postValue(new C0096n0(D.E.f901V));
        n2.g gVar = new n2.g(k6);
        this.f12169X = gVar;
        o0 o0Var = new o0();
        o0Var.f12062b = new Object();
        o0Var.f12063c = new LinkedHashSet();
        o0Var.f12064d = new LinkedHashSet();
        o0Var.f12065e = new LinkedHashSet();
        o0Var.f12066f = new Y(o0Var);
        o0Var.f12061a = kVar;
        this.p0 = o0Var;
        this.f12190v0 = f0Var;
        try {
            C1800i b2 = c1806o.b(str);
            C1772l c1772l = new C1772l(b2, eVar, kVar, new C1779t(this), c1751c.f11855h);
            this.f12170Y = c1772l;
            this.f12172a0 = c1751c;
            c1751c.n(c1772l);
            c1751c.f11854g.b((androidx.lifecycle.E) gVar.f11325U);
            this.f12191w0 = i1.n.i(b2);
            this.f12175d0 = z();
            B.D d4 = c1751c.f11855h;
            B.D d6 = AbstractC1845a.f12383a;
            o0 o0Var2 = new o0();
            o0Var2.f12061a = kVar;
            o0Var2.f12062b = eVar;
            o0Var2.f12063c = handler;
            o0Var2.f12064d = o0Var;
            o0Var2.f12065e = d4;
            o0Var2.f12066f = d6;
            this.q0 = o0Var2;
            this.f12181j0 = c1751c.f11855h.b(LegacyCameraOutputConfigNullPointerQuirk.class);
            this.f12182k0 = c1751c.f11855h.b(LegacyCameraSurfaceCleanupQuirk.class);
            C1778s c1778s = new C1778s(this, str);
            this.f12178g0 = c1778s;
            C1779t c1779t = new C1779t(this);
            synchronized (k6.f923b) {
                v0.e.g(true ^ k6.f926e.containsKey(this), "Camera is already registered: " + this);
                k6.f926e.put(this, new D.J(kVar, c1779t, c1778s));
            }
            c1806o.f12234a.s(kVar, c1778s);
            this.f12192x0 = new r0(context, str, c1806o, new C1346A(13));
        } catch (C1792a e6) {
            throw new C0034w(e6);
        }
    }

    public static String v(int i5) {
        return i5 != 0 ? i5 != 1 ? i5 != 2 ? i5 != 3 ? i5 != 4 ? i5 != 5 ? "UNKNOWN ERROR" : "ERROR_CAMERA_SERVICE" : "ERROR_CAMERA_DEVICE" : "ERROR_CAMERA_DISABLED" : "ERROR_MAX_CAMERAS_IN_USE" : "ERROR_CAMERA_IN_USE" : "ERROR_NONE";
    }

    public static String w(o0 o0Var) {
        StringBuilder sb = new StringBuilder("MeteringRepeating");
        o0Var.getClass();
        sb.append(o0Var.hashCode());
        return sb.toString();
    }

    public static String x(G0 g02) {
        return g02.h() + g02.hashCode();
    }

    public final void A(boolean z2) {
        if (!z2) {
            this.f12171Z.f12155e.f12123b = -1L;
        }
        this.f12171Z.a();
        this.f12193y0.d();
        t("Opening camera.", null);
        E(8);
        try {
            this.f12165T.f12234a.r(this.f12172a0.f11848a, this.f12166U, s());
        } catch (SecurityException e6) {
            t("Unable to open camera due to " + e6.getMessage(), null);
            E(7);
            this.f12171Z.b();
        } catch (C1792a e7) {
            t("Unable to open camera due to " + e7.getMessage(), null);
            if (e7.f12202S == 10001) {
                F(3, new C0016g(7, e7), true);
                return;
            }
            n2.g gVar = this.f12193y0;
            if (((C1785z) gVar.f11325U).f12194z0 != 8) {
                ((C1785z) gVar.f11325U).t("Don't need the onError timeout handler.", null);
                return;
            }
            ((C1785z) gVar.f11325U).t("Camera waiting for onError.", null);
            gVar.d();
            gVar.f11324T = new J1(gVar);
        }
    }

    public final void B() {
        int i5 = 1;
        v0.e.g(this.f12194z0 == 9, null);
        P0 n4 = this.f12164S.n();
        if (!n4.f962k || !n4.j) {
            t("Unable to create capture session due to conflicting configurations", null);
            return;
        }
        if (!this.f12180i0.e(this.f12173b0.getId(), this.f12179h0.r(this.f12173b0.getId()))) {
            t("Unable to create capture session in camera operating mode = " + this.f12179h0.f11189a, null);
            return;
        }
        HashMap hashMap = new HashMap();
        Collection<Q0> o6 = this.f12164S.o();
        Collection p6 = this.f12164S.p();
        C0073c c0073c = q0.f12077a;
        ArrayList arrayList = new ArrayList(p6);
        Iterator it = o6.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Q0 q0 = (Q0) it.next();
            C0111v0 c0111v0 = q0.f976g.f953b;
            C0073c c0073c2 = q0.f12077a;
            if (c0111v0.f1185S.containsKey(c0073c2) && q0.b().size() != 1) {
                B5.a.c("StreamUseCaseUtil", String.format("SessionConfig has stream use case but also contains %d surfaces, abort populateSurfaceToStreamUseCaseMapping().", Integer.valueOf(q0.b().size())));
                break;
            }
            if (q0.f976g.f953b.f1185S.containsKey(c0073c2)) {
                int i6 = 0;
                for (Q0 q02 : o6) {
                    if (((a1) arrayList.get(i6)).i() == c1.f1069X) {
                        v0.e.g(!q02.b().isEmpty(), "MeteringRepeating should contain a surface");
                        hashMap.put((D.X) q02.b().get(0), 1L);
                    } else if (q02.f976g.f953b.f1185S.containsKey(c0073c2) && !q02.b().isEmpty()) {
                        hashMap.put((D.X) q02.b().get(0), (Long) q02.f976g.f953b.f(c0073c2));
                    }
                    i6++;
                }
            }
        }
        e0 e0Var = this.f12175d0;
        synchronized (e0Var.f11946a) {
            e0Var.f11956l = hashMap;
        }
        e0 e0Var2 = this.f12175d0;
        Q0 b2 = n4.b();
        CameraDevice cameraDevice = this.f12173b0;
        cameraDevice.getClass();
        o0 o0Var = this.q0;
        H.l.a(e0Var2.l(b2, cameraDevice, new w0((B.D) o0Var.f12065e, (B.D) o0Var.f12066f, (o0) o0Var.f12064d, (G.k) o0Var.f12061a, (G.e) o0Var.f12062b, (Handler) o0Var.f12063c)), new r(this, e0Var2, i5), this.f12166U);
    }

    public final void C() {
        if (this.f12185o0 != null) {
            StringBuilder sb = new StringBuilder("MeteringRepeating");
            this.f12185o0.getClass();
            sb.append(this.f12185o0.hashCode());
            String sb2 = sb.toString();
            C0009c0 c0009c0 = this.f12164S;
            LinkedHashMap linkedHashMap = (LinkedHashMap) c0009c0.f193U;
            if (linkedHashMap.containsKey(sb2)) {
                Y0 y02 = (Y0) linkedHashMap.get(sb2);
                y02.f1034e = false;
                if (!y02.f1035f) {
                    linkedHashMap.remove(sb2);
                }
            }
            StringBuilder sb3 = new StringBuilder("MeteringRepeating");
            this.f12185o0.getClass();
            sb3.append(this.f12185o0.hashCode());
            String sb4 = sb3.toString();
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) c0009c0.f193U;
            if (linkedHashMap2.containsKey(sb4)) {
                Y0 y03 = (Y0) linkedHashMap2.get(sb4);
                y03.f1035f = false;
                if (!y03.f1034e) {
                    linkedHashMap2.remove(sb4);
                }
            }
            o0 o0Var = this.f12185o0;
            o0Var.getClass();
            B5.a.b("MeteringRepeating", "MeteringRepeating clear!");
            B.A0 a02 = (B.A0) o0Var.f12061a;
            if (a02 != null) {
                a02.a();
            }
            o0Var.f12061a = null;
            this.f12185o0 = null;
        }
    }

    public final void D() {
        Q0 q0;
        List unmodifiableList;
        v0.e.g(this.f12175d0 != null, null);
        t("Resetting Capture Session", null);
        e0 e0Var = this.f12175d0;
        synchronized (e0Var.f11946a) {
            q0 = e0Var.f11951f;
        }
        synchronized (e0Var.f11946a) {
            unmodifiableList = Collections.unmodifiableList(e0Var.f11947b);
        }
        e0 z2 = z();
        this.f12175d0 = z2;
        z2.n(q0);
        this.f12175d0.j(unmodifiableList);
        if (AbstractC1781v.j(this.f12194z0) != 8) {
            t("Skipping Capture Session state check due to current camera state: " + AbstractC1781v.k(this.f12194z0) + " and previous session status: " + e0Var.h(), null);
        } else if (this.f12181j0 && e0Var.h()) {
            t("Close camera before creating new session", null);
            E(6);
        }
        if (this.f12182k0 && e0Var.h()) {
            t("ConfigAndClose is required when close the camera.", null);
            this.f12183l0 = true;
        }
        e0Var.a();
        ListenableFuture m6 = e0Var.m();
        t("Releasing session in state ".concat(AbstractC1781v.i(this.f12194z0)), null);
        this.f12176e0.put(e0Var, m6);
        H.l.a(m6, new r(this, e0Var, 0), AbstractC0329u.a());
    }

    public final void E(int i5) {
        F(i5, null, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x019c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void F(int r11, B.C0016g r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 690
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u.C1785z.F(int, B.g, boolean):void");
    }

    public final ArrayList G(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            G0 g02 = (G0) it.next();
            arrayList2.add(new C1761c(x(g02), g02.getClass(), this.f12184n0 ? g02.f109m : g02.f110n, g02.f103f, g02.c(), g02.f104g, g02.d() == null ? null : Q.d.I(g02)));
        }
        return arrayList2;
    }

    public final void H(ArrayList arrayList) {
        Size size;
        boolean isEmpty = this.f12164S.o().isEmpty();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        Rational rational = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C1761c c1761c = (C1761c) it.next();
            if (!this.f12164S.u(c1761c.f11932a)) {
                C0009c0 c0009c0 = this.f12164S;
                String str = c1761c.f11932a;
                Q0 q0 = c1761c.f11934c;
                a1 a1Var = c1761c.f11935d;
                C0091l c0091l = c1761c.f11937f;
                ArrayList arrayList3 = c1761c.f11938g;
                LinkedHashMap linkedHashMap = (LinkedHashMap) c0009c0.f193U;
                Y0 y02 = (Y0) linkedHashMap.get(str);
                if (y02 == null) {
                    y02 = new Y0(q0, a1Var, c0091l, arrayList3);
                    linkedHashMap.put(str, y02);
                }
                y02.f1034e = true;
                c0009c0.y(str, q0, a1Var, c0091l, arrayList3);
                arrayList2.add(c1761c.f11932a);
                if (c1761c.f11933b == B.r0.class && (size = c1761c.f11936e) != null) {
                    rational = new Rational(size.getWidth(), size.getHeight());
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        t("Use cases [" + TextUtils.join(", ", arrayList2) + "] now ATTACHED", null);
        if (isEmpty) {
            this.f12170Y.z(true);
            C1772l c1772l = this.f12170Y;
            synchronized (c1772l.f12004d) {
                c1772l.f12015p++;
            }
        }
        p();
        L();
        K();
        D();
        if (this.f12194z0 == 9) {
            B();
        } else {
            int j = AbstractC1781v.j(this.f12194z0);
            if (j == 2 || j == 3) {
                I(false);
            } else if (j != 4) {
                t("open() ignored due to being in state: ".concat(AbstractC1781v.k(this.f12194z0)), null);
            } else {
                E(7);
                if (!this.f12176e0.isEmpty() && !this.m0 && this.f12174c0 == 0) {
                    v0.e.g(this.f12173b0 != null, "Camera Device should be open if session close is not complete");
                    E(9);
                    B();
                }
            }
        }
        if (rational != null) {
            this.f12170Y.f12008h.f12030e = rational;
        }
    }

    public final void I(boolean z2) {
        t("Attempting to force open the camera.", null);
        if (this.f12180i0.d(this)) {
            A(z2);
        } else {
            t("No cameras available. Waiting for available camera before opening camera.", null);
            E(4);
        }
    }

    public final void J(boolean z2) {
        t("Attempting to open the camera.", null);
        if (this.f12178g0.f12107b && this.f12180i0.d(this)) {
            A(z2);
        } else {
            t("No cameras available. Waiting for available camera before opening camera.", null);
            E(4);
        }
    }

    public final void K() {
        C0009c0 c0009c0 = this.f12164S;
        c0009c0.getClass();
        P0 p0 = new P0();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) c0009c0.f193U).entrySet()) {
            Y0 y02 = (Y0) entry.getValue();
            if (y02.f1035f && y02.f1034e) {
                String str = (String) entry.getKey();
                p0.a(y02.f1030a);
                arrayList.add(str);
            }
        }
        B5.a.b("UseCaseAttachState", "Active and attached use case: " + arrayList + " for camera: " + ((String) c0009c0.f192T));
        boolean z2 = p0.f962k && p0.j;
        C1772l c1772l = this.f12170Y;
        if (!z2) {
            c1772l.f12023x = 1;
            c1772l.f12008h.f12037m = 1;
            c1772l.f12013n.f942c = 1;
            this.f12175d0.n(c1772l.s());
            return;
        }
        int i5 = p0.b().f976g.f954c;
        c1772l.f12023x = i5;
        c1772l.f12008h.f12037m = i5;
        c1772l.f12013n.f942c = i5;
        p0.a(c1772l.s());
        this.f12175d0.n(p0.b());
    }

    public final void L() {
        Iterator it = this.f12164S.p().iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            z2 |= ((Boolean) ((a1) it.next()).g(a1.f1055y, Boolean.FALSE)).booleanValue();
        }
        this.f12170Y.f12011l.f11865c = z2;
    }

    @Override // B.F0
    public final void c(G0 g02) {
        this.f12166U.execute(new RunnableC1776p(this, x(g02), this.f12184n0 ? g02.f109m : g02.f110n, g02.f103f, g02.f104g, g02.d() == null ? null : Q.d.I(g02), 1));
    }

    @Override // D.F
    public final void d(boolean z2) {
        this.f12166U.execute(new A.d(this, z2, 3));
    }

    @Override // B.F0
    public final void e(G0 g02) {
        this.f12166U.execute(new e.c(17, this, x(g02)));
    }

    @Override // D.F
    public final void f(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        if (arrayList2.isEmpty()) {
            return;
        }
        ArrayList arrayList3 = new ArrayList(G(arrayList2));
        Iterator it = new ArrayList(arrayList2).iterator();
        while (it.hasNext()) {
            G0 g02 = (G0) it.next();
            String x6 = x(g02);
            HashSet hashSet = this.f12186r0;
            if (hashSet.contains(x6)) {
                g02.v();
                hashSet.remove(x6);
            }
        }
        this.f12166U.execute(new RunnableC1775o(this, arrayList3, 0));
    }

    @Override // D.F
    public final void g(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        if (arrayList2.isEmpty()) {
            return;
        }
        C1772l c1772l = this.f12170Y;
        synchronized (c1772l.f12004d) {
            c1772l.f12015p++;
        }
        Iterator it = new ArrayList(arrayList2).iterator();
        while (it.hasNext()) {
            G0 g02 = (G0) it.next();
            String x6 = x(g02);
            HashSet hashSet = this.f12186r0;
            if (!hashSet.contains(x6)) {
                hashSet.add(x6);
                g02.u();
                g02.s();
            }
        }
        try {
            this.f12166U.execute(new RunnableC1775o(this, new ArrayList(G(arrayList2)), 1));
        } catch (RejectedExecutionException e6) {
            t("Unable to attach use cases.", e6);
            c1772l.q();
        }
    }

    @Override // B.F0
    public final void h(G0 g02) {
        g02.getClass();
        this.f12166U.execute(new RunnableC1776p(this, x(g02), this.f12184n0 ? g02.f109m : g02.f110n, g02.f103f, g02.f104g, g02.d() == null ? null : Q.d.I(g02), 0));
    }

    @Override // D.F
    public final void j(boolean z2) {
        this.f12184n0 = z2;
    }

    @Override // D.F
    public final D.D k() {
        return this.f12172a0;
    }

    @Override // D.F
    public final D.C l() {
        return this.f12170Y;
    }

    @Override // D.F
    public final InterfaceC0112w m() {
        return this.f12187s0;
    }

    @Override // D.F
    public final void n(C0116y c0116y) {
        if (c0116y == null) {
            c0116y = AbstractC0118z.f1193a;
        }
        c0116y.k();
        this.f12187s0 = c0116y;
        synchronized (this.f12188t0) {
        }
    }

    @Override // B.F0
    public final void o(G0 g02) {
        g02.getClass();
        this.f12166U.execute(new N.f(this, x(g02), this.f12184n0 ? g02.f109m : g02.f110n, g02.f103f, g02.f104g, g02.d() == null ? null : Q.d.I(g02), 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0107, code lost:
    
        r4 = (android.util.Size) r6.get(r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p() {
        /*
            Method dump skipped, instructions count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u.C1785z.p():void");
    }

    public final void q() {
        ArrayList<D.O> arrayList;
        v0.e.g(this.f12194z0 == 5 || this.f12194z0 == 2 || (this.f12194z0 == 7 && this.f12174c0 != 0), "closeCamera should only be called in a CLOSING, RELEASING or REOPENING (with error) state. Current state: " + AbstractC1781v.k(this.f12194z0) + " (error: " + v(this.f12174c0) + ")");
        D();
        e0 e0Var = this.f12175d0;
        synchronized (e0Var.f11946a) {
            try {
                if (e0Var.f11947b.isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(e0Var.f11947b);
                    e0Var.f11947b.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayList != null) {
            for (D.O o6 : arrayList) {
                Iterator it = o6.f956e.iterator();
                while (it.hasNext()) {
                    ((AbstractC0097o) it.next()).a(o6.a());
                }
            }
        }
    }

    public final void r() {
        v0.e.g(this.f12194z0 == 2 || this.f12194z0 == 5, null);
        v0.e.g(this.f12176e0.isEmpty(), null);
        if (!this.f12183l0) {
            u();
            return;
        }
        if (this.m0) {
            t("Ignored since configAndClose is processing", null);
            return;
        }
        if (!this.f12178g0.f12107b) {
            this.f12183l0 = false;
            u();
            t("Ignore configAndClose and finish the close flow directly since camera is unavailable.", null);
        } else {
            t("Open camera to configAndClose", null);
            androidx.concurrent.futures.n a3 = K3.a(new C1774n(this, 1));
            this.m0 = true;
            a3.addListener(new com.facebook.appevents.b(12, this), this.f12166U);
        }
    }

    public final CameraDevice.StateCallback s() {
        ArrayList arrayList = new ArrayList(this.f12164S.n().b().f972c);
        arrayList.add((Y) this.p0.f12066f);
        arrayList.add(this.f12171Z);
        return AbstractC0563w0.a(arrayList);
    }

    public final void t(String str, Throwable th) {
        String str2 = "{" + toString() + "} " + str;
        String g2 = B5.a.g("Camera2CameraImpl");
        if (B5.a.f(3, g2)) {
            Log.d(g2, str2, th);
        }
    }

    public final String toString() {
        return String.format(Locale.US, "Camera@%x[id=%s]", Integer.valueOf(hashCode()), this.f12172a0.f11848a);
    }

    public final void u() {
        v0.e.g(this.f12194z0 == 2 || this.f12194z0 == 5, null);
        v0.e.g(this.f12176e0.isEmpty(), null);
        this.f12173b0 = null;
        if (this.f12194z0 == 5) {
            E(3);
            return;
        }
        this.f12165T.f12234a.v(this.f12178g0);
        E(1);
    }

    public final boolean y() {
        int i5;
        ArrayList arrayList = new ArrayList();
        synchronized (this.f12188t0) {
            try {
                i5 = this.f12179h0.f11189a == 2 ? 1 : 0;
            } finally {
            }
        }
        C0009c0 c0009c0 = this.f12164S;
        c0009c0.getClass();
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) c0009c0.f193U).entrySet()) {
            if (((Y0) entry.getValue()).f1034e) {
                arrayList2.add((Y0) entry.getValue());
            }
        }
        for (Y0 y02 : Collections.unmodifiableCollection(arrayList2)) {
            List list = y02.f1033d;
            if (list == null || list.get(0) != c1.f1069X) {
                if (y02.f1032c == null || y02.f1033d == null) {
                    B5.a.h("Camera2CameraImpl", "Invalid stream spec or capture types in " + y02);
                    return false;
                }
                Q0 q0 = y02.f1030a;
                a1 a1Var = y02.f1031b;
                for (D.X x6 : q0.b()) {
                    r0 r0Var = this.f12192x0;
                    int p6 = a1Var.p();
                    C0093m b2 = C0093m.b(i5, p6, x6.f1022h, r0Var.i(p6));
                    int p7 = a1Var.p();
                    Size size = x6.f1022h;
                    C0091l c0091l = y02.f1032c;
                    arrayList.add(new C0069a(b2, p7, size, c0091l.f1132b, y02.f1033d, c0091l.f1134d, (Range) a1Var.g(a1.f1054x, null)));
                }
            }
        }
        this.f12185o0.getClass();
        HashMap hashMap = new HashMap();
        o0 o0Var = this.f12185o0;
        hashMap.put((n0) o0Var.f12063c, Collections.singletonList((Size) o0Var.f12064d));
        try {
            this.f12192x0.g(i5, arrayList, hashMap, false, false);
            t("Surface combination with metering repeating supported!", null);
            return true;
        } catch (IllegalArgumentException e6) {
            t("Surface combination with metering repeating  not supported!", e6);
            return false;
        }
    }

    public final e0 z() {
        e0 e0Var;
        synchronized (this.f12188t0) {
            e0Var = new e0(this.f12191w0, this.f12172a0.f11855h, false);
        }
        return e0Var;
    }
}
