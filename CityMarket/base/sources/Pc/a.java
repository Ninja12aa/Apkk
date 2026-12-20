package Pc;

import Fc.k;
import Fc.q;
import Ic.n;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.ErrorMode;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableConcatMapCompletable.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a<T> extends Fc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k<T> f5961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n<? super T, ? extends Fc.c> f5962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ErrorMode f5963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5964d;

    /* JADX INFO: renamed from: Pc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ObservableConcatMapCompletable.java */
    public static final class C0080a<T> extends AtomicInteger implements q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.b f5965a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final n<? super T, ? extends Fc.c> f5966b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ErrorMode f5967c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Tc.b f5968d = new Tc.b();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final C0081a f5969e = new C0081a(this);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f5970f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Kc.f<T> f5971g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Gc.b f5972h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public volatile boolean f5973i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public volatile boolean f5974j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public volatile boolean f5975k;

        /* JADX INFO: renamed from: Pc.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableConcatMapCompletable.java */
        public static final class C0081a extends AtomicReference<Gc.b> implements Fc.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final C0080a<?> f5976a;

            public C0081a(C0080a<?> c0080a) {
                this.f5976a = c0080a;
            }

            @Override // Fc.b, Fc.h
            public final void onComplete() {
                C0080a<?> c0080a = this.f5976a;
                c0080a.f5973i = false;
                c0080a.a();
            }

            @Override // Fc.b, Fc.h
            public final void onError(Throwable th) {
                C0080a<?> c0080a = this.f5976a;
                Tc.b bVar = c0080a.f5968d;
                bVar.getClass();
                if (!Tc.f.a(bVar, th)) {
                    Vc.a.b(th);
                    return;
                }
                if (c0080a.f5967c != ErrorMode.IMMEDIATE) {
                    c0080a.f5973i = false;
                    c0080a.a();
                    return;
                }
                c0080a.f5975k = true;
                c0080a.f5972h.dispose();
                Tc.b bVar2 = c0080a.f5968d;
                bVar2.getClass();
                Throwable thB = Tc.f.b(bVar2);
                if (thB != Tc.f.f8196a) {
                    c0080a.f5965a.onError(thB);
                }
                if (c0080a.getAndIncrement() == 0) {
                    c0080a.f5971g.clear();
                }
            }

            @Override // Fc.b, Fc.h
            public final void onSubscribe(Gc.b bVar) {
                DisposableHelper.replace(this, bVar);
            }
        }

        public C0080a(Fc.b bVar, n<? super T, ? extends Fc.c> nVar, ErrorMode errorMode, int i10) {
            this.f5965a = bVar;
            this.f5966b = nVar;
            this.f5967c = errorMode;
            this.f5970f = i10;
        }

        public final void a() {
            Fc.c cVar;
            boolean z10;
            if (getAndIncrement() != 0) {
                return;
            }
            Tc.b bVar = this.f5968d;
            ErrorMode errorMode = this.f5967c;
            while (!this.f5975k) {
                if (!this.f5973i) {
                    if (errorMode == ErrorMode.BOUNDARY && bVar.get() != null) {
                        this.f5975k = true;
                        this.f5971g.clear();
                        this.f5965a.onError(Tc.f.b(bVar));
                        return;
                    }
                    boolean z11 = this.f5974j;
                    try {
                        T tPoll = this.f5971g.poll();
                        if (tPoll != null) {
                            Fc.c cVarApply = this.f5966b.apply(tPoll);
                            io.reactivex.internal.functions.a.b(cVarApply, "The mapper returned a null CompletableSource");
                            cVar = cVarApply;
                            z10 = false;
                        } else {
                            cVar = null;
                            z10 = true;
                        }
                        if (z11 && z10) {
                            this.f5975k = true;
                            bVar.getClass();
                            Throwable thB = Tc.f.b(bVar);
                            if (thB != null) {
                                this.f5965a.onError(thB);
                                return;
                            } else {
                                this.f5965a.onComplete();
                                return;
                            }
                        }
                        if (!z10) {
                            this.f5973i = true;
                            cVar.a(this.f5969e);
                        }
                    } catch (Throwable th) {
                        Hc.b.a(th);
                        this.f5975k = true;
                        this.f5971g.clear();
                        this.f5972h.dispose();
                        bVar.getClass();
                        Tc.f.a(bVar, th);
                        this.f5965a.onError(Tc.f.b(bVar));
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            this.f5971g.clear();
        }

        @Override // Gc.b
        public final void dispose() {
            this.f5975k = true;
            this.f5972h.dispose();
            C0081a c0081a = this.f5969e;
            c0081a.getClass();
            DisposableHelper.dispose(c0081a);
            if (getAndIncrement() == 0) {
                this.f5971g.clear();
            }
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f5974j = true;
            a();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            Tc.b bVar = this.f5968d;
            bVar.getClass();
            if (!Tc.f.a(bVar, th)) {
                Vc.a.b(th);
                return;
            }
            if (this.f5967c != ErrorMode.IMMEDIATE) {
                this.f5974j = true;
                a();
                return;
            }
            this.f5975k = true;
            C0081a c0081a = this.f5969e;
            c0081a.getClass();
            DisposableHelper.dispose(c0081a);
            Tc.b bVar2 = this.f5968d;
            bVar2.getClass();
            Throwable thB = Tc.f.b(bVar2);
            if (thB != Tc.f.f8196a) {
                this.f5965a.onError(thB);
            }
            if (getAndIncrement() == 0) {
                this.f5971g.clear();
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (t10 != null) {
                this.f5971g.offer(t10);
            }
            a();
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f5972h, bVar)) {
                this.f5972h = bVar;
                if (bVar instanceof Kc.b) {
                    Kc.b bVar2 = (Kc.b) bVar;
                    int iRequestFusion = bVar2.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.f5971g = bVar2;
                        this.f5974j = true;
                        this.f5965a.onSubscribe(this);
                        a();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.f5971g = bVar2;
                        this.f5965a.onSubscribe(this);
                        return;
                    }
                }
                this.f5971g = new Qc.c(this.f5970f);
                this.f5965a.onSubscribe(this);
            }
        }
    }

    public a(k<T> kVar, n<? super T, ? extends Fc.c> nVar, ErrorMode errorMode, int i10) {
        this.f5961a = kVar;
        this.f5962b = nVar;
        this.f5963c = errorMode;
        this.f5964d = i10;
    }

    @Override // Fc.a
    public final void d(Fc.b bVar) {
        k<T> kVar = this.f5961a;
        n<? super T, ? extends Fc.c> nVar = this.f5962b;
        if (g.a(kVar, nVar, bVar)) {
            return;
        }
        kVar.subscribe(new C0080a(bVar, nVar, this.f5963c, this.f5964d));
    }
}
