package P;

import B.A0;
import B.C0024m;
import B.E0;
import B.H0;
import H.C0085l;
import H.W;
import O2.M0;
import O2.O0;
import android.graphics.Matrix;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import m0.AbstractC1394c;
import m0.InterfaceC1392a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final int f3369a;

    /* renamed from: b, reason: collision with root package name */
    public final Matrix f3370b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f3371c;

    /* renamed from: d, reason: collision with root package name */
    public final Rect f3372d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f3373e;

    /* renamed from: f, reason: collision with root package name */
    public final int f3374f;

    /* renamed from: g, reason: collision with root package name */
    public final C0085l f3375g;

    /* renamed from: h, reason: collision with root package name */
    public int f3376h;

    /* renamed from: i, reason: collision with root package name */
    public int f3377i;

    /* renamed from: k, reason: collision with root package name */
    public H0 f3378k;

    /* renamed from: l, reason: collision with root package name */
    public k f3379l;
    public boolean j = false;

    /* renamed from: m, reason: collision with root package name */
    public final HashSet f3380m = new HashSet();

    /* renamed from: n, reason: collision with root package name */
    public boolean f3381n = false;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f3382o = new ArrayList();

    public l(int i6, int i7, C0085l c0085l, Matrix matrix, boolean z3, Rect rect, int i8, int i9, boolean z4) {
        this.f3374f = i6;
        this.f3369a = i7;
        this.f3375g = c0085l;
        this.f3370b = matrix;
        this.f3371c = z3;
        this.f3372d = rect;
        this.f3377i = i8;
        this.f3376h = i9;
        this.f3373e = z4;
        this.f3379l = new k(c0085l.f1338a, i7);
    }

    public final void a() {
        AbstractC1394c.f("Edge is already closed.", !this.f3381n);
    }

    public final void b() {
        M0.a();
        this.f3379l.a();
        this.f3381n = true;
        this.f3382o.clear();
        this.f3380m.clear();
    }

    public final H0 c(boolean z3) {
        M0.a();
        a();
        C0085l c0085l = this.f3375g;
        H0 h0 = new H0(c0085l.f1338a, z3, c0085l.f1340c, new g(this, 0));
        try {
            E0 e02 = h0.j;
            k kVar = this.f3379l;
            Objects.requireNonNull(kVar);
            if (kVar.g(e02, new f(kVar, 0))) {
                K.i.d(kVar.f1260e).a(new h(e02, 0), O0.a());
            }
            this.f3378k = h0;
            e();
            return h0;
        } catch (W e5) {
            throw new AssertionError("Surface is somehow already closed", e5);
        } catch (RuntimeException e6) {
            h0.b();
            throw e6;
        }
    }

    public final void d() {
        boolean z3;
        M0.a();
        a();
        k kVar = this.f3379l;
        kVar.getClass();
        M0.a();
        if (kVar.f3367q == null) {
            synchronized (kVar.f1256a) {
                z3 = kVar.f1258c;
            }
            if (!z3) {
                return;
            }
        }
        this.j = false;
        this.f3379l.a();
        this.f3379l = new k(this.f3375g.f1338a, this.f3369a);
        Iterator it = this.f3380m.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    public final void e() {
        A.h hVar;
        J.c cVar;
        M0.a();
        C0024m c0024m = new C0024m(this.f3372d, this.f3377i, this.f3376h, this.f3371c, this.f3370b, this.f3373e);
        H0 h0 = this.f3378k;
        if (h0 != null) {
            synchronized (h0.f126a) {
                h0.f135k = c0024m;
                hVar = h0.f136l;
                cVar = h0.f137m;
            }
            if (hVar != null && cVar != null) {
                cVar.execute(new A0(hVar, c0024m, 1));
            }
        }
        Iterator it = this.f3382o.iterator();
        while (it.hasNext()) {
            ((InterfaceC1392a) it.next()).accept(c0024m);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SurfaceEdge{targets=");
        sb.append(this.f3374f);
        sb.append(", format=");
        sb.append(this.f3369a);
        sb.append(", resolution=");
        sb.append(this.f3375g.f1338a);
        sb.append(", cropRect=");
        sb.append(this.f3372d);
        sb.append(", rotationDegrees=");
        sb.append(this.f3377i);
        sb.append(", mirroring=");
        sb.append(this.f3373e);
        sb.append(", sensorToBufferTransform= ");
        Matrix matrix = this.f3370b;
        sb.append(matrix);
        sb.append(", rotationInTransform= ");
        sb.append(I.i.b(matrix));
        sb.append(", isMirrorInTransform= ");
        sb.append(I.i.e(matrix));
        sb.append(", isClosed=");
        sb.append(this.f3381n);
        sb.append('}');
        return sb.toString();
    }
}
