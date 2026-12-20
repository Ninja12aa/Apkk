package Vc;

import Fc.r;
import Hc.c;
import Hc.d;
import Tc.f;
import java.util.concurrent.Callable;
import p183l7.h;

/* JADX INFO: compiled from: RxJavaPlugins.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile h f8610a;

    private a() {
        throw new IllegalStateException("No instances!");
    }

    public static r a(Callable<r> callable) {
        try {
            r rVarCall = callable.call();
            io.reactivex.internal.functions.a.b(rVarCall, "Scheduler Callable result can't be null");
            return rVarCall;
        } catch (Throwable th) {
            throw f.c(th);
        }
    }

    public static void b(Throwable th) {
        h hVar = f8610a;
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else if (!(th instanceof d) && !(th instanceof c) && !(th instanceof IllegalStateException) && !(th instanceof NullPointerException) && !(th instanceof IllegalArgumentException) && !(th instanceof Hc.a)) {
            th = new Hc.f(th);
        }
        if (hVar != null) {
            try {
                hVar.accept(th);
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
            }
        }
        th.printStackTrace();
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }
}
