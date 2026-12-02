package O2;

import android.os.Looper;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.n6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0291n6 {
    public static Object a(b3.i iVar) {
        v2.v.f("Must not be called on the main application thread");
        Looper myLooper = Looper.myLooper();
        if (myLooper != null && Objects.equals(myLooper.getThread().getName(), "GoogleApiHandler")) {
            throw new IllegalStateException("Must not be called on GoogleApiHandler thread.");
        }
        v2.v.h("Task must not be null", iVar);
        if (iVar.f()) {
            return f(iVar);
        }
        A.j jVar = new A.j(24);
        Executor executor = b3.k.f6235b;
        iVar.b(executor, jVar);
        iVar.a(executor, jVar);
        b3.o oVar = (b3.o) iVar;
        oVar.f6245b.n(new b3.m(executor, (b3.c) jVar));
        oVar.t();
        ((CountDownLatch) jVar.f24L).await();
        return f(iVar);
    }

    public static Object b(b3.i iVar, long j) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        v2.v.f("Must not be called on the main application thread");
        Looper myLooper = Looper.myLooper();
        if (myLooper != null && Objects.equals(myLooper.getThread().getName(), "GoogleApiHandler")) {
            throw new IllegalStateException("Must not be called on GoogleApiHandler thread.");
        }
        v2.v.h("Task must not be null", iVar);
        v2.v.h("TimeUnit must not be null", timeUnit);
        if (iVar.f()) {
            return f(iVar);
        }
        A.j jVar = new A.j(24);
        Executor executor = b3.k.f6235b;
        iVar.b(executor, jVar);
        iVar.a(executor, jVar);
        b3.o oVar = (b3.o) iVar;
        oVar.f6245b.n(new b3.m(executor, (b3.c) jVar));
        oVar.t();
        if (((CountDownLatch) jVar.f24L).await(j, timeUnit)) {
            return f(iVar);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    public static b3.o c(Executor executor, Callable callable) {
        v2.v.h("Executor must not be null", executor);
        b3.o oVar = new b3.o();
        executor.execute(new RunnableC0225h0(oVar, 5, callable));
        return oVar;
    }

    public static b3.o d(Exception exc) {
        b3.o oVar = new b3.o();
        oVar.o(exc);
        return oVar;
    }

    public static b3.o e(Object obj) {
        b3.o oVar = new b3.o();
        oVar.p(obj);
        return oVar;
    }

    public static Object f(b3.i iVar) {
        if (iVar.g()) {
            return iVar.d();
        }
        if (((b3.o) iVar).f6247d) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(iVar.c());
    }
}
