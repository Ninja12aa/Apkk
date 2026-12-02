package m3;

import e3.s;
import f3.C0955g;
import i3.AbstractC1054d;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import q3.C1575c;
import q3.Z0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class o {
    static {
        C0955g[] c0955gArr = {new C0955g(e3.o.class, 11)};
        HashMap hashMap = new HashMap();
        C0955g c0955g = c0955gArr[0];
        Class cls = c0955g.f7425a;
        if (!hashMap.containsKey(cls)) {
            hashMap.put(cls, c0955g);
            Class cls2 = c0955gArr[0].f7425a;
            Collections.unmodifiableMap(hashMap);
            int i6 = Z0.CONFIG_NAME_FIELD_NUMBER;
            try {
                a();
                return;
            } catch (GeneralSecurityException e5) {
                throw new ExceptionInInitializerError(e5);
            }
        }
        throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls.getCanonicalName());
    }

    public static void a() {
        s.h(r.f11754c);
        s.h(i.f11735a);
        s.f(new b(), true);
        l3.m mVar = n.f11745a;
        l3.k kVar = l3.k.f11514b;
        kVar.e(n.f11745a);
        kVar.d(n.f11746b);
        kVar.c(n.f11747c);
        kVar.b(n.f11748d);
        l3.j jVar = l3.j.f11512b;
        jVar.b(b.f11711f);
        if (AbstractC1054d.a()) {
            return;
        }
        s.f(new b(C1575c.class, new C0955g[]{new C0955g(e3.o.class, 10)}), true);
        kVar.e(f.f11731a);
        kVar.d(f.f11732b);
        kVar.c(f.f11733c);
        kVar.b(f.f11734d);
        jVar.b(b.f11710e);
    }
}
