package B;

import A.A;
import A.C0518c;
import A.H;
import A.L;
import E.C0579u;
import O.E;
import O.M;
import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Log;
import androidx.camera.camera2.impl.C1303a0;
import androidx.camera.camera2.impl.C1306c;
import androidx.camera.camera2.impl.C1315g0;
import androidx.camera.camera2.impl.C1317h0;
import androidx.camera.camera2.impl.C1322k;
import androidx.camera.camera2.impl.C1326m;
import androidx.camera.camera2.impl.C1328n;
import androidx.camera.camera2.impl.C1332p;
import androidx.camera.camera2.impl.C1335q0;
import androidx.camera.camera2.impl.C1338s0;
import androidx.camera.camera2.impl.C1344v0;
import androidx.camera.camera2.impl.E0;
import androidx.camera.camera2.impl.I0;
import androidx.camera.camera2.impl.P0;
import androidx.camera.camera2.impl.e1;
import androidx.camera.camera2.impl.m1;
import androidx.camera.camera2.impl.n1;
import androidx.camera.camera2.impl.o1;
import androidx.camera.core.B;
import androidx.camera.core.h0;
import com.huawei.hms.api.ConnectionResult;
import io.flutter.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p174kotlin.jvm.internal.Intrinsics;
import p364x.C3347b;
import p364x.C3348c;
import p364x.F;
import p364x.G;

/* JADX INFO: compiled from: DaggerCameraAppComponent.java */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final dagger.internal.d<C3348c> f226A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final dagger.internal.d<C1322k> f227B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final dagger.internal.d<String> f228C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final dagger.internal.d<M> f229D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final dagger.internal.d<C.i> f230E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final dagger.internal.d<p364x.i> f231F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final dagger.internal.d<C1326m> f232G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final dagger.internal.d<e1> f233H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final dagger.internal.d<C3347b> f234I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S.j f236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.d<androidx.camera.camera2.pipe.g> f238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.d<C1332p> f239e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.d<F> f240f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.d<StreamConfigurationMap> f241g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.d<A> f242h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.d<p380y.p> f243i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.d<androidx.camera.camera2.compat.quirk.a> f244j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.d<m1> f245k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.d<E0> f246l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.d<C1303a0> f247m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final dagger.internal.d<C1344v0> f248n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final dagger.internal.d<p380y.n> f249o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final dagger.internal.d<C1317h0> f250p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final dagger.internal.d<P0> f251q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final dagger.internal.d<C1335q0> f252r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final dagger.internal.d<C1338s0> f253s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final dagger.internal.d<I0> f254t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final dagger.internal.d<n1> f255u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final dagger.internal.d<o1> f256v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final dagger.internal.d<p380y.f> f257w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final dagger.internal.d<D.a> f258x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final dagger.internal.d<p364x.l> f259y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final dagger.internal.a f260z = new dagger.internal.a();

    /* JADX INFO: compiled from: DaggerCameraAppComponent.java */
    public static final class a<T> implements dagger.internal.d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j f261a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final m f262b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f263c;

        public a(j jVar, m mVar, int i10) {
            this.f261a = jVar;
            this.f262b = mVar;
            this.f263c = i10;
        }

        @Override // Yc.a
        public final T get() {
            Set setSingleton;
            j jVar = this.f261a;
            m mVar = this.f262b;
            int i10 = this.f263c;
            switch (i10) {
                case 0:
                    d dVar = mVar.f235a;
                    dVar.getClass();
                    return (T) new p364x.j(dVar, mVar.f233H.get(), mVar.f231F.get(), mVar.f234I.get(), mVar.f245k.get(), mVar.f259y.get());
                case 1:
                    androidx.camera.camera2.pipe.h hVar = jVar.f220a.f208c;
                    dagger.internal.c.b(hVar);
                    b bVar = jVar.f220a;
                    I.a aVar = bVar.f210e;
                    dagger.internal.c.b(aVar);
                    n nVar = new n(jVar, mVar);
                    F f10 = mVar.f240f.get();
                    C1344v0 c1344v0 = mVar.f248n.get();
                    dagger.internal.e eVarB = dagger.internal.e.b();
                    eVarB.a(mVar.f250p.get());
                    eVarB.a(mVar.f252r.get());
                    eVarB.a(mVar.f253s.get());
                    eVarB.a(mVar.f246l.get());
                    eVarB.a(mVar.f254t.get());
                    eVarB.a(mVar.f251q.get());
                    eVarB.a(mVar.f248n.get());
                    eVarB.a(mVar.f255u.get());
                    eVarB.a(mVar.f256v.get());
                    ArrayList arrayList = eVarB.f26583a;
                    if (arrayList.isEmpty()) {
                        setSingleton = Collections.emptySet();
                    } else {
                        setSingleton = arrayList.size() == 1 ? Collections.singleton(arrayList.get(0)) : Collections.unmodifiableSet(new HashSet(arrayList));
                    }
                    Set set = setSingleton;
                    D.a aVar2 = mVar.f258x.get();
                    p364x.l lVar = mVar.f259y.get();
                    dagger.internal.a aVar3 = mVar.f260z;
                    dagger.internal.d<m1> dVar2 = mVar.f245k;
                    dagger.internal.d<p364x.i> dVar3 = mVar.f231F;
                    M m10 = mVar.f229D.get();
                    C1332p c1332p = mVar.f239e.get();
                    B b10 = bVar.f211f;
                    dagger.internal.c.b(b10);
                    C1326m c1326m = mVar.f232G.get();
                    Context context = bVar.f206a;
                    dagger.internal.c.b(context);
                    Context context2 = bVar.f206a;
                    dagger.internal.c.b(context2);
                    Intrinsics.checkNotNullParameter(context2, "context");
                    return (T) new e1(hVar, aVar, nVar, f10, c1344v0, set, aVar2, lVar, aVar3, dVar2, dVar3, m10, c1332p, b10, c1326m, context, C1315g0.f12178g.a(context2));
                case 2:
                    C1332p cameraProperties = mVar.f239e.get();
                    e.f214a.getClass();
                    Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
                    return (T) new G(cameraProperties);
                case 3:
                    d dVar4 = mVar.f235a;
                    dVar4.getClass();
                    return (T) new C1332p(dVar4, mVar.f238d.get());
                case 4:
                    e.a aVar4 = e.f214a;
                    androidx.camera.camera2.pipe.h cameraPipe = jVar.f220a.f208c;
                    dagger.internal.c.b(cameraPipe);
                    d config = mVar.f235a;
                    config.getClass();
                    aVar4.getClass();
                    Intrinsics.checkNotNullParameter(cameraPipe, "cameraPipe");
                    Intrinsics.checkNotNullParameter(config, "config");
                    try {
                        return (T) cameraPipe.a().c(config.f213a, null);
                    } catch (C0579u unused) {
                        String str = C1306c.f12063a;
                        if (!h0.e(6, "CXCP")) {
                            return null;
                        }
                        Log.e(C1306c.f12063a, "Failed to inject camera metadata: Do Not Disturb mode is on.");
                        return null;
                    }
                case 5:
                    return (T) new C1344v0(mVar.f238d.get(), mVar.f246l.get(), mVar.f245k.get(), mVar.f247m.get());
                case 6:
                    return (T) new E0(mVar.f239e.get(), C0518c.a(mVar.f244j.get()), mVar.f245k.get());
                case 7:
                    return (T) new androidx.camera.camera2.compat.quirk.a(mVar.f238d.get(), mVar.f243i.get());
                case 8:
                    return (T) new p380y.p(mVar.f241g.get(), mVar.f242h.get());
                case 9:
                    e.a aVar5 = e.f214a;
                    androidx.camera.camera2.pipe.g gVar = mVar.f238d.get();
                    aVar5.getClass();
                    if (gVar == null) {
                        return null;
                    }
                    CameraCharacteristics.Key<T> SCALER_STREAM_CONFIGURATION_MAP = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP;
                    Intrinsics.checkNotNullExpressionValue(SCALER_STREAM_CONFIGURATION_MAP, "SCALER_STREAM_CONFIGURATION_MAP");
                    return (T) ((StreamConfigurationMap) gVar.l0(SCALER_STREAM_CONFIGURATION_MAP));
                case 10:
                    return (T) new A(mVar.f238d.get(), mVar.f241g.get());
                case 11:
                    d dVar5 = mVar.f235a;
                    dVar5.getClass();
                    E e10 = jVar.f220a.f207b;
                    dagger.internal.c.b(e10);
                    return (T) g.a(dVar5, e10);
                case 12:
                    return (T) new C1303a0();
                case 13:
                    return (T) new C1317h0(mVar.f249o.get());
                case 14:
                    return (T) new p380y.n(mVar.f239e.get(), mVar.f245k.get(), mVar.f247m.get());
                case 15:
                    return (T) new C1335q0(mVar.f239e.get(), mVar.f246l.get(), mVar.f245k.get(), mVar.f251q.get(), L.a(mVar.f244j.get()));
                case 16:
                    return (T) new P0(mVar.f239e.get(), mVar.f246l.get(), mVar.f245k.get());
                case 17:
                    return (T) new C1338s0(mVar.f239e.get(), A.s.a(mVar.f244j.get()), mVar.f246l.get(), mVar.f245k.get(), p380y.t.a(mVar.f239e.get()));
                case 18:
                    return (T) new I0(mVar.f252r.get(), mVar.f245k.get());
                case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                    return (T) new n1();
                case 20:
                    return (T) new o1(p380y.t.a(mVar.f239e.get()));
                case 21:
                    return (T) f.a(mVar.f257w.get(), mVar.f245k.get(), mVar.f247m.get());
                case Build.API_LEVELS.API_22 /* 22 */:
                    return (T) new p380y.f();
                case Build.API_LEVELS.API_23 /* 23 */:
                    return (T) new p364x.l();
                case 24:
                    C1332p c1332p2 = mVar.f239e.get();
                    d dVar6 = mVar.f235a;
                    dVar6.getClass();
                    return (T) new p364x.i(c1332p2, dVar6, mVar.f259y.get(), mVar.f226A.get(), mVar.f227B.get(), mVar.f253s.get(), mVar.f244j.get(), mVar.f229D.get(), mVar.f243i.get(), mVar.f230E.get(), mVar.f236b);
                case 25:
                    return (T) new C3348c(mVar.f256v.get(), mVar.f250p.get(), mVar.f251q.get(), mVar.f248n.get());
                case 26:
                    return (T) new C1322k();
                case 27:
                    String str2 = mVar.f228C.get();
                    androidx.camera.camera2.compat.quirk.a aVar6 = mVar.f244j.get();
                    e.f214a.getClass();
                    return (T) e.a.a(str2, aVar6);
                case 28:
                    d config2 = mVar.f235a;
                    config2.getClass();
                    e.f214a.getClass();
                    Intrinsics.checkNotNullParameter(config2, "config");
                    T t10 = (T) config2.f213a;
                    dagger.internal.c.b(t10);
                    return t10;
                case 29:
                    return (T) new C.i(jVar.b());
                case 30:
                    C1322k c1322k = mVar.f227B.get();
                    C1303a0 c1303a0 = mVar.f247m.get();
                    d dVar7 = mVar.f235a;
                    dVar7.getClass();
                    androidx.camera.camera2.compat.quirk.a aVar7 = mVar.f244j.get();
                    F f11 = mVar.f240f.get();
                    A.G gA = H.a(mVar.f244j.get());
                    androidx.camera.camera2.pipe.g gVar2 = mVar.f238d.get();
                    B b11 = jVar.f220a.f211f;
                    dagger.internal.c.b(b11);
                    C1328n c1328n = jVar.f220a.f209d;
                    dagger.internal.c.b(c1328n);
                    return (T) new C1326m(c1322k, c1303a0, dVar7, aVar7, f11, gA, gVar2, b11, c1328n);
                case 31:
                    return (T) new C3347b(mVar.f239e.get(), mVar.f250p.get(), mVar.f252r.get(), mVar.f253s.get(), mVar.f254t.get(), mVar.f251q.get(), mVar.f248n.get(), mVar.f256v.get(), mVar.f240f.get(), mVar.f258x.get(), mVar.f233H.get(), mVar.f245k.get(), mVar.f255u.get());
                default:
                    throw new AssertionError(i10);
            }
        }
    }

    public m(j jVar, d dVar, S.j jVar2) {
        this.f237c = jVar;
        this.f235a = dVar;
        this.f236b = jVar2;
        this.f238d = l.j(jVar, this, 4);
        this.f239e = l.j(jVar, this, 3);
        this.f240f = l.j(jVar, this, 2);
        this.f241g = l.j(jVar, this, 9);
        this.f242h = l.j(jVar, this, 10);
        this.f243i = l.j(jVar, this, 8);
        this.f244j = l.j(jVar, this, 7);
        this.f245k = l.j(jVar, this, 11);
        this.f246l = l.j(jVar, this, 6);
        this.f247m = l.j(jVar, this, 12);
        this.f248n = l.j(jVar, this, 5);
        this.f249o = l.j(jVar, this, 14);
        this.f250p = l.j(jVar, this, 13);
        this.f251q = l.j(jVar, this, 16);
        this.f252r = l.j(jVar, this, 15);
        this.f253s = l.j(jVar, this, 17);
        this.f254t = l.j(jVar, this, 18);
        this.f255u = l.j(jVar, this, 19);
        this.f256v = l.j(jVar, this, 20);
        this.f257w = l.j(jVar, this, 22);
        this.f258x = l.j(jVar, this, 21);
        this.f259y = l.j(jVar, this, 23);
        this.f226A = l.j(jVar, this, 25);
        this.f227B = l.j(jVar, this, 26);
        this.f228C = dagger.internal.b.a(new a(jVar, this, 28));
        this.f229D = dagger.internal.b.a(new a(jVar, this, 27));
        this.f230E = dagger.internal.b.a(new a(jVar, this, 29));
        this.f231F = dagger.internal.b.a(new a(jVar, this, 24));
        this.f232G = dagger.internal.b.a(new a(jVar, this, 30));
        this.f233H = dagger.internal.b.a(new a(jVar, this, 1));
        this.f234I = dagger.internal.b.a(new a(jVar, this, 31));
        dagger.internal.a.a(this.f260z, dagger.internal.b.a(new a(jVar, this, 0)));
    }
}
