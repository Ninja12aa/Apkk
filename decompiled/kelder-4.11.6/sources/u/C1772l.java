package u;

import B.C0009c0;
import B.C0028p;
import B.InterfaceC0021i0;
import D.C0073c;
import D.C0100p0;
import D.C0103r0;
import D.C0111v0;
import D.InterfaceC0110v;
import D.M0;
import D.Q0;
import D.V0;
import D.Y0;
import D.a1;
import H1.RunnableC0146c;
import X2.AbstractC0329u;
import X2.K3;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.ImageWriter;
import android.os.Build;
import android.util.ArrayMap;
import android.util.Range;
import android.util.Size;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import t.C1737a;
import v.C1800i;
import y.C1887a;

/* renamed from: u.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1772l implements D.C {

    /* renamed from: b, reason: collision with root package name */
    public final C1770j f12002b;

    /* renamed from: c, reason: collision with root package name */
    public final G.k f12003c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f12004d = new Object();

    /* renamed from: e, reason: collision with root package name */
    public final C1800i f12005e;

    /* renamed from: f, reason: collision with root package name */
    public final C1779t f12006f;

    /* renamed from: g, reason: collision with root package name */
    public final M0 f12007g;

    /* renamed from: h, reason: collision with root package name */
    public final l0 f12008h;

    /* renamed from: i, reason: collision with root package name */
    public final E2.p f12009i;
    public final y0 j;

    /* renamed from: k, reason: collision with root package name */
    public final E2.p f12010k;

    /* renamed from: l, reason: collision with root package name */
    public final D0 f12011l;

    /* renamed from: m, reason: collision with root package name */
    public final A.e f12012m;

    /* renamed from: n, reason: collision with root package name */
    public final D.N f12013n;

    /* renamed from: o, reason: collision with root package name */
    public final n2.g f12014o;

    /* renamed from: p, reason: collision with root package name */
    public int f12015p;

    /* renamed from: q, reason: collision with root package name */
    public I.j f12016q;

    /* renamed from: r, reason: collision with root package name */
    public volatile boolean f12017r;

    /* renamed from: s, reason: collision with root package name */
    public volatile int f12018s;

    /* renamed from: t, reason: collision with root package name */
    public final i1.n f12019t;

    /* renamed from: u, reason: collision with root package name */
    public final C1887a f12020u;

    /* renamed from: v, reason: collision with root package name */
    public final AtomicLong f12021v;

    /* renamed from: w, reason: collision with root package name */
    public volatile ListenableFuture f12022w;

    /* renamed from: x, reason: collision with root package name */
    public int f12023x;

    /* renamed from: y, reason: collision with root package name */
    public long f12024y;

    public C1772l(C1800i c1800i, G.e eVar, G.k kVar, C1779t c1779t, B.D d4) {
        M0 m0 = new M0();
        this.f12007g = m0;
        this.f12015p = 0;
        this.f12017r = false;
        this.f12018s = 2;
        this.f12021v = new AtomicLong(0L);
        this.f12022w = H.n.f1756U;
        this.f12023x = 1;
        this.f12024y = 0L;
        C1769i c1769i = new C1769i();
        c1769i.f11988a = new HashSet();
        c1769i.f11989b = new ArrayMap();
        this.f12005e = c1800i;
        this.f12006f = c1779t;
        this.f12003c = kVar;
        this.f12014o = new n2.g(kVar);
        C1770j c1770j = new C1770j(kVar);
        this.f12002b = c1770j;
        m0.f932b.f942c = this.f12023x;
        m0.f932b.b(new C1758a0(c1770j));
        m0.f932b.b(c1769i);
        this.f12010k = new E2.p(this, c1800i, kVar, 1);
        this.f12008h = new l0(this, eVar, kVar, d4);
        this.f12009i = new E2.p(this, c1800i, kVar, 2);
        this.j = new y0(this, c1800i, kVar);
        this.f12011l = new D0(c1800i);
        this.f12019t = new i1.n(d4, 22);
        this.f12020u = new C1887a(d4, 0);
        this.f12012m = new A.e(this, kVar);
        this.f12013n = new D.N(this, c1800i, d4, kVar, eVar);
    }

    public static int t(C1800i c1800i, int i5) {
        int[] iArr = (int[]) c1800i.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        return w(iArr, i5) ? i5 : w(iArr, 1) ? 1 : 0;
    }

    public static boolean w(int[] iArr, int i5) {
        for (int i6 : iArr) {
            if (i5 == i6) {
                return true;
            }
        }
        return false;
    }

    public static boolean x(TotalCaptureResult totalCaptureResult, long j) {
        Long l6;
        if (totalCaptureResult.getRequest() == null) {
            return false;
        }
        Object tag = totalCaptureResult.getRequest().getTag();
        return (tag instanceof V0) && (l6 = (Long) ((V0) tag).f1006a.get("CameraControlSessionUpdateId")) != null && l6.longValue() >= j;
    }

    public final void A(List list) {
        int c6;
        int b2;
        InterfaceC0110v interfaceC0110v;
        C1779t c1779t = this.f12006f;
        c1779t.getClass();
        list.getClass();
        C1785z c1785z = c1779t.f12109a;
        c1785z.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            D.O o6 = (D.O) it.next();
            HashSet hashSet = new HashSet();
            C0100p0.s();
            ArrayList arrayList2 = new ArrayList();
            C0103r0.a();
            hashSet.addAll(o6.f952a);
            C0100p0 v3 = C0100p0.v(o6.f953b);
            arrayList2.addAll(o6.f956e);
            ArrayMap arrayMap = new ArrayMap();
            V0 v02 = o6.f958g;
            for (String str : v02.f1006a.keySet()) {
                arrayMap.put(str, v02.f1006a.get(str));
            }
            C0103r0 c0103r0 = new C0103r0(arrayMap);
            InterfaceC0110v interfaceC0110v2 = (o6.f954c != 5 || (interfaceC0110v = o6.f959h) == null) ? null : interfaceC0110v;
            if (Collections.unmodifiableList(o6.f952a).isEmpty() && o6.f957f) {
                if (hashSet.isEmpty()) {
                    C0009c0 c0009c0 = c1785z.f12164S;
                    c0009c0.getClass();
                    ArrayList arrayList3 = new ArrayList();
                    for (Map.Entry entry : ((LinkedHashMap) c0009c0.f193U).entrySet()) {
                        Y0 y02 = (Y0) entry.getValue();
                        if (y02.f1035f && y02.f1034e) {
                            arrayList3.add(((Y0) entry.getValue()).f1030a);
                        }
                    }
                    Iterator it2 = Collections.unmodifiableCollection(arrayList3).iterator();
                    while (it2.hasNext()) {
                        D.O o7 = ((Q0) it2.next()).f976g;
                        List unmodifiableList = Collections.unmodifiableList(o7.f952a);
                        if (!unmodifiableList.isEmpty()) {
                            if (o7.b() != 0 && (b2 = o7.b()) != 0) {
                                v3.x(a1.f1047B, Integer.valueOf(b2));
                            }
                            if (o7.c() != 0 && (c6 = o7.c()) != 0) {
                                v3.x(a1.f1048C, Integer.valueOf(c6));
                            }
                            Iterator it3 = unmodifiableList.iterator();
                            while (it3.hasNext()) {
                                hashSet.add((D.X) it3.next());
                            }
                        }
                    }
                    if (hashSet.isEmpty()) {
                        B5.a.h("Camera2CameraImpl", "Unable to find a repeating surface to attach to CaptureConfig");
                    }
                } else {
                    B5.a.h("Camera2CameraImpl", "The capture config builder already has surface inside.");
                }
            }
            ArrayList arrayList4 = new ArrayList(hashSet);
            C0111v0 q2 = C0111v0.q(v3);
            ArrayList arrayList5 = new ArrayList(arrayList2);
            V0 v03 = V0.f1005b;
            ArrayMap arrayMap2 = new ArrayMap();
            ArrayMap arrayMap3 = c0103r0.f1006a;
            for (String str2 : arrayMap3.keySet()) {
                arrayMap2.put(str2, arrayMap3.get(str2));
            }
            arrayList.add(new D.O(arrayList4, q2, o6.f954c, o6.f955d, arrayList5, o6.f957f, new V0(arrayMap2), interfaceC0110v2));
        }
        c1785z.t("Issue capture request", null);
        c1785z.f12175d0.j(arrayList);
    }

    public final long B() {
        this.f12024y = this.f12021v.getAndIncrement();
        this.f12006f.f12109a.K();
        return this.f12024y;
    }

    @Override // D.C
    public final ListenableFuture a(final int i5, final int i6) {
        if (!v()) {
            B5.a.h("Camera2CameraControlImp", "Camera is not active.");
            return new H.n(1, new C0028p("Camera is not active.", 0));
        }
        final int i7 = this.f12018s;
        H.d a3 = H.d.a(H.l.f(this.f12022w));
        H.a aVar = new H.a() { // from class: u.h
            @Override // H.a, t2.InterfaceC1746f
            public final ListenableFuture apply(Object obj) {
                D.N n4 = C1772l.this.f12013n;
                int i8 = i6;
                int i9 = i5;
                int i10 = i7;
                return H.l.e(new I(n4.e(i9, i10, i8), (G.k) n4.f946g, i10));
            }
        };
        G.k kVar = this.f12003c;
        a3.getClass();
        return H.l.j(a3, aVar, kVar);
    }

    @Override // D.C
    public final D.S b() {
        C1737a c1737a;
        A.e eVar = this.f12012m;
        synchronized (eVar.f14e) {
            A.g gVar = eVar.f15f;
            gVar.getClass();
            c1737a = new C1737a(2, C0111v0.q(gVar.f21b));
        }
        return c1737a;
    }

    @Override // D.C
    public final void c() {
        n2.g gVar = this.f12014o;
        gVar.getClass();
        ((G.k) gVar.f11324T).execute(new z0(gVar, 0));
    }

    @Override // D.C
    public final ListenableFuture d(float f6) {
        ListenableFuture nVar;
        I.b e6;
        if (!v()) {
            return new H.n(1, new C0028p("Camera is not active.", 0));
        }
        E2.p pVar = this.f12009i;
        synchronized (((C0) pVar.f1382d)) {
            try {
                ((C0) pVar.f1382d).e(f6);
                e6 = I.b.e((C0) pVar.f1382d);
            } catch (IllegalArgumentException e7) {
                nVar = new H.n(1, e7);
            }
        }
        pVar.d(e6);
        nVar = K3.a(new A.f(26, pVar, e6));
        return H.l.f(nVar);
    }

    @Override // D.C
    public final ListenableFuture e(int i5) {
        if (!v()) {
            return new H.n(1, new C0028p("Camera is not active.", 0));
        }
        E2.p pVar = this.f12010k;
        B4.a aVar = (B4.a) pVar.f1381c;
        C1800i c1800i = (C1800i) aVar.f390d;
        CameraCharacteristics.Key key = CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE;
        Range range = (Range) c1800i.a(key);
        if (range == null || ((Integer) range.getLower()).intValue() == 0 || ((Integer) range.getUpper()).intValue() == 0) {
            return new H.n(1, new IllegalArgumentException("ExposureCompensation is not supported"));
        }
        Range range2 = (Range) ((C1800i) aVar.f390d).a(key);
        if (range2.contains((Range) Integer.valueOf(i5))) {
            synchronized (aVar.f389c) {
                aVar.f388b = i5;
            }
            return H.l.f(K3.a(new J(i5, pVar)));
        }
        StringBuilder g2 = AbstractC1781v.g(i5, "Requested ExposureCompensation ", " is not within valid range [");
        g2.append(range2.getUpper());
        g2.append("..");
        g2.append(range2.getLower());
        g2.append("]");
        return new H.n(1, new IllegalArgumentException(g2.toString()));
    }

    @Override // D.C
    public final void f(D.S s6) {
        A.e eVar = this.f12012m;
        J3.c c6 = A.g.d(s6).c();
        synchronized (eVar.f14e) {
            A.g gVar = eVar.f15f;
            gVar.getClass();
            D.Q q2 = D.Q.f967V;
            for (C0073c c0073c : c6.c()) {
                gVar.f21b.w(c0073c, q2, c6.f(c0073c));
            }
        }
        H.l.f(K3.a(new A.c(eVar, 0))).addListener(new RunnableC0146c(25), AbstractC0329u.a());
    }

    @Override // D.C
    public final void g() {
        A.e eVar = this.f12012m;
        synchronized (eVar.f14e) {
            eVar.f15f = new A.g(3);
        }
        H.l.f(K3.a(new A.c(eVar, 1))).addListener(new RunnableC0146c(25), AbstractC0329u.a());
    }

    @Override // D.C
    public final ListenableFuture h(B.G g2) {
        if (!v()) {
            return new H.n(1, new C0028p("Camera is not active.", 0));
        }
        l0 l0Var = this.f12008h;
        l0Var.getClass();
        return H.l.f(K3.a(new A.f(24, l0Var, g2)));
    }

    @Override // D.C
    public final void i(M0 m0) {
        HashMap hashMap;
        StreamConfigurationMap streamConfigurationMap;
        int[] validOutputFormatsForInput;
        D0 d02 = this.f12011l;
        C1800i c1800i = d02.f11863a;
        while (true) {
            L.c cVar = d02.f11864b;
            if (cVar.c()) {
                break;
            } else {
                ((InterfaceC0021i0) cVar.a()).close();
            }
        }
        B.A0 a02 = d02.f11871i;
        StreamConfigurationMap streamConfigurationMap2 = null;
        if (a02 != null) {
            B.u0 u0Var = d02.f11869g;
            if (u0Var != null) {
                H.l.f(a02.f1019e).addListener(new C.j(u0Var, 2), AbstractC0329u.d());
                d02.f11869g = null;
            }
            a02.a();
            d02.f11871i = null;
        }
        ImageWriter imageWriter = d02.j;
        if (imageWriter != null) {
            imageWriter.close();
            d02.j = null;
        }
        boolean z2 = d02.f11865c;
        D.N n4 = m0.f932b;
        if (z2) {
            n4.f942c = 1;
            return;
        }
        if (d02.f11868f) {
            n4.f942c = 1;
            return;
        }
        try {
            streamConfigurationMap2 = (StreamConfigurationMap) c1800i.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        } catch (AssertionError e6) {
            B5.a.c("ZslControlImpl", "Failed to retrieve StreamConfigurationMap, error = " + e6.getMessage());
        }
        if (streamConfigurationMap2 == null || streamConfigurationMap2.getInputFormats() == null) {
            hashMap = new HashMap();
        } else {
            hashMap = new HashMap();
            for (int i5 : streamConfigurationMap2.getInputFormats()) {
                Size[] inputSizes = streamConfigurationMap2.getInputSizes(i5);
                if (inputSizes != null) {
                    Arrays.sort(inputSizes, new F.f(true));
                    hashMap.put(Integer.valueOf(i5), inputSizes[0]);
                }
            }
        }
        if (d02.f11867e && !hashMap.isEmpty() && hashMap.containsKey(34) && (streamConfigurationMap = (StreamConfigurationMap) c1800i.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)) != null && (validOutputFormatsForInput = streamConfigurationMap.getValidOutputFormatsForInput(34)) != null) {
            for (int i6 : validOutputFormatsForInput) {
                if (i6 == 256) {
                    Size size = (Size) hashMap.get(34);
                    B.n0 n0Var = new B.n0(size.getWidth(), size.getHeight(), 34, 9);
                    d02.f11870h = n0Var.f241T;
                    d02.f11869g = new B.u0(n0Var);
                    n0Var.i(new k2.b(13, d02), AbstractC0329u.c());
                    B.A0 a03 = new B.A0(d02.f11869g.getSurface(), new Size(d02.f11869g.getWidth(), d02.f11869g.getHeight()), 34);
                    d02.f11871i = a03;
                    B.u0 u0Var2 = d02.f11869g;
                    ListenableFuture f6 = H.l.f(a03.f1019e);
                    Objects.requireNonNull(u0Var2);
                    f6.addListener(new C.j(u0Var2, 2), AbstractC0329u.d());
                    m0.c(d02.f11871i, B.E.f71d, -1);
                    m0.a(d02.f11870h);
                    W w3 = new W(2, d02);
                    ArrayList arrayList = m0.f934d;
                    if (!arrayList.contains(w3)) {
                        arrayList.add(w3);
                    }
                    m0.f937g = new InputConfiguration(d02.f11869g.getWidth(), d02.f11869g.getHeight(), d02.f11869g.d());
                    return;
                }
            }
        }
        n4.f942c = 1;
    }

    @Override // D.C
    public final Rect j() {
        Rect rect = (Rect) this.f12005e.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        if ("robolectric".equals(Build.FINGERPRINT) && rect == null) {
            return new Rect(0, 0, 4000, 3000);
        }
        rect.getClass();
        return rect;
    }

    @Override // D.C
    public final void k(int i5) {
        if (!v()) {
            B5.a.h("Camera2CameraControlImp", "Camera is not active.");
            return;
        }
        this.f12018s = i5;
        B5.a.b("Camera2CameraControlImp", "setFlashMode: mFlashMode = " + this.f12018s);
        D0 d02 = this.f12011l;
        boolean z2 = true;
        if (this.f12018s != 1 && this.f12018s != 0) {
            z2 = false;
        }
        d02.f11866d = z2;
        this.f12022w = H.l.f(K3.a(new k2.b(5, this)));
    }

    @Override // D.C
    public final void l(I.j jVar) {
        this.f12016q = jVar;
    }

    @Override // D.C
    public final void m() {
        n2.g gVar = this.f12014o;
        gVar.getClass();
        ((G.k) gVar.f11324T).execute(new z0(gVar, 1));
    }

    @Override // D.C
    public final ListenableFuture n(final ArrayList arrayList, final int i5, final int i6) {
        if (!v()) {
            B5.a.h("Camera2CameraControlImp", "Camera is not active.");
            return new H.n(1, new C0028p("Camera is not active.", 0));
        }
        final int i7 = this.f12018s;
        H.d a3 = H.d.a(H.l.f(this.f12022w));
        H.a aVar = new H.a() { // from class: u.g
            @Override // H.a, t2.InterfaceC1746f
            public final ListenableFuture apply(Object obj) {
                D.N n4 = C1772l.this.f12013n;
                int i8 = i6;
                int i9 = i5;
                int i10 = i7;
                M e6 = n4.e(i9, i10, i8);
                H.d a6 = H.d.a(e6.a(i10));
                s2.f fVar = new s2.f(i10, e6, arrayList);
                a6.getClass();
                G.k kVar = e6.f11889b;
                H.b j = H.l.j(a6, fVar, kVar);
                j.addListener(new com.facebook.appevents.b(15, e6), kVar);
                return H.l.f(j);
            }
        };
        G.k kVar = this.f12003c;
        a3.getClass();
        return H.l.j(a3, aVar, kVar);
    }

    @Override // D.C
    public final ListenableFuture o(boolean z2) {
        ListenableFuture a3;
        if (!v()) {
            return new H.n(1, new C0028p("Camera is not active.", 0));
        }
        y0 y0Var = this.j;
        if (y0Var.f12159c) {
            y0.b(y0Var.f12158b, Integer.valueOf(z2 ? 1 : 0));
            a3 = K3.a(new j0(y0Var, z2, 1));
        } else {
            B5.a.b("TorchControl", "Unable to enableTorch due to there is no flash unit.");
            a3 = new H.n(1, new IllegalStateException("No flash unit"));
        }
        return H.l.f(a3);
    }

    public final void p(InterfaceC1771k interfaceC1771k) {
        ((HashSet) this.f12002b.f11994b).add(interfaceC1771k);
    }

    public final void q() {
        synchronized (this.f12004d) {
            try {
                int i5 = this.f12015p;
                if (i5 == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                this.f12015p = i5 - 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void r(boolean z2) {
        this.f12017r = z2;
        if (!z2) {
            D.N n4 = new D.N();
            n4.f942c = this.f12023x;
            n4.f941b = true;
            C0100p0 s6 = C0100p0.s();
            CaptureRequest.Key key = CaptureRequest.CONTROL_AE_MODE;
            s6.x(C1737a.J(key), Integer.valueOf(t(this.f12005e, 1)));
            s6.x(C1737a.J(CaptureRequest.FLASH_MODE), 0);
            n4.c(new C1737a(2, C0111v0.q(s6)));
            A(Collections.singletonList(n4.d()));
        }
        B();
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0089, code lost:
    
        if (r4 != 2) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final D.Q0 s() {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u.C1772l.s():D.Q0");
    }

    public final int u(int i5) {
        int[] iArr = (int[]) this.f12005e.a(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (w(iArr, i5)) {
            return i5;
        }
        if (w(iArr, 4)) {
            return 4;
        }
        return w(iArr, 1) ? 1 : 0;
    }

    public final boolean v() {
        int i5;
        synchronized (this.f12004d) {
            i5 = this.f12015p;
        }
        return i5 > 0;
    }

    public final void y(InterfaceC1771k interfaceC1771k) {
        ((HashSet) this.f12002b.f11994b).remove(interfaceC1771k);
    }

    public final void z(boolean z2) {
        I.b e6;
        B5.a.b("Camera2CameraControlImp", "setActive: isActive = " + z2);
        l0 l0Var = this.f12008h;
        if (z2 != l0Var.f12029d) {
            l0Var.f12029d = z2;
            if (!l0Var.f12029d) {
                l0Var.b();
            }
        }
        E2.p pVar = this.f12009i;
        if (pVar.f1379a != z2) {
            pVar.f1379a = z2;
            if (!z2) {
                synchronized (((C0) pVar.f1382d)) {
                    ((C0) pVar.f1382d).f();
                    e6 = I.b.e((C0) pVar.f1382d);
                }
                pVar.d(e6);
                ((B0) pVar.f1384f).l();
                ((C1772l) pVar.f1380b).B();
            }
        }
        y0 y0Var = this.j;
        if (y0Var.f12161e != z2) {
            y0Var.f12161e = z2;
            if (!z2) {
                if (y0Var.f12163g) {
                    y0Var.f12163g = false;
                    y0Var.f12157a.r(false);
                    y0.b(y0Var.f12158b, 0);
                }
                androidx.concurrent.futures.k kVar = y0Var.f12162f;
                if (kVar != null) {
                    kVar.d(new C0028p("Camera is not active.", 0));
                    y0Var.f12162f = null;
                }
            }
        }
        E2.p pVar2 = this.f12010k;
        if (z2 != pVar2.f1379a) {
            pVar2.f1379a = z2;
            if (!z2) {
                B4.a aVar = (B4.a) pVar2.f1381c;
                synchronized (aVar.f389c) {
                    aVar.f388b = 0;
                }
                pVar2.b();
            }
        }
        A.e eVar = this.f12012m;
        eVar.getClass();
        eVar.f13d.execute(new A.d(eVar, z2, 0));
        if (z2) {
            return;
        }
        this.f12016q = null;
        ((AtomicInteger) this.f12014o.f11325U).set(0);
        B5.a.b("VideoUsageControl", "resetDirectly: mVideoUsage reset!");
    }
}
