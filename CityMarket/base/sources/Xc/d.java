package Xc;

import Fc.q;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: UnicastSubject.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d<T> extends c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Qc.c<T> f9836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference<q<? super T>> f9837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference<Runnable> f9838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f9839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f9840e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f9841f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Throwable f9842g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f9843h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f9844i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f9845j;

    /* JADX INFO: compiled from: UnicastSubject.java */
    public final class a extends Lc.b<T> {
        public a() {
        }

        @Override // Kc.f
        public final void clear() {
            d.this.f9836a.clear();
        }

        @Override // Gc.b
        public final void dispose() {
            if (d.this.f9840e) {
                return;
            }
            d.this.f9840e = true;
            d.this.b();
            d.this.f9837b.lazySet(null);
            if (d.this.f9844i.getAndIncrement() == 0) {
                d.this.f9837b.lazySet(null);
                d.this.f9836a.clear();
            }
        }

        @Override // Kc.f
        public final boolean isEmpty() {
            return d.this.f9836a.isEmpty();
        }

        @Override // Kc.f
        public final T poll() {
            return d.this.f9836a.poll();
        }

        @Override // Kc.c
        public final int requestFusion(int i10) {
            d.this.f9845j = true;
            return 2;
        }
    }

    public d(int i10, Runnable runnable) {
        this(i10, runnable, true);
    }

    public d(int i10, Runnable runnable, boolean z10) {
        io.reactivex.internal.functions.a.c(i10, "capacityHint");
        this.f9836a = new Qc.c<>(i10);
        io.reactivex.internal.functions.a.b(runnable, "onTerminate");
        this.f9838c = new AtomicReference<>(runnable);
        this.f9839d = z10;
        this.f9837b = new AtomicReference<>();
        this.f9843h = new AtomicBoolean();
        this.f9844i = new a();
    }

    public d(int i10, boolean z10) {
        io.reactivex.internal.functions.a.c(i10, "capacityHint");
        this.f9836a = new Qc.c<>(i10);
        this.f9838c = new AtomicReference<>();
        this.f9839d = z10;
        this.f9837b = new AtomicReference<>();
        this.f9843h = new AtomicBoolean();
        this.f9844i = new a();
    }

    public static <T> d<T> a(int i10) {
        return new d<>(i10, true);
    }

    public final void b() {
        AtomicReference<Runnable> atomicReference = this.f9838c;
        Runnable runnable = atomicReference.get();
        if (runnable != null) {
            while (!atomicReference.compareAndSet(runnable, null)) {
                if (atomicReference.get() != runnable) {
                    return;
                }
            }
            runnable.run();
        }
    }

    public final void c() {
        Throwable th;
        if (this.f9844i.getAndIncrement() != 0) {
            return;
        }
        q<? super T> qVar = this.f9837b.get();
        int iAddAndGet = 1;
        int iAddAndGet2 = 1;
        while (qVar == null) {
            iAddAndGet2 = this.f9844i.addAndGet(-iAddAndGet2);
            if (iAddAndGet2 == 0) {
                return;
            } else {
                qVar = this.f9837b.get();
            }
        }
        if (this.f9845j) {
            Qc.c<T> cVar = this.f9836a;
            boolean z10 = this.f9839d;
            while (!this.f9840e) {
                boolean z11 = this.f9841f;
                if (!z10 && z11 && (th = this.f9842g) != null) {
                    this.f9837b.lazySet(null);
                    cVar.clear();
                    qVar.onError(th);
                    return;
                }
                qVar.onNext(null);
                if (z11) {
                    this.f9837b.lazySet(null);
                    Throwable th2 = this.f9842g;
                    if (th2 != null) {
                        qVar.onError(th2);
                        return;
                    } else {
                        qVar.onComplete();
                        return;
                    }
                }
                iAddAndGet = this.f9844i.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            this.f9837b.lazySet(null);
            cVar.clear();
            return;
        }
        Qc.c<T> cVar2 = this.f9836a;
        boolean z12 = this.f9839d;
        boolean z13 = true;
        int iAddAndGet3 = 1;
        while (!this.f9840e) {
            boolean z14 = this.f9841f;
            T tPoll = this.f9836a.poll();
            boolean z15 = tPoll == null;
            if (z14) {
                if (!z12 && z13) {
                    Throwable th3 = this.f9842g;
                    if (th3 != null) {
                        this.f9837b.lazySet(null);
                        cVar2.clear();
                        qVar.onError(th3);
                        return;
                    }
                    z13 = false;
                }
                if (z15) {
                    this.f9837b.lazySet(null);
                    Throwable th4 = this.f9842g;
                    if (th4 != null) {
                        qVar.onError(th4);
                        return;
                    } else {
                        qVar.onComplete();
                        return;
                    }
                }
            }
            if (z15) {
                iAddAndGet3 = this.f9844i.addAndGet(-iAddAndGet3);
                if (iAddAndGet3 == 0) {
                    return;
                }
            } else {
                qVar.onNext(tPoll);
            }
        }
        this.f9837b.lazySet(null);
        cVar2.clear();
    }

    @Override // Fc.q
    public final void onComplete() {
        if (this.f9841f || this.f9840e) {
            return;
        }
        this.f9841f = true;
        b();
        c();
    }

    @Override // Fc.q
    public final void onError(Throwable th) {
        io.reactivex.internal.functions.a.b(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f9841f || this.f9840e) {
            Vc.a.b(th);
            return;
        }
        this.f9842g = th;
        this.f9841f = true;
        b();
        c();
    }

    @Override // Fc.q
    public final void onNext(T t10) {
        io.reactivex.internal.functions.a.b(t10, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f9841f || this.f9840e) {
            return;
        }
        this.f9836a.offer(t10);
        c();
    }

    @Override // Fc.q
    public final void onSubscribe(Gc.b bVar) {
        if (this.f9841f || this.f9840e) {
            bVar.dispose();
        }
    }

    @Override // Fc.k
    public final void subscribeActual(q<? super T> qVar) {
        if (this.f9843h.get() || !this.f9843h.compareAndSet(false, true)) {
            EmptyDisposable.error(new IllegalStateException("Only a single observer allowed."), qVar);
            return;
        }
        qVar.onSubscribe(this.f9844i);
        this.f9837b.lazySet(qVar);
        if (this.f9840e) {
            this.f9837b.lazySet(null);
        } else {
            c();
        }
    }
}
