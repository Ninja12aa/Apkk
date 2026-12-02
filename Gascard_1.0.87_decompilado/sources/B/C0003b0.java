package B;

import H.AbstractC0089n;
import H.C0067c;
import H.C0072e0;
import H.C0075g;
import H.C0079i;
import H.C0081j;
import H.C0085l;
import H.C0090n0;
import H.C0099s0;
import H.InterfaceC0074f0;
import H.InterfaceC0076g0;
import H.InterfaceC0088m0;
import H.InterfaceC0106w;
import H.U0;
import H.V0;
import H.W0;
import H.Y0;
import H.Z0;
import O2.O0;
import android.hardware.camera2.CameraCharacteristics;
import android.util.Log;
import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.internal.compat.quirk.SoftwareJpegEncodingPreferredQuirk;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import m0.AbstractC1394c;
import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0003b0 extends L0 {

    /* renamed from: y, reason: collision with root package name */
    public static final Z f222y = new Object();

    /* renamed from: p, reason: collision with root package name */
    public final int f223p;

    /* renamed from: q, reason: collision with root package name */
    public final AtomicReference f224q;

    /* renamed from: r, reason: collision with root package name */
    public final int f225r;

    /* renamed from: s, reason: collision with root package name */
    public final L.i f226s;

    /* renamed from: t, reason: collision with root package name */
    public H.B0 f227t;

    /* renamed from: u, reason: collision with root package name */
    public O3.y f228u;

    /* renamed from: v, reason: collision with root package name */
    public G.e f229v;

    /* renamed from: w, reason: collision with root package name */
    public H.C0 f230w;

    /* renamed from: x, reason: collision with root package name */
    public final io.sentry.hints.j f231x;

    public C0003b0(C0072e0 c0072e0) {
        super(c0072e0);
        this.f224q = new AtomicReference(null);
        this.f225r = -1;
        this.f231x = new io.sentry.hints.j(this);
        C0072e0 c0072e02 = (C0072e0) this.f150g;
        C0075g c0075g = C0072e0.f1298L;
        if (c0072e02.d(c0075g)) {
            this.f223p = ((Integer) c0072e02.b(c0075g)).intValue();
        } else {
            this.f223p = 1;
        }
        ((Integer) c0072e02.h(C0072e0.f1304a0, 0)).getClass();
        this.f226s = new L.i((L.i) c0072e02.h(C0072e0.f1305b0, null));
    }

    public static boolean G(int i6, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((Integer) ((Pair) it.next()).first).equals(Integer.valueOf(i6))) {
                return true;
            }
        }
        return false;
    }

    public final void D(boolean z3) {
        G.e eVar;
        Log.d("ImageCapture", "clearPipeline");
        O2.M0.a();
        H.C0 c02 = this.f230w;
        if (c02 != null) {
            c02.b();
            this.f230w = null;
        }
        O3.y yVar = this.f228u;
        if (yVar != null) {
            yVar.o();
            this.f228u = null;
        }
        if (!z3 && (eVar = this.f229v) != null) {
            eVar.b();
            this.f229v = null;
        }
        d().j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x016d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x019d  */
    /* JADX WARN: Type inference failed for: r4v27, types: [java.lang.Object, O3.y] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final H.B0 E(String str, C0072e0 c0072e0, C0085l c0085l) {
        int i6;
        HashSet hashSet;
        int i7;
        int i8;
        int i9;
        Object g6;
        CameraCharacteristics cameraCharacteristics;
        u.E e5;
        boolean z3;
        int i10;
        int i11;
        A.j jVar;
        x0 x0Var;
        p0 p0Var;
        boolean z4;
        boolean z6;
        E0 e02;
        boolean z7;
        int i12;
        O2.M0.a();
        Log.d("ImageCapture", "createPipeline(cameraId: " + str + ", streamSpec: " + c0085l + ")");
        Size size = c0085l.f1338a;
        H.E c6 = c();
        Objects.requireNonNull(c6);
        boolean k6 = c6.k();
        boolean z8 = k6 ^ true;
        if (this.f228u != null) {
            AbstractC1394c.f(null, z8);
            this.f228u.o();
        }
        H.C a6 = c().a();
        int i13 = 4101;
        if (!(a6 instanceof C0067c)) {
            i6 = 0;
        } else {
            i6 = 0;
            H.U a7 = ((Z0) ((C0067c) a6).f1277c.h(InterfaceC0106w.f1372b, Z0.f1269a)).a(Y0.IMAGE_CAPTURE, 1);
            if (a7 != null) {
                C0075g c0075g = InterfaceC0076g0.f1322q;
                C0099s0 c0099s0 = (C0099s0) a7;
                if (c0099s0.f1367H.containsKey(c0075g)) {
                    hashSet = new HashSet();
                    hashSet.add(0);
                    Iterator it = ((List) c0099s0.b(c0075g)).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (((Integer) ((Pair) it.next()).first).intValue() == 4101) {
                            hashSet.add(1);
                            break;
                        }
                    }
                    int i14 = 2;
                    if (hashSet == null) {
                        i7 = 32;
                    } else {
                        hashSet = new HashSet();
                        hashSet.add(0);
                        if (a6 != null) {
                            i7 = 32;
                            i8 = a6.p().contains(4101);
                        } else {
                            i7 = 32;
                            i8 = i6;
                        }
                        if (i8 != 0) {
                            hashSet.add(1);
                        }
                        if (a6 != null) {
                            H.C c7 = a6;
                            if (c7.o().contains(3)) {
                                i9 = c7.p().contains(Integer.valueOf(i7));
                                if (i9 != 0) {
                                    hashSet.add(2);
                                    hashSet.add(3);
                                }
                            }
                        }
                        i9 = i6;
                        if (i9 != 0) {
                        }
                    }
                    W0 w02 = this.f150g;
                    C0075g c0075g2 = C0072e0.f1301X;
                    Integer num = (Integer) w02.h(c0075g2, 0);
                    num.getClass();
                    boolean contains = hashSet.contains(num);
                    StringBuilder sb = new StringBuilder("The specified output format (");
                    Integer num2 = (Integer) this.f150g.h(c0075g2, 0);
                    num2.getClass();
                    sb.append(num2.intValue());
                    sb.append(") is not supported by current configuration. Supported output formats: ");
                    sb.append(hashSet);
                    AbstractC1394c.a(sb.toString(), contains);
                    if (((Boolean) this.f150g.h(C0072e0.f1306c0, Boolean.FALSE)).booleanValue()) {
                        c0072e0.A();
                        c().p().o();
                    }
                    if (c() != null) {
                        try {
                            g6 = c().m().g();
                        } catch (Exception e6) {
                            Log.e("ImageCapture", "getCameraCharacteristics failed", e6);
                        }
                        if (g6 instanceof CameraCharacteristics) {
                            cameraCharacteristics = (CameraCharacteristics) g6;
                            ?? obj = new Object();
                            O2.M0.a();
                            obj.f3284H = c0072e0;
                            e5 = (u.E) c0072e0.h(W0.f1248w, null);
                            if (e5 != null) {
                                w0 w0Var = new w0();
                                e5.a(c0072e0, w0Var);
                                w0Var.d();
                                C1567k c1567k = new C1567k(i14);
                                obj.f3285L = c1567k;
                                Executor executor = (Executor) c0072e0.h(L.h.f1731J, O0.c());
                                Objects.requireNonNull(executor);
                                C0006d c0006d = new C0006d(executor, cameraCharacteristics);
                                obj.f3286M = c0006d;
                                ArrayList arrayList = new ArrayList();
                                if (((Integer) c0072e0.h(InterfaceC0074f0.f1311h, Integer.valueOf(i6))).intValue() != 0) {
                                    arrayList.add(Integer.valueOf(i7));
                                    arrayList.add(Integer.valueOf(RecognitionOptions.QR_CODE));
                                } else {
                                    Integer num3 = (Integer) c0072e0.h(C0072e0.f1300Q, null);
                                    if (num3 != null) {
                                        i13 = num3.intValue();
                                    } else {
                                        Integer num4 = (Integer) c0072e0.h(InterfaceC0074f0.f1310g, null);
                                        if (num4 == null || num4.intValue() != 4101) {
                                            if (num4 != null && num4.intValue() == i7) {
                                                i13 = 32;
                                            } else {
                                                i13 = 256;
                                            }
                                        }
                                    }
                                    arrayList.add(Integer.valueOf(i13));
                                }
                                int A6 = c0072e0.A();
                                if (c0072e0.h(C0072e0.f1302Y, null) == null) {
                                    P.d dVar = new P.d();
                                    P.d dVar2 = new P.d();
                                    int i15 = 1;
                                    G.a aVar = new G.a(size, A6, arrayList, z8, dVar, dVar2);
                                    obj.f3287Q = aVar;
                                    if (((G.a) c1567k.f12440Q) == null && ((w0) c1567k.f12438L) == null) {
                                        z3 = 1;
                                    } else {
                                        z3 = i6;
                                    }
                                    AbstractC1394c.f("CaptureNode does not support recreation yet.", z3);
                                    c1567k.f12440Q = aVar;
                                    o0 o0Var = new o0(i15, c1567k);
                                    if (arrayList.size() > 1) {
                                        i10 = 1;
                                    } else {
                                        i10 = i6;
                                    }
                                    if (k6) {
                                        if (i10 != 0) {
                                            i12 = 1;
                                            i11 = i10;
                                            p0 p0Var2 = new p0(size.getWidth(), size.getHeight(), RecognitionOptions.QR_CODE, 4);
                                            o0 o0Var2 = p0Var2.f283L;
                                            AbstractC0089n[] abstractC0089nArr = new AbstractC0089n[2];
                                            abstractC0089nArr[i6] = o0Var;
                                            abstractC0089nArr[1] = o0Var2;
                                            O2.B0.a(abstractC0089nArr);
                                            p0 p0Var3 = new p0(size.getWidth(), size.getHeight(), 32, 4);
                                            o0 o0Var3 = p0Var3.f283L;
                                            AbstractC0089n[] abstractC0089nArr2 = new AbstractC0089n[2];
                                            abstractC0089nArr2[i6] = o0Var;
                                            abstractC0089nArr2[1] = o0Var3;
                                            O2.B0.a(abstractC0089nArr2);
                                            p0Var = p0Var3;
                                            jVar = p0Var2;
                                        } else {
                                            i12 = 1;
                                            i11 = i10;
                                            p0 p0Var4 = new p0(size.getWidth(), size.getHeight(), A6, 4);
                                            o0 o0Var4 = p0Var4.f283L;
                                            AbstractC0089n[] abstractC0089nArr3 = new AbstractC0089n[2];
                                            abstractC0089nArr3[i6] = o0Var;
                                            abstractC0089nArr3[1] = o0Var4;
                                            O2.B0.a(abstractC0089nArr3);
                                            jVar = p0Var4;
                                            p0Var = null;
                                        }
                                        x0Var = new x0(c1567k, i12);
                                    } else {
                                        i11 = i10;
                                        jVar = new A.j(7, AbstractC0008e.a(size.getWidth(), size.getHeight(), A6, 4));
                                        x0Var = new x0(c1567k, 2);
                                        p0Var = null;
                                    }
                                    Surface surface = jVar.getSurface();
                                    Objects.requireNonNull(surface);
                                    if (aVar.f1016a == null) {
                                        z4 = 1;
                                    } else {
                                        z4 = i6;
                                    }
                                    AbstractC1394c.f("The surface is already set.", z4);
                                    aVar.f1016a = new E0(surface, size, A6);
                                    c1567k.f12438L = new w0(jVar);
                                    jVar.s(new C0036y(3, c1567k), O0.d());
                                    if (i11 != 0 && p0Var != null) {
                                        Surface surface2 = p0Var.getSurface();
                                        if (aVar.f1017b == null) {
                                            z7 = 1;
                                        } else {
                                            z7 = i6;
                                        }
                                        AbstractC1394c.f("The secondary surface is already set.", z7);
                                        aVar.f1017b = new E0(surface2, size, A6);
                                        c1567k.f12439M = new w0(p0Var);
                                        p0Var.s(new C0036y(3, c1567k), O0.d());
                                    }
                                    dVar.f3338b = x0Var;
                                    dVar2.f3338b = new G.c(i6, c1567k);
                                    this.f228u = obj;
                                    if (this.f229v == null) {
                                        Objects.requireNonNull((U0) this.f150g.h(W0.f1243G, new Object()));
                                        this.f229v = new G.e(this.f231x);
                                    }
                                    G.e eVar = this.f229v;
                                    O3.y yVar = this.f228u;
                                    eVar.getClass();
                                    O2.M0.a();
                                    eVar.f1030L = yVar;
                                    yVar.getClass();
                                    O2.M0.a();
                                    C1567k c1567k2 = (C1567k) yVar.f3285L;
                                    c1567k2.getClass();
                                    O2.M0.a();
                                    if (((w0) c1567k2.f12438L) != null) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    AbstractC1394c.f("The ImageReader is not initialized.", z6);
                                    w0 w0Var2 = (w0) c1567k2.f12438L;
                                    synchronized (w0Var2.f327M) {
                                        w0Var2.f330Y = eVar;
                                    }
                                    O3.y yVar2 = this.f228u;
                                    H.B0 d6 = H.B0.d((C0072e0) yVar2.f3284H, c0085l.f1338a);
                                    G.a aVar2 = (G.a) yVar2.f3287Q;
                                    E0 e03 = aVar2.f1016a;
                                    Objects.requireNonNull(e03);
                                    E e7 = E.f107d;
                                    C0079i a8 = C0081j.a(e03);
                                    a8.f1330X = e7;
                                    d6.f1133a.add(a8.b());
                                    if (aVar2.f1021f.size() > 1 && (e02 = aVar2.f1017b) != null) {
                                        C0079i a9 = C0081j.a(e02);
                                        a9.f1330X = e7;
                                        d6.f1133a.add(a9.b());
                                    }
                                    E0 e04 = aVar2.f1018c;
                                    if (e04 != null) {
                                        d6.f1141i = C0081j.a(e04).b();
                                    }
                                    d6.f1140h = c0085l.f1341d;
                                    if (this.f223p == 2 && !c0085l.f1344g) {
                                        d().h(d6);
                                    }
                                    H.U u6 = c0085l.f1343f;
                                    if (u6 != null) {
                                        d6.f1134b.c(u6);
                                    }
                                    H.C0 c02 = this.f230w;
                                    if (c02 != null) {
                                        c02.b();
                                    }
                                    H.C0 c03 = new H.C0(new Y(0, this));
                                    this.f230w = c03;
                                    d6.f1138f = c03;
                                    return d6;
                                }
                                throw new ClassCastException();
                            }
                            throw new IllegalStateException("Implementation is missing option unpacker for " + ((String) c0072e0.h(L.l.f1741K, c0072e0.toString())));
                        }
                    }
                    cameraCharacteristics = null;
                    ?? obj2 = new Object();
                    O2.M0.a();
                    obj2.f3284H = c0072e0;
                    e5 = (u.E) c0072e0.h(W0.f1248w, null);
                    if (e5 != null) {
                    }
                }
            }
        }
        hashSet = null;
        int i142 = 2;
        if (hashSet == null) {
        }
        W0 w022 = this.f150g;
        C0075g c0075g22 = C0072e0.f1301X;
        Integer num5 = (Integer) w022.h(c0075g22, 0);
        num5.getClass();
        boolean contains2 = hashSet.contains(num5);
        StringBuilder sb2 = new StringBuilder("The specified output format (");
        Integer num22 = (Integer) this.f150g.h(c0075g22, 0);
        num22.getClass();
        sb2.append(num22.intValue());
        sb2.append(") is not supported by current configuration. Supported output formats: ");
        sb2.append(hashSet);
        AbstractC1394c.a(sb2.toString(), contains2);
        if (((Boolean) this.f150g.h(C0072e0.f1306c0, Boolean.FALSE)).booleanValue()) {
        }
        if (c() != null) {
        }
        cameraCharacteristics = null;
        ?? obj22 = new Object();
        O2.M0.a();
        obj22.f3284H = c0072e0;
        e5 = (u.E) c0072e0.h(W0.f1248w, null);
        if (e5 != null) {
        }
    }

    public final int F() {
        int i6;
        synchronized (this.f224q) {
            i6 = this.f225r;
            if (i6 == -1) {
                i6 = ((Integer) ((C0072e0) this.f150g).h(C0072e0.f1299M, 2)).intValue();
            }
        }
        return i6;
    }

    @Override // B.L0
    public final W0 f(boolean z3, Z0 z02) {
        f222y.getClass();
        C0072e0 c0072e0 = Z.f215a;
        H.U a6 = z02.a(c0072e0.m(), this.f223p);
        if (z3) {
            a6 = H.U.u(a6, c0072e0);
        }
        if (a6 == null) {
            return null;
        }
        return new C0072e0(C0099s0.c(((M) l(a6)).f159b));
    }

    @Override // B.L0
    public final Set k() {
        HashSet hashSet = new HashSet();
        hashSet.add(4);
        return hashSet;
    }

    @Override // B.L0
    public final V0 l(H.U u6) {
        return new M(C0090n0.p(u6), 1);
    }

    @Override // B.L0
    public final void r() {
        int i6;
        AbstractC1394c.e("Attached camera cannot be null", c());
        if (F() == 3) {
            H.E c6 = c();
            if (c6 != null) {
                i6 = c6.a().c();
            } else {
                i6 = -1;
            }
            if (i6 != 0) {
                throw new IllegalArgumentException("Not a front camera despite setting FLASH_MODE_SCREEN in ImageCapture");
            }
        }
    }

    @Override // B.L0
    public final void s() {
        E1.x.a("ImageCapture", "onCameraControlReady");
        synchronized (this.f224q) {
            try {
                if (this.f224q.get() == null) {
                    d().i(F());
                }
            } finally {
            }
        }
        d().a(this.f226s);
    }

    @Override // B.L0
    public final W0 t(H.C c6, V0 v02) {
        int i6 = 35;
        Integer valueOf = Integer.valueOf(RecognitionOptions.QR_CODE);
        HashSet<C.c> hashSet = this.f149f;
        boolean z3 = false;
        if (hashSet != null) {
            int i7 = 0;
            for (C.c cVar : hashSet) {
                if (cVar instanceof E.d) {
                    i7 = ((E.d) cVar).f774a;
                }
            }
            ((C0090n0) v02.a()).r(C0072e0.f1301X, Integer.valueOf(i7));
        }
        if (c6.j().a(SoftwareJpegEncodingPreferredQuirk.class)) {
            Boolean bool = Boolean.FALSE;
            Object a6 = v02.a();
            C0075g c0075g = C0072e0.f1303Z;
            Boolean bool2 = Boolean.TRUE;
            if (bool.equals(((C0099s0) a6).h(c0075g, bool2))) {
                E1.x.m("ImageCapture", "Device quirk suggests software JPEG encoder, but it has been explicitly disabled.");
            } else {
                E1.x.h("ImageCapture", "Requesting software JPEG due to device quirk.");
                ((C0090n0) v02.a()).r(c0075g, bool2);
            }
        }
        Object a7 = v02.a();
        Boolean bool3 = Boolean.TRUE;
        C0075g c0075g2 = C0072e0.f1303Z;
        Boolean bool4 = Boolean.FALSE;
        C0099s0 c0099s0 = (C0099s0) a7;
        if (bool3.equals(c0099s0.h(c0075g2, bool4))) {
            if (c() != null) {
                c().p().o();
            }
            Integer num = (Integer) c0099s0.h(C0072e0.f1300Q, null);
            if (num != null && num.intValue() != 256) {
                E1.x.m("ImageCapture", "Software JPEG cannot be used with non-JPEG output buffer format.");
            } else {
                z3 = true;
            }
            if (!z3) {
                E1.x.m("ImageCapture", "Unable to support software JPEG. Disabling.");
                ((C0090n0) a7).r(c0075g2, bool4);
            }
        }
        Integer num2 = (Integer) ((C0099s0) v02.a()).h(C0072e0.f1300Q, null);
        if (num2 != null) {
            if (c() != null) {
                c().p().o();
            }
            InterfaceC0088m0 a8 = v02.a();
            C0075g c0075g3 = InterfaceC0074f0.f1310g;
            if (!z3) {
                i6 = num2.intValue();
            }
            ((C0090n0) a8).r(c0075g3, Integer.valueOf(i6));
        } else {
            Object a9 = v02.a();
            C0075g c0075g4 = C0072e0.f1301X;
            if (Objects.equals(((C0099s0) a9).h(c0075g4, null), 2)) {
                ((C0090n0) v02.a()).r(InterfaceC0074f0.f1310g, 32);
            } else if (Objects.equals(((C0099s0) v02.a()).h(c0075g4, null), 3)) {
                ((C0090n0) v02.a()).r(InterfaceC0074f0.f1310g, 32);
                ((C0090n0) v02.a()).r(InterfaceC0074f0.f1311h, valueOf);
            } else if (Objects.equals(((C0099s0) v02.a()).h(c0075g4, null), 1)) {
                ((C0090n0) v02.a()).r(InterfaceC0074f0.f1310g, 4101);
                ((C0090n0) v02.a()).r(InterfaceC0074f0.f1312i, E.f106c);
            } else if (z3) {
                ((C0090n0) v02.a()).r(InterfaceC0074f0.f1310g, 35);
            } else {
                List list = (List) ((C0099s0) v02.a()).h(InterfaceC0076g0.f1322q, null);
                if (list == null) {
                    ((C0090n0) v02.a()).r(InterfaceC0074f0.f1310g, valueOf);
                } else if (G(RecognitionOptions.QR_CODE, list)) {
                    ((C0090n0) v02.a()).r(InterfaceC0074f0.f1310g, valueOf);
                } else if (G(35, list)) {
                    ((C0090n0) v02.a()).r(InterfaceC0074f0.f1310g, 35);
                }
            }
        }
        return v02.b();
    }

    public final String toString() {
        return "ImageCapture:".concat(g());
    }

    @Override // B.L0
    public final void v() {
        L.i iVar = this.f226s;
        iVar.b();
        iVar.a();
        G.e eVar = this.f229v;
        if (eVar != null) {
            eVar.b();
        }
    }

    @Override // B.L0
    public final C0085l w(H.U u6) {
        this.f227t.a(u6);
        Object[] objArr = {this.f227t.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        C(Collections.unmodifiableList(arrayList));
        n.H0 b6 = this.f151h.b();
        b6.f11852Y = u6;
        return b6.b();
    }

    @Override // B.L0
    public final C0085l x(C0085l c0085l, C0085l c0085l2) {
        E1.x.a("ImageCapture", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + c0085l + ", secondaryStreamSpec " + c0085l2);
        H.B0 E6 = E(e(), (C0072e0) this.f150g, c0085l);
        this.f227t = E6;
        Object[] objArr = {E6.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        C(Collections.unmodifiableList(arrayList));
        o();
        return c0085l;
    }

    @Override // B.L0
    public final void y() {
        L.i iVar = this.f226s;
        iVar.b();
        iVar.a();
        G.e eVar = this.f229v;
        if (eVar != null) {
            eVar.b();
        }
        D(false);
        d().a(null);
    }
}
