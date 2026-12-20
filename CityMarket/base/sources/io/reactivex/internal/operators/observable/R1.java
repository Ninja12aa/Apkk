package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: ObservableWindow.java */
/* JADX INFO: loaded from: classes3.dex */
public final class R1<T> extends AbstractC2896a<T, Fc.k<T>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f29572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f29573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29574d;

    /* JADX INFO: compiled from: ObservableWindow.java */
    public static final class a<T> extends AtomicInteger implements Fc.q<T>, Gc.b, Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super Fc.k<T>> f29575a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f29576b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f29577c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f29578d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Gc.b f29579e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Xc.d<T> f29580f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile boolean f29581g;

        public a(Fc.q<? super Fc.k<T>> qVar, long j10, int i10) {
            this.f29575a = qVar;
            this.f29576b = j10;
            this.f29577c = i10;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29581g = true;
        }

        @Override // Fc.q
        public final void onComplete() {
            Xc.d<T> dVar = this.f29580f;
            if (dVar != null) {
                this.f29580f = null;
                dVar.onComplete();
            }
            this.f29575a.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            Xc.d<T> dVar = this.f29580f;
            if (dVar != null) {
                this.f29580f = null;
                dVar.onError(th);
            }
            this.f29575a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            Xc.d<T> dVar = this.f29580f;
            if (dVar == null && !this.f29581g) {
                Xc.d<T> dVar2 = new Xc.d<>(this.f29577c, this, true);
                this.f29580f = dVar2;
                this.f29575a.onNext(dVar2);
                dVar = dVar2;
            }
            if (dVar != null) {
                dVar.onNext(t10);
                long j10 = this.f29578d + 1;
                this.f29578d = j10;
                if (j10 >= this.f29576b) {
                    this.f29578d = 0L;
                    this.f29580f = null;
                    dVar.onComplete();
                    if (this.f29581g) {
                        this.f29579e.dispose();
                    }
                }
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29579e, bVar)) {
                this.f29579e = bVar;
                this.f29575a.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f29581g) {
                this.f29579e.dispose();
            }
        }
    }

    /* JADX INFO: compiled from: ObservableWindow.java */
    public static final class b<T> extends AtomicBoolean implements Fc.q<T>, Gc.b, Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super Fc.k<T>> f29582a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f29583b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f29584c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f29585d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f29587f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile boolean f29588g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f29589h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Gc.b f29590i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final AtomicInteger f29591j = new AtomicInteger();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ArrayDeque<Xc.d<T>> f29586e = new ArrayDeque<>();

        public b(Fc.q<? super Fc.k<T>> qVar, long j10, long j11, int i10) {
            this.f29582a = qVar;
            this.f29583b = j10;
            this.f29584c = j11;
            this.f29585d = i10;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29588g = true;
        }

        @Override // Fc.q
        public final void onComplete() {
            ArrayDeque<Xc.d<T>> arrayDeque = this.f29586e;
            while (!arrayDeque.isEmpty()) {
                arrayDeque.poll().onComplete();
            }
            this.f29582a.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            ArrayDeque<Xc.d<T>> arrayDeque = this.f29586e;
            while (!arrayDeque.isEmpty()) {
                arrayDeque.poll().onError(th);
            }
            this.f29582a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            ArrayDeque<Xc.d<T>> arrayDeque = this.f29586e;
            long j10 = this.f29587f;
            long j11 = this.f29584c;
            if (j10 % j11 == 0 && !this.f29588g) {
                this.f29591j.getAndIncrement();
                Xc.d<T> dVar = new Xc.d<>(this.f29585d, this, true);
                arrayDeque.offer(dVar);
                this.f29582a.onNext(dVar);
            }
            long j12 = this.f29589h + 1;
            Iterator<Xc.d<T>> it = arrayDeque.iterator();
            while (it.hasNext()) {
                it.next().onNext(t10);
            }
            if (j12 >= this.f29583b) {
                arrayDeque.poll().onComplete();
                if (arrayDeque.isEmpty() && this.f29588g) {
                    this.f29590i.dispose();
                    return;
                }
                this.f29589h = j12 - j11;
            } else {
                this.f29589h = j12;
            }
            this.f29587f = j10 + 1;
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29590i, bVar)) {
                this.f29590i = bVar;
                this.f29582a.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f29591j.decrementAndGet() == 0 && this.f29588g) {
                this.f29590i.dispose();
            }
        }
    }

    public R1(Fc.o<T> oVar, long j10, long j11, int i10) {
        super(oVar);
        this.f29572b = j10;
        this.f29573c = j11;
        this.f29574d = i10;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super Fc.k<T>> qVar) {
        long j10 = this.f29573c;
        long j11 = this.f29572b;
        Fc.o<T> oVar = this.f29856a;
        if (j11 == j10) {
            oVar.subscribe(new a(qVar, j11, this.f29574d));
            return;
        }
        oVar.subscribe(new b(qVar, this.f29572b, this.f29573c, this.f29574d));
    }
}
