package ia;

import r9.g;

/* loaded from: classes3.dex */
public abstract class c0 {

    static final class a extends aa.l implements z9.p {

        /* renamed from: b, reason: collision with root package name */
        public static final a f29375b = new a();

        a() {
            super(2);
        }

        @Override // z9.p
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final r9.g n(r9.g gVar, g.b bVar) {
            return gVar.h(bVar);
        }
    }

    static final class b extends aa.l implements z9.p {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ aa.u f29376b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f29377c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(aa.u uVar, boolean z10) {
            super(2);
            this.f29376b = uVar;
            this.f29377c = z10;
        }

        @Override // z9.p
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final r9.g n(r9.g gVar, g.b bVar) {
            return gVar.h(bVar);
        }
    }

    static final class c extends aa.l implements z9.p {

        /* renamed from: b, reason: collision with root package name */
        public static final c f29378b = new c();

        c() {
            super(2);
        }

        public final Boolean a(boolean z10, g.b bVar) {
            return Boolean.valueOf(z10);
        }

        @Override // z9.p
        public /* bridge */ /* synthetic */ Object n(Object obj, Object obj2) {
            return a(((Boolean) obj).booleanValue(), (g.b) obj2);
        }
    }

    private static final r9.g a(r9.g gVar, r9.g gVar2, boolean z10) {
        boolean c10 = c(gVar);
        boolean c11 = c(gVar2);
        if (!c10 && !c11) {
            return gVar.h(gVar2);
        }
        aa.u uVar = new aa.u();
        uVar.f547a = gVar2;
        r9.h hVar = r9.h.f33484a;
        r9.g gVar3 = (r9.g) gVar.a(hVar, new b(uVar, z10));
        if (c11) {
            uVar.f547a = ((r9.g) uVar.f547a).a(hVar, a.f29375b);
        }
        return gVar3.h((r9.g) uVar.f547a);
    }

    public static final String b(r9.g gVar) {
        return null;
    }

    private static final boolean c(r9.g gVar) {
        return ((Boolean) gVar.a(Boolean.FALSE, c.f29378b)).booleanValue();
    }

    public static final r9.g d(h0 h0Var, r9.g gVar) {
        r9.g a10 = a(h0Var.l(), gVar, true);
        return (a10 == t0.a() || a10.c(r9.e.V2) != null) ? a10 : a10.h(t0.a());
    }

    public static final d2 e(t9.e eVar) {
        do {
            eVar = eVar.g();
        } while (eVar != null);
        return null;
    }

    public static final d2 f(r9.d dVar, r9.g gVar, Object obj) {
        if ((dVar instanceof t9.e) && gVar.c(e2.f29390a) != null) {
            e((t9.e) dVar);
        }
        return null;
    }
}
