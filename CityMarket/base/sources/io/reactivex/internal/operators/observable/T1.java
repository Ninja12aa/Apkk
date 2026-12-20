package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableWindowBoundarySelector.java */
/* JADX INFO: loaded from: classes3.dex */
public final class T1<T, B, V> extends AbstractC2896a<T, Fc.k<T>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Fc.o<B> f29629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ic.n<? super B, ? extends Fc.o<V>> f29630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29631d;

    /* JADX INFO: compiled from: ObservableWindowBoundarySelector.java */
    public static final class a<T, V> extends io.reactivex.observers.b<V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c<T, ?, V> f29632b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Xc.d<T> f29633c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f29634d;

        public a(c<T, ?, V> cVar, Xc.d<T> dVar) {
            this.f29632b = cVar;
            this.f29633c = dVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // Fc.q
        public final void onComplete() {
            if (this.f29634d) {
                return;
            }
            this.f29634d = true;
            c<T, ?, V> cVar = this.f29632b;
            cVar.f29639j.c(this);
            cVar.f4626c.offer((U) new d(this.f29633c, null));
            if (cVar.b()) {
                cVar.f();
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (this.f29634d) {
                Vc.a.b(th);
                return;
            }
            this.f29634d = true;
            c<T, ?, V> cVar = this.f29632b;
            cVar.f29640k.dispose();
            cVar.f29639j.dispose();
            cVar.onError(th);
        }

        @Override // Fc.q
        public final void onNext(V v10) {
            dispose();
            onComplete();
        }
    }

    /* JADX INFO: compiled from: ObservableWindowBoundarySelector.java */
    public static final class b<T, B> extends io.reactivex.observers.b<B> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c<T, B, ?> f29635b;

        public b(c<T, B, ?> cVar) {
            this.f29635b = cVar;
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f29635b.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            c<T, B, ?> cVar = this.f29635b;
            cVar.f29640k.dispose();
            cVar.f29639j.dispose();
            cVar.onError(th);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // Fc.q
        public final void onNext(B b10) {
            c<T, B, ?> cVar = this.f29635b;
            cVar.getClass();
            cVar.f4626c.offer((U) new d(null, b10));
            if (cVar.b()) {
                cVar.f();
            }
        }
    }

    /* JADX INFO: compiled from: ObservableWindowBoundarySelector.java */
    public static final class c<T, B, V> extends Lc.q<T, Object, Fc.k<T>> implements Gc.b {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Fc.o<B> f29636g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Ic.n<? super B, ? extends Fc.o<V>> f29637h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f29638i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final Gc.a f29639j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Gc.b f29640k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final AtomicReference<Gc.b> f29641l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final ArrayList f29642m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final AtomicLong f29643n;

        public c(Fc.q<? super Fc.k<T>> qVar, Fc.o<B> oVar, Ic.n<? super B, ? extends Fc.o<V>> nVar, int i10) {
            super(qVar, new Qc.a());
            this.f29641l = new AtomicReference<>();
            AtomicLong atomicLong = new AtomicLong();
            this.f29643n = atomicLong;
            this.f29636g = oVar;
            this.f29637h = nVar;
            this.f29638i = i10;
            this.f29639j = new Gc.a();
            this.f29642m = new ArrayList();
            atomicLong.lazySet(1L);
        }

        @Override // Lc.q
        public final void a(Fc.q<? super Fc.k<T>> qVar, Object obj) {
        }

        @Override // Gc.b
        public final void dispose() {
            this.f4627d = true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void f() {
            Qc.a aVar = (Qc.a) this.f4626c;
            Fc.q<? super V> qVar = this.f4625b;
            ArrayList arrayList = this.f29642m;
            int iAddAndGet = 1;
            while (true) {
                boolean z10 = this.f4628e;
                Object objPoll = aVar.poll();
                boolean z11 = objPoll == null;
                if (z10 && z11) {
                    this.f29639j.dispose();
                    DisposableHelper.dispose(this.f29641l);
                    Throwable th = this.f4629f;
                    if (th != null) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((Xc.d) it.next()).onError(th);
                        }
                    } else {
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            ((Xc.d) it2.next()).onComplete();
                        }
                    }
                    arrayList.clear();
                    return;
                }
                if (z11) {
                    iAddAndGet = this.f4630a.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else if (objPoll instanceof d) {
                    d dVar = (d) objPoll;
                    Xc.d<T> dVar2 = dVar.f29644a;
                    if (dVar2 != null) {
                        if (arrayList.remove(dVar2)) {
                            dVar.f29644a.onComplete();
                            if (this.f29643n.decrementAndGet() == 0) {
                                this.f29639j.dispose();
                                DisposableHelper.dispose(this.f29641l);
                                return;
                            }
                        } else {
                            continue;
                        }
                    } else if (!this.f4627d) {
                        Xc.d dVarA = Xc.d.a(this.f29638i);
                        arrayList.add(dVarA);
                        qVar.onNext(dVarA);
                        try {
                            Fc.o<V> oVarApply = this.f29637h.apply(dVar.f29645b);
                            io.reactivex.internal.functions.a.b(oVarApply, "The ObservableSource supplied is null");
                            Fc.o<V> oVar = oVarApply;
                            a aVar2 = new a(this, dVarA);
                            if (this.f29639j.a(aVar2)) {
                                this.f29643n.getAndIncrement();
                                oVar.subscribe(aVar2);
                            }
                        } catch (Throwable th2) {
                            Hc.b.a(th2);
                            this.f4627d = true;
                            qVar.onError(th2);
                        }
                    }
                } else {
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        ((Xc.d) it3.next()).onNext(NotificationLite.getValue(objPoll));
                    }
                }
            }
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f4628e) {
                return;
            }
            this.f4628e = true;
            if (b()) {
                f();
            }
            if (this.f29643n.decrementAndGet() == 0) {
                this.f29639j.dispose();
            }
            this.f4625b.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (this.f4628e) {
                Vc.a.b(th);
                return;
            }
            this.f4629f = th;
            this.f4628e = true;
            if (b()) {
                f();
            }
            if (this.f29643n.decrementAndGet() == 0) {
                this.f29639j.dispose();
            }
            this.f4625b.onError(th);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // Fc.q
        public final void onNext(T t10) {
            if (c()) {
                Iterator it = this.f29642m.iterator();
                while (it.hasNext()) {
                    ((Xc.d) it.next()).onNext(t10);
                }
                if (this.f4630a.addAndGet(-1) == 0) {
                    return;
                }
            } else {
                this.f4626c.offer((U) NotificationLite.next(t10));
                if (!b()) {
                    return;
                }
            }
            f();
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29640k, bVar)) {
                this.f29640k = bVar;
                this.f4625b.onSubscribe(this);
                if (this.f4627d) {
                    return;
                }
                b bVar2 = new b(this);
                AtomicReference<Gc.b> atomicReference = this.f29641l;
                while (!atomicReference.compareAndSet(null, bVar2)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                this.f29643n.getAndIncrement();
                this.f29636g.subscribe(bVar2);
            }
        }
    }

    /* JADX INFO: compiled from: ObservableWindowBoundarySelector.java */
    public static final class d<T, B> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Xc.d<T> f29644a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final B f29645b;

        public d(Xc.d<T> dVar, B b10) {
            this.f29644a = dVar;
            this.f29645b = b10;
        }
    }

    public T1(Fc.o<T> oVar, Fc.o<B> oVar2, Ic.n<? super B, ? extends Fc.o<V>> nVar, int i10) {
        super(oVar);
        this.f29629b = oVar2;
        this.f29630c = nVar;
        this.f29631d = i10;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super Fc.k<T>> qVar) {
        this.f29856a.subscribe(new c(new io.reactivex.observers.d(qVar), this.f29629b, this.f29630c, this.f29631d));
    }
}
