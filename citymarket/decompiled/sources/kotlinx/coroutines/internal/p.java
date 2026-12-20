package kotlinx.coroutines.internal;

import ia.t1;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;

/* loaded from: classes3.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public static final p f30372a;

    /* renamed from: b, reason: collision with root package name */
    private static final boolean f30373b = false;

    /* renamed from: c, reason: collision with root package name */
    public static final t1 f30374c;

    static {
        p pVar = new p();
        f30372a = pVar;
        x.e("kotlinx.coroutines.fast.service.loader", true);
        f30374c = pVar.a();
    }

    private p() {
    }

    private final t1 a() {
        ga.d c10;
        List l10;
        Object next;
        t1 e10;
        try {
            if (f30373b) {
                l10 = f.f30348a.c();
            } else {
                c10 = ga.j.c(ServiceLoader.load(o.class, o.class.getClassLoader()).iterator());
                l10 = ga.l.l(c10);
            }
            Iterator it = l10.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int c11 = ((o) next).c();
                    do {
                        Object next2 = it.next();
                        int c12 = ((o) next2).c();
                        if (c11 < c12) {
                            next = next2;
                            c11 = c12;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            o oVar = (o) next;
            return (oVar == null || (e10 = q.e(oVar, l10)) == null) ? q.b(null, null, 3, null) : e10;
        } catch (Throwable th) {
            return q.b(th, null, 2, null);
        }
    }
}
