package W6;

import java.security.GeneralSecurityException;

/* JADX INFO: renamed from: W6.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AeadWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public class C1251d implements p055d7.E<V6.a, V6.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1251d f9026a = new C1251d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p055d7.B f9027b = new p055d7.B(p055d7.k.class, V6.a.class, new B.l(10));

    @Override // p055d7.E
    public final Class<V6.a> a() {
        return V6.a.class;
    }

    @Override // p055d7.E
    public final Class<V6.a> b() {
        return V6.a.class;
    }

    @Override // p055d7.E
    public final Object c(com.google.crypto.tink.a aVar, D.e eVar) throws GeneralSecurityException {
        d7.o.a aVar2;
        d7.o.a aVarA;
        p166k7.a aVarC;
        d7.A.b bVar = new d7.A.b();
        for (int i10 = 0; i10 < aVar.f21094a.size(); i10++) {
            com.google.crypto.tink.a.c cVarE = aVar.e(i10);
            if (cVarE.f21112c.equals(V6.g.f8539b)) {
                V6.e eVarA = cVarE.a();
                if (eVarA instanceof AbstractC1249b) {
                    aVarC = ((AbstractC1249b) eVarA).c();
                } else {
                    if (!(eVarA instanceof p055d7.k)) {
                        throw new GeneralSecurityException(androidx.camera.camera2.pipe.internal.j.m("Cannot get output prefix for key of class ", eVarA.getClass().getName(), " with parameters ", String.valueOf(eVarA.b())));
                    }
                    aVarC = ((p055d7.k) eVarA).c();
                }
                bVar.a(aVarC, new X6.s((V6.a) eVar.a(cVarE), cVarE.f21113d));
            }
        }
        p055d7.m mVar = (p055d7.m) aVar.f21095b.get(p055d7.m.class);
        if (mVar == null || mVar.f26540a.isEmpty()) {
            aVar2 = p055d7.o.f26542a;
            aVarA = aVar2;
        } else {
            p055d7.n nVar = p055d7.r.f26547b.f26549a.get();
            if (nVar == null) {
                nVar = p055d7.r.f26548c;
            }
            d7.o.a aVarA2 = nVar.a();
            aVarA = nVar.a();
            aVar2 = aVarA2;
        }
        return new X6.t(new X6.s((V6.a) eVar.a(aVar.g()), aVar.g().f21113d), new p055d7.A(bVar.f26492a), aVar2, aVarA, 0);
    }
}
