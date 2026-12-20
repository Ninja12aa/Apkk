package z5;

import n5.p;
import u3.g0;
import z5.j;

/* loaded from: classes.dex */
public abstract class u implements i4.q {

    /* renamed from: c, reason: collision with root package name */
    public static final b f36877c = new b(null);

    /* renamed from: a, reason: collision with root package name */
    private a f36878a;

    /* renamed from: b, reason: collision with root package name */
    private Object f36879b;

    private final class a extends p.a {

        /* renamed from: b, reason: collision with root package name */
        private final i4.u f36880b;

        /* renamed from: c, reason: collision with root package name */
        private final i4.m f36881c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ u f36882d;

        public a(u uVar, i4.u uVar2, i4.m mVar) {
            aa.k.f(uVar2, "mapData");
            this.f36882d = uVar;
            this.f36880b = uVar2;
            this.f36881c = mVar;
        }

        private final void l(i4.n nVar) {
            if (nVar != null) {
                this.f36882d.g(nVar, g0.f34458c.f(40), 0);
            }
        }

        @Override // n5.p.a
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public i4.n d() {
            i4.m mVar = this.f36881c;
            return this.f36880b.l(mVar != null ? new i4.d(mVar.b(), mVar.a()) : null);
        }

        @Override // n5.p.a
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public void h(i4.n nVar) {
            l(nVar);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(aa.g gVar) {
            this();
        }
    }

    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        private final i4.n f36883a;

        /* renamed from: b, reason: collision with root package name */
        private final i4.m f36884b;

        /* renamed from: c, reason: collision with root package name */
        private final i4.m f36885c;

        /* renamed from: d, reason: collision with root package name */
        private final int f36886d;

        public c(i4.n nVar, i4.m mVar, i4.m mVar2, int i10) {
            aa.k.f(nVar, "latLngBounds");
            aa.k.f(mVar, "center");
            aa.k.f(mVar2, "projectionCenter");
            this.f36883a = nVar;
            this.f36884b = mVar;
            this.f36885c = mVar2;
            this.f36886d = i10;
        }

        public final i4.m a() {
            return this.f36884b;
        }

        public final i4.n b() {
            return this.f36883a;
        }

        public final i4.m c() {
            return this.f36885c;
        }

        public final int d() {
            return this.f36886d;
        }
    }

    public final Object a() {
        return this.f36879b;
    }

    public abstract c b(i4.m mVar);

    public final void c(Object obj) {
        this.f36879b = obj;
    }

    public void d(i4.u uVar, i4.m mVar) {
        a aVar = this.f36878a;
        if (aVar != null) {
            aVar.c();
        }
        a aVar2 = uVar != null ? new a(this, uVar, mVar) : null;
        this.f36878a = aVar2;
        n5.p.f(aVar2);
    }

    public abstract void e(i4.m mVar, int i10);

    public abstract void f(i4.m mVar, int i10, int i11, j.d dVar);

    public abstract void g(i4.n nVar, int i10, int i11);

    public abstract void h(Object obj, int i10, j.d dVar);
}
