package F;

import E.C0577s;
import E.S;
import E.T;
import android.hardware.camera2.CameraManager;
import androidx.camera.camera2.pipe.CameraGraph;
import androidx.camera.camera2.pipe.compat.B1;
import androidx.camera.camera2.pipe.compat.C1377i0;
import androidx.camera.camera2.pipe.compat.C1382l;
import androidx.camera.camera2.pipe.compat.C1390p;
import androidx.camera.camera2.pipe.compat.C1392q;
import androidx.camera.camera2.pipe.compat.C1397t;
import androidx.camera.camera2.pipe.compat.C1410z0;
import androidx.camera.camera2.pipe.compat.Q;
import androidx.camera.camera2.pipe.compat.R0;
import androidx.camera.camera2.pipe.compat.h1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DaggerCameraPipeComponent.java */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0617b f1857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f1858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.d<p316te.G> f1859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.d<androidx.camera.camera2.pipe.internal.g> f1860d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f1861e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f1862f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f1863g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f1864h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f1865i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.d<R0> f1866j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.d<Q> f1867k;

    /* JADX INFO: compiled from: DaggerCameraPipeComponent.java */
    public static final class a<T> implements dagger.internal.d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final t f1868a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final q f1869b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1870c;

        public a(t tVar, q qVar, int i10) {
            this.f1868a = tVar;
            this.f1869b = qVar;
            this.f1870c = i10;
        }

        @Override // Yc.a
        public final T get() {
            t tVar = this.f1868a;
            q qVar = this.f1869b;
            int i10 = this.f1870c;
            switch (i10) {
                case 0:
                    p316te.G g10 = qVar.f1859c.get();
                    G.y yVar = tVar.f1900f.get();
                    S s10 = tVar.f1909o.get();
                    C0617b c0617b = qVar.f1857a;
                    CameraGraph.a aVar = c0617b.f1830c;
                    dagger.internal.c.b(aVar);
                    H.l lVar = c0617b.f1831d;
                    dagger.internal.c.b(lVar);
                    T t10 = c0617b.f1833f;
                    dagger.internal.c.b(t10);
                    androidx.camera.camera2.pipe.internal.g gVar = qVar.f1860d.get();
                    R0 r10 = qVar.f1866j.get();
                    t tVar2 = qVar.f1858b;
                    G.y yVar2 = tVar2.f1900f.get();
                    CameraGraph.a aVar2 = c0617b.f1830c;
                    dagger.internal.c.b(aVar2);
                    androidx.camera.camera2.pipe.v vVar = c0617b.f1832e;
                    Intrinsics.d(vVar, "null cannot be cast to non-null type androidx.camera.camera2.pipe.graph.StreamGraphImpl");
                    B1 b10 = new B1(yVar2, aVar2, (H.y) vVar, tVar2.f1910p.get(), tVar2.f1909o.get());
                    h1 h1Var = tVar.f1915u.get();
                    C0577s c0577s = tVar.f1920z.get();
                    C1410z0 c1410z0 = tVar.f1910p.get();
                    G.w wVar = tVar.f1907m.get();
                    androidx.camera.camera2.pipe.e eVar = c0617b.f1829b;
                    dagger.internal.c.b(eVar);
                    Q.d dVar = c0617b.f1834g;
                    dagger.internal.c.b(dVar);
                    return (T) new Q(g10, yVar, s10, aVar, lVar, t10, gVar, r10, b10, h1Var, c0577s, c1410z0, wVar, eVar, dVar, C0618c.a(c0617b), tVar.f1894A.get());
                case 1:
                    return (T) C0621f.a(tVar.f1900f.get(), tVar.f1898d.get());
                case 2:
                    dagger.internal.d<CameraManager> dVar2 = tVar.f1901g;
                    G.y yVar3 = tVar.f1900f.get();
                    CameraGraph.a aVar3 = qVar.f1857a.f1830c;
                    dagger.internal.c.b(aVar3);
                    return (T) C0620e.a(dVar2, yVar3, aVar3, tVar.f1898d.get());
                case 3:
                    a aVar4 = qVar.f1861e;
                    a aVar5 = qVar.f1862f;
                    a aVar6 = qVar.f1863g;
                    a aVar7 = qVar.f1864h;
                    a aVar8 = qVar.f1865i;
                    CameraGraph.a aVar9 = qVar.f1857a.f1830c;
                    dagger.internal.c.b(aVar9);
                    return (T) C1377i0.a(aVar4, aVar5, aVar6, aVar7, aVar8, aVar9);
                case 4:
                    G.y yVar4 = tVar.f1900f.get();
                    H.y yVarA = C0618c.a(qVar.f1857a);
                    CameraGraph.a aVar10 = qVar.f1857a.f1830c;
                    dagger.internal.c.b(aVar10);
                    return (T) new C1392q(yVar4, yVarA, aVar10);
                case 5:
                    return (T) new C1390p(C0618c.a(qVar.f1857a), tVar.f1900f.get());
                case 6:
                    G.y yVar5 = tVar.f1900f.get();
                    H.y yVarA2 = C0618c.a(qVar.f1857a);
                    CameraGraph.a aVar11 = qVar.f1857a.f1830c;
                    dagger.internal.c.b(aVar11);
                    return (T) new androidx.camera.camera2.pipe.compat.r(yVar5, yVarA2, aVar11);
                case 7:
                    G.y yVar6 = tVar.f1900f.get();
                    CameraGraph.a aVar12 = qVar.f1857a.f1830c;
                    dagger.internal.c.b(aVar12);
                    return (T) new C1397t(yVar6, aVar12, C0618c.a(qVar.f1857a));
                case 8:
                    G.y yVar7 = tVar.f1900f.get();
                    CameraGraph.a aVar13 = qVar.f1857a.f1830c;
                    dagger.internal.c.b(aVar13);
                    return (T) new C1382l(yVar7, aVar13, C0618c.a(qVar.f1857a), tVar.f1908n.get(), tVar.f1909o.get());
                default:
                    throw new AssertionError(i10);
            }
        }
    }

    public q(t tVar, C0617b c0617b) {
        this.f1858b = tVar;
        this.f1857a = c0617b;
        this.f1859c = dagger.internal.b.a(new a(tVar, this, 1));
        this.f1860d = dagger.internal.b.a(new a(tVar, this, 2));
        this.f1861e = new a(tVar, this, 4);
        this.f1862f = new a(tVar, this, 5);
        this.f1863g = new a(tVar, this, 6);
        this.f1864h = new a(tVar, this, 7);
        this.f1865i = new a(tVar, this, 8);
        this.f1866j = dagger.internal.b.a(new a(tVar, this, 3));
        this.f1867k = dagger.internal.b.a(new a(tVar, this, 0));
    }
}
