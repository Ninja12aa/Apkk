package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.NotificationLite;

/* JADX INFO: compiled from: ObservableDematerialize.java */
/* JADX INFO: loaded from: classes3.dex */
public final class H<T> extends AbstractC2896a<Fc.j<T>, T> {

    /* JADX INFO: compiled from: ObservableDematerialize.java */
    public static final class a<T> implements Fc.q<Fc.j<T>>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29366a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f29367b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Gc.b f29368c;

        public a(Fc.q<? super T> qVar) {
            this.f29366a = qVar;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29368c.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f29367b) {
                return;
            }
            this.f29367b = true;
            this.f29366a.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (this.f29367b) {
                Vc.a.b(th);
            } else {
                this.f29367b = true;
                this.f29366a.onError(th);
            }
        }

        @Override // Fc.q
        public final void onNext(Object obj) {
            Fc.j jVar = (Fc.j) obj;
            if (this.f29367b) {
                if (NotificationLite.isError(jVar.f2293a)) {
                    Vc.a.b(jVar.c());
                }
            } else {
                if (NotificationLite.isError(jVar.f2293a)) {
                    this.f29368c.dispose();
                    onError(jVar.c());
                    return;
                }
                Object obj2 = jVar.f2293a;
                if (obj2 == null) {
                    this.f29368c.dispose();
                    onComplete();
                } else {
                    if (obj2 == null || NotificationLite.isError(obj2)) {
                        obj2 = null;
                    }
                    this.f29366a.onNext(obj2);
                }
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29368c, bVar)) {
                this.f29368c = bVar;
                this.f29366a.onSubscribe(this);
            }
        }
    }

    public H(Fc.o<Fc.j<T>> oVar) {
        super(oVar);
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        this.f29856a.subscribe(new a(qVar));
    }
}
