package F;

import E.C0577s;
import E.InterfaceC0565f;
import E.InterfaceC0570k;
import androidx.camera.camera2.pipe.CameraGraph;
import androidx.camera.camera2.pipe.compat.I;
import java.util.List;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DaggerCameraPipeComponent.java */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0622g f1872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dagger.internal.d<androidx.camera.camera2.pipe.b> f1873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.d<androidx.camera.camera2.pipe.g> f1874c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.d<H.t> f1875d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.a f1876e = new dagger.internal.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.a f1877f = new dagger.internal.a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.a f1878g = new dagger.internal.a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.d<H.z> f1879h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.d<androidx.camera.camera2.pipe.internal.h> f1880i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.d<G.v> f1881j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.d<androidx.camera.camera2.pipe.internal.k> f1882k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.d<List<androidx.camera.camera2.pipe.t.a>> f1883l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.d<androidx.camera.camera2.pipe.internal.q> f1884m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final dagger.internal.d<p316te.G> f1885n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final dagger.internal.d<androidx.camera.camera2.pipe.internal.d> f1886o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final dagger.internal.d<androidx.camera.camera2.pipe.internal.e> f1887p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final dagger.internal.d<H.s> f1888q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final dagger.internal.d<H.h> f1889r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final dagger.internal.d<H.b> f1890s;

    /* JADX INFO: compiled from: DaggerCameraPipeComponent.java */
    public static final class a<T> implements dagger.internal.d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final t f1891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final s f1892b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1893c;

        public a(t tVar, s sVar, int i10) {
            this.f1891a = tVar;
            this.f1892b = sVar;
            this.f1893c = i10;
        }

        @Override // Yc.a
        public final T get() {
            t tVar = this.f1891a;
            s sVar = this.f1892b;
            int i10 = this.f1893c;
            switch (i10) {
                case 0:
                    CameraGraph.a aVar = sVar.f1872a.f1843a;
                    dagger.internal.c.b(aVar);
                    androidx.camera.camera2.pipe.g gVar = sVar.f1874c.get();
                    H.o oVar = (H.o) sVar.f1876e.get();
                    H.l lVar = (H.l) sVar.f1876e.get();
                    H.y yVar = (H.y) sVar.f1877f.get();
                    H.z zVar = sVar.f1879h.get();
                    InterfaceC0570k interfaceC0570k = (InterfaceC0570k) sVar.f1878g.get();
                    androidx.camera.camera2.pipe.internal.k kVar = sVar.f1882k.get();
                    androidx.camera.camera2.pipe.internal.h hVar = sVar.f1880i.get();
                    I i11 = tVar.f1912r.get();
                    androidx.camera.camera2.pipe.e eVar = sVar.f1872a.f1844b;
                    dagger.internal.c.b(eVar);
                    return (T) new H.b(aVar, gVar, oVar, lVar, yVar, zVar, interfaceC0570k, kVar, hVar, i11, eVar, sVar.f1886o.get(), sVar.f1887p.get(), sVar.f1884m.get(), sVar.f1885n.get(), sVar.f1889r.get());
                case 1:
                    CameraGraph.a aVar2 = sVar.f1872a.f1843a;
                    dagger.internal.c.b(aVar2);
                    return (T) x.a(aVar2, sVar.f1873b.get());
                case 2:
                    InterfaceC0565f interfaceC0565f = tVar.f1917w.get();
                    CameraGraph.a aVar3 = sVar.f1872a.f1843a;
                    dagger.internal.c.b(aVar3);
                    return (T) v.a(interfaceC0565f, aVar3, tVar.f1919y.get());
                case 3:
                    G.y yVar2 = tVar.f1900f.get();
                    androidx.camera.camera2.pipe.e eVar2 = sVar.f1872a.f1844b;
                    dagger.internal.c.b(eVar2);
                    CameraGraph.a aVar4 = sVar.f1872a.f1843a;
                    dagger.internal.c.b(aVar4);
                    return (T) new H.p(yVar2, eVar2, aVar4, sVar.f1875d.get(), sVar.f1883l.get(), tVar.f1910p.get());
                case 4:
                    return (T) new H.t();
                case 5:
                    CameraGraph.a aVar5 = sVar.f1872a.f1843a;
                    dagger.internal.c.b(aVar5);
                    return (T) B.a(aVar5, sVar.f1875d.get(), sVar.f1882k.get());
                case 6:
                    return (T) A.a((H.y) sVar.f1877f.get(), sVar.f1880i.get(), sVar.f1874c.get(), sVar.f1881j.get());
                case 7:
                    androidx.camera.camera2.pipe.g gVar2 = sVar.f1874c.get();
                    CameraGraph.a aVar6 = sVar.f1872a.f1843a;
                    dagger.internal.c.b(aVar6);
                    G.y yVar3 = tVar.f1900f.get();
                    i iVar = tVar.f1895a;
                    androidx.camera.camera2.pipe.h.e eVar3 = iVar.f1845a;
                    dagger.internal.c.b(eVar3);
                    androidx.camera.camera2.pipe.media.n imageReaderImageSources = new androidx.camera.camera2.pipe.media.k(yVar3, eVar3);
                    androidx.camera.camera2.pipe.h.e cameraPipeConfig = iVar.f1845a;
                    dagger.internal.c.b(cameraPipeConfig);
                    l.f1848a.getClass();
                    Intrinsics.checkNotNullParameter(imageReaderImageSources, "imageReaderImageSources");
                    Intrinsics.checkNotNullParameter(cameraPipeConfig, "cameraPipeConfig");
                    androidx.camera.camera2.pipe.media.n nVar = cameraPipeConfig.f13149f;
                    if (nVar != null) {
                        imageReaderImageSources = nVar;
                    }
                    return (T) new H.y(gVar2, aVar6, imageReaderImageSources, sVar.f1878g);
                case 8:
                    androidx.camera.camera2.pipe.e eVar4 = sVar.f1872a.f1844b;
                    dagger.internal.c.b(eVar4);
                    CameraGraph.a aVar7 = sVar.f1872a.f1843a;
                    dagger.internal.c.b(aVar7);
                    return (T) w.a(eVar4, aVar7, sVar.f1873b.get(), tVar.f1919y.get(), (H.p) sVar.f1876e.get(), (androidx.camera.camera2.pipe.v) sVar.f1877f.get(), sVar.f1879h.get());
                case 9:
                    H.y streamGraphImpl = (H.y) sVar.f1877f.get();
                    dagger.internal.a cameraController = sVar.f1878g;
                    C0577s cameraSurfaceManager = tVar.f1920z.get();
                    y.f1936a.getClass();
                    Intrinsics.checkNotNullParameter(streamGraphImpl, "streamGraphImpl");
                    Intrinsics.checkNotNullParameter(cameraController, "cameraController");
                    Intrinsics.checkNotNullParameter(cameraSurfaceManager, "cameraSurfaceManager");
                    return (T) new H.z(streamGraphImpl, cameraController, cameraSurfaceManager, streamGraphImpl.f2693g);
                case 10:
                    return (T) new androidx.camera.camera2.pipe.internal.h();
                case 11:
                    return (T) C.a();
                case 12:
                    return (T) new androidx.camera.camera2.pipe.internal.d(sVar.f1884m.get(), (H.o) sVar.f1876e.get(), sVar.f1885n.get());
                case 13:
                    return (T) new androidx.camera.camera2.pipe.internal.q();
                case 14:
                    return (T) z.a(tVar.f1900f.get(), tVar.f1898d.get());
                case 15:
                    return (T) new androidx.camera.camera2.pipe.internal.e(sVar.f1884m.get(), (H.o) sVar.f1876e.get(), sVar.f1885n.get());
                case 16:
                    return (T) new H.h((H.o) sVar.f1876e.get(), sVar.f1874c.get(), sVar.f1888q.get(), sVar.f1875d.get());
                case 17:
                    return (T) new H.s();
                default:
                    throw new AssertionError(i10);
            }
        }
    }

    public s(t tVar, C0622g c0622g) {
        this.f1872a = c0622g;
        this.f1873b = dagger.internal.b.a(new a(tVar, this, 2));
        this.f1874c = dagger.internal.b.a(new a(tVar, this, 1));
        this.f1875d = dagger.internal.b.a(new a(tVar, this, 4));
        this.f1879h = dagger.internal.b.a(new a(tVar, this, 9));
        dagger.internal.a.a(this.f1878g, dagger.internal.b.a(new a(tVar, this, 8)));
        dagger.internal.a.a(this.f1877f, dagger.internal.b.a(new a(tVar, this, 7)));
        this.f1880i = dagger.internal.b.a(new a(tVar, this, 10));
        this.f1881j = dagger.internal.b.a(new a(tVar, this, 11));
        this.f1882k = dagger.internal.b.a(new a(tVar, this, 6));
        this.f1883l = dagger.internal.b.a(new a(tVar, this, 5));
        dagger.internal.a.a(this.f1876e, dagger.internal.b.a(new a(tVar, this, 3)));
        this.f1884m = dagger.internal.b.a(new a(tVar, this, 13));
        this.f1885n = dagger.internal.b.a(new a(tVar, this, 14));
        this.f1886o = dagger.internal.b.a(new a(tVar, this, 12));
        this.f1887p = dagger.internal.b.a(new a(tVar, this, 15));
        this.f1888q = dagger.internal.b.a(new a(tVar, this, 17));
        this.f1889r = dagger.internal.b.a(new a(tVar, this, 16));
        this.f1890s = dagger.internal.b.a(new a(tVar, this, 0));
    }
}
