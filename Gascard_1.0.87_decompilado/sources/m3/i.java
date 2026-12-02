package m3;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i implements e3.r {

    /* renamed from: a, reason: collision with root package name */
    public static final i f11735a = new Object();

    @Override // e3.r
    public final Class a() {
        return g.class;
    }

    @Override // e3.r
    public final Object b(e3.m mVar) {
        if (((e3.p) mVar.f7338Q) != null) {
            Iterator it = ((ConcurrentMap) mVar.f7337M).values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((List) it.next()).iterator();
                while (it2.hasNext()) {
                }
            }
            return new Object();
        }
        throw new GeneralSecurityException("no primary in primitive set");
    }

    @Override // e3.r
    public final Class c() {
        return g.class;
    }
}
