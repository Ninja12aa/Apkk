package J4;

import N4.C0166b;
import N4.s0;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes.dex */
public abstract class m {
    static {
        D4.g[] gVarArr = {new D4.g(11, C4.j.class)};
        HashMap hashMap = new HashMap();
        D4.g gVar = gVarArr[0];
        boolean containsKey = hashMap.containsKey(gVar.f1445a);
        Class cls = gVar.f1445a;
        if (containsKey) {
            throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls.getCanonicalName());
        }
        hashMap.put(cls, gVar);
        Class cls2 = gVarArr[0].f1445a;
        Collections.unmodifiableMap(hashMap);
        int i9 = s0.CONFIG_NAME_FIELD_NUMBER;
        try {
            a();
        } catch (GeneralSecurityException e9) {
            throw new ExceptionInInitializerError(e9);
        }
    }

    public static void a() {
        C4.o.h(p.f3824c);
        C4.o.h(i.f3808a);
        C4.o.f(new c(), true);
        com.google.crypto.tink.internal.n nVar = l.f3815a;
        com.google.crypto.tink.internal.l lVar = com.google.crypto.tink.internal.l.f10766b;
        lVar.e(l.f3815a);
        lVar.d(l.f3816b);
        lVar.c(l.f3817c);
        lVar.b(l.f3818d);
        com.google.crypto.tink.internal.k kVar = com.google.crypto.tink.internal.k.f10764b;
        kVar.b(c.f3786f);
        if (G4.a.a()) {
            return;
        }
        C4.o.f(new c(C0166b.class, new D4.g[]{new D4.g(10, C4.j.class)}), true);
        lVar.e(f.f3804a);
        lVar.d(f.f3805b);
        lVar.c(f.f3806c);
        lVar.b(f.f3807d);
        kVar.b(c.f3785e);
    }
}
