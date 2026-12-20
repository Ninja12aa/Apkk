package ia;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import n9.n;

/* loaded from: classes3.dex */
public abstract class f0 {

    /* renamed from: a, reason: collision with root package name */
    private static final List f29392a;

    static {
        ga.d c10;
        List l10;
        c10 = ga.j.c(ServiceLoader.load(e0.class, e0.class.getClassLoader()).iterator());
        l10 = ga.l.l(c10);
        f29392a = l10;
    }

    public static final void a(r9.g gVar, Throwable th) {
        Iterator it = f29392a.iterator();
        while (it.hasNext()) {
            try {
                ((e0) it.next()).d(gVar, th);
            } catch (Throwable th2) {
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, g0.b(th, th2));
            }
        }
        Thread currentThread2 = Thread.currentThread();
        try {
            n.a aVar = n9.n.f31755a;
            n9.b.a(th, new q0(gVar));
            n9.n.a(n9.u.f31761a);
        } catch (Throwable th3) {
            n.a aVar2 = n9.n.f31755a;
            n9.n.a(n9.o.a(th3));
        }
        currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
    }
}
