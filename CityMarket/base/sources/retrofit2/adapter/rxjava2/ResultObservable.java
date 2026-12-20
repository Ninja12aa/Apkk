package retrofit2.adapter.rxjava2;

import Fc.k;
import Fc.q;
import Hc.b;
import Vc.a;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
final class ResultObservable<T> extends k<Result<T>> {
    private final k<Response<T>> upstream;

    public static class ResultObserver<R> implements q<Response<R>> {
        private final q<? super Result<R>> observer;

        public ResultObserver(q<? super Result<R>> qVar) {
            this.observer = qVar;
        }

        @Override // Fc.q
        public void onComplete() {
            this.observer.onComplete();
        }

        @Override // Fc.q
        public void onError(Throwable th) {
            try {
                this.observer.onNext(Result.error(th));
                this.observer.onComplete();
            } catch (Throwable th2) {
                try {
                    this.observer.onError(th2);
                } catch (Throwable th3) {
                    b.a(th3);
                    a.b(new Hc.a(th2, th3));
                }
            }
        }

        @Override // Fc.q
        public void onNext(Response<R> response) {
            this.observer.onNext(Result.response(response));
        }

        @Override // Fc.q
        public void onSubscribe(Gc.b bVar) {
            this.observer.onSubscribe(bVar);
        }
    }

    public ResultObservable(k<Response<T>> kVar) {
        this.upstream = kVar;
    }

    @Override // Fc.k
    public void subscribeActual(q<? super Result<T>> qVar) {
        this.upstream.subscribe(new ResultObserver(qVar));
    }
}
