package X2;

import android.os.Looper;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import k3.AbstractC1497j;
import k3.AbstractC1499l;
import k3.C1500m;
import k3.C1504q;

/* renamed from: X2.x4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0352x4 {
    public static Object a(AbstractC1497j abstractC1497j) {
        F2.C.g("Must not be called on the main application thread");
        Looper myLooper = Looper.myLooper();
        if (myLooper != null && Objects.equals(myLooper.getThread().getName(), "GoogleApiHandler")) {
            throw new IllegalStateException("Must not be called on GoogleApiHandler thread.");
        }
        F2.C.i(abstractC1497j, "Task must not be null");
        if (abstractC1497j.j()) {
            return h(abstractC1497j);
        }
        B2.j jVar = new B2.j();
        Executor executor = AbstractC1499l.f10497b;
        abstractC1497j.e(executor, jVar);
        abstractC1497j.d(executor, jVar);
        abstractC1497j.a(executor, jVar);
        jVar.f345S.await();
        return h(abstractC1497j);
    }

    public static Object b(AbstractC1497j abstractC1497j, long j, TimeUnit timeUnit) {
        F2.C.g("Must not be called on the main application thread");
        Looper myLooper = Looper.myLooper();
        if (myLooper != null && Objects.equals(myLooper.getThread().getName(), "GoogleApiHandler")) {
            throw new IllegalStateException("Must not be called on GoogleApiHandler thread.");
        }
        F2.C.i(abstractC1497j, "Task must not be null");
        F2.C.i(timeUnit, "TimeUnit must not be null");
        if (abstractC1497j.j()) {
            return h(abstractC1497j);
        }
        B2.j jVar = new B2.j();
        Executor executor = AbstractC1499l.f10497b;
        abstractC1497j.e(executor, jVar);
        abstractC1497j.d(executor, jVar);
        abstractC1497j.a(executor, jVar);
        if (jVar.f345S.await(j, timeUnit)) {
            return h(abstractC1497j);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    public static C1504q c(Executor executor, Callable callable) {
        F2.C.i(executor, "Executor must not be null");
        C1504q c1504q = new C1504q();
        executor.execute(new H.k(21, c1504q, callable));
        return c1504q;
    }

    public static C1504q d(Exception exc) {
        C1504q c1504q = new C1504q();
        c1504q.q(exc);
        return c1504q;
    }

    public static C1504q e(Object obj) {
        C1504q c1504q = new C1504q();
        c1504q.o(obj);
        return c1504q;
    }

    public static C1504q f(List list) {
        if (list == null || list.isEmpty()) {
            return e(null);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((AbstractC1497j) it.next()) == null) {
                throw new NullPointerException("null tasks are not accepted");
            }
        }
        C1504q c1504q = new C1504q();
        C1500m c1500m = new C1500m(list.size(), c1504q);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            AbstractC1497j abstractC1497j = (AbstractC1497j) it2.next();
            G.b bVar = AbstractC1499l.f10497b;
            abstractC1497j.e(bVar, c1500m);
            abstractC1497j.d(bVar, c1500m);
            abstractC1497j.a(bVar, c1500m);
        }
        return c1504q;
    }

    public static C1504q g(AbstractC1497j... abstractC1497jArr) {
        if (abstractC1497jArr.length == 0) {
            return e(Collections.EMPTY_LIST);
        }
        List asList = Arrays.asList(abstractC1497jArr);
        return (asList == null || asList.isEmpty()) ? e(Collections.EMPTY_LIST) : f(asList).g(AbstractC1499l.f10496a, new i1.n(4, asList));
    }

    public static Object h(AbstractC1497j abstractC1497j) {
        if (abstractC1497j.k()) {
            return abstractC1497j.i();
        }
        if (((C1504q) abstractC1497j).f10517d) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(abstractC1497j.h());
    }
}
