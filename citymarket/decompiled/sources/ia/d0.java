package ia;

import r9.e;
import r9.g;

/* loaded from: classes3.dex */
public abstract class d0 extends r9.a implements r9.e {

    /* renamed from: b, reason: collision with root package name */
    public static final a f29383b = new a(null);

    public static final class a extends r9.b {

        /* renamed from: ia.d0$a$a, reason: collision with other inner class name */
        static final class C0234a extends aa.l implements z9.l {

            /* renamed from: b, reason: collision with root package name */
            public static final C0234a f29384b = new C0234a();

            C0234a() {
                super(1);
            }

            @Override // z9.l
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final d0 j(g.b bVar) {
                if (bVar instanceof d0) {
                    return (d0) bVar;
                }
                return null;
            }
        }

        private a() {
            super(r9.e.V2, C0234a.f29384b);
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    public d0() {
        super(r9.e.V2);
    }

    @Override // r9.e
    public final void P(r9.d dVar) {
        ((kotlinx.coroutines.internal.d) dVar).n();
    }

    @Override // r9.a, r9.g.b, r9.g
    public r9.g b(g.c cVar) {
        return e.a.b(this, cVar);
    }

    @Override // r9.a, r9.g.b, r9.g
    public g.b c(g.c cVar) {
        return e.a.a(this, cVar);
    }

    public abstract void g(r9.g gVar, Runnable runnable);

    public boolean i(r9.g gVar) {
        return true;
    }

    @Override // r9.e
    public final r9.d j(r9.d dVar) {
        return new kotlinx.coroutines.internal.d(this, dVar);
    }

    public String toString() {
        return l0.a(this) + '@' + l0.b(this);
    }

    public d0 u(int i10) {
        kotlinx.coroutines.internal.i.a(i10);
        return new kotlinx.coroutines.internal.h(this, i10);
    }
}
