package Pc;

import Fc.k;
import Fc.q;
import Fc.t;
import Fc.u;
import Ic.n;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableSwitchMapSingle.java */
/* JADX INFO: loaded from: classes3.dex */
public final class f<T, R> extends k<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k<T> f6035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n<? super T, ? extends u<? extends R>> f6036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f6037c;

    /* JADX INFO: compiled from: ObservableSwitchMapSingle.java */
    public static final class a<T, R> extends AtomicInteger implements q<T>, Gc.b {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final C0086a<Object> f6038i = new C0086a<>(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q<? super R> f6039a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final n<? super T, ? extends u<? extends R>> f6040b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f6041c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Tc.b f6042d = new Tc.b();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AtomicReference<C0086a<R>> f6043e = new AtomicReference<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Gc.b f6044f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile boolean f6045g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public volatile boolean f6046h;

        /* JADX INFO: renamed from: Pc.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableSwitchMapSingle.java */
        public static final class C0086a<R> extends AtomicReference<Gc.b> implements t<R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final a<?, R> f6047a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public volatile R f6048b;

            public C0086a(a<?, R> aVar) {
                this.f6047a = aVar;
            }

            @Override // Fc.t, Fc.b, Fc.h
            public final void onError(Throwable th) {
                a<?, R> aVar = this.f6047a;
                AtomicReference<C0086a<R>> atomicReference = aVar.f6043e;
                while (!atomicReference.compareAndSet(this, null)) {
                    if (atomicReference.get() != this) {
                        Vc.a.b(th);
                    }
                }
                Tc.b bVar = aVar.f6042d;
                bVar.getClass();
                if (Tc.f.a(bVar, th)) {
                    if (!aVar.f6041c) {
                        aVar.f6044f.dispose();
                        aVar.a();
                    }
                    aVar.b();
                    return;
                }
                Vc.a.b(th);
            }

            @Override // Fc.t, Fc.b, Fc.h
            public final void onSubscribe(Gc.b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }

            @Override // Fc.t, Fc.h
            public final void onSuccess(R r10) {
                this.f6048b = r10;
                this.f6047a.b();
            }
        }

        public a(q<? super R> qVar, n<? super T, ? extends u<? extends R>> nVar, boolean z10) {
            this.f6039a = qVar;
            this.f6040b = nVar;
            this.f6041c = z10;
        }

        public final void a() {
            AtomicReference<C0086a<R>> atomicReference = this.f6043e;
            C0086a<Object> c0086a = f6038i;
            C0086a<R> andSet = atomicReference.getAndSet((C0086a<R>) c0086a);
            if (andSet == null || andSet == c0086a) {
                return;
            }
            DisposableHelper.dispose(andSet);
        }

        public final void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            q<? super R> qVar = this.f6039a;
            Tc.b bVar = this.f6042d;
            AtomicReference<C0086a<R>> atomicReference = this.f6043e;
            int iAddAndGet = 1;
            while (!this.f6046h) {
                if (bVar.get() != null && !this.f6041c) {
                    qVar.onError(Tc.f.b(bVar));
                    return;
                }
                boolean z10 = this.f6045g;
                C0086a<R> c0086a = atomicReference.get();
                boolean z11 = c0086a == null;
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
                if (z11 || c0086a.f6048b == null) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    while (!atomicReference.compareAndSet(c0086a, null) && atomicReference.get() == c0086a) {
                    }
                    qVar.onNext(c0086a.f6048b);
                }
            }
        }

        @Override // Gc.b
        public final void dispose() {
            this.f6046h = true;
            this.f6044f.dispose();
            a();
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f6045g = true;
            b();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            Tc.b bVar = this.f6042d;
            bVar.getClass();
            if (!Tc.f.a(bVar, th)) {
                Vc.a.b(th);
                return;
            }
            if (!this.f6041c) {
                a();
            }
            this.f6045g = true;
            b();
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            C0086a<Object> c0086a = f6038i;
            AtomicReference<C0086a<R>> atomicReference = this.f6043e;
            C0086a<R> c0086a2 = atomicReference.get();
            if (c0086a2 != null) {
                DisposableHelper.dispose(c0086a2);
            }
            try {
                u<? extends R> uVarApply = this.f6040b.apply(t10);
                io.reactivex.internal.functions.a.b(uVarApply, "The mapper returned a null SingleSource");
                u<? extends R> uVar = uVarApply;
                C0086a<R> c0086a3 = new C0086a<>(this);
                while (true) {
                    C0086a<R> c0086a4 = atomicReference.get();
                    if (c0086a4 == c0086a) {
                        return;
                    }
                    do {
                        if (atomicReference.compareAndSet(c0086a4, c0086a3)) {
                            uVar.a(c0086a3);
                            return;
                        }
                    } while (atomicReference.get() == c0086a4);
                }
            } catch (Throwable th) {
                Hc.b.a(th);
                this.f6044f.dispose();
                atomicReference.getAndSet((C0086a<R>) c0086a);
                onError(th);
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f6044f, bVar)) {
                this.f6044f = bVar;
                this.f6039a.onSubscribe(this);
            }
        }
    }

    public f(k<T> kVar, n<? super T, ? extends u<? extends R>> nVar, boolean z10) {
        this.f6035a = kVar;
        this.f6036b = nVar;
        this.f6037c = z10;
    }

    @Override // Fc.k
    public final void subscribeActual(q<? super R> qVar) {
        k<T> kVar = this.f6035a;
        n<? super T, ? extends u<? extends R>> nVar = this.f6036b;
        if (g.c(kVar, nVar, qVar)) {
            return;
        }
        kVar.subscribe(new a(qVar, nVar, this.f6037c));
    }
}
