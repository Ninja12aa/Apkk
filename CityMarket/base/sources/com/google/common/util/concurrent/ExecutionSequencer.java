package com.google.common.util.concurrent;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class ExecutionSequencer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference<ListenableFuture<Void>> f20997a = new AtomicReference<>(x.f21085b);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f20998b = new c(null);

    public enum RunningState {
        NOT_RUN,
        CANCELLED,
        STARTED
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class a<T> implements i<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f20999a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ i f21000b;

        public a(ExecutionSequencer executionSequencer, b bVar, i iVar) {
            this.f20999a = bVar;
            this.f21000b = iVar;
        }

        @Override // com.google.common.util.concurrent.i
        public final ListenableFuture<T> call() {
            int i10 = b.f21001e;
            b bVar = this.f20999a;
            bVar.getClass();
            if (bVar.compareAndSet(RunningState.NOT_RUN, RunningState.STARTED)) {
                return this.f21000b.call();
            }
            x.a<Object> aVar = x.a.f21088h;
            return aVar != null ? aVar : new x.a();
        }

        public final String toString() {
            return this.f21000b.toString();
        }
    }

    public static final class b extends AtomicReference<RunningState> implements Executor, Runnable {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final /* synthetic */ int f21001e = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ExecutionSequencer f21002a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Executor f21003b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Runnable f21004c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Thread f21005d;

        private b(Executor executor, ExecutionSequencer executionSequencer) {
            super(RunningState.NOT_RUN);
            this.f21003b = executor;
            this.f21002a = executionSequencer;
        }

        public /* synthetic */ b(Executor executor, ExecutionSequencer executionSequencer, n nVar) {
            this(executor, executionSequencer);
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            if (get() == RunningState.CANCELLED) {
                this.f21003b = null;
                this.f21002a = null;
                return;
            }
            this.f21005d = Thread.currentThread();
            try {
                ExecutionSequencer executionSequencer = this.f21002a;
                Objects.requireNonNull(executionSequencer);
                c cVar = executionSequencer.f20998b;
                if (cVar.f21006a == this.f21005d) {
                    this.f21002a = null;
                    com.google.common.base.o.n(cVar.f21007b == null);
                    cVar.f21007b = runnable;
                    Executor executor = this.f21003b;
                    Objects.requireNonNull(executor);
                    cVar.f21008c = executor;
                    this.f21003b = null;
                } else {
                    Executor executor2 = this.f21003b;
                    Objects.requireNonNull(executor2);
                    this.f21003b = null;
                    this.f21004c = runnable;
                    executor2.execute(this);
                }
            } finally {
                this.f21005d = null;
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            Executor executor;
            Thread threadCurrentThread = Thread.currentThread();
            n nVar = null;
            if (threadCurrentThread != this.f21005d) {
                Runnable runnable = this.f21004c;
                Objects.requireNonNull(runnable);
                this.f21004c = null;
                runnable.run();
                return;
            }
            c cVar = new c(nVar);
            cVar.f21006a = threadCurrentThread;
            ExecutionSequencer executionSequencer = this.f21002a;
            Objects.requireNonNull(executionSequencer);
            executionSequencer.f20998b = cVar;
            this.f21002a = null;
            try {
                Runnable runnable2 = this.f21004c;
                Objects.requireNonNull(runnable2);
                this.f21004c = null;
                runnable2.run();
                while (true) {
                    Runnable runnable3 = cVar.f21007b;
                    if (runnable3 == null || (executor = cVar.f21008c) == null) {
                        break;
                    }
                    cVar.f21007b = null;
                    cVar.f21008c = null;
                    executor.execute(runnable3);
                }
                cVar.f21006a = null;
            } catch (Throwable th) {
                cVar.f21006a = null;
                throw th;
            }
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Thread f21006a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Runnable f21007b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Executor f21008c;

        private c() {
        }

        public /* synthetic */ c(n nVar) {
            this();
        }
    }

    private ExecutionSequencer() {
    }

    public static ExecutionSequencer a() {
        return new ExecutionSequencer();
    }

    public final <T> ListenableFuture<T> b(i<T> iVar, Executor executor) {
        executor.getClass();
        final b bVar = new b(executor, this, null);
        a aVar = new a(this, bVar, iVar);
        final D dR = D.r();
        final ListenableFuture<Void> andSet = this.f20997a.getAndSet(dR);
        final E e10 = new E(aVar);
        andSet.c(e10, bVar);
        final ListenableFuture<T> listenableFutureD = t.d(e10);
        Runnable runnable = new Runnable() { // from class: com.google.common.util.concurrent.m
            @Override // java.lang.Runnable
            public final void run() {
                E e11 = e10;
                if (e11.isDone()) {
                    dR.p(andSet);
                } else if (listenableFutureD.isCancelled()) {
                    int i10 = ExecutionSequencer.b.f21001e;
                    if (bVar.compareAndSet(ExecutionSequencer.RunningState.NOT_RUN, ExecutionSequencer.RunningState.CANCELLED)) {
                        e11.cancel(false);
                    }
                }
            }
        };
        DirectExecutor directExecutor = DirectExecutor.INSTANCE;
        listenableFutureD.c(runnable, directExecutor);
        e10.c(runnable, directExecutor);
        return listenableFutureD;
    }
}
