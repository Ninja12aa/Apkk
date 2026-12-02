package B;

import H.C0070d0;
import H.C0085l;
import H.C0090n0;
import H.C0099s0;
import H.V0;
import H.W0;
import H.Z0;
import O2.O0;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.internal.compat.quirk.OnePixelShiftQuirk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class P extends L0 {

    /* renamed from: y, reason: collision with root package name */
    public static final N f161y = new Object();

    /* renamed from: p, reason: collision with root package name */
    public final Object f162p;

    /* renamed from: q, reason: collision with root package name */
    public T f163q;

    /* renamed from: r, reason: collision with root package name */
    public Executor f164r;

    /* renamed from: s, reason: collision with root package name */
    public R4.g f165s;

    /* renamed from: t, reason: collision with root package name */
    public Rect f166t;

    /* renamed from: u, reason: collision with root package name */
    public Matrix f167u;

    /* renamed from: v, reason: collision with root package name */
    public H.B0 f168v;

    /* renamed from: w, reason: collision with root package name */
    public E0 f169w;

    /* renamed from: x, reason: collision with root package name */
    public H.C0 f170x;

    public P(C0070d0 c0070d0) {
        super(c0070d0);
        this.f162p = new Object();
    }

    @Override // B.L0
    public final void A(Rect rect) {
        this.j = rect;
        synchronized (this.f162p) {
            try {
                T t6 = this.f163q;
                if (t6 != null) {
                    t6.j(rect);
                }
                this.f166t = rect;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0133 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final H.B0 D(C0070d0 c0070d0, C0085l c0085l) {
        int i6;
        final T t6;
        boolean z3;
        int width;
        int height;
        int i7;
        boolean z4;
        boolean z6;
        boolean z7;
        O2.M0.a();
        Size size = c0085l.f1338a;
        Executor executor = (Executor) c0070d0.h(L.m.f1743O, O0.b());
        executor.getClass();
        if (((Integer) ((C0070d0) this.f150g).h(C0070d0.f1282L, 0)).intValue() == 1) {
            i6 = ((Integer) ((C0070d0) this.f150g).h(C0070d0.f1283M, 6)).intValue();
        } else {
            i6 = 4;
        }
        w0 w0Var = null;
        if (c0070d0.h(C0070d0.f1284Q, null) == null) {
            w0 w0Var2 = new w0(AbstractC0008e.a(size.getWidth(), size.getHeight(), this.f150g.A(), i6));
            synchronized (this.f162p) {
                F();
                t6 = this.f163q;
            }
            if (c() != null) {
                H.E c6 = c();
                if (((Boolean) ((C0070d0) this.f150g).h(C0070d0.f1287Z, Boolean.FALSE)).booleanValue() && h(c6, false) % 180 != 0) {
                    z3 = true;
                    if (!z3) {
                        width = size.getHeight();
                    } else {
                        width = size.getWidth();
                    }
                    if (!z3) {
                        height = size.getWidth();
                    } else {
                        height = size.getHeight();
                    }
                    if (E() != 2) {
                        i7 = 1;
                    } else {
                        i7 = 35;
                    }
                    if (this.f150g.A() != 35 && E() == 2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (this.f150g.A() != 35 && E() == 3) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (this.f150g.A() != 35 && ((c() != null && h(c(), false) != 0) || Boolean.TRUE.equals((Boolean) ((C0070d0) this.f150g).h(C0070d0.f1286Y, null)))) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (!z4 || (z7 && !z6)) {
                        w0Var = new w0(AbstractC0008e.a(width, height, i7, w0Var2.L()));
                    }
                    if (w0Var != null) {
                        synchronized (t6.f203m0) {
                            t6.f192a0 = w0Var;
                        }
                    }
                    synchronized (this.f162p) {
                        try {
                            H.E c7 = c();
                            if (c7 != null) {
                                this.f163q.f186L = h(c7, false);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    w0Var2.s(t6, executor);
                    H.B0 d6 = H.B0.d(c0070d0, c0085l.f1338a);
                    H.U u6 = c0085l.f1343f;
                    if (u6 != null) {
                        d6.f1134b.c(u6);
                    }
                    E0 e02 = this.f169w;
                    if (e02 != null) {
                        e02.a();
                    }
                    E0 e03 = new E0(w0Var2.getSurface(), size, this.f150g.A());
                    this.f169w = e03;
                    K.i.d(e03.f1260e).a(new RunnableC0004c(w0Var2, 2, w0Var), O0.d());
                    d6.f1140h = c0085l.f1341d;
                    a(d6, c0085l);
                    d6.b(this.f169w, c0085l.f1340c, -1);
                    H.C0 c02 = this.f170x;
                    if (c02 != null) {
                        c02.b();
                    }
                    H.C0 c03 = new H.C0(new H.D0() { // from class: B.J
                        @Override // H.D0
                        public final void a(H.G0 g02, H.E0 e04) {
                            P p6 = P.this;
                            if (p6.c() == null) {
                                return;
                            }
                            O2.M0.a();
                            H.C0 c04 = p6.f170x;
                            if (c04 != null) {
                                c04.b();
                                p6.f170x = null;
                            }
                            E0 e05 = p6.f169w;
                            if (e05 != null) {
                                e05.a();
                                p6.f169w = null;
                            }
                            t6.d();
                            p6.e();
                            C0070d0 c0070d02 = (C0070d0) p6.f150g;
                            C0085l c0085l2 = p6.f151h;
                            c0085l2.getClass();
                            H.B0 D4 = p6.D(c0070d02, c0085l2);
                            p6.f168v = D4;
                            Object[] objArr = {D4.c()};
                            ArrayList arrayList = new ArrayList(1);
                            Object obj = objArr[0];
                            Objects.requireNonNull(obj);
                            arrayList.add(obj);
                            p6.C(Collections.unmodifiableList(arrayList));
                            p6.p();
                        }
                    });
                    this.f170x = c03;
                    d6.f1138f = c03;
                    return d6;
                }
            }
            z3 = false;
            if (!z3) {
            }
            if (!z3) {
            }
            if (E() != 2) {
            }
            if (this.f150g.A() != 35) {
            }
            z4 = false;
            if (this.f150g.A() != 35) {
            }
            z6 = false;
            if (this.f150g.A() != 35) {
            }
            z7 = false;
            if (!z4) {
            }
            w0Var = new w0(AbstractC0008e.a(width, height, i7, w0Var2.L()));
            if (w0Var != null) {
            }
            synchronized (this.f162p) {
            }
        } else {
            throw new ClassCastException();
        }
    }

    public final int E() {
        return ((Integer) ((C0070d0) this.f150g).h(C0070d0.f1285X, 1)).intValue();
    }

    public final void F() {
        boolean z3;
        R4.g gVar;
        synchronized (this.f162p) {
            try {
                C0070d0 c0070d0 = (C0070d0) this.f150g;
                if (((Integer) c0070d0.h(C0070d0.f1282L, 0)).intValue() == 1) {
                    this.f163q = new T();
                } else {
                    this.f163q = new X((Executor) c0070d0.h(L.m.f1743O, O0.b()));
                }
                this.f163q.f188Q = E();
                this.f163q.f189X = ((Boolean) ((C0070d0) this.f150g).h(C0070d0.f1287Z, Boolean.FALSE)).booleanValue();
                H.E c6 = c();
                Boolean bool = (Boolean) ((C0070d0) this.f150g).h(C0070d0.f1286Y, null);
                if (c6 != null) {
                    z3 = c6.m().j().a(OnePixelShiftQuirk.class);
                } else {
                    z3 = false;
                }
                T t6 = this.f163q;
                if (bool != null) {
                    z3 = bool.booleanValue();
                }
                t6.f190Y = z3;
                if (c6 != null) {
                    this.f163q.f186L = h(c6, false);
                }
                Rect rect = this.f166t;
                if (rect != null) {
                    this.f163q.j(rect);
                }
                Matrix matrix = this.f167u;
                if (matrix != null) {
                    this.f163q.i(matrix);
                }
                Executor executor = this.f164r;
                if (executor != null && (gVar = this.f165s) != null) {
                    T t7 = this.f163q;
                    synchronized (t7.f203m0) {
                        t7.f185H = gVar;
                        t7.f191Z = executor;
                    }
                }
            } finally {
            }
        }
    }

    @Override // B.L0
    public final W0 f(boolean z3, Z0 z02) {
        f161y.getClass();
        C0070d0 c0070d0 = N.f160a;
        H.U a6 = z02.a(c0070d0.m(), 1);
        if (z3) {
            a6 = H.U.u(a6, c0070d0);
        }
        if (a6 == null) {
            return null;
        }
        return new C0070d0(C0099s0.c(((M) l(a6)).f159b));
    }

    @Override // B.L0
    public final V0 l(H.U u6) {
        return new M(C0090n0.p(u6), 0);
    }

    @Override // B.L0
    public final W0 t(H.C c6, V0 v02) {
        synchronized (this.f162p) {
        }
        return v02.b();
    }

    public final String toString() {
        return "ImageAnalysis:".concat(g());
    }

    @Override // B.L0
    public final C0085l w(H.U u6) {
        this.f168v.a(u6);
        Object[] objArr = {this.f168v.c()};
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
        E1.x.a("ImageAnalysis", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + c0085l + ", secondaryStreamSpec " + c0085l2);
        C0070d0 c0070d0 = (C0070d0) this.f150g;
        e();
        H.B0 D4 = D(c0070d0, c0085l);
        this.f168v = D4;
        Object[] objArr = {D4.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        C(Collections.unmodifiableList(arrayList));
        return c0085l;
    }

    @Override // B.L0
    public final void y() {
        O2.M0.a();
        H.C0 c02 = this.f170x;
        if (c02 != null) {
            c02.b();
            this.f170x = null;
        }
        E0 e02 = this.f169w;
        if (e02 != null) {
            e02.a();
            this.f169w = null;
        }
        synchronized (this.f162p) {
            T t6 = this.f163q;
            t6.f204n0 = false;
            t6.d();
            this.f163q = null;
        }
    }

    @Override // B.L0
    public final void z(Matrix matrix) {
        super.z(matrix);
        synchronized (this.f162p) {
            try {
                T t6 = this.f163q;
                if (t6 != null) {
                    t6.i(matrix);
                }
                this.f167u = matrix;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
