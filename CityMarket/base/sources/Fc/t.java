package Fc;

/* JADX INFO: compiled from: SingleObserver.java */
/* JADX INFO: loaded from: classes3.dex */
public interface t<T> {
    void onError(Throwable th);

    void onSubscribe(Gc.b bVar);

    void onSuccess(T t10);
}
