package androidx.camera.core;

import O.InterfaceC0969u;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.internal.compat.quirk.OnePixelShiftQuirk;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ImageAnalysis.java */
/* JADX INFO: loaded from: classes.dex */
public final class L extends UseCase {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final d f13489A = new d();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Object f13490r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public O f13491s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Executor f13492t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public p155jc.h f13493u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Rect f13494v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Matrix f13495w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public SessionConfig.b f13496x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public O.T f13497y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public SessionConfig.c f13498z;

    /* JADX INFO: compiled from: ImageAnalysis.java */
    public interface a {
        void b(t0 t0Var);
    }

    /* JADX INFO: compiled from: ImageAnalysis.java */
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    /* JADX INFO: compiled from: ImageAnalysis.java */
    public static final class c implements androidx.camera.core.impl.o.a<c>, androidx.camera.core.impl.v.b<L, androidx.camera.core.impl.l, c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.camera.core.impl.q f13499a;

        public c() {
            this(androidx.camera.core.impl.q.W());
        }

        private c(androidx.camera.core.impl.q qVar) {
            this.f13499a = qVar;
            androidx.camera.core.impl.d dVar = S.o.f6716c;
            Class cls = (Class) qVar.e(dVar, null);
            if (cls != null && !cls.equals(L.class)) {
                throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
            }
            qVar.s(androidx.camera.core.impl.v.f13845J, UseCaseConfigFactory.CaptureType.IMAGE_ANALYSIS);
            qVar.s(dVar, L.class);
            androidx.camera.core.impl.d dVar2 = S.o.f6715b;
            if (qVar.e(dVar2, null) == null) {
                qVar.s(dVar2, L.class.getCanonicalName() + "-" + UUID.randomUUID());
            }
        }

        public static c e(Config config) {
            return new c(androidx.camera.core.impl.q.X(config));
        }

        @Override // androidx.camera.core.impl.o.a
        @Deprecated
        public final c a(Size size) {
            this.f13499a.s(androidx.camera.core.impl.o.f13777s, size);
            return this;
        }

        @Override // androidx.camera.core.G
        public final androidx.camera.core.impl.p b() {
            return this.f13499a;
        }

        @Override // androidx.camera.core.impl.v.b
        public final androidx.camera.core.impl.v c() {
            return new androidx.camera.core.impl.l(androidx.camera.core.impl.r.V(this.f13499a));
        }

        @Override // androidx.camera.core.impl.o.a
        public final c d(int i10) {
            this.f13499a.s(androidx.camera.core.impl.o.f13774p, Integer.valueOf(i10));
            return this;
        }
    }

    /* JADX INFO: compiled from: ImageAnalysis.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final androidx.camera.core.impl.l f13500a;

        static {
            Size size = new Size(640, 480);
            F f10 = F.f13462d;
            Z.c.a aVar = new Z.c.a();
            aVar.f10141a = Z.a.f10135c;
            aVar.f10142b = new Z.d(V.c.f8411b, 1);
            Z.c cVarA = aVar.a();
            c cVar = new c();
            androidx.camera.core.impl.d dVar = androidx.camera.core.impl.o.f13778t;
            androidx.camera.core.impl.q qVar = cVar.f13499a;
            qVar.s(dVar, size);
            qVar.s(androidx.camera.core.impl.v.f13838C, 1);
            qVar.s(androidx.camera.core.impl.o.f13773o, 0);
            qVar.s(androidx.camera.core.impl.o.f13781w, cVarA);
            if (!Objects.equals(f10, f10)) {
                throw new UnsupportedOperationException("ImageAnalysis currently only supports SDR");
            }
            qVar.s(androidx.camera.core.impl.n.f13772n, f10);
            f13500a = new androidx.camera.core.impl.l(androidx.camera.core.impl.r.V(qVar));
        }
    }

    /* JADX INFO: compiled from: ImageAnalysis.java */
    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    public L(androidx.camera.core.impl.l lVar) {
        super(lVar);
        this.f13490r = new Object();
    }

    @Override // androidx.camera.core.UseCase
    public final androidx.camera.core.impl.u B(Config config) {
        this.f13496x.f13656b.c(config);
        Object[] objArr = {this.f13496x.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        I(Collections.unmodifiableList(arrayList));
        androidx.camera.core.impl.f.b bVarI = this.f13576i.i();
        bVarI.f13722f = config;
        return bVarI.a();
    }

    @Override // androidx.camera.core.UseCase
    public final androidx.camera.core.impl.u C(androidx.camera.core.impl.u uVar, androidx.camera.core.impl.u uVar2) {
        h0.a("ImageAnalysis", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + uVar + ", secondaryStreamSpec " + uVar2);
        androidx.camera.core.impl.l lVar = (androidx.camera.core.impl.l) this.f13575h;
        f();
        SessionConfig.b bVarK = K(lVar, uVar);
        this.f13496x = bVarK;
        Object[] objArr = {bVarK.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        I(Collections.unmodifiableList(arrayList));
        return uVar;
    }

    @Override // androidx.camera.core.UseCase
    public final void D() {
        Q.q.a();
        SessionConfig.c cVar = this.f13498z;
        if (cVar != null) {
            cVar.b();
            this.f13498z = null;
        }
        O.T t10 = this.f13497y;
        if (t10 != null) {
            t10.a();
            this.f13497y = null;
        }
        synchronized (this.f13490r) {
            O o10 = this.f13491s;
            o10.f13535u = false;
            o10.c();
            this.f13491s = null;
        }
    }

    @Override // androidx.camera.core.UseCase
    public final void E(Matrix matrix) {
        super.E(matrix);
        synchronized (this.f13490r) {
            try {
                O o10 = this.f13491s;
                if (o10 != null) {
                    o10.i(matrix);
                }
                this.f13495w = matrix;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.UseCase
    public final void G(Rect rect) {
        this.f13578k = rect;
        synchronized (this.f13490r) {
            try {
                O o10 = this.f13491s;
                if (o10 != null) {
                    o10.j(rect);
                }
                this.f13494v = rect;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00b8  */
    public final SessionConfig.b K(androidx.camera.core.impl.l lVar, androidx.camera.core.impl.u uVar) {
        r0 r0Var;
        final O o10;
        boolean z10;
        Q.q.a();
        Size sizeF = uVar.f();
        Executor executor = (Executor) lVar.e(S.p.f6717d, androidx.camera.core.impl.utils.executor.a.b());
        executor.getClass();
        int iIntValue = ((Integer) ((androidx.camera.core.impl.l) this.f13575h).e(androidx.camera.core.impl.l.f13751Q, 0)).intValue() == 1 ? ((Integer) ((androidx.camera.core.impl.l) this.f13575h).e(androidx.camera.core.impl.l.f13752R, 6)).intValue() : 4;
        androidx.camera.core.impl.d dVar = androidx.camera.core.impl.l.f13753S;
        r0 r0Var2 = null;
        if (((InterfaceC1416c0) lVar.e(dVar, null)) != null) {
            InterfaceC1416c0 interfaceC1416c0 = (InterfaceC1416c0) lVar.e(dVar, null);
            sizeF.getWidth();
            sizeF.getHeight();
            this.f13575h.m();
            r0Var = new r0(interfaceC1416c0.b());
        } else {
            r0Var = new r0(d0.a(sizeF.getWidth(), sizeF.getHeight(), this.f13575h.m(), iIntValue));
        }
        synchronized (this.f13490r) {
            M();
            o10 = this.f13491s;
        }
        if (d() != null) {
            CameraInternal cameraInternalD = d();
            if (!((Boolean) ((androidx.camera.core.impl.l) this.f13575h).e(androidx.camera.core.impl.l.f13756V, Boolean.FALSE)).booleanValue() || i(cameraInternalD, false) % 180 == 0) {
                z10 = false;
            } else {
                z10 = true;
            }
        } else {
            z10 = false;
        }
        int height = z10 ? sizeF.getHeight() : sizeF.getWidth();
        int width = z10 ? sizeF.getWidth() : sizeF.getHeight();
        int i10 = L() == 2 ? 1 : 35;
        boolean z11 = this.f13575h.m() == 35 && L() == 2;
        boolean z12 = this.f13575h.m() == 35 && L() == 3;
        boolean z13 = this.f13575h.m() == 35 && (!(d() == null || i(d(), false) == 0) || Boolean.TRUE.equals((Boolean) ((androidx.camera.core.impl.l) this.f13575h).e(androidx.camera.core.impl.l.f13755U, null)));
        if (z11 || (z13 && !z12)) {
            r0Var2 = new r0(d0.a(height, width, i10, r0Var.b()));
        }
        if (r0Var2 != null) {
            synchronized (o10.f13534t) {
                o10.f13522h = r0Var2;
            }
        }
        N();
        r0Var.e(o10, executor);
        SessionConfig.b bVarD = SessionConfig.b.d(lVar, uVar.f());
        if (uVar.d() != null) {
            bVarD.a(uVar.d());
        }
        O.T t10 = this.f13497y;
        if (t10 != null) {
            t10.a();
        }
        O.T t11 = new O.T(r0Var.getSurface(), sizeF, this.f13575h.m());
        this.f13497y = t11;
        R.g.d(t11.f5298e).c(new A3.d(22, r0Var, r0Var2), androidx.camera.core.impl.utils.executor.a.d());
        bVarD.f13662h = uVar.g();
        a(bVarD, uVar);
        bVarD.b(this.f13497y, uVar.b(), -1);
        SessionConfig.c cVar = this.f13498z;
        if (cVar != null) {
            cVar.b();
        }
        SessionConfig.c cVar2 = new SessionConfig.c(new SessionConfig.d() { // from class: androidx.camera.core.K
            @Override // androidx.camera.core.impl.SessionConfig.d
            public final void a(SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
                L.d dVar2 = L.f13489A;
                L l9 = this.f13487a;
                if (l9.d() == null) {
                    return;
                }
                Q.q.a();
                SessionConfig.c cVar3 = l9.f13498z;
                if (cVar3 != null) {
                    cVar3.b();
                    l9.f13498z = null;
                }
                O.T t12 = l9.f13497y;
                if (t12 != null) {
                    t12.a();
                    l9.f13497y = null;
                }
                o10.c();
                l9.f();
                androidx.camera.core.impl.l lVar2 = (androidx.camera.core.impl.l) l9.f13575h;
                androidx.camera.core.impl.u uVar2 = l9.f13576i;
                uVar2.getClass();
                SessionConfig.b bVarK = l9.K(lVar2, uVar2);
                l9.f13496x = bVarK;
                Object[] objArr = {bVarK.c()};
                ArrayList arrayList = new ArrayList(1);
                Object obj = objArr[0];
                Objects.requireNonNull(obj);
                arrayList.add(obj);
                l9.I(Collections.unmodifiableList(arrayList));
                l9.t();
            }
        });
        this.f13498z = cVar2;
        bVarD.f13660f = cVar2;
        return bVarD;
    }

    public final int L() {
        return ((Integer) ((androidx.camera.core.impl.l) this.f13575h).e(androidx.camera.core.impl.l.f13754T, 1)).intValue();
    }

    public final void M() {
        p155jc.h hVar;
        synchronized (this.f13490r) {
            try {
                androidx.camera.core.impl.l lVar = (androidx.camera.core.impl.l) this.f13575h;
                if (((Integer) lVar.e(androidx.camera.core.impl.l.f13751Q, 0)).intValue() == 1) {
                    this.f13491s = new P();
                } else {
                    this.f13491s = new Q((Executor) lVar.e(S.p.f6717d, androidx.camera.core.impl.utils.executor.a.b()));
                }
                this.f13491s.f13518d = L();
                this.f13491s.f13519e = ((Boolean) ((androidx.camera.core.impl.l) this.f13575h).e(androidx.camera.core.impl.l.f13756V, Boolean.FALSE)).booleanValue();
                CameraInternal cameraInternalD = d();
                Boolean bool = (Boolean) ((androidx.camera.core.impl.l) this.f13575h).e(androidx.camera.core.impl.l.f13755U, null);
                boolean zA = cameraInternalD != null ? cameraInternalD.p().B().a(OnePixelShiftQuirk.class) : false;
                O o10 = this.f13491s;
                if (bool != null) {
                    zA = bool.booleanValue();
                }
                o10.f13520f = zA;
                if (cameraInternalD != null) {
                    this.f13491s.f13516b = i(cameraInternalD, false);
                }
                Rect rect = this.f13494v;
                if (rect != null) {
                    this.f13491s.j(rect);
                }
                Matrix matrix = this.f13495w;
                if (matrix != null) {
                    this.f13491s.i(matrix);
                }
                Executor executor = this.f13492t;
                if (executor != null && (hVar = this.f13493u) != null) {
                    O o11 = this.f13491s;
                    synchronized (o11.f13534t) {
                        o11.f13515a = hVar;
                        o11.f13521g = executor;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void N() {
        synchronized (this.f13490r) {
            try {
                CameraInternal cameraInternalD = d();
                if (cameraInternalD != null) {
                    this.f13491s.f13516b = i(cameraInternalD, false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.UseCase
    public final androidx.camera.core.impl.v<?> g(boolean z10, UseCaseConfigFactory useCaseConfigFactory) {
        f13489A.getClass();
        androidx.camera.core.impl.l lVar = d.f13500a;
        Config configA = useCaseConfigFactory.a(lVar.D(), 1);
        if (z10) {
            configA = Config.I(configA, lVar);
        }
        if (configA == null) {
            return null;
        }
        return new androidx.camera.core.impl.l(androidx.camera.core.impl.r.V(c.e(configA).f13499a));
    }

    @Override // androidx.camera.core.UseCase
    public final androidx.camera.core.impl.v.b<?, ?, ?> n(Config config) {
        return c.e(config);
    }

    public final String toString() {
        return "ImageAnalysis:".concat(h());
    }

    @Override // androidx.camera.core.UseCase
    public final androidx.camera.core.impl.v<?> x(InterfaceC0969u interfaceC0969u, androidx.camera.core.impl.v.b<?, ?, ?> bVar) {
        synchronized (this.f13490r) {
        }
        return bVar.c();
    }

    @Override // androidx.camera.core.UseCase
    public final void y(int i10) {
        if (F(i10)) {
            N();
        }
    }
}
