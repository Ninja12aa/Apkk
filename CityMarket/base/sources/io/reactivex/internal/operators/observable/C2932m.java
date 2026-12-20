package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableBufferBoundary.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2932m<T, U extends Collection<? super T>, Open, Close> extends AbstractC2896a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Callable<U> f30142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Fc.o<? extends Open> f30143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ic.n<? super Open, ? extends Fc.o<? extends Close>> f30144d;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.m$a */
    /* JADX INFO: compiled from: ObservableBufferBoundary.java */
    public static final class a<T, C extends Collection<? super T>, Open, Close> extends AtomicInteger implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super C> f30145a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Callable<C> f30146b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Fc.o<? extends Open> f30147c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Ic.n<? super Open, ? extends Fc.o<? extends Close>> f30148d;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public volatile boolean f30152h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public volatile boolean f30154j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public long f30155k;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final Qc.c<C> f30153i = new Qc.c<>(Fc.k.bufferSize());

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Gc.a f30149e = new Gc.a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final AtomicReference<Gc.b> f30150f = new AtomicReference<>();

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public LinkedHashMap f30156l = new LinkedHashMap();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Tc.b f30151g = new Tc.b();

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableBufferBoundary.java */
        public static final class C0367a<Open> extends AtomicReference<Gc.b> implements Fc.q<Open>, Gc.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final a<?, ?, Open, ?> f30157a;

            public C0367a(a<?, ?, Open, ?> aVar) {
                this.f30157a = aVar;
            }

            @Override // Gc.b
            public final void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override // Fc.q
            public final void onComplete() {
                lazySet(DisposableHelper.DISPOSED);
                a<?, ?, Open, ?> aVar = this.f30157a;
                aVar.f30149e.c(this);
                if (aVar.f30149e.d() == 0) {
                    DisposableHelper.dispose(aVar.f30150f);
                    aVar.f30152h = true;
                    aVar.b();
                }
            }

            @Override // Fc.q
            public final void onError(Throwable th) {
                lazySet(DisposableHelper.DISPOSED);
                a<?, ?, Open, ?> aVar = this.f30157a;
                DisposableHelper.dispose(aVar.f30150f);
                aVar.f30149e.c(this);
                aVar.onError(th);
            }

            @Override // Fc.q
            public final void onNext(Open open) {
                a<?, ?, Open, ?> aVar = this.f30157a;
                aVar.getClass();
                try {
                    C cCall = aVar.f30146b.call();
                    io.reactivex.internal.functions.a.b(cCall, "The bufferSupplier returned a null Collection");
                    C c10 = cCall;
                    Fc.o<? extends Object> oVarApply = aVar.f30148d.apply(open);
                    io.reactivex.internal.functions.a.b(oVarApply, "The bufferClose returned a null ObservableSource");
                    Fc.o<? extends Object> oVar = oVarApply;
                    long j10 = aVar.f30155k;
                    aVar.f30155k = 1 + j10;
                    synchronized (aVar) {
                        try {
                            LinkedHashMap linkedHashMap = aVar.f30156l;
                            if (linkedHashMap != null) {
                                linkedHashMap.put(Long.valueOf(j10), c10);
                                b bVar = new b(aVar, j10);
                                aVar.f30149e.a(bVar);
                                oVar.subscribe(bVar);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    Hc.b.a(th2);
                    DisposableHelper.dispose(aVar.f30150f);
                    aVar.onError(th2);
                }
            }

            @Override // Fc.q
            public final void onSubscribe(Gc.b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }
        }

        public a(Fc.q<? super C> qVar, Fc.o<? extends Open> oVar, Ic.n<? super Open, ? extends Fc.o<? extends Close>> nVar, Callable<C> callable) {
            this.f30145a = qVar;
            this.f30146b = callable;
            this.f30147c = oVar;
            this.f30148d = nVar;
        }

        public final void a(b<T, C> bVar, long j10) {
            boolean z10;
            this.f30149e.c(bVar);
            if (this.f30149e.d() == 0) {
                DisposableHelper.dispose(this.f30150f);
                z10 = true;
            } else {
                z10 = false;
            }
            synchronized (this) {
                try {
                    LinkedHashMap linkedHashMap = this.f30156l;
                    if (linkedHashMap == null) {
                        return;
                    }
                    this.f30153i.offer((C) linkedHashMap.remove(Long.valueOf(j10)));
                    if (z10) {
                        this.f30152h = true;
                    }
                    b();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            Fc.q<? super C> qVar = this.f30145a;
            Qc.c<C> cVar = this.f30153i;
            int iAddAndGet = 1;
            while (!this.f30154j) {
                boolean z10 = this.f30152h;
                if (z10 && this.f30151g.get() != null) {
                    cVar.clear();
                    Tc.b bVar = this.f30151g;
                    bVar.getClass();
                    qVar.onError(Tc.f.b(bVar));
                    return;
                }
                C cPoll = cVar.poll();
                boolean z11 = cPoll == null;
                if (z10 && z11) {
                    qVar.onComplete();
                    return;
                } else if (z11) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    qVar.onNext(cPoll);
                }
            }
            cVar.clear();
        }

        @Override // Gc.b
        public final void dispose() {
            if (DisposableHelper.dispose(this.f30150f)) {
                this.f30154j = true;
                this.f30149e.dispose();
                synchronized (this) {
                    this.f30156l = null;
                }
                if (getAndIncrement() != 0) {
                    this.f30153i.clear();
                }
            }
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f30149e.dispose();
            synchronized (this) {
                try {
                    LinkedHashMap linkedHashMap = this.f30156l;
                    if (linkedHashMap == null) {
                        return;
                    }
                    Iterator it = linkedHashMap.values().iterator();
                    while (it.hasNext()) {
                        this.f30153i.offer((C) ((Collection) it.next()));
                    }
                    this.f30156l = null;
                    this.f30152h = true;
                    b();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            Tc.b bVar = this.f30151g;
            bVar.getClass();
            if (!Tc.f.a(bVar, th)) {
                Vc.a.b(th);
                return;
            }
            this.f30149e.dispose();
            synchronized (this) {
                this.f30156l = null;
            }
            this.f30152h = true;
            b();
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            synchronized (this) {
                try {
                    LinkedHashMap linkedHashMap = this.f30156l;
                    if (linkedHashMap == null) {
                        return;
                    }
                    Iterator it = linkedHashMap.values().iterator();
                    while (it.hasNext()) {
                        ((Collection) it.next()).add(t10);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.setOnce(this.f30150f, bVar)) {
                C0367a c0367a = new C0367a(this);
                this.f30149e.a(c0367a);
                this.f30147c.subscribe(c0367a);
            }
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.m$b */
    /* JADX INFO: compiled from: ObservableBufferBoundary.java */
    public static final class b<T, C extends Collection<? super T>> extends AtomicReference<Gc.b> implements Fc.q<Object>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a<T, C, ?, ?> f30158a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f30159b;

        public b(a<T, C, ?, ?> aVar, long j10) {
            this.f30158a = aVar;
            this.f30159b = j10;
        }

        @Override // Gc.b
        public final void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // Fc.q
        public final void onComplete() {
            Gc.b bVar = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (bVar != disposableHelper) {
                lazySet(disposableHelper);
                this.f30158a.a(this, this.f30159b);
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            Gc.b bVar = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (bVar == disposableHelper) {
                Vc.a.b(th);
                return;
            }
            lazySet(disposableHelper);
            a<T, C, ?, ?> aVar = this.f30158a;
            DisposableHelper.dispose(aVar.f30150f);
            aVar.f30149e.c(this);
            aVar.onError(th);
        }

        @Override // Fc.q
        public final void onNext(Object obj) {
            Gc.b bVar = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (bVar != disposableHelper) {
                lazySet(disposableHelper);
                bVar.dispose();
                this.f30158a.a(this, this.f30159b);
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }
    }

    public C2932m(Fc.o<T> oVar, Fc.o<? extends Open> oVar2, Ic.n<? super Open, ? extends Fc.o<? extends Close>> nVar, Callable<U> callable) {
        super(oVar);
        this.f30143c = oVar2;
        this.f30144d = nVar;
        this.f30142b = callable;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super U> qVar) {
        a aVar = new a(qVar, this.f30143c, this.f30144d, this.f30142b);
        qVar.onSubscribe(aVar);
        this.f29856a.subscribe(aVar);
    }
}
