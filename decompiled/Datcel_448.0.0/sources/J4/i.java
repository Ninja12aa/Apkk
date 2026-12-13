package J4;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class i implements C4.n {

    /* renamed from: a, reason: collision with root package name */
    public static final i f3808a = new i();

    @Override // C4.n
    public final Class a() {
        return g.class;
    }

    @Override // C4.n
    public final Object b(p2.b bVar) {
        if (((C4.l) bVar.f14913c) == null) {
            throw new GeneralSecurityException("no primary in primitive set");
        }
        Iterator it = ((ConcurrentHashMap) bVar.f14912b).values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            while (it2.hasNext()) {
            }
        }
        return new h();
    }

    @Override // C4.n
    public final Class c() {
        return g.class;
    }
}
