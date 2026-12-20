package Pc;

import Fc.k;
import Fc.q;
import Fc.t;
import Fc.u;
import Ic.n;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.ErrorMode;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableConcatMapSingle.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c<T, R> extends k<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k<T> f5993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n<? super T, ? extends u<? extends R>> f5994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ErrorMode f5995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5996d;

    /* JADX INFO: compiled from: ObservableConcatMapSingle.java */
    public static final class a<T, R> extends AtomicInteger implements q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q<? super R> f5997a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final n<? super T, ? extends u<? extends R>> f5998b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Tc.b f5999c = new Tc.b();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final C0083a<R> f6000d = new C0083a<>(this);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Qc.c f6001e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final ErrorMode f6002f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Gc.b f6003g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public volatile boolean f6004h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public volatile boolean f6005i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public R f6006j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public volatile int f6007k;

        /* JADX INFO: renamed from: Pc.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableConcatMapSingle.java */
        public static final class C0083a<R> extends AtomicReference<Gc.b> implements t<R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final a<?, R> f6008a;

            public C0083a(a<?, R> aVar) {
                this.f6008a = aVar;
            }

            @Override // Fc.t, Fc.b, Fc.h
            public final void onError(Throwable th) {
                a<?, R> aVar = this.f6008a;
                Tc.b bVar = aVar.f5999c;
                bVar.getClass();
                if (!Tc.f.a(bVar, th)) {
                    Vc.a.b(th);
                    return;
                }
                if (aVar.f6002f != ErrorMode.END) {
                    aVar.f6003g.dispose();
                }
                aVar.f6007k = 0;
                aVar.a();
            }

            @Override // Fc.t, Fc.b, Fc.h
            public final void onSubscribe(Gc.b bVar) {
                DisposableHelper.replace(this, bVar);
            }

            @Override // Fc.t, Fc.h
            public final void onSuccess(R r10) {
                a<?, R> aVar = this.f6008a;
                aVar.f6006j = r10;
                aVar.f6007k = 2;
                aVar.a();
            }
        }

        public a(q<? super R> qVar, n<? super T, ? extends u<? extends R>> nVar, int i10, ErrorMode errorMode) {
            this.f5997a = qVar;
            this.f5998b = nVar;
            this.f6002f = errorMode;
            this.f6001e = new Qc.c(i10);
        }

        public final void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            q<? super R> qVar = this.f5997a;
            ErrorMode errorMode = this.f6002f;
            Qc.c cVar = this.f6001e;
            Tc.b bVar = this.f5999c;
            int iAddAndGet = 1;
            while (true) {
                if (this.f6005i) {
                    cVar.clear();
                    this.f6006j = null;
                }
                int i10 = this.f6007k;
                if (bVar.get() != null && (errorMode == ErrorMode.IMMEDIATE || (errorMode == ErrorMode.BOUNDARY && i10 == 0))) {
                    break;
                }
                if (i10 == 0) {
                    boolean z10 = this.f6004h;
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
                            u<? extends R> uVarApply = this.f5998b.apply(objPoll);
                            io.reactivex.internal.functions.a.b(uVarApply, "The mapper returned a null SingleSource");
                            u<? extends R> uVar = uVarApply;
                            this.f6007k = 1;
                            uVar.a(this.f6000d);
                        } catch (Throwable th) {
                            Hc.b.a(th);
                            this.f6003g.dispose();
                            cVar.clear();
                            Tc.f.a(bVar, th);
                            qVar.onError(Tc.f.b(bVar));
                            return;
                        }
                    }
                } else if (i10 == 2) {
                    R r10 = this.f6006j;
                    this.f6006j = null;
                    qVar.onNext(r10);
                    this.f6007k = 0;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            cVar.clear();
            this.f6006j = null;
            qVar.onError(Tc.f.b(bVar));
        }

        @Override // Gc.b
        public final void dispose() {
            this.f6005i = true;
            this.f6003g.dispose();
            C0083a<R> c0083a = this.f6000d;
            c0083a.getClass();
            DisposableHelper.dispose(c0083a);
            if (getAndIncrement() == 0) {
                this.f6001e.clear();
                this.f6006j = null;
            }
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f6004h = true;
            a();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            Tc.b bVar = this.f5999c;
            bVar.getClass();
            if (!Tc.f.a(bVar, th)) {
                Vc.a.b(th);
                return;
            }
            if (this.f6002f == ErrorMode.IMMEDIATE) {
                C0083a<R> c0083a = this.f6000d;
                c0083a.getClass();
                DisposableHelper.dispose(c0083a);
            }
            this.f6004h = true;
            a();
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            this.f6001e.offer(t10);
            a();
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f6003g, bVar)) {
                this.f6003g = bVar;
                this.f5997a.onSubscribe(this);
            }
        }
    }

    public c(k<T> kVar, n<? super T, ? extends u<? extends R>> nVar, ErrorMode errorMode, int i10) {
        this.f5993a = kVar;
        this.f5994b = nVar;
        this.f5995c = errorMode;
        this.f5996d = i10;
    }

    @Override // Fc.k
    public final void subscribeActual(q<? super R> qVar) {
        k<T> kVar = this.f5993a;
        n<? super T, ? extends u<? extends R>> nVar = this.f5994b;
        if (g.c(kVar, nVar, qVar)) {
            return;
        }
        kVar.subscribe(new a(qVar, nVar, this.f5996d, this.f5995c));
    }
}
