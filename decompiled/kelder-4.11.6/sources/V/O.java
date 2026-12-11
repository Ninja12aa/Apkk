package V;

import B.C0010d;
import B.C0026n;
import B.E0;
import B.G0;
import B.RunnableC0008c;
import D.B0;
import D.C0079f;
import D.C0087j;
import D.C0091l;
import D.C0100p0;
import D.C0111v0;
import D.InterfaceC0082g0;
import D.InterfaceC0084h0;
import D.InterfaceC0107t0;
import D.M0;
import D.N0;
import D.W0;
import D.Z0;
import D.a1;
import D.d1;
import X2.AbstractC0294o;
import X2.AbstractC0329u;
import X2.K3;
import a0.AbstractC0599a;
import android.graphics.Rect;
import android.media.MediaCodec;
import android.os.Build;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.internal.compat.quirk.SurfaceProcessingQuirk;
import androidx.camera.video.internal.compat.quirk.SizeCannotEncodeVideoQuirk;
import c0.C0709B;
import c0.C0715d;
import c0.InterfaceC0710C;
import com.google.common.util.concurrent.ListenableFuture;
import e0.C1279b;
import io.flutter.plugin.platform.PlatformPlugin;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import q.InterfaceC1685a;
import t.C1737a;

/* loaded from: classes.dex */
public final class O extends G0 {

    /* renamed from: C, reason: collision with root package name */
    public static final M f3297C = new M();

    /* renamed from: A, reason: collision with root package name */
    public N0 f3298A;

    /* renamed from: B, reason: collision with root package name */
    public final B0 f3299B;

    /* renamed from: o, reason: collision with root package name */
    public D.X f3300o;

    /* renamed from: p, reason: collision with root package name */
    public M.n f3301p;

    /* renamed from: q, reason: collision with root package name */
    public C0195k f3302q;

    /* renamed from: r, reason: collision with root package name */
    public M0 f3303r;

    /* renamed from: s, reason: collision with root package name */
    public androidx.concurrent.futures.n f3304s;

    /* renamed from: t, reason: collision with root package name */
    public E0 f3305t;

    /* renamed from: u, reason: collision with root package name */
    public int f3306u;

    /* renamed from: v, reason: collision with root package name */
    public B.B0 f3307v;

    /* renamed from: w, reason: collision with root package name */
    public Rect f3308w;

    /* renamed from: x, reason: collision with root package name */
    public int f3309x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f3310y;

    /* renamed from: z, reason: collision with root package name */
    public N f3311z;

    public O(W.a aVar) {
        super(aVar);
        this.f3302q = C0195k.f3370d;
        this.f3303r = new M0();
        this.f3304s = null;
        this.f3306u = 3;
        this.f3310y = false;
        this.f3299B = new B0(2, this);
    }

    public static void E(HashSet hashSet, int i5, int i6, Size size, InterfaceC0710C interfaceC0710C) {
        if (i5 > size.getWidth() || i6 > size.getHeight()) {
            return;
        }
        try {
            hashSet.add(new Size(i5, ((Integer) interfaceC0710C.h(i5).clamp(Integer.valueOf(i6))).intValue()));
        } catch (IllegalArgumentException e6) {
            B5.a.i("VideoCapture", "No supportedHeights for width: " + i5, e6);
        }
        try {
            hashSet.add(new Size(((Integer) interfaceC0710C.e(i6).clamp(Integer.valueOf(i5))).intValue(), i6));
        } catch (IllegalArgumentException e7) {
            B5.a.i("VideoCapture", "No supportedWidths for height: " + i6, e7);
        }
    }

    public static int F(boolean z2, int i5, int i6, Range range) {
        int i7 = i5 % i6;
        if (i7 != 0) {
            i5 = z2 ? i5 - i7 : i5 + (i6 - i7);
        }
        return ((Integer) range.clamp(Integer.valueOf(i5))).intValue();
    }

    public static InterfaceC0710C N(InterfaceC1685a interfaceC1685a, X.a aVar, C0189e c0189e, Size size, B.E e6, Range range) {
        b0.b b2 = b0.c.b(c0189e, e6, aVar);
        W0 w02 = W0.f1008S;
        String str = b2.f6315a;
        C0196l c0196l = c0189e.f3338a;
        C0079f c0079f = b2.f6317c;
        InterfaceC0710C interfaceC0710C = (InterfaceC0710C) interfaceC1685a.apply((C0715d) (c0079f != null ? new n.E0(str, w02, c0196l, size, c0079f, e6, range, 2) : new b0.d(str, w02, c0196l, size, e6, range)).get());
        Size size2 = null;
        if (interfaceC0710C == null) {
            B5.a.h("VideoCapture", "Can't find videoEncoderInfo");
            return null;
        }
        if (aVar != null) {
            C0079f c0079f2 = aVar.f3641f;
            size2 = new Size(c0079f2.f1094e, c0079f2.f1095f);
        }
        return C1279b.b(interfaceC0710C, size2);
    }

    @Override // B.G0
    public final void B(Rect rect) {
        this.f106i = rect;
        O();
    }

    public final void G(M0 m0, C0195k c0195k, C0091l c0091l) {
        D.X x6;
        boolean z2 = c0195k.f3373a == -1;
        boolean z6 = c0195k.f3374b == 1;
        if (z2 && z6) {
            throw new IllegalStateException("Unexpected stream state, stream is error but active");
        }
        m0.f931a.clear();
        ((HashSet) m0.f932b.f943d).clear();
        B.E e6 = c0091l.f1132b;
        if (!z2 && (x6 = this.f3300o) != null) {
            if (z6) {
                m0.c(x6, e6, -1);
            } else {
                C.l a3 = C0087j.a(x6);
                if (e6 == null) {
                    throw new NullPointerException("Null dynamicRange");
                }
                a3.f433W = e6;
                m0.f931a.add(a3.b());
            }
        }
        androidx.concurrent.futures.n nVar = this.f3304s;
        if (nVar != null && nVar.cancel(false)) {
            B5.a.b("VideoCapture", "A newer surface update is requested. Previous surface update cancelled.");
        }
        androidx.concurrent.futures.n a6 = K3.a(new A.f(11, this, m0));
        this.f3304s = a6;
        H.l.a(a6, new C0010d(this, a6, z6), AbstractC0329u.d());
    }

    public final void H() {
        AbstractC0294o.a();
        N0 n02 = this.f3298A;
        if (n02 != null) {
            n02.b();
            this.f3298A = null;
        }
        D.X x6 = this.f3300o;
        if (x6 != null) {
            x6.a();
            this.f3300o = null;
        }
        B.B0 b02 = this.f3307v;
        if (b02 != null) {
            b02.D();
            this.f3307v = null;
        }
        M.n nVar = this.f3301p;
        if (nVar != null) {
            nVar.c();
            this.f3301p = null;
        }
        this.f3308w = null;
        this.f3305t = null;
        this.f3302q = C0195k.f3370d;
        this.f3309x = 0;
        this.f3310y = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final M0 I(W.a aVar, C0091l c0091l) {
        Object obj;
        A.b bVar;
        InterfaceC0710C interfaceC0710C;
        int i5;
        Rect rect;
        Size size;
        B.B0 b02;
        AbstractC0294o.a();
        D.F d4 = d();
        d4.getClass();
        Size size2 = c0091l.f1131a;
        A.b bVar2 = new A.b(22, this);
        Range range = c0091l.f1133c;
        if (Objects.equals(range, C0091l.f1130f)) {
            range = M.f3293b;
        }
        Range range2 = range;
        ListenableFuture c6 = K().f().c();
        if (c6.isDone()) {
            try {
                obj = c6.get();
            } catch (InterruptedException | ExecutionException e6) {
                throw new IllegalStateException(e6);
            }
        } else {
            obj = null;
        }
        C0189e c0189e = (C0189e) obj;
        Objects.requireNonNull(c0189e);
        I e7 = K().e(d4.k());
        B.E e8 = c0091l.f1132b;
        X.a b2 = e7.b(size2, e8);
        InterfaceC1685a interfaceC1685a = (InterfaceC1685a) aVar.f(W.a.f3556U);
        Objects.requireNonNull(interfaceC1685a);
        InterfaceC0710C N5 = N(interfaceC1685a, b2, c0189e, size2, e8, range2);
        this.f3309x = J(d4);
        Rect rect2 = this.f106i;
        if (rect2 == null) {
            rect2 = new Rect(0, 0, size2.getWidth(), size2.getHeight());
        }
        if (N5 == null || N5.a(rect2.width(), rect2.height())) {
            bVar = bVar2;
            interfaceC0710C = N5;
        } else {
            B5.a.b("VideoCapture", String.format("Adjust cropRect %s by width/height alignment %d/%d and supported widths %s / supported heights %s", F.s.f(rect2), Integer.valueOf(N5.c()), Integer.valueOf(N5.i()), N5.j(), N5.p()));
            InterfaceC0710C c0709b = (!(N5.j().contains((Range) Integer.valueOf(rect2.width())) && N5.p().contains((Range) Integer.valueOf(rect2.height()))) && N5.m() && N5.p().contains((Range) Integer.valueOf(rect2.width())) && N5.j().contains((Range) Integer.valueOf(rect2.height()))) ? new C0709B(N5) : N5;
            int c7 = c0709b.c();
            int i6 = c0709b.i();
            Range j = c0709b.j();
            Range p6 = c0709b.p();
            interfaceC0710C = N5;
            int F5 = F(true, rect2.width(), c7, j);
            bVar = bVar2;
            int F6 = F(false, rect2.width(), c7, j);
            int F7 = F(true, rect2.height(), i6, p6);
            int F8 = F(false, rect2.height(), i6, p6);
            HashSet hashSet = new HashSet();
            E(hashSet, F5, F7, size2, c0709b);
            E(hashSet, F5, F8, size2, c0709b);
            E(hashSet, F6, F7, size2, c0709b);
            E(hashSet, F6, F8, size2, c0709b);
            if (hashSet.isEmpty()) {
                B5.a.h("VideoCapture", "Can't find valid cropped size");
            } else {
                ArrayList arrayList = new ArrayList(hashSet);
                B5.a.b("VideoCapture", "candidatesList = " + arrayList);
                Collections.sort(arrayList, new K.a(1, rect2));
                B5.a.b("VideoCapture", "sorted candidatesList = " + arrayList);
                Size size3 = (Size) arrayList.get(0);
                int width = size3.getWidth();
                int height = size3.getHeight();
                if (width == rect2.width() && height == rect2.height()) {
                    B5.a.b("VideoCapture", "No need to adjust cropRect because crop size is valid.");
                } else {
                    v0.e.g(width % 2 == 0 && height % 2 == 0 && width <= size2.getWidth() && height <= size2.getHeight(), null);
                    Rect rect3 = new Rect(rect2);
                    if (width != rect2.width()) {
                        int max = Math.max(0, rect2.centerX() - (width / 2));
                        rect3.left = max;
                        int i7 = max + width;
                        rect3.right = i7;
                        if (i7 > size2.getWidth()) {
                            int width2 = size2.getWidth();
                            rect3.right = width2;
                            rect3.left = width2 - width;
                        }
                    }
                    if (height != rect2.height()) {
                        int max2 = Math.max(0, rect2.centerY() - (height / 2));
                        rect3.top = max2;
                        int i8 = max2 + height;
                        rect3.bottom = i8;
                        if (i8 > size2.getHeight()) {
                            int height2 = size2.getHeight();
                            rect3.bottom = height2;
                            rect3.top = height2 - height;
                        }
                    }
                    B5.a.b("VideoCapture", "Adjust cropRect from " + F.s.f(rect2) + " to " + F.s.f(rect3));
                    rect2 = rect3;
                }
            }
        }
        int i9 = this.f3309x;
        C0026n c0026n = this.f3302q.f3375c;
        if (c0026n != null) {
            c0026n.getClass();
            Size g2 = F.s.g(F.s.e(c0026n.f234a), i9);
            i5 = 0;
            rect = new Rect(0, 0, g2.getWidth(), g2.getHeight());
        } else {
            i5 = 0;
            rect = rect2;
        }
        this.f3308w = rect;
        if (this.f3302q.f3375c == null || rect.equals(rect2)) {
            size = size2;
        } else {
            float height3 = rect.height() / rect2.height();
            size = new Size((int) Math.ceil(size2.getWidth() * height3), (int) Math.ceil(size2.getHeight() * height3));
        }
        if (this.f3302q.f3375c != null) {
            this.f3310y = true;
        }
        Rect rect4 = this.f3308w;
        int i10 = this.f3309x;
        boolean L5 = L(d4, aVar, rect4, size2);
        if (((SizeCannotEncodeVideoQuirk) AbstractC0599a.f5117a.c(SizeCannotEncodeVideoQuirk.class)) != null) {
            if (!L5) {
                i10 = i5;
            }
            Size g6 = F.s.g(F.s.e(rect4), i10);
            if ((("motorola".equalsIgnoreCase(Build.BRAND) && "moto c".equalsIgnoreCase(Build.MODEL)) ? new HashSet(Collections.singletonList(new Size(720, PlatformPlugin.DEFAULT_SYSTEM_UI))) : Collections.EMPTY_SET).contains(g6)) {
                int i11 = interfaceC0710C != null ? interfaceC0710C.i() / 2 : 8;
                Rect rect5 = new Rect(rect4);
                if (rect4.width() == g6.getHeight()) {
                    rect5.left += i11;
                    rect5.right -= i11;
                } else {
                    rect5.top += i11;
                    rect5.bottom -= i11;
                }
                rect4 = rect5;
            }
        }
        this.f3308w = rect4;
        if (L(d4, aVar, rect4, size2)) {
            B5.a.b("VideoCapture", "Surface processing is enabled.");
            D.F d6 = d();
            Objects.requireNonNull(d6);
            b02 = new B.B0(d6, new M.f(e8));
        } else {
            b02 = null;
        }
        this.f3307v = b02;
        W0 d7 = (b02 == null && d4.i()) ? W0.f1008S : d4.k().d();
        B5.a.b("VideoCapture", "camera timebase = " + d4.k().d() + ", processing timebase = " + d7);
        C.l a3 = c0091l.a();
        if (size == null) {
            throw new NullPointerException("Null resolution");
        }
        a3.f430T = size;
        if (range2 == null) {
            throw new NullPointerException("Null expectedFrameRateRange");
        }
        a3.f432V = range2;
        C0091l c8 = a3.c();
        v0.e.g(this.f3301p == null ? 1 : i5, null);
        M.n nVar = new M.n(2, 34, c8, this.j, d4.i(), this.f3308w, this.f3309x, b(), (d4.i() && m(d4)) ? 1 : i5);
        this.f3301p = nVar;
        nVar.a(bVar);
        if (this.f3307v != null) {
            M.n nVar2 = this.f3301p;
            int i12 = nVar2.f2434f;
            int i13 = nVar2.f2437i;
            Rect rect6 = nVar2.f2432d;
            O.b bVar3 = new O.b(UUID.randomUUID(), i12, nVar2.f2429a, rect6, F.s.g(F.s.e(rect6), i13), nVar2.f2437i, nVar2.f2433e);
            M.n nVar3 = (M.n) this.f3307v.G(new M.c(this.f3301p, Collections.singletonList(bVar3))).get(bVar3);
            Objects.requireNonNull(nVar3);
            nVar3.a(new U1.a(this, nVar3, d4, aVar, d7, 1));
            this.f3305t = nVar3.d(d4, true);
            M.n nVar4 = this.f3301p;
            nVar4.getClass();
            AbstractC0294o.a();
            nVar4.b();
            v0.e.g(!nVar4.j, "Consumer can only be linked once.");
            nVar4.j = true;
            M.m mVar = nVar4.f2439l;
            this.f3300o = mVar;
            H.l.f(mVar.f1019e).addListener(new RunnableC0008c(29, this, mVar), AbstractC0329u.d());
        } else {
            E0 d8 = this.f3301p.d(d4, true);
            this.f3305t = d8;
            this.f3300o = d8.f90l;
        }
        S s6 = (S) aVar.f(W.a.f3555T);
        Objects.requireNonNull(s6);
        s6.d(this.f3305t, d7);
        O();
        this.f3300o.j = MediaCodec.class;
        M0 e9 = M0.e(aVar, c0091l.f1131a);
        Range range3 = c0091l.f1133c;
        D.N n4 = e9.f932b;
        n4.getClass();
        ((C0100p0) n4.f944e).x(D.O.f951k, range3);
        int j6 = aVar.j();
        if (j6 != 0) {
            D.N n5 = e9.f932b;
            n5.getClass();
            if (j6 != 0) {
                ((C0100p0) n5.f944e).x(a1.f1048C, Integer.valueOf(j6));
            }
        }
        N0 n02 = this.f3298A;
        if (n02 != null) {
            n02.b();
        }
        N0 n03 = new N0(new B.K(4, this));
        this.f3298A = n03;
        e9.f936f = n03;
        C1737a c1737a = c0091l.f1134d;
        if (c1737a != null) {
            e9.f932b.c(c1737a);
        }
        return e9;
    }

    public final int J(D.F f6) {
        boolean m6 = m(f6);
        int i5 = i(f6, m6);
        C0026n c0026n = this.f3302q.f3375c;
        if (c0026n == null) {
            return i5;
        }
        Objects.requireNonNull(c0026n);
        boolean z2 = c0026n.f239f;
        int i6 = c0026n.f235b;
        if (m6 != z2) {
            i6 = -i6;
        }
        return F.s.h(i5 - i6);
    }

    public final S K() {
        S s6 = (S) ((W.a) this.f103f).f(W.a.f3555T);
        Objects.requireNonNull(s6);
        return s6;
    }

    public final boolean L(D.F f6, W.a aVar, Rect rect, Size size) {
        if (f6.i()) {
            Boolean bool = (Boolean) aVar.g(W.a.f3557V, Boolean.FALSE);
            Objects.requireNonNull(bool);
            if (bool.booleanValue()) {
                return true;
            }
        }
        if (!(f6.i() && (SurfaceProcessingQuirk.b(AbstractC0599a.f5117a) || SurfaceProcessingQuirk.b(f6.k().j()))) && size.getWidth() == rect.width() && size.getHeight() == rect.height()) {
            return (f6.i() && m(f6)) || this.f3302q.f3375c != null;
        }
        return true;
    }

    public final void M() {
        if (d() == null) {
            return;
        }
        H();
        W.a aVar = (W.a) this.f103f;
        C0091l c0091l = this.f104g;
        c0091l.getClass();
        M0 I5 = I(aVar, c0091l);
        this.f3303r = I5;
        G(I5, this.f3302q, this.f104g);
        Object[] objArr = {this.f3303r.d()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        D(Collections.unmodifiableList(arrayList));
        p();
    }

    public final void O() {
        D.F d4 = d();
        M.n nVar = this.f3301p;
        if (d4 == null || nVar == null) {
            return;
        }
        int J5 = J(d4);
        this.f3309x = J5;
        AbstractC0294o.c(new M.k(nVar, J5, b()));
    }

    @Override // B.G0
    public final a1 g(boolean z2, d1 d1Var) {
        f3297C.getClass();
        W.a aVar = M.f3292a;
        D.S a3 = d1Var.a(aVar.i(), 1);
        if (z2) {
            a3 = D.S.o(a3, aVar);
        }
        if (a3 == null) {
            return null;
        }
        return new W.a(C0111v0.q(((B.M) l(a3)).f122b));
    }

    @Override // B.G0
    public final Set k() {
        HashSet hashSet = new HashSet();
        hashSet.add(2);
        return hashSet;
    }

    @Override // B.G0
    public final Z0 l(D.S s6) {
        return new B.M(C0100p0.v(s6), 3);
    }

    @Override // B.G0
    public final a1 t(D.D d4, Z0 z02) {
        Object obj;
        boolean z2;
        C0189e c0189e;
        C0196l c0196l;
        ArrayList arrayList;
        X.a b2;
        B.E e6;
        C0189e c0189e2;
        InterfaceC0710C interfaceC0710C;
        W.a aVar;
        HashMap hashMap;
        int i5;
        ListenableFuture c6 = K().f().c();
        if (c6.isDone()) {
            try {
                obj = c6.get();
            } catch (InterruptedException | ExecutionException e7) {
                throw new IllegalStateException(e7);
            }
        } else {
            obj = null;
        }
        C0189e c0189e3 = (C0189e) obj;
        v0.e.b(c0189e3 != null, "Unable to update target resolution by null MediaSpec.");
        B.E m6 = this.f103f.h(InterfaceC0082g0.f1113h) ? this.f103f.m() : M.f3294c;
        I e8 = K().e(d4);
        ArrayList a3 = e8.a(m6);
        if (a3.isEmpty()) {
            B5.a.h("VideoCapture", "Can't find any supported quality on the device.");
        } else {
            C0196l c0196l2 = c0189e3.f3338a;
            U.g gVar = c0196l2.f3379a;
            gVar.getClass();
            if (a3.isEmpty()) {
                B5.a.h("QualitySelector", "No supported quality on the device.");
                arrayList = new ArrayList();
                c0196l = c0196l2;
                c0189e = c0189e3;
            } else {
                B5.a.b("QualitySelector", "supportedQualities = " + a3);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it = ((List) gVar.f3121T).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z2 = true;
                        break;
                    }
                    z2 = true;
                    C0192h c0192h = (C0192h) it.next();
                    if (c0192h == C0192h.f3349i) {
                        linkedHashSet.addAll(a3);
                        break;
                    }
                    if (c0192h == C0192h.f3348h) {
                        ArrayList arrayList2 = new ArrayList(a3);
                        Collections.reverse(arrayList2);
                        linkedHashSet.addAll(arrayList2);
                        break;
                    }
                    if (a3.contains(c0192h)) {
                        linkedHashSet.add(c0192h);
                    } else {
                        B5.a.h("QualitySelector", "quality is not supported and will be ignored: " + c0192h);
                    }
                }
                if (!a3.isEmpty() && !linkedHashSet.containsAll(a3)) {
                    StringBuilder sb = new StringBuilder("Select quality by fallbackStrategy = ");
                    C0187c c0187c = (C0187c) gVar.f3122U;
                    sb.append(c0187c);
                    B5.a.b("QualitySelector", sb.toString());
                    if (c0187c != C0187c.f3332c) {
                        v0.e.g(Objects.nonNull(c0187c), "Currently only support type RuleStrategy");
                        ArrayList arrayList3 = new ArrayList(C0192h.f3351l);
                        C0192h c0192h2 = c0187c.f3333a;
                        if (c0192h2 == C0192h.f3349i) {
                            c0192h2 = (C0192h) arrayList3.get(0);
                        } else if (c0192h2 == C0192h.f3348h) {
                            c0192h2 = (C0192h) arrayList3.get(arrayList3.size() - 1);
                        }
                        int indexOf = arrayList3.indexOf(c0192h2);
                        c0189e = c0189e3;
                        v0.e.g(indexOf != -1 ? z2 : false, null);
                        ArrayList arrayList4 = new ArrayList();
                        int i6 = indexOf - 1;
                        while (i6 >= 0) {
                            int i7 = i6;
                            C0192h c0192h3 = (C0192h) arrayList3.get(i6);
                            if (a3.contains(c0192h3)) {
                                arrayList4.add(c0192h3);
                            }
                            i6 = i7 - 1;
                        }
                        ArrayList arrayList5 = new ArrayList();
                        c0196l = c0196l2;
                        for (int i8 = indexOf + 1; i8 < arrayList3.size(); i8++) {
                            C0192h c0192h4 = (C0192h) arrayList3.get(i8);
                            if (a3.contains(c0192h4)) {
                                arrayList5.add(c0192h4);
                            }
                        }
                        B5.a.b("QualitySelector", "sizeSortedQualities = " + arrayList3 + ", fallback quality = " + c0192h2 + ", largerQualities = " + arrayList4 + ", smallerQualities = " + arrayList5);
                        int i9 = c0187c.f3334b;
                        if (i9 != 0) {
                            if (i9 == z2) {
                                linkedHashSet.addAll(arrayList4);
                                linkedHashSet.addAll(arrayList5);
                            } else if (i9 == 2) {
                                linkedHashSet.addAll(arrayList4);
                            } else {
                                if (i9 != 3) {
                                    throw new AssertionError("Unhandled fallback strategy: " + c0187c);
                                }
                                linkedHashSet.addAll(arrayList5);
                                linkedHashSet.addAll(arrayList4);
                            }
                        }
                        arrayList = new ArrayList(linkedHashSet);
                    }
                }
                c0196l = c0196l2;
                c0189e = c0189e3;
                arrayList = new ArrayList(linkedHashSet);
            }
            B5.a.b("VideoCapture", "Found selectedQualities " + arrayList + " by " + gVar);
            if (arrayList.isEmpty()) {
                throw new IllegalArgumentException("Unable to find supported quality by QualitySelector");
            }
            HashMap hashMap2 = new HashMap();
            Iterator it2 = e8.a(m6).iterator();
            while (it2.hasNext()) {
                C0192h c0192h5 = (C0192h) it2.next();
                X.a c7 = e8.c(c0192h5, m6);
                Objects.requireNonNull(c7);
                C0079f c0079f = c7.f3641f;
                hashMap2.put(c0192h5, new Size(c0079f.f1094e, c0079f.f1095f));
            }
            C0200p c0200p = new C0200p(d4.k(this.f103f.p()), hashMap2);
            ArrayList arrayList6 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                C0196l c0196l3 = c0196l;
                List list = (List) c0200p.f3393a.get(new C0191g((C0192h) it3.next(), c0196l3.f3382d));
                arrayList6.addAll(list != null ? new ArrayList(list) : new ArrayList(0));
                c0196l = c0196l3;
            }
            W.a aVar2 = (W.a) z02.b();
            if (!arrayList6.isEmpty()) {
                Iterator it4 = arrayList6.iterator();
                while (it4.hasNext()) {
                    Size size = (Size) it4.next();
                    if (!hashMap2.containsValue(size) && (b2 = e8.b(size, m6)) != null) {
                        InterfaceC1685a interfaceC1685a = (InterfaceC1685a) aVar2.f(W.a.f3556U);
                        Objects.requireNonNull(interfaceC1685a);
                        Range range = (Range) aVar2.g(a1.f1054x, M.f3293b);
                        Objects.requireNonNull(range);
                        if (m6.b()) {
                            c0189e2 = c0189e;
                            interfaceC0710C = N(interfaceC1685a, b2, c0189e2, size, m6, range);
                            e6 = m6;
                        } else {
                            e6 = m6;
                            c0189e2 = c0189e;
                            int i10 = Integer.MIN_VALUE;
                            InterfaceC0710C interfaceC0710C2 = null;
                            for (C0079f c0079f2 : b2.f3639d) {
                                if (d0.b.a(c0079f2, e6)) {
                                    int i11 = i10;
                                    aVar = aVar2;
                                    HashMap hashMap3 = d0.b.f8446d;
                                    hashMap = hashMap2;
                                    int i12 = c0079f2.j;
                                    v0.e.a(hashMap3.containsKey(Integer.valueOf(i12)));
                                    Integer num = (Integer) hashMap3.get(Integer.valueOf(i12));
                                    Objects.requireNonNull(num);
                                    int intValue = num.intValue();
                                    HashMap hashMap4 = d0.b.f8445c;
                                    int i13 = c0079f2.f1097h;
                                    v0.e.a(hashMap4.containsKey(Integer.valueOf(i13)));
                                    Integer num2 = (Integer) hashMap4.get(Integer.valueOf(i13));
                                    Objects.requireNonNull(num2);
                                    B.E e9 = new B.E(intValue, num2.intValue());
                                    i5 = i11;
                                    InterfaceC0710C N5 = N(interfaceC1685a, b2, c0189e2, size, e9, range);
                                    if (N5 == null) {
                                        aVar2 = aVar;
                                        i10 = i5;
                                        hashMap2 = hashMap;
                                    } else {
                                        int intValue2 = ((Integer) N5.j().getUpper()).intValue();
                                        int intValue3 = ((Integer) N5.p().getUpper()).intValue();
                                        Size size2 = L.b.f2322a;
                                        int i14 = intValue2 * intValue3;
                                        if (i14 > i5) {
                                            interfaceC0710C2 = N5;
                                            i10 = i14;
                                            aVar2 = aVar;
                                            hashMap2 = hashMap;
                                        }
                                    }
                                } else {
                                    aVar = aVar2;
                                    hashMap = hashMap2;
                                    i5 = i10;
                                }
                                i10 = i5;
                                aVar2 = aVar;
                                hashMap2 = hashMap;
                            }
                            interfaceC0710C = interfaceC0710C2;
                        }
                        W.a aVar3 = aVar2;
                        HashMap hashMap5 = hashMap2;
                        if (interfaceC0710C != null && !interfaceC0710C.a(size.getWidth(), size.getHeight())) {
                            it4.remove();
                        }
                        aVar2 = aVar3;
                        c0189e = c0189e2;
                        m6 = e6;
                        hashMap2 = hashMap5;
                    }
                }
            }
            B5.a.b("VideoCapture", "Set custom ordered resolutions = " + arrayList6);
            ((C0100p0) z02.a()).x(InterfaceC0084h0.f1122r, arrayList6);
        }
        return z02.b();
    }

    public final String toString() {
        return "VideoCapture:".concat(h());
    }

    @Override // B.G0
    public final void u() {
        B5.a.b("VideoCapture", "VideoCapture#onStateAttached: cameraID = " + f());
        C0091l c0091l = this.f104g;
        if (c0091l == null || this.f3305t != null) {
            return;
        }
        InterfaceC0107t0 a3 = K().a();
        Object obj = C0195k.f3370d;
        ListenableFuture c6 = a3.c();
        if (c6.isDone()) {
            try {
                obj = c6.get();
            } catch (InterruptedException | ExecutionException e6) {
                throw new IllegalStateException(e6);
            }
        }
        this.f3302q = (C0195k) obj;
        M0 I5 = I((W.a) this.f103f, c0091l);
        this.f3303r = I5;
        G(I5, this.f3302q, c0091l);
        Object[] objArr = {this.f3303r.d()};
        ArrayList arrayList = new ArrayList(1);
        Object obj2 = objArr[0];
        Objects.requireNonNull(obj2);
        arrayList.add(obj2);
        D(Collections.unmodifiableList(arrayList));
        o();
        K().a().a(AbstractC0329u.d(), this.f3299B);
        N n4 = this.f3311z;
        if (n4 != null) {
            n4.b();
        }
        D.C e7 = e();
        N n5 = new N();
        n5.f3296b = false;
        n5.f3295a = e7;
        this.f3311z = n5;
        K().c().a(AbstractC0329u.d(), this.f3311z);
        if (2 != this.f3306u) {
            this.f3306u = 2;
            K().g(2);
        }
    }

    @Override // B.G0
    public final void v() {
        B5.a.b("VideoCapture", "VideoCapture#onStateDetached");
        v0.e.g(AbstractC0294o.b(), "VideoCapture can only be detached on the main thread.");
        if (this.f3311z != null) {
            K().c().k(this.f3311z);
            this.f3311z.b();
            this.f3311z = null;
        }
        if (3 != this.f3306u) {
            this.f3306u = 3;
            K().g(3);
        }
        K().a().k(this.f3299B);
        androidx.concurrent.futures.n nVar = this.f3304s;
        if (nVar != null && nVar.cancel(false)) {
            B5.a.b("VideoCapture", "VideoCapture is detached from the camera. Surface update cancelled.");
        }
        H();
    }

    @Override // B.G0
    public final C0091l w(C1737a c1737a) {
        this.f3303r.b(c1737a);
        Object[] objArr = {this.f3303r.d()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        D(Collections.unmodifiableList(arrayList));
        C0091l c0091l = this.f104g;
        Objects.requireNonNull(c0091l);
        C.l a3 = c0091l.a();
        a3.f429S = c1737a;
        return a3.c();
    }

    @Override // B.G0
    public final C0091l x(C0091l c0091l, C0091l c0091l2) {
        B5.a.b("VideoCapture", "onSuggestedStreamSpecUpdated: " + c0091l);
        List list = (List) ((W.a) this.f103f).g(InterfaceC0084h0.f1122r, null);
        ArrayList arrayList = list != null ? new ArrayList(list) : null;
        if (arrayList != null && !arrayList.contains(c0091l.f1131a)) {
            B5.a.h("VideoCapture", "suggested resolution " + c0091l.f1131a + " is not in custom ordered resolutions " + arrayList);
        }
        return c0091l;
    }
}
