package q8;

import aa.k;
import aa.l;
import h8.b;
import h8.d;
import java.util.Set;
import m8.c;
import m8.e;
import m8.f;
import v8.j;

/* loaded from: classes3.dex */
public abstract class a {

    /* renamed from: q8.a$a, reason: collision with other inner class name */
    static final class C0282a extends l implements z9.l {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f33007b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0282a(f fVar) {
            super(1);
            this.f33007b = fVar;
        }

        public final boolean a(f fVar) {
            k.g(fVar, "it");
            return fVar.b() <= this.f33007b.b();
        }

        @Override // z9.l
        public /* bridge */ /* synthetic */ Object j(Object obj) {
            return Boolean.valueOf(a((f) obj));
        }
    }

    public static final n8.a a(a8.a aVar, e8.a aVar2) {
        k.g(aVar, "capabilities");
        k.g(aVar2, "cameraConfiguration");
        z9.l i10 = aVar2.i();
        Set f10 = aVar.f();
        e eVar = (e) i10.j(f10);
        if (eVar == null) {
            throw new d(f.class, f10);
        }
        if (!f10.contains(eVar)) {
            throw new b(eVar, f.class, f10);
        }
        f fVar = (f) eVar;
        z9.l d10 = d(fVar, aVar2.k());
        z9.l e10 = aVar2.e();
        Set c10 = aVar.c();
        e eVar2 = (e) e10.j(c10);
        if (eVar2 == null) {
            throw new d(m8.b.class, c10);
        }
        if (!c10.contains(eVar2)) {
            throw new b(eVar2, m8.b.class, c10);
        }
        m8.b bVar = (m8.b) eVar2;
        z9.l f11 = aVar2.f();
        Set d11 = aVar.d();
        e eVar3 = (e) f11.j(d11);
        if (eVar3 == null) {
            throw new d(c.class, d11);
        }
        if (!d11.contains(eVar3)) {
            throw new b(eVar3, c.class, d11);
        }
        c cVar = (c) eVar3;
        int b10 = b(aVar2.h(), aVar.e());
        int b11 = b(aVar2.d(), aVar.b());
        z9.l j10 = aVar2.j();
        Set g10 = aVar.g();
        e eVar4 = (e) j10.j(g10);
        if (eVar4 == null) {
            throw new d(m8.d.class, g10);
        }
        if (!g10.contains(eVar4)) {
            throw new b(eVar4, m8.d.class, g10);
        }
        m8.d dVar = (m8.d) eVar4;
        z9.l c11 = aVar2.c();
        Set a10 = aVar.a();
        e eVar5 = (e) c11.j(a10);
        if (eVar5 == null) {
            throw new d(m8.a.class, a10);
        }
        if (!a10.contains(eVar5)) {
            throw new b(eVar5, m8.a.class, a10);
        }
        m8.a aVar3 = (m8.a) eVar5;
        Set h10 = aVar.h();
        e eVar6 = (e) d10.j(h10);
        if (eVar6 == null) {
            throw new d(f.class, h10);
        }
        if (!h10.contains(eVar6)) {
            throw new b(eVar6, f.class, h10);
        }
        return new n8.a(bVar, cVar, b10, b11, dVar, aVar3, (Integer) c(aVar2.l(), aVar.i()), fVar, (f) eVar6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final int b(z9.l lVar, ea.d dVar) {
        Comparable comparable = (Comparable) lVar.j(dVar);
        if (comparable == 0) {
            throw new d("Jpeg quality", dVar);
        }
        if (dVar.contains(comparable)) {
            return ((Number) comparable).intValue();
        }
        throw new b(comparable, Integer.class, dVar);
    }

    private static final Object c(z9.l lVar, Set set) {
        if (lVar != null) {
            return lVar.j(set);
        }
        return null;
    }

    private static final z9.l d(f fVar, z9.l lVar) {
        return j.d(j.b(v8.b.b(fVar.c(), lVar, 0.0d, 4, null), new C0282a(fVar)), lVar);
    }
}
