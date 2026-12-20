package F;

import E.C0577s;
import E.InterfaceC0565f;
import E.InterfaceC0569j;
import E.S;
import android.app.admin.DevicePolicyManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.hardware.camera2.CameraManager;
import androidx.camera.camera2.pipe.compat.C1380k;
import androidx.camera.camera2.pipe.compat.C1389o0;
import androidx.camera.camera2.pipe.compat.C1393q0;
import androidx.camera.camera2.pipe.compat.C1402v0;
import androidx.camera.camera2.pipe.compat.C1406x0;
import androidx.camera.camera2.pipe.compat.C1410z0;
import androidx.camera.camera2.pipe.compat.I;
import androidx.camera.camera2.pipe.compat.K;
import androidx.camera.camera2.pipe.compat.M;
import androidx.camera.camera2.pipe.compat.N0;
import androidx.camera.camera2.pipe.compat.X0;
import androidx.camera.camera2.pipe.compat.Y;
import androidx.camera.camera2.pipe.compat.Y0;
import androidx.camera.camera2.pipe.compat.h1;
import androidx.camera.camera2.pipe.compat.u1;
import androidx.camera.camera2.pipe.internal.CameraPipeLifetime;
import com.huawei.hms.api.ConnectionResult;
import io.flutter.Build;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.InterfaceC3301r0;
import p316te.J;

/* JADX INFO: compiled from: DaggerCameraPipeComponent.java */
/* JADX INFO: loaded from: classes.dex */
public final class t implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f1895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F f1896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f1897c = this;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.d<InterfaceC3301r0> f1898d = Dc.a.i(this, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.d<CameraPipeLifetime> f1899e = Dc.a.i(this, 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.d<G.y> f1900f = Dc.a.i(this, 5);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.d<CameraManager> f1901g = dagger.internal.f.a(new a(this, 7));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.d<PackageManager> f1902h = Dc.a.i(this, 8);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.d<C1402v0> f1903i = Dc.a.i(this, 9);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.d<p016b0.e> f1904j = Dc.a.i(this, 10);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.d<C1389o0> f1905k = Dc.a.i(this, 6);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.d<G.n> f1906l = Dc.a.i(this, 12);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.d<G.w> f1907m = Dc.a.i(this, 13);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final dagger.internal.d<C1406x0> f1908n = Dc.a.i(this, 11);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final dagger.internal.d<S> f1909o = Dc.a.i(this, 17);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final dagger.internal.d<C1410z0> f1910p = Dc.a.i(this, 16);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final dagger.internal.d<Y0> f1911q = dagger.internal.f.a(new a(this, 18));

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final dagger.internal.d<I> f1912r = Dc.a.i(this, 19);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final dagger.internal.d<u1> f1913s = Dc.a.i(this, 15);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final dagger.internal.d<C1393q0> f1914t = Dc.a.i(this, 20);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final dagger.internal.d<h1> f1915u = Dc.a.i(this, 14);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final a f1916v = new a(this, 4);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final dagger.internal.d<InterfaceC0565f> f1917w = Dc.a.i(this, 3);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final dagger.internal.d<androidx.camera.camera2.pipe.internal.b> f1918x = Dc.a.i(this, 2);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final dagger.internal.d<InterfaceC0569j> f1919y = Dc.a.i(this, 21);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final dagger.internal.d<C0577s> f1920z = Dc.a.i(this, 22);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final dagger.internal.d<X0> f1894A = Dc.a.i(this, 23);

    /* JADX INFO: compiled from: DaggerCameraPipeComponent.java */
    public static final class a<T> implements dagger.internal.d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final t f1921a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1922b;

        public a(t tVar, int i10) {
            this.f1921a = tVar;
            this.f1922b = i10;
        }

        @Override // Yc.a
        public final T get() {
            t tVar = this.f1921a;
            int i10 = this.f1922b;
            switch (i10) {
                case 0:
                    return (T) new CameraPipeLifetime(tVar.f1898d.get());
                case 1:
                    l.f1848a.getClass();
                    return (T) J.a();
                case 2:
                    return (T) new androidx.camera.camera2.pipe.internal.b(tVar.f1917w.get());
                case 3:
                    androidx.camera.camera2.pipe.h.e eVar = tVar.f1895a.f1845a;
                    dagger.internal.c.b(eVar);
                    return (T) m.a(eVar, tVar.f1916v, tVar.a(), tVar.f1900f.get(), tVar.f1899e.get());
                case 4:
                    return (T) new K(tVar.f1900f.get(), tVar.f1905k.get(), tVar.f1908n.get(), tVar.f1915u.get(), new p(tVar), tVar.a());
                case 5:
                    return (T) G.a(tVar.f1896b, tVar.f1899e.get(), tVar.f1898d.get());
                case 6:
                    return (T) new C1389o0(tVar.f1901g, tVar.f1900f.get(), tVar.a(), tVar.f1902h.get(), tVar.f1903i.get(), tVar.f1904j, tVar.f1899e.get(), tVar.f1898d.get());
                case 7:
                    Context cameraPipeContext = tVar.a();
                    l.f1848a.getClass();
                    Intrinsics.checkNotNullParameter(cameraPipeContext, "cameraPipeContext");
                    Object systemService = cameraPipeContext.getSystemService("camera");
                    Intrinsics.d(systemService, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
                    return (T) ((CameraManager) systemService);
                case 8:
                    Context cameraPipeContext2 = tVar.a();
                    l.f1848a.getClass();
                    Intrinsics.checkNotNullParameter(cameraPipeContext2, "cameraPipeContext");
                    T t10 = (T) cameraPipeContext2.getPackageManager();
                    Intrinsics.checkNotNullExpressionValue(t10, "getPackageManager(...)");
                    dagger.internal.c.b(t10);
                    return t10;
                case 9:
                    return (T) new C1402v0();
                case 10:
                    Context cameraPipeContext3 = tVar.a();
                    l.f1848a.getClass();
                    Intrinsics.checkNotNullParameter(cameraPipeContext3, "cameraPipeContext");
                    return (T) new p016b0.e(cameraPipeContext3);
                case 11:
                    Context contextA = tVar.a();
                    G.y yVar = tVar.f1900f.get();
                    G.n nVar = tVar.f1906l.get();
                    androidx.camera.camera2.pipe.h.e config = tVar.f1895a.f1845a;
                    dagger.internal.c.b(config);
                    l.f1848a.getClass();
                    Intrinsics.checkNotNullParameter(config, "config");
                    androidx.camera.camera2.pipe.h.c cVar = config.f13146c;
                    dagger.internal.c.b(cVar);
                    return (T) new C1406x0(contextA, yVar, nVar, cVar, tVar.f1907m.get());
                case 12:
                    return (T) new G.n(tVar.a());
                case 13:
                    return (T) new G.w();
                case 14:
                    return (T) new h1(tVar.f1906l.get(), tVar.f1913s.get(), tVar.f1914t.get(), tVar.f1903i.get(), tVar.f1900f.get());
                case 15:
                    tVar.getClass();
                    Y y10 = new Y(tVar.f1901g, tVar.f1900f.get());
                    C1406x0 c1406x0 = tVar.f1908n.get();
                    C1402v0 c1402v0 = tVar.f1903i.get();
                    C1410z0 c1410z0 = tVar.f1910p.get();
                    G.w wVar = tVar.f1907m.get();
                    i iVar = tVar.f1895a;
                    androidx.camera.camera2.pipe.h.e cameraPipeConfig = iVar.f1845a;
                    dagger.internal.c.b(cameraPipeConfig);
                    Intrinsics.checkNotNullParameter(cameraPipeConfig, "cameraPipeConfig");
                    androidx.camera.camera2.pipe.h.b bVar = cameraPipeConfig.f13148e;
                    dagger.internal.c.b(bVar);
                    N0 n10 = new N0(y10, c1406x0, c1402v0, c1410z0, wVar, bVar, tVar.f1900f.get());
                    C1402v0 c1402v1 = tVar.f1903i.get();
                    M m10 = new M(tVar.f1901g, tVar.f1900f.get(), tVar.f1898d.get());
                    G.w wVar2 = tVar.f1907m.get();
                    Y0 y11 = tVar.f1911q.get();
                    I i11 = tVar.f1912r.get();
                    androidx.camera.camera2.pipe.h.e cameraPipeConfig2 = iVar.f1845a;
                    dagger.internal.c.b(cameraPipeConfig2);
                    Intrinsics.checkNotNullParameter(cameraPipeConfig2, "cameraPipeConfig");
                    androidx.camera.camera2.pipe.h.b bVar2 = cameraPipeConfig2.f13148e;
                    dagger.internal.c.b(bVar2);
                    return (T) new u1(n10, c1402v1, m10, wVar2, y11, i11, bVar2, tVar.f1900f.get());
                case 16:
                    return (T) new C1410z0(tVar.f1908n.get(), tVar.f1909o.get());
                case 17:
                    androidx.camera.camera2.pipe.h.f flags = tVar.f1895a.f1845a.f13150g;
                    dagger.internal.c.b(flags);
                    l.f1848a.getClass();
                    Intrinsics.checkNotNullParameter(flags, "flags");
                    return (T) new S(flags.f13151a);
                case 18:
                    Context cameraPipeContext4 = tVar.a();
                    l.f1848a.getClass();
                    Intrinsics.checkNotNullParameter(cameraPipeContext4, "cameraPipeContext");
                    Object systemService2 = cameraPipeContext4.getSystemService("device_policy");
                    Intrinsics.d(systemService2, "null cannot be cast to non-null type android.app.admin.DevicePolicyManager");
                    return (T) new C1380k((DevicePolicyManager) systemService2);
                case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                    return (T) new I(tVar.f1900f.get(), tVar.f1899e.get(), tVar.f1898d.get());
                case 20:
                    return (T) new C1393q0(tVar.f1900f.get(), tVar.f1910p.get(), tVar.f1913s.get());
                case 21:
                    Context cameraPipeContext5 = tVar.a();
                    G.y threads = tVar.f1900f.get();
                    InterfaceC0565f cameraBackends = tVar.f1917w.get();
                    l.f1848a.getClass();
                    Intrinsics.checkNotNullParameter(cameraPipeContext5, "cameraPipeContext");
                    Intrinsics.checkNotNullParameter(threads, "threads");
                    Intrinsics.checkNotNullParameter(cameraBackends, "cameraBackends");
                    return (T) new k(cameraPipeContext5, threads, cameraBackends);
                case Build.API_LEVELS.API_22 /* 22 */:
                    l.f1848a.getClass();
                    return (T) new C0577s();
                case Build.API_LEVELS.API_23 /* 23 */:
                    return (T) new X0();
                default:
                    throw new AssertionError(i10);
            }
        }
    }

    public t(i iVar, F f10) {
        this.f1895a = iVar;
        this.f1896b = f10;
    }

    public final Context a() {
        androidx.camera.camera2.pipe.h.e config = this.f1895a.f1845a;
        dagger.internal.c.b(config);
        l.f1848a.getClass();
        Intrinsics.checkNotNullParameter(config, "config");
        Context context = config.f13144a;
        dagger.internal.c.b(context);
        return context;
    }
}
