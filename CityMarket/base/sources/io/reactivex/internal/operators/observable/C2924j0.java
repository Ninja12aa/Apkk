package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableGroupBy.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2924j0<T, K, V> extends AbstractC2896a<T, Uc.b<K, V>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.n<? super T, ? extends K> f30055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ic.n<? super T, ? extends V> f30056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f30057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f30058e;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.j0$a */
    /* JADX INFO: compiled from: ObservableGroupBy.java */
    public static final class a<T, K, V> extends AtomicInteger implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final Object f30059i = new Object();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super Uc.b<K, V>> f30060a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.n<? super T, ? extends K> f30061b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Ic.n<? super T, ? extends V> f30062c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f30063d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f30064e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Gc.b f30066g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final AtomicBoolean f30067h = new AtomicBoolean();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final ConcurrentHashMap f30065f = new ConcurrentHashMap();

        public a(Fc.q<? super Uc.b<K, V>> qVar, Ic.n<? super T, ? extends K> nVar, Ic.n<? super T, ? extends V> nVar2, int i10, boolean z10) {
            this.f30060a = qVar;
            this.f30061b = nVar;
            this.f30062c = nVar2;
            this.f30063d = i10;
            this.f30064e = z10;
            lazySet(1);
        }

        @Override // Gc.b
        public final void dispose() {
            if (this.f30067h.compareAndSet(false, true) && decrementAndGet() == 0) {
                this.f30066g.dispose();
            }
        }

        @Override // Fc.q
        public final void onComplete() {
            ArrayList arrayList = new ArrayList(this.f30065f.values());
            this.f30065f.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                c<T, K> cVar = ((b) it.next()).f30068b;
                cVar.f30073e = true;
                cVar.a();
            }
            this.f30060a.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            ArrayList arrayList = new ArrayList(this.f30065f.values());
            this.f30065f.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                c<T, K> cVar = ((b) it.next()).f30068b;
                cVar.f30074f = th;
                cVar.f30073e = true;
                cVar.a();
            }
            this.f30060a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            try {
                Object objApply = this.f30061b.apply(t10);
                Object obj = objApply != null ? objApply : f30059i;
                ConcurrentHashMap concurrentHashMap = this.f30065f;
                b bVar = (b) concurrentHashMap.get(obj);
                if (bVar == null) {
                    if (this.f30067h.get()) {
                        return;
                    }
                    b bVar2 = new b(objApply, new c(this.f30063d, this, objApply, this.f30064e));
                    concurrentHashMap.put(obj, bVar2);
                    getAndIncrement();
                    this.f30060a.onNext(bVar2);
                    bVar = bVar2;
                }
                try {
                    V vApply = this.f30062c.apply(t10);
                    io.reactivex.internal.functions.a.b(vApply, "The value supplied is null");
                    c<T, K> cVar = bVar.f30068b;
                    cVar.f30070b.offer(vApply);
                    cVar.a();
                } catch (Throwable th) {
                    Hc.b.a(th);
                    this.f30066g.dispose();
                    onError(th);
                }
            } catch (Throwable th2) {
                Hc.b.a(th2);
                this.f30066g.dispose();
                onError(th2);
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f30066g, bVar)) {
                this.f30066g = bVar;
                this.f30060a.onSubscribe(this);
            }
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.j0$b */
    /* JADX INFO: compiled from: ObservableGroupBy.java */
    public static final class b<K, T> extends Uc.b<K, T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c<T, K> f30068b;

        public b(K k10, c<T, K> cVar) {
            super(k10);
            this.f30068b = cVar;
        }

        @Override // Fc.k
        public final void subscribeActual(Fc.q<? super T> qVar) {
            this.f30068b.subscribe(qVar);
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.j0$c */
    /* JADX INFO: compiled from: ObservableGroupBy.java */
    public static final class c<T, K> extends AtomicInteger implements Gc.b, Fc.o<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f30069a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Qc.c<T> f30070b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a<?, K, T> f30071c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f30072d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile boolean f30073e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Throwable f30074f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final AtomicBoolean f30075g = new AtomicBoolean();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final AtomicBoolean f30076h = new AtomicBoolean();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final AtomicReference<Fc.q<? super T>> f30077i = new AtomicReference<>();

        public c(int i10, a<?, K, T> aVar, K k10, boolean z10) {
            this.f30070b = new Qc.c<>(i10);
            this.f30071c = aVar;
            this.f30069a = k10;
            this.f30072d = z10;
        }

        public final void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            Qc.c<T> cVar = this.f30070b;
            boolean z10 = this.f30072d;
            Fc.q<? super T> qVar = this.f30077i.get();
            int iAddAndGet = 1;
            while (true) {
                if (qVar != null) {
                    while (true) {
                        boolean z11 = this.f30073e;
                        T tPoll = cVar.poll();
                        boolean z12 = tPoll == null;
                        boolean z13 = this.f30075g.get();
                        Qc.c<T> cVar2 = this.f30070b;
                        AtomicReference<Fc.q<? super T>> atomicReference = this.f30077i;
                        if (z13) {
                            cVar2.clear();
                            a<?, K, T> aVar = this.f30071c;
                            Object obj = this.f30069a;
                            aVar.getClass();
                            if (obj == null) {
                                obj = a.f30059i;
                            }
                            aVar.f30065f.remove(obj);
                            if (aVar.decrementAndGet() == 0) {
                                aVar.f30066g.dispose();
                            }
                            atomicReference.lazySet(null);
                            return;
                        }
                        if (z11) {
                            if (!z10) {
                                Throwable th = this.f30074f;
                                if (th != null) {
                                    cVar2.clear();
                                    atomicReference.lazySet(null);
                                    qVar.onError(th);
                                    return;
                                } else if (z12) {
                                    atomicReference.lazySet(null);
                                    qVar.onComplete();
                                    return;
                                }
                            } else if (z12) {
                                Throwable th2 = this.f30074f;
                                atomicReference.lazySet(null);
                                if (th2 != null) {
                                    qVar.onError(th2);
                                    return;
                                } else {
                                    qVar.onComplete();
                                    return;
                                }
                            }
                        }
                        if (z12) {
                            break;
                        } else {
                            qVar.onNext(tPoll);
                        }
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (qVar == null) {
                    qVar = this.f30077i.get();
                }
            }
        }

        @Override // Gc.b
        public final void dispose() {
            if (this.f30075g.compareAndSet(false, true) && getAndIncrement() == 0) {
                this.f30077i.lazySet(null);
                a<?, K, T> aVar = this.f30071c;
                aVar.getClass();
                Object obj = this.f30069a;
                if (obj == null) {
                    obj = a.f30059i;
                }
                aVar.f30065f.remove(obj);
                if (aVar.decrementAndGet() == 0) {
                    aVar.f30066g.dispose();
                }
            }
        }

        @Override // Fc.o
        public final void subscribe(Fc.q<? super T> qVar) {
            if (!this.f30076h.compareAndSet(false, true)) {
                EmptyDisposable.error(new IllegalStateException("Only one Observer allowed!"), qVar);
                return;
            }
            qVar.onSubscribe(this);
            AtomicReference<Fc.q<? super T>> atomicReference = this.f30077i;
            atomicReference.lazySet(qVar);
            if (this.f30075g.get()) {
                atomicReference.lazySet(null);
            } else {
                a();
            }
        }
    }

    public C2924j0(Fc.o<T> oVar, Ic.n<? super T, ? extends K> nVar, Ic.n<? super T, ? extends V> nVar2, int i10, boolean z10) {
        super(oVar);
        this.f30055b = nVar;
        this.f30056c = nVar2;
        this.f30057d = i10;
        this.f30058e = z10;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super Uc.b<K, V>> qVar) {
        this.f29856a.subscribe(new a(qVar, this.f30055b, this.f30056c, this.f30057d, this.f30058e));
    }
}
