package Ue;

/* JADX INFO: compiled from: Subscriber.java */
/* JADX INFO: loaded from: classes3.dex */
public interface b<T> {
    void onComplete();

    void onError(Throwable th);

    void onNext(T t10);

    void onSubscribe(c cVar);
}
