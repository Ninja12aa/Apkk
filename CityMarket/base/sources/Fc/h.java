package Fc;

/* JADX INFO: compiled from: MaybeObserver.java */
/* JADX INFO: loaded from: classes3.dex */
public interface h<T> {
    void onComplete();

    void onError(Throwable th);

    void onSubscribe(Gc.b bVar);

    void onSuccess(T t10);
}
