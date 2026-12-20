package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableGenerate.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2921i0<T, S> extends Fc.k<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Callable<S> f30030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.c<S, Fc.d<T>, S> f30031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ic.f<? super S> f30032c;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.i0$a */
    /* JADX INFO: compiled from: ObservableGenerate.java */
    public static final class a<T, S> implements Fc.d<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f30033a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.c<S, ? super Fc.d<T>, S> f30034b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Ic.f<? super S> f30035c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public S f30036d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile boolean f30037e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f30038f;

        public a(Fc.q<? super T> qVar, Ic.c<S, ? super Fc.d<T>, S> cVar, Ic.f<? super S> fVar, S s10) {
            this.f30033a = qVar;
            this.f30034b = cVar;
            this.f30035c = fVar;
            this.f30036d = s10;
        }

        public final void a(S s10) {
            try {
                this.f30035c.accept(s10);
            } catch (Throwable th) {
                Hc.b.a(th);
                Vc.a.b(th);
            }
        }

        @Override // Gc.b
        public final void dispose() {
            this.f30037e = true;
        }
    }

    public C2921i0(Callable<S> callable, Ic.c<S, Fc.d<T>, S> cVar, Ic.f<? super S> fVar) {
        this.f30030a = callable;
        this.f30031b = cVar;
        this.f30032c = fVar;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        try {
            a aVar = new a(qVar, this.f30031b, this.f30032c, this.f30030a.call());
            qVar.onSubscribe(aVar);
            S sApply = aVar.f30036d;
            if (aVar.f30037e) {
                aVar.f30036d = null;
                aVar.a(sApply);
                return;
            }
            Ic.c<S, ? super Fc.d<T>, S> cVar = aVar.f30034b;
            while (!aVar.f30037e) {
                try {
                    sApply = cVar.apply(sApply, aVar);
                    if (aVar.f30038f) {
                        aVar.f30037e = true;
                        aVar.f30036d = null;
                        aVar.a(sApply);
                        return;
                    }
                } catch (Throwable th) {
                    Hc.b.a(th);
                    aVar.f30036d = null;
                    aVar.f30037e = true;
                    if (aVar.f30038f) {
                        Vc.a.b(th);
                    } else {
                        aVar.f30038f = true;
                        aVar.f30033a.onError(th);
                    }
                    aVar.a(sApply);
                    return;
                }
            }
            aVar.f30036d = null;
            aVar.a(sApply);
        } catch (Throwable th2) {
            Hc.b.a(th2);
            EmptyDisposable.error(th2, qVar);
        }
    }
}
