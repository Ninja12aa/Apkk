package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableDistinct.java */
/* JADX INFO: loaded from: classes3.dex */
public final class J<T, K> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.n<? super T, K> f29396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Callable<? extends Collection<? super K>> f29397c;

    /* JADX INFO: compiled from: ObservableDistinct.java */
    public static final class a<T, K> extends Lc.a<T, T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Collection<? super K> f29398f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Ic.n<? super T, K> f29399g;

        public a(Fc.q<? super T> qVar, Ic.n<? super T, K> nVar, Collection<? super K> collection) {
            super(qVar);
            this.f29399g = nVar;
            this.f29398f = collection;
        }

        @Override // Lc.a, Kc.f
        public final void clear() {
            this.f29398f.clear();
            super.clear();
        }

        @Override // Lc.a, Fc.q
        public final void onComplete() {
            if (this.f4589d) {
                return;
            }
            this.f4589d = true;
            this.f29398f.clear();
            this.f4586a.onComplete();
        }

        @Override // Lc.a, Fc.q
        public final void onError(Throwable th) {
            if (this.f4589d) {
                Vc.a.b(th);
                return;
            }
            this.f4589d = true;
            this.f29398f.clear();
            this.f4586a.onError(th);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f4589d) {
                return;
            }
            int i10 = this.f4590e;
            Fc.q<? super R> qVar = this.f4586a;
            if (i10 != 0) {
                qVar.onNext(null);
                return;
            }
            try {
                K kApply = this.f29399g.apply(t10);
                io.reactivex.internal.functions.a.b(kApply, "The keySelector returned a null key");
                if (this.f29398f.add(kApply)) {
                    qVar.onNext((Object) t10);
                }
            } catch (Throwable th) {
                a(th);
            }
        }

        @Override // Kc.f
        public final T poll() {
            T tPoll;
            K kApply;
            do {
                tPoll = this.f4588c.poll();
                if (tPoll == null) {
                    break;
                }
                kApply = this.f29399g.apply(tPoll);
                io.reactivex.internal.functions.a.b(kApply, "The keySelector returned a null key");
            } while (!this.f29398f.add(kApply));
            return tPoll;
        }
    }

    public J(Fc.o<T> oVar, Ic.n<? super T, K> nVar, Callable<? extends Collection<? super K>> callable) {
        super(oVar);
        this.f29396b = nVar;
        this.f29397c = callable;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        try {
            Collection<? super K> collectionCall = this.f29397c.call();
            io.reactivex.internal.functions.a.b(collectionCall, "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
            this.f29856a.subscribe(new a(qVar, this.f29396b, collectionCall));
        } catch (Throwable th) {
            Hc.b.a(th);
            EmptyDisposable.error(th, qVar);
        }
    }
}
