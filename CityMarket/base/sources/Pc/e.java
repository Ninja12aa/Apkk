package Pc;

import Fc.h;
import Fc.i;
import Fc.k;
import Fc.q;
import Ic.n;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableSwitchMapMaybe.java */
/* JADX INFO: loaded from: classes3.dex */
public final class e<T, R> extends k<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k<T> f6021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n<? super T, ? extends i<? extends R>> f6022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f6023c;

    /* JADX INFO: compiled from: ObservableSwitchMapMaybe.java */
    public static final class a<T, R> extends AtomicInteger implements q<T>, Gc.b {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final C0085a<Object> f6024i = new C0085a<>(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q<? super R> f6025a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final n<? super T, ? extends i<? extends R>> f6026b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f6027c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Tc.b f6028d = new Tc.b();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AtomicReference<C0085a<R>> f6029e = new AtomicReference<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Gc.b f6030f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile boolean f6031g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public volatile boolean f6032h;

        /* JADX INFO: renamed from: Pc.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableSwitchMapMaybe.java */
        public static final class C0085a<R> extends AtomicReference<Gc.b> implements h<R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final a<?, R> f6033a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public volatile R f6034b;

            public C0085a(a<?, R> aVar) {
                this.f6033a = aVar;
            }

            @Override // Fc.h
            public final void onComplete() {
                a<?, R> aVar = this.f6033a;
                AtomicReference<C0085a<R>> atomicReference = aVar.f6029e;
                while (!atomicReference.compareAndSet(this, null)) {
                    if (atomicReference.get() != this) {
                        return;
                    }
                }
                aVar.b();
            }

            @Override // Fc.h
            public final void onError(Throwable th) {
                a<?, R> aVar = this.f6033a;
                AtomicReference<C0085a<R>> atomicReference = aVar.f6029e;
                while (!atomicReference.compareAndSet(this, null)) {
                    if (atomicReference.get() != this) {
                        Vc.a.b(th);
                    }
                }
                Tc.b bVar = aVar.f6028d;
                bVar.getClass();
                if (Tc.f.a(bVar, th)) {
                    if (!aVar.f6027c) {
                        aVar.f6030f.dispose();
                        aVar.a();
                    }
                    aVar.b();
                    return;
                }
                Vc.a.b(th);
            }

            @Override // Fc.h
            public final void onSubscribe(Gc.b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }

            @Override // Fc.h
            public final void onSuccess(R r10) {
                this.f6034b = r10;
                this.f6033a.b();
            }
        }

        public a(q<? super R> qVar, n<? super T, ? extends i<? extends R>> nVar, boolean z10) {
            this.f6025a = qVar;
            this.f6026b = nVar;
            this.f6027c = z10;
        }

        public final void a() {
            AtomicReference<C0085a<R>> atomicReference = this.f6029e;
            C0085a<Object> c0085a = f6024i;
            C0085a<R> andSet = atomicReference.getAndSet((C0085a<R>) c0085a);
            if (andSet == null || andSet == c0085a) {
                return;
            }
            DisposableHelper.dispose(andSet);
        }

        public final void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            q<? super R> qVar = this.f6025a;
            Tc.b bVar = this.f6028d;
            AtomicReference<C0085a<R>> atomicReference = this.f6029e;
            int iAddAndGet = 1;
            while (!this.f6032h) {
                if (bVar.get() != null && !this.f6027c) {
                    qVar.onError(Tc.f.b(bVar));
                    return;
                }
                boolean z10 = this.f6031g;
                C0085a<R> c0085a = atomicReference.get();
                boolean z11 = c0085a == null;
                if (z10 && z11) {
                    Throwable thB = Tc.f.b(bVar);
                    if (thB != null) {
                        qVar.onError(thB);
                        return;
                    } else {
                        qVar.onComplete();
                        return;
                    }
                }
                if (z11 || c0085a.f6034b == null) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    while (!atomicReference.compareAndSet(c0085a, null) && atomicReference.get() == c0085a) {
                    }
                    qVar.onNext(c0085a.f6034b);
                }
            }
        }

        @Override // Gc.b
        public final void dispose() {
            this.f6032h = true;
            this.f6030f.dispose();
            a();
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f6031g = true;
            b();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            Tc.b bVar = this.f6028d;
            bVar.getClass();
            if (!Tc.f.a(bVar, th)) {
                Vc.a.b(th);
                return;
            }
            if (!this.f6027c) {
                a();
            }
            this.f6031g = true;
            b();
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            C0085a<Object> c0085a = f6024i;
            AtomicReference<C0085a<R>> atomicReference = this.f6029e;
            C0085a<R> c0085a2 = atomicReference.get();
            if (c0085a2 != null) {
                DisposableHelper.dispose(c0085a2);
            }
            try {
                i<? extends R> iVarApply = this.f6026b.apply(t10);
                io.reactivex.internal.functions.a.b(iVarApply, "The mapper returned a null MaybeSource");
                i<? extends R> iVar = iVarApply;
                C0085a<R> c0085a3 = new C0085a<>(this);
                while (true) {
                    C0085a<R> c0085a4 = atomicReference.get();
                    if (c0085a4 == c0085a) {
                        return;
                    }
                    do {
                        if (atomicReference.compareAndSet(c0085a4, c0085a3)) {
                            iVar.a(c0085a3);
                            return;
                        }
                    } while (atomicReference.get() == c0085a4);
                }
            } catch (Throwable th) {
                Hc.b.a(th);
                this.f6030f.dispose();
                atomicReference.getAndSet((C0085a<R>) c0085a);
                onError(th);
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f6030f, bVar)) {
                this.f6030f = bVar;
                this.f6025a.onSubscribe(this);
            }
        }
    }

    public e(k<T> kVar, n<? super T, ? extends i<? extends R>> nVar, boolean z10) {
        this.f6021a = kVar;
        this.f6022b = nVar;
        this.f6023c = z10;
    }

    @Override // Fc.k
    public final void subscribeActual(q<? super R> qVar) {
        k<T> kVar = this.f6021a;
        n<? super T, ? extends i<? extends R>> nVar = this.f6022b;
        if (g.b(kVar, nVar, qVar)) {
            return;
        }
        kVar.subscribe(new a(qVar, nVar, this.f6023c));
    }
}
