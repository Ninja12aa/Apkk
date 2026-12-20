package Pc;

import Fc.k;
import Fc.q;
import Ic.n;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableSwitchMapCompletable.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d<T> extends Fc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k<T> f6009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n<? super T, ? extends Fc.c> f6010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f6011c;

    /* JADX INFO: compiled from: ObservableSwitchMapCompletable.java */
    public static final class a<T> implements q<T>, Gc.b {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final C0084a f6012h = new C0084a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.b f6013a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final n<? super T, ? extends Fc.c> f6014b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f6015c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Tc.b f6016d = new Tc.b();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AtomicReference<C0084a> f6017e = new AtomicReference<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public volatile boolean f6018f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Gc.b f6019g;

        /* JADX INFO: renamed from: Pc.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableSwitchMapCompletable.java */
        public static final class C0084a extends AtomicReference<Gc.b> implements Fc.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final a<?> f6020a;

            public C0084a(a<?> aVar) {
                this.f6020a = aVar;
            }

            @Override // Fc.b, Fc.h
            public final void onComplete() {
                a<?> aVar = this.f6020a;
                AtomicReference<C0084a> atomicReference = aVar.f6017e;
                while (!atomicReference.compareAndSet(this, null)) {
                    if (atomicReference.get() != this) {
                        return;
                    }
                }
                if (aVar.f6018f) {
                    Tc.b bVar = aVar.f6016d;
                    bVar.getClass();
                    Throwable thB = Tc.f.b(bVar);
                    if (thB == null) {
                        aVar.f6013a.onComplete();
                    } else {
                        aVar.f6013a.onError(thB);
                    }
                }
            }

            @Override // Fc.b, Fc.h
            public final void onError(Throwable th) {
                a<?> aVar = this.f6020a;
                AtomicReference<C0084a> atomicReference = aVar.f6017e;
                while (!atomicReference.compareAndSet(this, null)) {
                    if (atomicReference.get() != this) {
                        Vc.a.b(th);
                    }
                }
                Tc.b bVar = aVar.f6016d;
                bVar.getClass();
                if (Tc.f.a(bVar, th)) {
                    if (aVar.f6015c) {
                        if (aVar.f6018f) {
                            Tc.b bVar2 = aVar.f6016d;
                            bVar2.getClass();
                            aVar.f6013a.onError(Tc.f.b(bVar2));
                            return;
                        }
                        return;
                    }
                    aVar.dispose();
                    Tc.b bVar3 = aVar.f6016d;
                    bVar3.getClass();
                    Throwable thB = Tc.f.b(bVar3);
                    if (thB != Tc.f.f8196a) {
                        aVar.f6013a.onError(thB);
                        return;
                    }
                    return;
                }
                Vc.a.b(th);
            }

            @Override // Fc.b, Fc.h
            public final void onSubscribe(Gc.b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }
        }

        public a(Fc.b bVar, n<? super T, ? extends Fc.c> nVar, boolean z10) {
            this.f6013a = bVar;
            this.f6014b = nVar;
            this.f6015c = z10;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f6019g.dispose();
            AtomicReference<C0084a> atomicReference = this.f6017e;
            C0084a c0084a = f6012h;
            C0084a andSet = atomicReference.getAndSet(c0084a);
            if (andSet == null || andSet == c0084a) {
                return;
            }
            DisposableHelper.dispose(andSet);
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f6018f = true;
            if (this.f6017e.get() == null) {
                Tc.b bVar = this.f6016d;
                bVar.getClass();
                Throwable thB = Tc.f.b(bVar);
                if (thB == null) {
                    this.f6013a.onComplete();
                } else {
                    this.f6013a.onError(thB);
                }
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            Tc.b bVar = this.f6016d;
            bVar.getClass();
            if (!Tc.f.a(bVar, th)) {
                Vc.a.b(th);
                return;
            }
            if (this.f6015c) {
                onComplete();
                return;
            }
            AtomicReference<C0084a> atomicReference = this.f6017e;
            C0084a c0084a = f6012h;
            C0084a andSet = atomicReference.getAndSet(c0084a);
            if (andSet != null && andSet != c0084a) {
                DisposableHelper.dispose(andSet);
            }
            Throwable thB = Tc.f.b(bVar);
            if (thB != Tc.f.f8196a) {
                this.f6013a.onError(thB);
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            try {
                Fc.c cVarApply = this.f6014b.apply(t10);
                io.reactivex.internal.functions.a.b(cVarApply, "The mapper returned a null CompletableSource");
                Fc.c cVar = cVarApply;
                C0084a c0084a = new C0084a(this);
                while (true) {
                    AtomicReference<C0084a> atomicReference = this.f6017e;
                    C0084a c0084a2 = atomicReference.get();
                    if (c0084a2 == f6012h) {
                        return;
                    }
                    do {
                        if (atomicReference.compareAndSet(c0084a2, c0084a)) {
                            if (c0084a2 != null) {
                                DisposableHelper.dispose(c0084a2);
                            }
                            cVar.a(c0084a);
                            return;
                        }
                    } while (atomicReference.get() == c0084a2);
                }
            } catch (Throwable th) {
                Hc.b.a(th);
                this.f6019g.dispose();
                onError(th);
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f6019g, bVar)) {
                this.f6019g = bVar;
                this.f6013a.onSubscribe(this);
            }
        }
    }

    public d(k<T> kVar, n<? super T, ? extends Fc.c> nVar, boolean z10) {
        this.f6009a = kVar;
        this.f6010b = nVar;
        this.f6011c = z10;
    }

    @Override // Fc.a
    public final void d(Fc.b bVar) {
        k<T> kVar = this.f6009a;
        n<? super T, ? extends Fc.c> nVar = this.f6010b;
        if (g.a(kVar, nVar, bVar)) {
            return;
        }
        kVar.subscribe(new a(bVar, nVar, this.f6011c));
    }
}
