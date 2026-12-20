package W;

import O.K;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.C1425l;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.y0;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: SurfaceEdge.java */
/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Matrix f8681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f8682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f8683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f8684e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f8685f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.camera.core.impl.u f8686g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8687h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8688i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public y0 f8690k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public a f8691l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f8689j = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final HashSet f8692m = new HashSet();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f8693n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList f8694o = new ArrayList();

    /* JADX INFO: compiled from: SurfaceEdge.java */
    public static class a extends K {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final h0.b.d f8695o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public h0.b.a<Surface> f8696p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public K f8697q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public t f8698r;

        public a(Size size, int i10) {
            super(size, i10);
            this.f8695o = p111h0.b.a(new B.r(this, 8));
        }

        @Override // O.K
        public final void a() {
            super.a();
            Q.q.c(new C6.h(this, 8));
        }

        @Override // O.K
        public final ListenableFuture<Surface> f() {
            return this.f8695o;
        }

        public final boolean g(K k10, Runnable runnable) {
            boolean z10;
            Q.q.a();
            k10.getClass();
            K k11 = this.f8697q;
            if (k11 == k10) {
                return false;
            }
            D0.f.g("A different provider has been set. To change the provider, call SurfaceEdge#invalidate before calling SurfaceEdge#setProvider", k11 == null);
            Size size = this.f5301h;
            Size size2 = k10.f5301h;
            D0.f.a("The provider's size(" + size + ") must match the parent(" + size2 + ")", size.equals(size2));
            int i10 = k10.f5302i;
            int i11 = this.f5302i;
            D0.f.a("The provider's format(" + i11 + ") must match the parent(" + i10 + ")", i11 == i10);
            synchronized (this.f5294a) {
                z10 = this.f5296c;
            }
            D0.f.g("The parent is closed. Call SurfaceEdge#invalidate() before setting a new provider.", !z10);
            this.f8697q = k10;
            R.g.e(true, k10.c(), R.g.f6424a, this.f8696p, androidx.camera.core.impl.utils.executor.a.a());
            k10.d();
            R.g.d(this.f5298e).c(new F6.m(k10, 13), androidx.camera.core.impl.utils.executor.a.a());
            R.g.d(k10.f5300g).c(runnable, androidx.camera.core.impl.utils.executor.a.d());
            return true;
        }
    }

    public s(int i10, int i11, androidx.camera.core.impl.u uVar, Matrix matrix, boolean z10, Rect rect, int i12, int i13, boolean z11) {
        this.f8685f = i10;
        this.f8680a = i11;
        this.f8686g = uVar;
        this.f8681b = matrix;
        this.f8682c = z10;
        this.f8683d = rect;
        this.f8688i = i12;
        this.f8687h = i13;
        this.f8684e = z11;
        this.f8691l = new a(uVar.f(), i11);
    }

    public final void a(Runnable runnable) {
        Q.q.a();
        b();
        this.f8692m.add(runnable);
    }

    public final void b() {
        D0.f.g("Edge is already closed.", !this.f8693n);
    }

    public final void c() {
        Q.q.a();
        this.f8691l.a();
        this.f8693n = true;
        this.f8694o.clear();
        this.f8692m.clear();
    }

    public final y0 d(CameraInternal cameraInternal, boolean z10) {
        Q.q.a();
        b();
        androidx.camera.core.impl.u uVar = this.f8686g;
        y0 y0Var = new y0(uVar.f(), cameraInternal, z10, uVar.b(), uVar.g(), uVar.c(), new q(this, 0));
        try {
            y0.b bVar = y0Var.f13988k;
            a aVar = this.f8691l;
            Objects.requireNonNull(aVar);
            if (aVar.g(bVar, new o(aVar, 0))) {
                R.g.d(aVar.f5298e).c(new F6.m(bVar, 12), androidx.camera.core.impl.utils.executor.a.a());
            }
            this.f8690k = y0Var;
            f();
            return y0Var;
        } catch (K.a e10) {
            throw new AssertionError("Surface is somehow already closed", e10);
        } catch (RuntimeException e11) {
            y0Var.b();
            throw e11;
        }
    }

    public final void e() {
        boolean z10;
        Q.q.a();
        b();
        a aVar = this.f8691l;
        aVar.getClass();
        Q.q.a();
        if (aVar.f8697q == null) {
            synchronized (aVar.f5294a) {
                z10 = aVar.f5296c;
            }
            if (!z10) {
                return;
            }
        }
        this.f8689j = false;
        this.f8691l.a();
        this.f8691l = new a(this.f8686g.f(), this.f8680a);
        Iterator it = this.f8692m.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    public final void f() {
        D.e eVar;
        androidx.camera.core.impl.utils.executor.c cVar;
        Q.q.a();
        C1425l c1425l = new C1425l(this.f8683d, this.f8688i, this.f8687h, this.f8682c, this.f8681b, this.f8684e);
        y0 y0Var = this.f8690k;
        if (y0Var != null) {
            synchronized (y0Var.f13978a) {
                y0Var.f13989l = c1425l;
                eVar = y0Var.f13990m;
                cVar = y0Var.f13991n;
            }
            if (eVar != null && cVar != null) {
                cVar.execute(new A3.c(22, eVar, c1425l));
            }
        }
        Iterator it = this.f8694o.iterator();
        while (it.hasNext()) {
            ((D0.a) it.next()).accept(c1425l);
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SurfaceEdge{targets=");
        sb2.append(this.f8685f);
        sb2.append(", format=");
        sb2.append(this.f8680a);
        sb2.append(", resolution=");
        sb2.append(this.f8686g.f());
        sb2.append(", cropRect=");
        sb2.append(this.f8683d);
        sb2.append(", rotationDegrees=");
        sb2.append(this.f8688i);
        sb2.append(", mirroring=");
        sb2.append(this.f8684e);
        sb2.append(", sensorToBufferTransform= ");
        Matrix matrix = this.f8681b;
        sb2.append(matrix);
        sb2.append(", rotationInTransform= ");
        sb2.append(Q.r.b(matrix));
        sb2.append(", isMirrorInTransform= ");
        sb2.append(Q.r.f(matrix));
        sb2.append(", isClosed=");
        return p183l7.i.j(sb2, this.f8693n, '}');
    }
}
