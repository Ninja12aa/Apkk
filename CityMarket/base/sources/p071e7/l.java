package p071e7;

import D.e;
import V6.g;
import androidx.camera.camera2.pipe.internal.j;
import androidx.datastore.preferences.protobuf.C1443e;
import com.google.crypto.tink.a;
import java.security.GeneralSecurityException;
import p055d7.A;
import p055d7.B;
import p055d7.E;
import p055d7.k;
import p055d7.m;
import p055d7.n;
import p055d7.o;
import p055d7.r;
import p087f7.i;

/* JADX INFO: compiled from: MacWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public class l implements E<V6.l, V6.l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f26808a = new l();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final B f26809b = new B(k.class, V6.l.class, new C1443e(18));

    @Override // p055d7.E
    public final Class<V6.l> a() {
        return V6.l.class;
    }

    @Override // p055d7.E
    public final Class<V6.l> b() {
        return V6.l.class;
    }

    @Override // p055d7.E
    public final Object c(a aVar, e eVar) throws GeneralSecurityException {
        o.a aVar2;
        o.a aVarA;
        p166k7.a aVarC;
        A.b bVar = new A.b();
        for (int i10 = 0; i10 < aVar.f21094a.size(); i10++) {
            a.c cVarE = aVar.e(i10);
            if (cVarE.f21112c.equals(g.f8539b)) {
                V6.l lVar = (V6.l) eVar.a(cVarE);
                V6.e eVarA = cVarE.a();
                if (eVarA instanceof j) {
                    aVarC = ((j) eVarA).c();
                } else {
                    if (!(eVarA instanceof k)) {
                        throw new GeneralSecurityException(j.m("Cannot get output prefix for key of class ", eVarA.getClass().getName(), " with parameters ", String.valueOf(eVarA.b())));
                    }
                    aVarC = ((k) eVarA).c();
                }
                bVar.a(aVarC, new i(lVar, cVarE.f21113d));
            }
        }
        m mVar = (m) aVar.f21095b.get(m.class);
        if (mVar == null || mVar.f26540a.isEmpty()) {
            aVar2 = o.f26542a;
            aVarA = aVar2;
        } else {
            n nVar = r.f26547b.f26549a.get();
            if (nVar == null) {
                nVar = r.f26548c;
            }
            o.a aVarA2 = nVar.a();
            aVarA = nVar.a();
            aVar2 = aVarA2;
        }
        return new p087f7.j(new i((V6.l) eVar.a(aVar.g()), aVar.g().f21113d), new A(bVar.f26492a), aVar2, aVarA, 0);
    }
}
