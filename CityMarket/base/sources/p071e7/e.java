package p071e7;

import V6.g;
import androidx.camera.camera2.pipe.internal.j;
import com.google.crypto.tink.a;
import java.security.GeneralSecurityException;
import p055d7.A;
import p055d7.E;
import p055d7.k;
import p087f7.h;

/* JADX INFO: compiled from: ChunkedMacWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements E<d, d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f26775a = new e();

    @Override // p055d7.E
    public final Class<d> a() {
        return d.class;
    }

    @Override // p055d7.E
    public final Class<d> b() {
        return d.class;
    }

    @Override // p055d7.E
    public final Object c(a aVar, D.e eVar) throws GeneralSecurityException {
        p166k7.a aVarC;
        a.c cVarG = aVar.g();
        A.b bVar = new A.b();
        for (int i10 = 0; i10 < aVar.f21094a.size(); i10++) {
            a.c cVarE = aVar.e(i10);
            if (cVarE.f21112c.equals(g.f8539b)) {
                d dVar = (d) eVar.a(cVarE);
                V6.e eVarA = cVarE.a();
                if (eVarA instanceof j) {
                    aVarC = ((j) eVarA).c();
                } else {
                    if (!(eVarA instanceof k)) {
                        throw new GeneralSecurityException(j.m("Cannot get output prefix for key of class ", eVarA.getClass().getName(), " with parameters ", String.valueOf(eVarA.b())));
                    }
                    aVarC = ((k) eVarA).c();
                }
                bVar.a(aVarC, dVar);
            }
        }
        return new h(new A(bVar.f26492a), (d) eVar.a(cVarG), 0);
    }
}
