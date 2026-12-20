package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.b1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableRefCount.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2901b1<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uc.a<? extends T> f29885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile Gc.a f29886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicInteger f29887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ReentrantLock f29888e;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.b1$a */
    /* JADX INFO: compiled from: ObservableRefCount.java */
    public final class a extends AtomicReference<Gc.b> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29889a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Gc.a f29890b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Gc.b f29891c;

        public a(Fc.q<? super T> qVar, Gc.a aVar, Gc.b bVar) {
            this.f29889a = qVar;
            this.f29890b = aVar;
            this.f29891c = bVar;
        }

        public final void a() {
            C2901b1.this.f29888e.lock();
            try {
                if (C2901b1.this.f29886c == this.f29890b) {
                    Uc.a<? extends T> aVar = C2901b1.this.f29885b;
                    if (aVar instanceof Gc.b) {
                        ((Gc.b) aVar).dispose();
                    }
                    C2901b1.this.f29886c.dispose();
                    C2901b1.this.f29886c = new Gc.a();
                    C2901b1.this.f29887d.set(0);
                }
            } finally {
                C2901b1.this.f29888e.unlock();
            }
        }

        @Override // Gc.b
        public final void dispose() {
            DisposableHelper.dispose(this);
            this.f29891c.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            a();
            this.f29889a.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            a();
            this.f29889a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            this.f29889a.onNext(t10);
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.b1$b */
    /* JADX INFO: compiled from: ObservableRefCount.java */
    public final class b implements Ic.f<Gc.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29893a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicBoolean f29894b;

        public b(Fc.q<? super T> qVar, AtomicBoolean atomicBoolean) {
            this.f29893a = qVar;
            this.f29894b = atomicBoolean;
        }

        @Override // Ic.f
        public final void accept(Gc.b bVar) {
            try {
                C2901b1.this.f29886c.a(bVar);
                C2901b1 c2901b1 = C2901b1.this;
                Fc.q<? super T> qVar = this.f29893a;
                Gc.a aVar = c2901b1.f29886c;
                c cVar = new c(aVar);
                io.reactivex.internal.functions.a.C0351a c0351a = io.reactivex.internal.functions.a.f29212a;
                a aVar2 = new a(qVar, aVar, new Gc.d(cVar));
                qVar.onSubscribe(aVar2);
                c2901b1.f29885b.subscribe(aVar2);
            } finally {
                C2901b1.this.f29888e.unlock();
                this.f29894b.set(false);
            }
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.b1$c */
    /* JADX INFO: compiled from: ObservableRefCount.java */
    public final class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Gc.a f29896a;

        public c(Gc.a aVar) {
            this.f29896a = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C2901b1.this.f29888e.lock();
            try {
                if (C2901b1.this.f29886c == this.f29896a && C2901b1.this.f29887d.decrementAndGet() == 0) {
                    Uc.a<? extends T> aVar = C2901b1.this.f29885b;
                    if (aVar instanceof Gc.b) {
                        ((Gc.b) aVar).dispose();
                    }
                    C2901b1.this.f29886c.dispose();
                    C2901b1.this.f29886c = new Gc.a();
                }
            } finally {
                C2901b1.this.f29888e.unlock();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2901b1(Uc.a<T> aVar) {
        super(aVar);
        this.f29886c = new Gc.a();
        this.f29887d = new AtomicInteger();
        this.f29888e = new ReentrantLock();
        this.f29885b = aVar;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        boolean z10;
        this.f29888e.lock();
        if (this.f29887d.incrementAndGet() == 1) {
            AtomicBoolean atomicBoolean = new AtomicBoolean(true);
            try {
                this.f29885b.a(new b(qVar, atomicBoolean));
                if (z10) {
                    return;
                } else {
                    return;
                }
            } finally {
                if (atomicBoolean.get()) {
                    this.f29888e.unlock();
                }
            }
        }
        try {
            Gc.a aVar = this.f29886c;
            c cVar = new c(aVar);
            io.reactivex.internal.functions.a.C0351a c0351a = io.reactivex.internal.functions.a.f29212a;
            a aVar2 = new a(qVar, aVar, new Gc.d(cVar));
            qVar.onSubscribe(aVar2);
            this.f29885b.subscribe(aVar2);
        } finally {
            this.f29888e.unlock();
        }
    }
}
