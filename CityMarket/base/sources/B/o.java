package B;

import A.C0522g;
import A.C0531p;
import A.H;
import A.Q;
import O.l0;
import androidx.camera.camera2.impl.C1307c0;
import androidx.camera.camera2.impl.CapturePipelineImpl;
import androidx.camera.camera2.impl.T0;
import androidx.camera.camera2.impl.W0;
import androidx.camera.camera2.impl.b1;
import androidx.camera.camera2.impl.k1;
import androidx.camera.camera2.impl.m1;
import androidx.camera.core.B;
import p364x.C;

/* JADX INFO: compiled from: DaggerCameraAppComponent.java */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dagger.internal.d<y> f267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.d<l0> f268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.d<p364x.o> f269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.d<b1> f270e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.d<CapturePipelineImpl> f271f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.d<C0522g> f272g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.d<androidx.camera.camera2.impl.r> f273h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.d<C> f274i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.d<k1> f275j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.d<W0> f276k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.d<C1307c0> f277l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.d<T0> f278m;

    /* JADX INFO: compiled from: DaggerCameraAppComponent.java */
    public static final class a<T> implements dagger.internal.d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j f279a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final m f280b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final o f281c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f282d;

        public a(j jVar, m mVar, o oVar, int i10) {
            this.f279a = jVar;
            this.f280b = mVar;
            this.f281c = oVar;
            this.f282d = i10;
        }

        @Override // Yc.a
        public final T get() {
            j jVar = this.f279a;
            o oVar = this.f281c;
            m mVar = this.f280b;
            int i10 = this.f282d;
            switch (i10) {
                case 0:
                    return (T) new T0(oVar.f267b.get(), mVar.f245k.get(), oVar.f268c.get(), oVar.f277l.get(), oVar.f275j, oVar.f274i, oVar.f273h);
                case 1:
                    return (T) u.a(oVar.f266a, mVar.f259y.get());
                case 2:
                    return (T) oVar.f266a.f296d;
                case 3:
                    return (T) new C1307c0(oVar.f276k, mVar.f245k.get());
                case 4:
                    dagger.internal.d<androidx.camera.camera2.impl.r> dVar = oVar.f273h;
                    dagger.internal.d<b1> dVar2 = oVar.f270e;
                    y yVar = oVar.f267b.get();
                    dagger.internal.d<k1> dVar3 = oVar.f275j;
                    m1 m1Var = mVar.f245k.get();
                    B b10 = jVar.f220a.f211f;
                    dagger.internal.c.b(b10);
                    return (T) new W0(dVar, dVar2, yVar, dVar3, m1Var, b10);
                case 5:
                    return (T) w.a(oVar.f271f, oVar.f272g);
                case 6:
                    return (T) new CapturePipelineImpl(oVar.f269d.get(), mVar.f252r.get(), mVar.f251q.get(), mVar.f255u.get(), mVar.f245k.get(), mVar.f247m.get(), Q.a(mVar.f244j.get(), mVar.f237c.b(), mVar.f230E.get()), mVar.f239e.get(), oVar.f270e, oVar.f267b.get());
                case 7:
                    return (T) new p364x.o(mVar.f239e.get(), oVar.f267b.get(), mVar.f240f.get(), mVar.f245k.get(), H.a(mVar.f244j.get()));
                case 8:
                    return (T) new b1(oVar.f267b.get(), H.a(mVar.f244j.get()));
                case 9:
                    return (T) new C0522g(mVar.f239e.get(), oVar.f271f, mVar.f245k.get(), mVar.f251q.get());
                case 10:
                    m1 m1Var2 = mVar.f245k.get();
                    androidx.camera.camera2.pipe.h hVar = jVar.f220a.f208c;
                    dagger.internal.c.b(hVar);
                    return (T) new k1(m1Var2, hVar, C0531p.a(mVar.f244j.get()), oVar.f274i.get());
                case 11:
                    T t10 = (T) oVar.f266a.f295c;
                    dagger.internal.c.b(t10);
                    return t10;
                default:
                    throw new AssertionError(i10);
            }
        }
    }

    public o(j jVar, m mVar, t tVar) {
        this.f266a = tVar;
        this.f267b = dagger.internal.b.a(new a(jVar, mVar, this, 1));
        this.f268c = dagger.internal.b.a(new a(jVar, mVar, this, 2));
        this.f269d = dagger.internal.b.a(new a(jVar, mVar, this, 7));
        this.f270e = dagger.internal.b.a(new a(jVar, mVar, this, 8));
        this.f271f = dagger.internal.b.a(new a(jVar, mVar, this, 6));
        this.f272g = dagger.internal.b.a(new a(jVar, mVar, this, 9));
        this.f273h = dagger.internal.b.a(new a(jVar, mVar, this, 5));
        this.f274i = dagger.internal.b.a(new a(jVar, mVar, this, 11));
        this.f275j = dagger.internal.b.a(new a(jVar, mVar, this, 10));
        this.f276k = dagger.internal.b.a(new a(jVar, mVar, this, 4));
        this.f277l = dagger.internal.b.a(new a(jVar, mVar, this, 3));
        this.f278m = dagger.internal.b.a(new a(jVar, mVar, this, 0));
    }
}
