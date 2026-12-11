package com.google.firebase.crashlytics.internal.concurrency;

import B.J;
import H1.RunnableC0146c;
import X2.AbstractC0352x4;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import k3.AbstractC1497j;
import k3.C1504q;
import k3.InterfaceC1489b;
import k3.InterfaceC1496i;

/* loaded from: classes.dex */
public class CrashlyticsWorker implements Executor {
    private final ExecutorService executor;
    private final Object tailLock = new Object();
    private AbstractC1497j tail = AbstractC0352x4.e(null);

    public CrashlyticsWorker(ExecutorService executorService) {
        this.executor = executorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$await$6() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ AbstractC1497j lambda$submit$0(Callable callable, AbstractC1497j abstractC1497j) {
        return AbstractC0352x4.e(callable.call());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ AbstractC1497j lambda$submit$1(Runnable runnable, AbstractC1497j abstractC1497j) {
        runnable.run();
        return AbstractC0352x4.e(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ AbstractC1497j lambda$submitTask$2(Callable callable, AbstractC1497j abstractC1497j) {
        return (AbstractC1497j) callable.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ AbstractC1497j lambda$submitTask$3(Callable callable, AbstractC1497j abstractC1497j) {
        return (AbstractC1497j) callable.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ AbstractC1497j lambda$submitTaskOnSuccess$4(Callable callable, AbstractC1497j abstractC1497j) {
        return (AbstractC1497j) callable.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static AbstractC1497j lambda$submitTaskOnSuccess$5(InterfaceC1496i interfaceC1496i, AbstractC1497j abstractC1497j) {
        if (abstractC1497j.k()) {
            return interfaceC1496i.then(abstractC1497j.i());
        }
        if (abstractC1497j.h() != null) {
            return AbstractC0352x4.d(abstractC1497j.h());
        }
        C1504q c1504q = new C1504q();
        c1504q.r();
        return c1504q;
    }

    public void await() {
        AbstractC0352x4.b(submit(new RunnableC0146c(17)), 30L, TimeUnit.SECONDS);
        Thread.sleep(1L);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.executor.execute(runnable);
    }

    public ExecutorService getExecutor() {
        return this.executor;
    }

    public <T> AbstractC1497j submit(Callable<T> callable) {
        C1504q g2;
        synchronized (this.tailLock) {
            g2 = this.tail.g(this.executor, new a(callable, 0));
            this.tail = g2;
        }
        return g2;
    }

    public <T> AbstractC1497j submitTask(Callable<AbstractC1497j> callable) {
        C1504q g2;
        synchronized (this.tailLock) {
            g2 = this.tail.g(this.executor, new a(callable, 1));
            this.tail = g2;
        }
        return g2;
    }

    public <T, R> AbstractC1497j submitTaskOnSuccess(Callable<AbstractC1497j> callable, InterfaceC1496i interfaceC1496i) {
        C1504q g2;
        synchronized (this.tailLock) {
            g2 = this.tail.g(this.executor, new a(callable, 3)).g(this.executor, new J(25, interfaceC1496i));
            this.tail = g2;
        }
        return g2;
    }

    public AbstractC1497j submit(Runnable runnable) {
        C1504q g2;
        synchronized (this.tailLock) {
            g2 = this.tail.g(this.executor, new J(24, runnable));
            this.tail = g2;
        }
        return g2;
    }

    public <T, R> AbstractC1497j submitTask(Callable<AbstractC1497j> callable, InterfaceC1489b interfaceC1489b) {
        C1504q g2;
        synchronized (this.tailLock) {
            g2 = this.tail.g(this.executor, new a(callable, 2)).g(this.executor, interfaceC1489b);
            this.tail = g2;
        }
        return g2;
    }
}
