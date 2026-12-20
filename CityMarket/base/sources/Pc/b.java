package Pc;

import Fc.h;
import Fc.i;
import Fc.k;
import Fc.q;
import Ic.n;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.ErrorMode;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableConcatMapMaybe.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b<T, R> extends k<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k<T> f5977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n<? super T, ? extends i<? extends R>> f5978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ErrorMode f5979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5980d;

    /* JADX INFO: compiled from: ObservableConcatMapMaybe.java */
    public static final class a<T, R> extends AtomicInteger implements q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q<? super R> f5981a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final n<? super T, ? extends i<? extends R>> f5982b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Tc.b f5983c = new Tc.b();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final C0082a<R> f5984d = new C0082a<>(this);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Qc.c f5985e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final ErrorMode f5986f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Gc.b f5987g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public volatile boolean f5988h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public volatile boolean f5989i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public R f5990j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public volatile int f5991k;

        /* JADX INFO: renamed from: Pc.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableConcatMapMaybe.java */
        public static final class C0082a<R> extends AtomicReference<Gc.b> implements h<R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final a<?, R> f5992a;

            public C0082a(a<?, R> aVar) {
                this.f5992a = aVar;
            }

            @Override // Fc.h
            public final void onComplete() {
                a<?, R> aVar = this.f5992a;
                aVar.f5991k = 0;
                aVar.a();
            }

            @Override // Fc.h
            public final void onError(Throwable th) {
                a<?, R> aVar = this.f5992a;
                Tc.b bVar = aVar.f5983c;
                bVar.getClass();
                if (!Tc.f.a(bVar, th)) {
                    Vc.a.b(th);
                    return;
                }
                if (aVar.f5986f != ErrorMode.END) {
                    aVar.f5987g.dispose();
                }
                aVar.f5991k = 0;
                aVar.a();
            }

            @Override // Fc.h
            public final void onSubscribe(Gc.b bVar) {
                DisposableHelper.replace(this, bVar);
            }

            @Override // Fc.h
            public final void onSuccess(R r10) {
                a<?, R> aVar = this.f5992a;
                aVar.f5990j = r10;
                aVar.f5991k = 2;
                aVar.a();
            }
        }

        public a(q<? super R> qVar, n<? super T, ? extends i<? extends R>> nVar, int i10, ErrorMode errorMode) {
            this.f5981a = qVar;
            this.f5982b = nVar;
            this.f5986f = errorMode;
            this.f5985e = new Qc.c(i10);
        }

        public final void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            q<? super R> qVar = this.f5981a;
            ErrorMode errorMode = this.f5986f;
            Qc.c cVar = this.f5985e;
            Tc.b bVar = this.f5983c;
            int iAddAndGet = 1;
            while (true) {
                if (this.f5989i) {
                    cVar.clear();
                    this.f5990j = null;
                }
                int i10 = this.f5991k;
                if (bVar.get() != null && (errorMode == ErrorMode.IMMEDIATE || (errorMode == ErrorMode.BOUNDARY && i10 == 0))) {
                    break;
                }
                if (i10 == 0) {
                    boolean z10 = this.f5988h;
                    Object objPoll = cVar.poll();
                    boolean z11 = objPoll == null;
                    if (z10 && z11) {
                        Throwable thB = Tc.f.b(bVar);
                        if (thB == null) {
                            qVar.onComplete();
                            return;
                        } else {
                            qVar.onError(thB);
                            return;
                        }
                    }
                    if (!z11) {
                        try {
                            i<? extends R> iVarApply = this.f5982b.apply(objPoll);
                            io.reactivex.internal.functions.a.b(iVarApply, "The mapper returned a null MaybeSource");
                            i<? extends R> iVar = iVarApply;
                            this.f5991k = 1;
                            iVar.a(this.f5984d);
                        } catch (Throwable th) {
                            Hc.b.a(th);
                            this.f5987g.dispose();
                            cVar.clear();
                            Tc.f.a(bVar, th);
                            qVar.onError(Tc.f.b(bVar));
                            return;
                        }
                    }
                } else if (i10 == 2) {
                    R r10 = this.f5990j;
                    this.f5990j = null;
                    qVar.onNext(r10);
                    this.f5991k = 0;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            cVar.clear();
            this.f5990j = null;
            qVar.onError(Tc.f.b(bVar));
        }

        @Override // Gc.b
        public final void dispose() {
            this.f5989i = true;
            this.f5987g.dispose();
            C0082a<R> c0082a = this.f5984d;
            c0082a.getClass();
            DisposableHelper.dispose(c0082a);
            if (getAndIncrement() == 0) {
                this.f5985e.clear();
                this.f5990j = null;
            }
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f5988h = true;
            a();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            Tc.b bVar = this.f5983c;
            bVar.getClass();
            if (!Tc.f.a(bVar, th)) {
                Vc.a.b(th);
                return;
            }
            if (this.f5986f == ErrorMode.IMMEDIATE) {
                C0082a<R> c0082a = this.f5984d;
                c0082a.getClass();
                DisposableHelper.dispose(c0082a);
            }
            this.f5988h = true;
            a();
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            this.f5985e.offer(t10);
            a();
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f5987g, bVar)) {
                this.f5987g = bVar;
                this.f5981a.onSubscribe(this);
            }
        }
    }

    public b(k<T> kVar, n<? super T, ? extends i<? extends R>> nVar, ErrorMode errorMode, int i10) {
        this.f5977a = kVar;
        this.f5978b = nVar;
        this.f5979c = errorMode;
        this.f5980d = i10;
    }

    @Override // Fc.k
    public final void subscribeActual(q<? super R> qVar) {
        k<T> kVar = this.f5977a;
        n<? super T, ? extends i<? extends R>> nVar = this.f5978b;
        if (g.b(kVar, nVar, qVar)) {
            return;
        }
        kVar.subscribe(new a(qVar, nVar, this.f5980d, this.f5979c));
    }
}
