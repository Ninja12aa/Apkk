package com.google.firebase.crashlytics.internal.common;

import android.os.Looper;
import com.google.android.gms.tasks.Continuation;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class e0 {

    /* renamed from: a, reason: collision with root package name */
    private static final ExecutorService f10394a = r.c("awaitEvenIfOnMainThread task continuation executor");

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Continuation {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.android.gms.tasks.d f10395a;

        a(com.google.android.gms.tasks.d dVar) {
            this.f10395a = dVar;
        }

        @Override // com.google.android.gms.tasks.Continuation
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(com.google.android.gms.tasks.c cVar) {
            if (cVar.n()) {
                this.f10395a.e(cVar.j());
                return null;
            }
            this.f10395a.d(cVar.i());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Callable f10396b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ com.google.android.gms.tasks.d f10397e;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class a implements Continuation {
            a() {
            }

            @Override // com.google.android.gms.tasks.Continuation
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Void a(com.google.android.gms.tasks.c cVar) {
                if (cVar.n()) {
                    b.this.f10397e.c(cVar.j());
                    return null;
                }
                b.this.f10397e.b(cVar.i());
                return null;
            }
        }

        b(Callable callable, com.google.android.gms.tasks.d dVar) {
            this.f10396b = callable;
            this.f10397e = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ((com.google.android.gms.tasks.c) this.f10396b.call()).f(new a());
            } catch (Exception e6) {
                this.f10397e.b(e6);
            }
        }
    }

    public static /* synthetic */ Object a(CountDownLatch countDownLatch, com.google.android.gms.tasks.c cVar) {
        countDownLatch.countDown();
        return null;
    }

    public static Object b(com.google.android.gms.tasks.c cVar) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        cVar.g(f10394a, new Continuation() { // from class: com.google.firebase.crashlytics.internal.common.d0
            @Override // com.google.android.gms.tasks.Continuation
            public final Object a(com.google.android.gms.tasks.c cVar2) {
                return e0.a(countDownLatch, cVar2);
            }
        });
        if (Looper.getMainLooper() == Looper.myLooper()) {
            countDownLatch.await(4L, TimeUnit.SECONDS);
        } else {
            countDownLatch.await();
        }
        if (cVar.n()) {
            return cVar.j();
        }
        if (!cVar.l()) {
            if (cVar.m()) {
                throw new IllegalStateException(cVar.i());
            }
            throw new TimeoutException();
        }
        throw new CancellationException("Task is already canceled");
    }

    public static com.google.android.gms.tasks.c c(Executor executor, Callable callable) {
        com.google.android.gms.tasks.d dVar = new com.google.android.gms.tasks.d();
        executor.execute(new b(callable, dVar));
        return dVar.a();
    }

    public static com.google.android.gms.tasks.c d(com.google.android.gms.tasks.c cVar, com.google.android.gms.tasks.c cVar2) {
        com.google.android.gms.tasks.d dVar = new com.google.android.gms.tasks.d();
        a aVar = new a(dVar);
        cVar.f(aVar);
        cVar2.f(aVar);
        return dVar.a();
    }
}
