package J4;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class p implements C4.n {

    /* renamed from: a, reason: collision with root package name */
    public static final Logger f3822a = Logger.getLogger(p.class.getName());

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f3823b = {0};

    /* renamed from: c, reason: collision with root package name */
    public static final p f3824c = new p();

    @Override // C4.n
    public final Class a() {
        return C4.j.class;
    }

    @Override // C4.n
    public final Object b(p2.b bVar) {
        Iterator it = ((ConcurrentHashMap) bVar.f14912b).values().iterator();
        while (it.hasNext()) {
            for (C4.l lVar : (List) it.next()) {
                C4.b bVar2 = lVar.f1108h;
                if (bVar2 instanceof n) {
                    n nVar = (n) bVar2;
                    byte[] bArr = lVar.f1103c;
                    P4.a a2 = P4.a.a(bArr == null ? null : Arrays.copyOf(bArr, bArr.length));
                    if (!a2.equals(nVar.b())) {
                        throw new GeneralSecurityException("Mac Key with parameters " + nVar.c() + " has wrong output prefix (" + nVar.b() + ") instead of (" + a2 + ")");
                    }
                }
            }
        }
        return new o(bVar);
    }

    @Override // C4.n
    public final Class c() {
        return C4.j.class;
    }
}
