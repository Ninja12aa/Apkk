package com.google.android.gms.tasks;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class f {
    public static Object a(c cVar) {
        t1.e.k();
        t1.e.i();
        t1.e.n(cVar, "Task must not be null");
        if (cVar.m()) {
            return h(cVar);
        }
        h hVar = new h(null);
        i(cVar, hVar);
        hVar.a();
        return h(cVar);
    }

    public static Object b(c cVar, long j6, TimeUnit timeUnit) {
        t1.e.k();
        t1.e.i();
        t1.e.n(cVar, "Task must not be null");
        t1.e.n(timeUnit, "TimeUnit must not be null");
        if (cVar.m()) {
            return h(cVar);
        }
        h hVar = new h(null);
        i(cVar, hVar);
        if (hVar.d(j6, timeUnit)) {
            return h(cVar);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    public static c c(Executor executor, Callable callable) {
        t1.e.n(executor, "Executor must not be null");
        t1.e.n(callable, "Callback must not be null");
        a0 a0Var = new a0();
        executor.execute(new b0(a0Var, callable));
        return a0Var;
    }

    public static c d(Exception exc) {
        a0 a0Var = new a0();
        a0Var.q(exc);
        return a0Var;
    }

    public static c e(Object obj) {
        a0 a0Var = new a0();
        a0Var.r(obj);
        return a0Var;
    }

    public static c f(Collection collection) {
        if (collection != null && !collection.isEmpty()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (((c) it.next()) == null) {
                    throw new NullPointerException("null tasks are not accepted");
                }
            }
            a0 a0Var = new a0();
            i iVar = new i(collection.size(), a0Var);
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                i((c) it2.next(), iVar);
            }
            return a0Var;
        }
        return e(null);
    }

    public static c g(c... cVarArr) {
        if (cVarArr != null && cVarArr.length != 0) {
            return f(Arrays.asList(cVarArr));
        }
        return e(null);
    }

    private static Object h(c cVar) {
        if (cVar.n()) {
            return cVar.j();
        }
        if (cVar.l()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(cVar.i());
    }

    private static void i(c cVar, zzae zzaeVar) {
        Executor executor = e.f8954b;
        cVar.e(executor, zzaeVar);
        cVar.d(executor, zzaeVar);
        cVar.a(executor, zzaeVar);
    }
}
