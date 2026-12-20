package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: ObservableTakeLast.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C1<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29260b;

    /* JADX INFO: compiled from: ObservableTakeLast.java */
    public static final class a<T> extends ArrayDeque<T> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29261a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f29262b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Gc.b f29263c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile boolean f29264d;

        public a(Fc.q<? super T> qVar, int i10) {
            this.f29261a = qVar;
            this.f29262b = i10;
        }

        @Override // Gc.b
        public final void dispose() {
            if (this.f29264d) {
                return;
            }
            this.f29264d = true;
            this.f29263c.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            Fc.q<? super T> qVar = this.f29261a;
            while (!this.f29264d) {
                T tPoll = poll();
                if (tPoll == null) {
                    if (this.f29264d) {
                        return;
                    }
                    qVar.onComplete();
                    return;
                }
                qVar.onNext(tPoll);
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f29261a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f29262b == size()) {
                poll();
            }
            offer(t10);
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29263c, bVar)) {
                this.f29263c = bVar;
                this.f29261a.onSubscribe(this);
            }
        }
    }

    public C1(Fc.o<T> oVar, int i10) {
        super(oVar);
        this.f29260b = i10;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        this.f29856a.subscribe(new a(qVar, this.f29260b));
    }
}
