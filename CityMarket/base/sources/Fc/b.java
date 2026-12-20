package Fc;

/* JADX INFO: compiled from: CompletableObserver.java */
/* JADX INFO: loaded from: classes3.dex */
public interface b {
    void onComplete();

    void onError(Throwable th);

    void onSubscribe(Gc.b bVar);
}
