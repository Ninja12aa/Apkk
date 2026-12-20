package retrofit2.adapter.rxjava2;

import Fc.k;
import Fc.q;
import Hc.b;
import Vc.a;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
final class BodyObservable<T> extends k<T> {
    private final k<Response<T>> upstream;

    public static class BodyObserver<R> implements q<Response<R>> {
        private final q<? super R> observer;
        private boolean terminated;

        public BodyObserver(q<? super R> qVar) {
            this.observer = qVar;
        }

        @Override // Fc.q
        public void onComplete() {
            if (this.terminated) {
                return;
            }
            this.observer.onComplete();
        }

        @Override // Fc.q
        public void onError(Throwable th) {
            if (!this.terminated) {
                this.observer.onError(th);
                return;
            }
            AssertionError assertionError = new AssertionError("This should never happen! Report as a bug with the full stacktrace.");
            assertionError.initCause(th);
            a.b(assertionError);
        }

        @Override // Fc.q
        public void onNext(Response<R> response) {
            if (response.isSuccessful()) {
                this.observer.onNext(response.body());
                return;
            }
            this.terminated = true;
            HttpException httpException = new HttpException(response);
            try {
                this.observer.onError(httpException);
            } catch (Throwable th) {
                b.a(th);
                a.b(new Hc.a(httpException, th));
            }
        }

        @Override // Fc.q
        public void onSubscribe(Gc.b bVar) {
            this.observer.onSubscribe(bVar);
        }
    }

    public BodyObservable(k<Response<T>> kVar) {
        this.upstream = kVar;
    }

    @Override // Fc.k
    public void subscribeActual(q<? super T> qVar) {
        this.upstream.subscribe(new BodyObserver(qVar));
    }
}
