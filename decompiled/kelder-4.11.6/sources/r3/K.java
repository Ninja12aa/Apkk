package r3;

import X2.F4;
import Y2.AbstractC0492o0;
import Y2.AbstractC0501p0;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* loaded from: classes.dex */
public abstract class K {
    public static C1697a a(ListenableFuture listenableFuture, Class cls, InterfaceC1721z interfaceC1721z, Executor executor) {
        int i5 = AbstractRunnableC1699c.f11653d0;
        C1697a c1697a = new C1697a(listenableFuture, cls, interfaceC1721z);
        listenableFuture.addListener(c1697a, AbstractC0492o0.a(executor, c1697a));
        return c1697a;
    }

    public static Object b(Future future) {
        if (future.isDone()) {
            return AbstractC0501p0.a(future);
        }
        throw new IllegalStateException(F4.a("Future was expected to be done: %s", future));
    }

    public static M c(Exception exc) {
        M m6 = new M();
        m6.n(exc);
        return m6;
    }

    public static N d(Object obj) {
        return obj == null ? N.f11627T : new N(obj);
    }

    public static ListenableFuture e(ListenableFuture listenableFuture) {
        if (listenableFuture.isDone()) {
            return listenableFuture;
        }
        J j = new J();
        j.f11625Z = listenableFuture;
        listenableFuture.addListener(j, C.f11609S);
        return j;
    }

    public static C1715t f(ListenableFuture listenableFuture, m3.d dVar, Executor executor) {
        int i5 = AbstractRunnableC1716u.f11690c0;
        C1715t c1715t = new C1715t(listenableFuture, dVar);
        listenableFuture.addListener(c1715t, AbstractC0492o0.a(executor, c1715t));
        return c1715t;
    }

    public static C1714s g(ListenableFuture listenableFuture, InterfaceC1721z interfaceC1721z, Executor executor) {
        int i5 = AbstractRunnableC1716u.f11690c0;
        executor.getClass();
        C1714s c1714s = new C1714s(listenableFuture, interfaceC1721z);
        listenableFuture.addListener(c1714s, AbstractC0492o0.a(executor, c1714s));
        return c1714s;
    }
}
