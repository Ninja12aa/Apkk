package j3;

import e3.s;
import f3.C0955g;
import f3.C0957i;
import i3.AbstractC1054d;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import l3.k;
import l3.m;
import q3.W;
import q3.Z0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class e {
    static {
        C0955g[] c0955gArr = {new C0955g(e3.d.class, 9)};
        HashMap hashMap = new HashMap();
        for (C0955g c0955g : c0955gArr) {
            Class cls = c0955g.f7425a;
            Class cls2 = c0955g.f7425a;
            if (!hashMap.containsKey(cls)) {
                hashMap.put(cls2, c0955g);
            } else {
                throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls2.getCanonicalName());
            }
        }
        if (c0955gArr.length > 0) {
            Class cls3 = c0955gArr[0].f7425a;
        }
        Collections.unmodifiableMap(hashMap);
        int i6 = Z0.CONFIG_NAME_FIELD_NUMBER;
        try {
            a();
        } catch (GeneralSecurityException e5) {
            throw new ExceptionInInitializerError(e5);
        }
    }

    public static void a() {
        s.h(g.f11374b);
        if (AbstractC1054d.a()) {
            return;
        }
        s.f(new C0957i(W.class, new C0955g[]{new C0955g(e3.d.class, 9)}, 8), true);
        m mVar = d.f11365a;
        k kVar = k.f11514b;
        kVar.e(d.f11365a);
        kVar.d(d.f11366b);
        kVar.c(d.f11367c);
        kVar.b(d.f11368d);
    }
}
