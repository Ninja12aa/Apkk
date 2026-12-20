package androidx.camera.core;

import O.InterfaceC0969u;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: Preview.java */
/* JADX INFO: loaded from: classes.dex */
public final class l0 extends UseCase {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public c f13880r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public androidx.camera.core.impl.utils.executor.c f13881s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public SessionConfig.b f13882t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public O.K f13883u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public W.s f13884v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public y0 f13885w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public W.v f13886x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public SessionConfig.c f13887y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final b f13879z = new b();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final androidx.camera.core.impl.utils.executor.c f13878A = androidx.camera.core.impl.utils.executor.a.d();

    /* JADX INFO: compiled from: Preview.java */
    public static final class a implements androidx.camera.core.impl.v.b<l0, androidx.camera.core.impl.s, a>, androidx.camera.core.impl.o.a<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.camera.core.impl.q f13888a;

        public a() {
            this(androidx.camera.core.impl.q.W());
        }

        private a(androidx.camera.core.impl.q qVar) {
            this.f13888a = qVar;
            androidx.camera.core.impl.d dVar = S.o.f6716c;
            Class cls = (Class) qVar.e(dVar, null);
            if (cls != null && !cls.equals(l0.class)) {
                throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
            }
            qVar.s(androidx.camera.core.impl.v.f13845J, UseCaseConfigFactory.CaptureType.PREVIEW);
            qVar.s(dVar, l0.class);
            androidx.camera.core.impl.d dVar2 = S.o.f6715b;
            if (qVar.e(dVar2, null) == null) {
                qVar.s(dVar2, l0.class.getCanonicalName() + "-" + UUID.randomUUID());
            }
            androidx.camera.core.impl.d dVar3 = androidx.camera.core.impl.o.f13776r;
            if (((Integer) qVar.e(dVar3, -1)).intValue() == -1) {
                qVar.s(dVar3, 2);
            }
        }

        public static a e(Config config) {
            return new a(androidx.camera.core.impl.q.X(config));
        }

        @Override // androidx.camera.core.impl.o.a
        @Deprecated
        public final a a(Size size) {
            this.f13888a.s(androidx.camera.core.impl.o.f13777s, size);
            return this;
        }

        @Override // androidx.camera.core.G
        public final androidx.camera.core.impl.p b() {
            return this.f13888a;
        }

        @Override // androidx.camera.core.impl.v.b
        public final androidx.camera.core.impl.v c() {
            return new androidx.camera.core.impl.s(androidx.camera.core.impl.r.V(this.f13888a));
        }

        @Override // androidx.camera.core.impl.o.a
        public final a d(int i10) {
            androidx.camera.core.impl.d dVar = androidx.camera.core.impl.o.f13774p;
            Integer numValueOf = Integer.valueOf(i10);
            androidx.camera.core.impl.q qVar = this.f13888a;
            qVar.s(dVar, numValueOf);
            qVar.s(androidx.camera.core.impl.o.f13775q, Integer.valueOf(i10));
            return this;
        }
    }

    /* JADX INFO: compiled from: Preview.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final androidx.camera.core.impl.s f13889a;

        static {
            Z.c.a aVar = new Z.c.a();
            aVar.f10141a = Z.a.f10135c;
            aVar.f10142b = Z.d.f10144c;
            Z.c cVarA = aVar.a();
            F f10 = F.f13461c;
            a aVar2 = new a();
            androidx.camera.core.impl.d dVar = androidx.camera.core.impl.v.f13838C;
            androidx.camera.core.impl.q qVar = aVar2.f13888a;
            qVar.s(dVar, 2);
            qVar.s(androidx.camera.core.impl.o.f13773o, 0);
            qVar.s(androidx.camera.core.impl.o.f13781w, cVarA);
            qVar.s(androidx.camera.core.impl.v.f13844I, Boolean.TRUE);
            qVar.s(androidx.camera.core.impl.n.f13772n, f10);
            f13889a = new androidx.camera.core.impl.s(androidx.camera.core.impl.r.V(qVar));
        }
    }

    /* JADX INFO: compiled from: Preview.java */
    public interface c {
        void e(y0 y0Var);
    }

    public l0(androidx.camera.core.impl.s sVar) {
        super(sVar);
        this.f13881s = f13878A;
    }

    @Override // androidx.camera.core.UseCase
    public final androidx.camera.core.impl.u B(Config config) {
        this.f13882t.f13656b.c(config);
        Object[] objArr = {this.f13882t.c()};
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
        h0.a("Preview", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + uVar + ", secondaryStreamSpec " + uVar2);
        M((androidx.camera.core.impl.s) this.f13575h, uVar);
        return uVar;
    }

    @Override // androidx.camera.core.UseCase
    public final void D() {
        K();
    }

    @Override // androidx.camera.core.UseCase
    public final void G(Rect rect) {
        this.f13578k = rect;
        CameraInternal cameraInternalD = d();
        W.s sVar = this.f13884v;
        if (cameraInternalD == null || sVar == null) {
            return;
        }
        Q.q.c(new W.p(sVar, i(cameraInternalD, q(cameraInternalD)), ((androidx.camera.core.impl.o) this.f13575h).U()));
    }

    public final void K() {
        SessionConfig.c cVar = this.f13887y;
        if (cVar != null) {
            cVar.b();
            this.f13887y = null;
        }
        O.K k10 = this.f13883u;
        if (k10 != null) {
            k10.a();
            this.f13883u = null;
        }
        W.v vVar = this.f13886x;
        if (vVar != null) {
            vVar.b();
            this.f13886x = null;
        }
        W.s sVar = this.f13884v;
        if (sVar != null) {
            sVar.c();
            this.f13884v = null;
        }
        y0 y0Var = this.f13885w;
        if (y0Var != null) {
            synchronized (y0Var.f13978a) {
                y0Var.f13990m = null;
                y0Var.f13991n = null;
            }
        }
        this.f13885w = null;
    }

    public final void L(c cVar) {
        Q.q.a();
        this.f13880r = cVar;
        this.f13881s = f13878A;
        if (c() != null) {
            M((androidx.camera.core.impl.s) this.f13575h, this.f13576i);
            t();
        }
        s();
    }

    public final void M(androidx.camera.core.impl.s sVar, androidx.camera.core.impl.u uVar) {
        Rect rect;
        Q.q.a();
        CameraInternal cameraInternalD = d();
        Objects.requireNonNull(cameraInternalD);
        K();
        D0.f.g(null, this.f13884v == null);
        Matrix matrix = this.f13579l;
        boolean zN = cameraInternalD.n();
        Size sizeF = uVar.f();
        Rect rect2 = this.f13578k;
        if (rect2 != null) {
            rect = rect2;
        } else {
            rect = sizeF != null ? new Rect(0, 0, sizeF.getWidth(), sizeF.getHeight()) : null;
        }
        Objects.requireNonNull(rect);
        W.s sVar2 = new W.s(1, 34, uVar, matrix, zN, rect, i(cameraInternalD, q(cameraInternalD)), ((androidx.camera.core.impl.o) this.f13575h).U(), cameraInternalD.n() && q(cameraInternalD));
        this.f13884v = sVar2;
        AbstractC1428o abstractC1428o = this.f13582o;
        if (abstractC1428o != null) {
            this.f13886x = new W.v(cameraInternalD, new W.w(abstractC1428o), "Preview");
            this.f13884v.a(new F.E(this, 11));
            W.s sVar3 = this.f13884v;
            int i10 = sVar3.f8685f;
            int i11 = sVar3.f8688i;
            Rect rect3 = sVar3.f8683d;
            Y.b bVar = new Y.b(UUID.randomUUID(), i10, sVar3.f8680a, rect3, Q.r.h(Q.r.g(rect3), i11), sVar3.f8688i, sVar3.f8684e, false);
            W.s sVar4 = this.f13886x.c(new W.c(this.f13884v, Collections.singletonList(bVar))).get(bVar);
            Objects.requireNonNull(sVar4);
            sVar4.a(new A3.c(21, this, cameraInternalD));
            this.f13885w = sVar4.d(cameraInternalD, true);
            W.s sVar5 = this.f13884v;
            sVar5.getClass();
            Q.q.a();
            sVar5.b();
            D0.f.g("Consumer can only be linked once.", !sVar5.f8689j);
            sVar5.f8689j = true;
            this.f13883u = sVar5.f8691l;
        } else {
            sVar2.a(new F.E(this, 11));
            y0 y0VarD = this.f13884v.d(cameraInternalD, true);
            this.f13885w = y0VarD;
            this.f13883u = y0VarD.f13988k;
        }
        if (this.f13880r != null) {
            CameraInternal cameraInternalD2 = d();
            W.s sVar6 = this.f13884v;
            if (cameraInternalD2 != null && sVar6 != null) {
                Q.q.c(new W.p(sVar6, i(cameraInternalD2, q(cameraInternalD2)), ((androidx.camera.core.impl.o) this.f13575h).U()));
            }
            c cVar = this.f13880r;
            cVar.getClass();
            y0 y0Var = this.f13885w;
            y0Var.getClass();
            this.f13881s.execute(new A3.d(24, cVar, y0Var));
        }
        SessionConfig.b bVarD = SessionConfig.b.d(sVar, uVar.f());
        bVarD.f13662h = uVar.g();
        a(bVarD, uVar);
        int iN = sVar.N();
        if (iN != 0) {
            androidx.camera.core.impl.i.a aVar = bVarD.f13656b;
            aVar.getClass();
            if (iN != 0) {
                aVar.f13743b.s(androidx.camera.core.impl.v.f13846K, Integer.valueOf(iN));
            }
        }
        if (uVar.d() != null) {
            bVarD.a(uVar.d());
        }
        if (this.f13880r != null) {
            bVarD.b(this.f13883u, uVar.b(), ((androidx.camera.core.impl.o) this.f13575h).n());
        }
        SessionConfig.c cVar2 = this.f13887y;
        if (cVar2 != null) {
            cVar2.b();
        }
        SessionConfig.c cVar3 = new SessionConfig.c(new T(this, 1));
        this.f13887y = cVar3;
        bVarD.f13660f = cVar3;
        this.f13882t = bVarD;
        Object[] objArr = {bVarD.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        I(Collections.unmodifiableList(arrayList));
    }

    @Override // androidx.camera.core.UseCase
    public final androidx.camera.core.impl.v<?> g(boolean z10, UseCaseConfigFactory useCaseConfigFactory) {
        f13879z.getClass();
        androidx.camera.core.impl.s sVar = b.f13889a;
        Config configA = useCaseConfigFactory.a(sVar.D(), 1);
        if (z10) {
            configA = Config.I(configA, sVar);
        }
        if (configA == null) {
            return null;
        }
        return new androidx.camera.core.impl.s(androidx.camera.core.impl.r.V(a.e(configA).f13888a));
    }

    @Override // androidx.camera.core.UseCase
    public final Set<Integer> l() {
        HashSet hashSet = new HashSet();
        hashSet.add(1);
        return hashSet;
    }

    @Override // androidx.camera.core.UseCase
    public final androidx.camera.core.impl.v.b<?, ?, ?> n(Config config) {
        return a.e(config);
    }

    public final String toString() {
        return "Preview:".concat(h());
    }

    @Override // androidx.camera.core.UseCase
    public final androidx.camera.core.impl.v<?> x(InterfaceC0969u interfaceC0969u, androidx.camera.core.impl.v.b<?, ?, ?> bVar) {
        bVar.b().s(androidx.camera.core.impl.n.f13770l, 34);
        return bVar.c();
    }
}
