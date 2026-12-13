package H4;

import C4.o;
import D4.i;
import N4.F;
import N4.s0;
import com.google.crypto.tink.internal.l;
import com.google.crypto.tink.internal.n;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes.dex */
public abstract class e {
    static {
        D4.g[] gVarArr = {new D4.g(9, C4.c.class)};
        HashMap hashMap = new HashMap();
        for (D4.g gVar : gVarArr) {
            boolean containsKey = hashMap.containsKey(gVar.f1445a);
            Class cls = gVar.f1445a;
            if (containsKey) {
                throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls.getCanonicalName());
            }
            hashMap.put(cls, gVar);
        }
        if (gVarArr.length > 0) {
            Class cls2 = gVarArr[0].f1445a;
        }
        Collections.unmodifiableMap(hashMap);
        int i9 = s0.CONFIG_NAME_FIELD_NUMBER;
        try {
            a();
        } catch (GeneralSecurityException e9) {
            throw new ExceptionInInitializerError(e9);
        }
    }

    public static void a() {
        o.h(g.f2857b);
        if (G4.a.a()) {
            return;
        }
        o.f(new i(F.class, new D4.g[]{new D4.g(9, C4.c.class)}, 8), true);
        n nVar = d.f2848a;
        l lVar = l.f10766b;
        lVar.e(d.f2848a);
        lVar.d(d.f2849b);
        lVar.c(d.f2850c);
        lVar.b(d.f2851d);
    }
}
