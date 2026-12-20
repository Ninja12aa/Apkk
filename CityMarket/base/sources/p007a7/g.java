package p007a7;

import B.l;
import D.e;
import V6.d;
import androidx.camera.camera2.pipe.internal.j;
import com.google.crypto.tink.a;
import java.security.GeneralSecurityException;
import p023b7.c;
import p055d7.A;
import p055d7.B;
import p055d7.E;
import p055d7.k;
import p055d7.m;
import p055d7.n;
import p055d7.o;
import p055d7.r;

/* JADX INFO: compiled from: DeterministicAeadWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements E<d, d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f10596a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final B f10597b = new B(k.class, d.class, new l(27));

    @Override // p055d7.E
    public final Class<d> a() {
        return d.class;
    }

    @Override // p055d7.E
    public final Class<d> b() {
        return d.class;
    }

    @Override // p055d7.E
    public final Object c(a aVar, e eVar) throws GeneralSecurityException {
        o.a aVarA;
        o.a aVarA2;
        p166k7.a aVarC;
        A.b bVar = new A.b();
        for (int i10 = 0; i10 < aVar.f21094a.size(); i10++) {
            a.c cVarE = aVar.e(i10);
            if (cVarE.f21112c.equals(V6.g.f8539b)) {
                d dVar = (d) eVar.a(cVarE);
                V6.e eVarA = cVarE.a();
                if (eVarA instanceof e) {
                    aVarC = ((e) eVarA).c();
                } else {
                    if (!(eVarA instanceof k)) {
                        throw new GeneralSecurityException(j.m("Cannot get output prefix for key of class ", eVarA.getClass().getName(), " with parameters ", String.valueOf(eVarA.b())));
                    }
                    aVarC = ((k) eVarA).c();
                }
                bVar.a(aVarC, new c(dVar, cVarE.f21113d));
            }
        }
        m mVar = (m) aVar.f21095b.get(m.class);
        if (mVar == null || mVar.f26540a.isEmpty()) {
            aVarA = o.f26542a;
            aVarA2 = aVarA;
        } else {
            n nVar = r.f26547b.f26549a.get();
            if (nVar == null) {
                nVar = r.f26548c;
            }
            aVarA = nVar.a();
            aVarA2 = nVar.a();
        }
        return new p023b7.d(new c((d) eVar.a(aVar.g()), aVar.g().f21113d), new A(bVar.f26492a), aVarA, aVarA2);
    }
}
