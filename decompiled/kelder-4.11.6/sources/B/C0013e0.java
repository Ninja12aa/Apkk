package B;

import B.C0009c0;
import B.C0015f0;
import B.RunnableC0008c;
import D.AbstractC0097o;
import D.C0073c;
import D.C0080f0;
import D.C0087j;
import D.C0091l;
import D.C0099p;
import D.C0100p0;
import D.C0101q;
import D.C0111v0;
import D.InterfaceC0082g0;
import D.InterfaceC0084h0;
import D.M0;
import D.N0;
import D.Z0;
import D.a1;
import D.d1;
import X2.AbstractC0294o;
import X2.AbstractC0329u;
import android.graphics.Bitmap;
import android.util.Log;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.internal.compat.quirk.SoftwareJpegEncodingPreferredQuirk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import t.C1737a;
import u.C1754F;

/* renamed from: B.e0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0013e0 extends G0 {

    /* renamed from: z, reason: collision with root package name */
    public static final C0005a0 f198z = new C0005a0();

    /* renamed from: o, reason: collision with root package name */
    public final int f199o;

    /* renamed from: p, reason: collision with root package name */
    public final AtomicReference f200p;

    /* renamed from: q, reason: collision with root package name */
    public final int f201q;

    /* renamed from: r, reason: collision with root package name */
    public int f202r;

    /* renamed from: s, reason: collision with root package name */
    public Rational f203s;

    /* renamed from: t, reason: collision with root package name */
    public final I.j f204t;

    /* renamed from: u, reason: collision with root package name */
    public M0 f205u;

    /* renamed from: v, reason: collision with root package name */
    public C.l f206v;

    /* renamed from: w, reason: collision with root package name */
    public C.t f207w;

    /* renamed from: x, reason: collision with root package name */
    public N0 f208x;

    /* renamed from: y, reason: collision with root package name */
    public final J3.c f209y;

    public C0013e0(C0080f0 c0080f0) {
        super(c0080f0);
        this.f200p = new AtomicReference(null);
        this.f202r = -1;
        this.f203s = null;
        this.f209y = new J3.c(6, this);
        C0080f0 c0080f02 = (C0080f0) this.f103f;
        C0073c c0073c = C0080f0.f1099T;
        if (c0080f02.h(c0073c)) {
            this.f199o = ((Integer) c0080f02.f(c0073c)).intValue();
        } else {
            this.f199o = 1;
        }
        this.f201q = ((Integer) c0080f02.g(C0080f0.f1106a0, 0)).intValue();
        this.f204t = new I.j((I.j) c0080f02.g(C0080f0.f1108c0, null));
    }

    public static boolean H(List list, int i5) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((Integer) ((Pair) it.next()).first).equals(Integer.valueOf(i5))) {
                return true;
            }
        }
        return false;
    }

    public final void E(boolean z2) {
        C.t tVar;
        Log.d("ImageCapture", "clearPipeline");
        AbstractC0294o.a();
        N0 n02 = this.f208x;
        if (n02 != null) {
            n02.b();
            this.f208x = null;
        }
        C.l lVar = this.f206v;
        if (lVar != null) {
            lVar.e();
            this.f206v = null;
        }
        if (z2 || (tVar = this.f207w) == null) {
            return;
        }
        tVar.b();
        this.f207w = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final M0 F(String str, C0080f0 c0080f0, C0091l c0091l) {
        int i5;
        v0.a aVar;
        C0009c0 c0009c0;
        final int i6;
        int i7 = 1;
        AbstractC0294o.a();
        Log.d("ImageCapture", "createPipeline(cameraId: " + str + ", streamSpec: " + c0091l + ")");
        Size size = c0091l.f1131a;
        D.F d4 = d();
        Objects.requireNonNull(d4);
        boolean i8 = d4.i();
        boolean z2 = i8 ^ true;
        if (this.f206v != null) {
            v0.e.g(z2, null);
            this.f206v.e();
        }
        if (((Boolean) this.f103f.g(C0080f0.f1109d0, Boolean.FALSE)).booleanValue()) {
            d().m().k();
        }
        C.l lVar = new C.l();
        AbstractC0294o.a();
        lVar.f430T = c0080f0;
        C1754F c1754f = (C1754F) c0080f0.g(a1.f1052v, null);
        if (c1754f == null) {
            throw new IllegalStateException("Implementation is missing option unpacker for " + ((String) c0080f0.g(I.l.f2101E, c0080f0.toString())));
        }
        D.N n4 = new D.N();
        c1754f.a(c0080f0, n4);
        lVar.f431U = n4.d();
        final C.l lVar2 = new C.l();
        lVar2.f430T = null;
        lVar2.f433W = null;
        lVar.f432V = lVar2;
        Executor executor = (Executor) c0080f0.g(I.h.f2090D, AbstractC0329u.c());
        Objects.requireNonNull(executor);
        final C.o oVar = new C.o(executor);
        lVar.f433W = oVar;
        int p6 = c0080f0.p();
        Integer num = (Integer) c0080f0.g(C0080f0.f1102W, null);
        if (num != null) {
            i5 = num.intValue();
        } else {
            Integer num2 = (Integer) c0080f0.g(InterfaceC0082g0.f1112g, null);
            i5 = (num2 == null || num2.intValue() != 4101) ? 256 : 4101;
        }
        if (c0080f0.g(C0080f0.f1104Y, null) != null) {
            throw new ClassCastException();
        }
        int i9 = i5;
        M.g gVar = new M.g();
        M.g gVar2 = new M.g();
        C.a aVar2 = new C.a(size, p6, i9, z2, gVar, gVar2);
        lVar.f429S = aVar2;
        v0.e.g(((C.a) lVar2.f429S) == null && ((u0) lVar2.f431U) == null, "CaptureNode does not support recreation yet.");
        lVar2.f429S = aVar2;
        AbstractC0097o m0Var = new m0(i7, lVar2);
        if (i8) {
            n0 n0Var = new n0(size.getWidth(), size.getHeight(), p6, 4);
            List asList = Arrays.asList(m0Var, n0Var.f241T);
            if (asList.isEmpty()) {
                m0Var = new C0101q();
                i6 = 0;
            } else if (asList.size() == 1) {
                i6 = 0;
                m0Var = (AbstractC0097o) asList.get(0);
            } else {
                i6 = 0;
                m0Var = new C0099p(asList);
            }
            aVar = new v0.a() { // from class: C.i
                @Override // v0.a
                public final void accept(Object obj) {
                    switch (i6) {
                        case 0:
                            lVar2.n((p) obj);
                            break;
                        case 1:
                            p pVar = (p) obj;
                            l lVar3 = lVar2;
                            lVar3.n(pVar);
                            C0009c0 c0009c02 = (C0009c0) lVar3.f433W;
                            v0.e.g(((p) c0009c02.f193U) == null, "Pending request should be null");
                            c0009c02.f193U = pVar;
                            break;
                        default:
                            lVar2.p((e) obj);
                            break;
                    }
                }
            };
            c0009c0 = n0Var;
        } else {
            C0009c0 c0009c02 = new C0009c0(AbstractC0012e.a(size.getWidth(), size.getHeight(), p6, 4));
            lVar2.f433W = c0009c02;
            final int i10 = 1;
            aVar = new v0.a() { // from class: C.i
                @Override // v0.a
                public final void accept(Object obj) {
                    switch (i10) {
                        case 0:
                            lVar2.n((p) obj);
                            break;
                        case 1:
                            p pVar = (p) obj;
                            l lVar3 = lVar2;
                            lVar3.n(pVar);
                            C0009c0 c0009c022 = (C0009c0) lVar3.f433W;
                            v0.e.g(((p) c0009c022.f193U) == null, "Pending request should be null");
                            c0009c022.f193U = pVar;
                            break;
                        default:
                            lVar2.p((e) obj);
                            break;
                    }
                }
            };
            c0009c0 = c0009c02;
        }
        aVar2.f395a = m0Var;
        Surface surface = c0009c0.getSurface();
        Objects.requireNonNull(surface);
        v0.e.g(aVar2.f396b == null, "The surface is already set.");
        aVar2.f396b = new A0(surface, size, p6);
        lVar2.f431U = new u0(c0009c0);
        final int i11 = 2;
        c0009c0.i(new J(i11, lVar2), AbstractC0329u.d());
        gVar.f2399b = aVar;
        gVar2.f2399b = new v0.a() { // from class: C.i
            @Override // v0.a
            public final void accept(Object obj) {
                switch (i11) {
                    case 0:
                        lVar2.n((p) obj);
                        break;
                    case 1:
                        p pVar = (p) obj;
                        l lVar3 = lVar2;
                        lVar3.n(pVar);
                        C0009c0 c0009c022 = (C0009c0) lVar3.f433W;
                        v0.e.g(((p) c0009c022.f193U) == null, "Pending request should be null");
                        c0009c022.f193U = pVar;
                        break;
                    default:
                        lVar2.p((e) obj);
                        break;
                }
            }
        };
        M.g gVar3 = new M.g();
        M.g gVar4 = new M.g();
        C.c cVar = new C.c(gVar3, gVar4, p6, i9);
        lVar2.f432V = cVar;
        oVar.f440b = cVar;
        final boolean z6 = false ? 1 : 0;
        gVar3.f2399b = new v0.a() { // from class: C.m
            @Override // v0.a
            public final void accept(Object obj) {
                final d dVar = (d) obj;
                switch (z6) {
                    case 0:
                        final o oVar2 = oVar;
                        if (!dVar.f410a.f456g.f468g) {
                            final int i12 = 1;
                            oVar2.f439a.execute(new Runnable() { // from class: C.n
                                @Override // java.lang.Runnable
                                public final void run() {
                                    switch (i12) {
                                        case 0:
                                            o oVar3 = oVar2;
                                            int i13 = oVar3.f440b.f409d;
                                            v0.e.b(i13 == 35 || i13 == 256, "Postview only support YUV and JPEG output formats. Output format: " + i13);
                                            d dVar2 = dVar;
                                            try {
                                                AbstractC0329u.d().execute(new RunnableC0008c(7, dVar2.f410a, (Bitmap) oVar3.j.d((M.b) oVar3.f441c.d(dVar2))));
                                                break;
                                            } catch (Exception e6) {
                                                dVar2.f411b.close();
                                                B5.a.d("ProcessingNode", "process postview input packet failed.", e6);
                                                return;
                                            }
                                        default:
                                            o oVar4 = oVar2;
                                            d dVar3 = dVar;
                                            p pVar = dVar3.f410a;
                                            try {
                                                if (pVar.f451b == null) {
                                                    AbstractC0329u.d().execute(new RunnableC0008c(5, pVar, oVar4.a(dVar3)));
                                                } else {
                                                    AbstractC0329u.d().execute(new RunnableC0008c(6, pVar, oVar4.b(dVar3)));
                                                }
                                                break;
                                            } catch (C0015f0 e7) {
                                                AbstractC0329u.d().execute(new RunnableC0008c(4, pVar, e7));
                                                return;
                                            } catch (OutOfMemoryError e8) {
                                                AbstractC0329u.d().execute(new RunnableC0008c(4, pVar, new C0015f0("Processing failed due to low memory.", e8)));
                                                return;
                                            } catch (RuntimeException e9) {
                                                AbstractC0329u.d().execute(new RunnableC0008c(4, pVar, new C0015f0("Processing failed.", e9)));
                                                return;
                                            }
                                    }
                                }
                            });
                            break;
                        } else {
                            dVar.f411b.close();
                            break;
                        }
                    default:
                        final o oVar3 = oVar;
                        if (!dVar.f410a.f456g.f468g) {
                            final int i13 = 0;
                            oVar3.f439a.execute(new Runnable() { // from class: C.n
                                @Override // java.lang.Runnable
                                public final void run() {
                                    switch (i13) {
                                        case 0:
                                            o oVar32 = oVar3;
                                            int i132 = oVar32.f440b.f409d;
                                            v0.e.b(i132 == 35 || i132 == 256, "Postview only support YUV and JPEG output formats. Output format: " + i132);
                                            d dVar2 = dVar;
                                            try {
                                                AbstractC0329u.d().execute(new RunnableC0008c(7, dVar2.f410a, (Bitmap) oVar32.j.d((M.b) oVar32.f441c.d(dVar2))));
                                                break;
                                            } catch (Exception e6) {
                                                dVar2.f411b.close();
                                                B5.a.d("ProcessingNode", "process postview input packet failed.", e6);
                                                return;
                                            }
                                        default:
                                            o oVar4 = oVar3;
                                            d dVar3 = dVar;
                                            p pVar = dVar3.f410a;
                                            try {
                                                if (pVar.f451b == null) {
                                                    AbstractC0329u.d().execute(new RunnableC0008c(5, pVar, oVar4.a(dVar3)));
                                                } else {
                                                    AbstractC0329u.d().execute(new RunnableC0008c(6, pVar, oVar4.b(dVar3)));
                                                }
                                                break;
                                            } catch (C0015f0 e7) {
                                                AbstractC0329u.d().execute(new RunnableC0008c(4, pVar, e7));
                                                return;
                                            } catch (OutOfMemoryError e8) {
                                                AbstractC0329u.d().execute(new RunnableC0008c(4, pVar, new C0015f0("Processing failed due to low memory.", e8)));
                                                return;
                                            } catch (RuntimeException e9) {
                                                AbstractC0329u.d().execute(new RunnableC0008c(4, pVar, new C0015f0("Processing failed.", e9)));
                                                return;
                                            }
                                    }
                                }
                            });
                            break;
                        } else {
                            B5.a.h("ProcessingNode", "The postview image is closed due to request aborted");
                            dVar.f411b.close();
                            break;
                        }
                }
            }
        };
        final int i12 = 1;
        gVar4.f2399b = new v0.a() { // from class: C.m
            @Override // v0.a
            public final void accept(Object obj) {
                final d dVar = (d) obj;
                switch (i12) {
                    case 0:
                        final o oVar2 = oVar;
                        if (!dVar.f410a.f456g.f468g) {
                            final int i122 = 1;
                            oVar2.f439a.execute(new Runnable() { // from class: C.n
                                @Override // java.lang.Runnable
                                public final void run() {
                                    switch (i122) {
                                        case 0:
                                            o oVar32 = oVar2;
                                            int i132 = oVar32.f440b.f409d;
                                            v0.e.b(i132 == 35 || i132 == 256, "Postview only support YUV and JPEG output formats. Output format: " + i132);
                                            d dVar2 = dVar;
                                            try {
                                                AbstractC0329u.d().execute(new RunnableC0008c(7, dVar2.f410a, (Bitmap) oVar32.j.d((M.b) oVar32.f441c.d(dVar2))));
                                                break;
                                            } catch (Exception e6) {
                                                dVar2.f411b.close();
                                                B5.a.d("ProcessingNode", "process postview input packet failed.", e6);
                                                return;
                                            }
                                        default:
                                            o oVar4 = oVar2;
                                            d dVar3 = dVar;
                                            p pVar = dVar3.f410a;
                                            try {
                                                if (pVar.f451b == null) {
                                                    AbstractC0329u.d().execute(new RunnableC0008c(5, pVar, oVar4.a(dVar3)));
                                                } else {
                                                    AbstractC0329u.d().execute(new RunnableC0008c(6, pVar, oVar4.b(dVar3)));
                                                }
                                                break;
                                            } catch (C0015f0 e7) {
                                                AbstractC0329u.d().execute(new RunnableC0008c(4, pVar, e7));
                                                return;
                                            } catch (OutOfMemoryError e8) {
                                                AbstractC0329u.d().execute(new RunnableC0008c(4, pVar, new C0015f0("Processing failed due to low memory.", e8)));
                                                return;
                                            } catch (RuntimeException e9) {
                                                AbstractC0329u.d().execute(new RunnableC0008c(4, pVar, new C0015f0("Processing failed.", e9)));
                                                return;
                                            }
                                    }
                                }
                            });
                            break;
                        } else {
                            dVar.f411b.close();
                            break;
                        }
                    default:
                        final o oVar3 = oVar;
                        if (!dVar.f410a.f456g.f468g) {
                            final int i13 = 0;
                            oVar3.f439a.execute(new Runnable() { // from class: C.n
                                @Override // java.lang.Runnable
                                public final void run() {
                                    switch (i13) {
                                        case 0:
                                            o oVar32 = oVar3;
                                            int i132 = oVar32.f440b.f409d;
                                            v0.e.b(i132 == 35 || i132 == 256, "Postview only support YUV and JPEG output formats. Output format: " + i132);
                                            d dVar2 = dVar;
                                            try {
                                                AbstractC0329u.d().execute(new RunnableC0008c(7, dVar2.f410a, (Bitmap) oVar32.j.d((M.b) oVar32.f441c.d(dVar2))));
                                                break;
                                            } catch (Exception e6) {
                                                dVar2.f411b.close();
                                                B5.a.d("ProcessingNode", "process postview input packet failed.", e6);
                                                return;
                                            }
                                        default:
                                            o oVar4 = oVar3;
                                            d dVar3 = dVar;
                                            p pVar = dVar3.f410a;
                                            try {
                                                if (pVar.f451b == null) {
                                                    AbstractC0329u.d().execute(new RunnableC0008c(5, pVar, oVar4.a(dVar3)));
                                                } else {
                                                    AbstractC0329u.d().execute(new RunnableC0008c(6, pVar, oVar4.b(dVar3)));
                                                }
                                                break;
                                            } catch (C0015f0 e7) {
                                                AbstractC0329u.d().execute(new RunnableC0008c(4, pVar, e7));
                                                return;
                                            } catch (OutOfMemoryError e8) {
                                                AbstractC0329u.d().execute(new RunnableC0008c(4, pVar, new C0015f0("Processing failed due to low memory.", e8)));
                                                return;
                                            } catch (RuntimeException e9) {
                                                AbstractC0329u.d().execute(new RunnableC0008c(4, pVar, new C0015f0("Processing failed.", e9)));
                                                return;
                                            }
                                    }
                                }
                            });
                            break;
                        } else {
                            B5.a.h("ProcessingNode", "The postview image is closed due to request aborted");
                            dVar.f411b.close();
                            break;
                        }
                }
            }
        };
        oVar.f441c = new I3.a(2);
        oVar.f442d = new J3.c(oVar.f448k, 11);
        int i13 = 1;
        oVar.f445g = new K3.b(i13);
        oVar.f443e = new E1.g(i13);
        oVar.f444f = new L3.a(i13);
        oVar.f446h = new E1.g(2);
        oVar.j = new I3.a(i13);
        if (p6 == 35 || oVar.f449l) {
            oVar.f447i = new W2.u(1);
        }
        this.f206v = lVar;
        if (this.f207w == null) {
            this.f207w = new C.t(this.f209y);
        }
        C.t tVar = this.f207w;
        C.l lVar3 = this.f206v;
        tVar.getClass();
        AbstractC0294o.a();
        tVar.f475U = lVar3;
        lVar3.getClass();
        AbstractC0294o.a();
        C.l lVar4 = (C.l) lVar3.f432V;
        lVar4.getClass();
        AbstractC0294o.a();
        v0.e.g(((u0) lVar4.f431U) != null, "The ImageReader is not initialized.");
        u0 u0Var = (u0) lVar4.f431U;
        synchronized (u0Var.f279S) {
            u0Var.f284X = tVar;
        }
        C.l lVar5 = this.f206v;
        M0 e6 = M0.e((C0080f0) lVar5.f430T, c0091l.f1131a);
        C.a aVar3 = (C.a) lVar5.f429S;
        A0 a02 = aVar3.f396b;
        Objects.requireNonNull(a02);
        E e7 = E.f71d;
        C.l a3 = C0087j.a(a02);
        a3.f433W = e7;
        e6.f931a.add(a3.b());
        A0 a03 = aVar3.f397c;
        if (a03 != null) {
            e6.f938h = C0087j.a(a03).b();
        }
        if (this.f199o == 2 && !c0091l.f1135e) {
            e().i(e6);
        }
        C1737a c1737a = c0091l.f1134d;
        if (c1737a != null) {
            e6.f932b.c(c1737a);
        }
        N0 n02 = this.f208x;
        if (n02 != null) {
            n02.b();
        }
        N0 n03 = new N0(new K(1, this));
        this.f208x = n03;
        e6.f936f = n03;
        return e6;
    }

    public final int G() {
        int i5;
        synchronized (this.f200p) {
            i5 = this.f202r;
            if (i5 == -1) {
                i5 = ((Integer) ((C0080f0) this.f103f).g(C0080f0.f1100U, 2)).intValue();
            }
        }
        return i5;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x014c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void I(B.C0009c0 r18, java.util.concurrent.Executor r19, g3.J1 r20) {
        /*
            Method dump skipped, instructions count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: B.C0013e0.I(B.c0, java.util.concurrent.Executor, g3.J1):void");
    }

    public final void J() {
        synchronized (this.f200p) {
            try {
                if (this.f200p.get() != null) {
                    return;
                }
                e().k(G());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // B.G0
    public final a1 g(boolean z2, d1 d1Var) {
        f198z.getClass();
        C0080f0 c0080f0 = C0005a0.f181a;
        D.S a3 = d1Var.a(c0080f0.i(), this.f199o);
        if (z2) {
            a3 = D.S.o(a3, c0080f0);
        }
        if (a3 == null) {
            return null;
        }
        return new C0080f0(C0111v0.q(((M) l(a3)).f122b));
    }

    @Override // B.G0
    public final Set k() {
        HashSet hashSet = new HashSet();
        hashSet.add(4);
        return hashSet;
    }

    @Override // B.G0
    public final Z0 l(D.S s6) {
        return new M(C0100p0.v(s6), 1);
    }

    @Override // B.G0
    public final void r() {
        v0.e.f(d(), "Attached camera cannot be null");
        if (G() == 3) {
            D.F d4 = d();
            if ((d4 != null ? d4.k().c() : -1) != 0) {
                throw new IllegalArgumentException("Not a front camera despite setting FLASH_MODE_SCREEN in ImageCapture");
            }
        }
    }

    @Override // B.G0
    public final void s() {
        B5.a.b("ImageCapture", "onCameraControlReady");
        J();
        e().l(this.f204t);
    }

    @Override // B.G0
    public final a1 t(D.D d4, Z0 z02) {
        Object obj;
        Object obj2;
        Object obj3;
        if (d4.j().b(SoftwareJpegEncodingPreferredQuirk.class)) {
            Boolean bool = Boolean.FALSE;
            D.S a3 = z02.a();
            C0073c c0073c = C0080f0.f1105Z;
            Object obj4 = Boolean.TRUE;
            C0111v0 c0111v0 = (C0111v0) a3;
            c0111v0.getClass();
            try {
                obj4 = c0111v0.f(c0073c);
            } catch (IllegalArgumentException unused) {
            }
            if (bool.equals(obj4)) {
                B5.a.h("ImageCapture", "Device quirk suggests software JPEG encoder, but it has been explicitly disabled.");
            } else {
                String g2 = B5.a.g("ImageCapture");
                if (B5.a.f(4, g2)) {
                    Log.i(g2, "Requesting software JPEG due to device quirk.");
                }
                ((C0100p0) z02.a()).x(C0080f0.f1105Z, Boolean.TRUE);
            }
        }
        D.S a6 = z02.a();
        Boolean bool2 = Boolean.TRUE;
        C0073c c0073c2 = C0080f0.f1105Z;
        Object obj5 = Boolean.FALSE;
        C0111v0 c0111v02 = (C0111v0) a6;
        c0111v02.getClass();
        try {
            obj5 = c0111v02.f(c0073c2);
        } catch (IllegalArgumentException unused2) {
        }
        boolean equals = bool2.equals(obj5);
        Object obj6 = null;
        boolean z2 = false;
        if (equals) {
            if (d() != null) {
                d().m().k();
            }
            try {
                obj3 = c0111v02.f(C0080f0.f1102W);
            } catch (IllegalArgumentException unused3) {
                obj3 = null;
            }
            Integer num = (Integer) obj3;
            if (num == null || num.intValue() == 256) {
                z2 = true;
            } else {
                B5.a.h("ImageCapture", "Software JPEG cannot be used with non-JPEG output buffer format.");
            }
            if (!z2) {
                B5.a.h("ImageCapture", "Unable to support software JPEG. Disabling.");
                ((C0100p0) a6).x(C0080f0.f1105Z, Boolean.FALSE);
            }
        }
        D.S a7 = z02.a();
        C0073c c0073c3 = C0080f0.f1102W;
        C0111v0 c0111v03 = (C0111v0) a7;
        c0111v03.getClass();
        try {
            obj = c0111v03.f(c0073c3);
        } catch (IllegalArgumentException unused4) {
            obj = null;
        }
        Integer num2 = (Integer) obj;
        if (num2 != null) {
            if (d() != null) {
                d().m().k();
            }
            ((C0100p0) z02.a()).x(InterfaceC0082g0.f1112g, Integer.valueOf(z2 ? 35 : num2.intValue()));
        } else {
            D.S a8 = z02.a();
            C0073c c0073c4 = C0080f0.f1103X;
            C0111v0 c0111v04 = (C0111v0) a8;
            c0111v04.getClass();
            try {
                obj2 = c0111v04.f(c0073c4);
            } catch (IllegalArgumentException unused5) {
                obj2 = null;
            }
            if (Objects.equals(obj2, 1)) {
                ((C0100p0) z02.a()).x(InterfaceC0082g0.f1112g, 4101);
                ((C0100p0) z02.a()).x(InterfaceC0082g0.f1113h, E.f70c);
            } else if (z2) {
                ((C0100p0) z02.a()).x(InterfaceC0082g0.f1112g, 35);
            } else {
                D.S a9 = z02.a();
                C0073c c0073c5 = InterfaceC0084h0.f1120p;
                C0111v0 c0111v05 = (C0111v0) a9;
                c0111v05.getClass();
                try {
                    obj6 = c0111v05.f(c0073c5);
                } catch (IllegalArgumentException unused6) {
                }
                List list = (List) obj6;
                if (list == null) {
                    ((C0100p0) z02.a()).x(InterfaceC0082g0.f1112g, 256);
                } else if (H(list, 256)) {
                    ((C0100p0) z02.a()).x(InterfaceC0082g0.f1112g, 256);
                } else if (H(list, 35)) {
                    ((C0100p0) z02.a()).x(InterfaceC0082g0.f1112g, 35);
                }
            }
        }
        return z02.b();
    }

    public final String toString() {
        return "ImageCapture:".concat(h());
    }

    @Override // B.G0
    public final void v() {
        I.j jVar = this.f204t;
        jVar.c();
        jVar.b();
        C.t tVar = this.f207w;
        if (tVar != null) {
            tVar.b();
        }
    }

    @Override // B.G0
    public final C0091l w(C1737a c1737a) {
        this.f205u.b(c1737a);
        Object[] objArr = {this.f205u.d()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        D(Collections.unmodifiableList(arrayList));
        C.l a3 = this.f104g.a();
        a3.f429S = c1737a;
        return a3.c();
    }

    @Override // B.G0
    public final C0091l x(C0091l c0091l, C0091l c0091l2) {
        M0 F5 = F(f(), (C0080f0) this.f103f, c0091l);
        this.f205u = F5;
        Object[] objArr = {F5.d()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        D(Collections.unmodifiableList(arrayList));
        o();
        return c0091l;
    }

    @Override // B.G0
    public final void y() {
        I.j jVar = this.f204t;
        jVar.c();
        jVar.b();
        C.t tVar = this.f207w;
        if (tVar != null) {
            tVar.b();
        }
        E(false);
        e().l(null);
    }
}
