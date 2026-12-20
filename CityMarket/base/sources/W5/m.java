package W5;

import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class m {
    private m() {
    }

    public static <TResult> TResult a(@NonNull Task<TResult> task) throws InterruptedException {
        C3247p.g("Must not be called on the main application thread");
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null && Objects.equals(looperMyLooper.getThread().getName(), "GoogleApiHandler")) {
            throw new IllegalStateException("Must not be called on GoogleApiHandler thread.");
        }
        C3247p.i(task, "Task must not be null");
        if (task.k()) {
            return (TResult) g(task);
        }
        o oVar = new o(null);
        I i10 = C1247l.f8922b;
        task.f(i10, oVar);
        task.d(i10, oVar);
        task.a(i10, oVar);
        oVar.f8924a.await();
        return (TResult) g(task);
    }

    public static <TResult> TResult b(@NonNull Task<TResult> task, long j10, @NonNull TimeUnit timeUnit) throws TimeoutException {
        C3247p.g("Must not be called on the main application thread");
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null && Objects.equals(looperMyLooper.getThread().getName(), "GoogleApiHandler")) {
            throw new IllegalStateException("Must not be called on GoogleApiHandler thread.");
        }
        C3247p.i(task, "Task must not be null");
        C3247p.i(timeUnit, "TimeUnit must not be null");
        if (task.k()) {
            return (TResult) g(task);
        }
        o oVar = new o(null);
        I i10 = C1247l.f8922b;
        task.f(i10, oVar);
        task.d(i10, oVar);
        task.a(i10, oVar);
        if (oVar.f8924a.await(j10, timeUnit)) {
            return (TResult) g(task);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    @NonNull
    @Deprecated
    public static K c(@NonNull Executor executor, @NonNull Callable callable) {
        C3247p.i(executor, "Executor must not be null");
        K k10 = new K();
        executor.execute(new L(k10, callable));
        return k10;
    }

    @NonNull
    public static K d(@NonNull Exception exc) {
        K k10 = new K();
        k10.p(exc);
        return k10;
    }

    @NonNull
    public static K e(Object obj) {
        K k10 = new K();
        k10.n(obj);
        return k10;
    }

    @NonNull
    public static K f(List list) {
        if (list == null || list.isEmpty()) {
            return e(null);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((Task) it.next()) == null) {
                throw new NullPointerException("null tasks are not accepted");
            }
        }
        K k10 = new K();
        p pVar = new p(list.size(), k10);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Task task = (Task) it2.next();
            I i10 = C1247l.f8922b;
            task.f(i10, pVar);
            task.d(i10, pVar);
            task.a(i10, pVar);
        }
        return k10;
    }

    public static Object g(@NonNull Task task) throws ExecutionException {
        if (task.isSuccessful()) {
            return task.getResult();
        }
        if (task.j()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(task.getException());
    }
}
