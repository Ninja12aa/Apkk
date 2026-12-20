package Lc;

/* JADX INFO: compiled from: BlockingLastObserver.java */
/* JADX INFO: loaded from: classes3.dex */
public final class f<T> extends d<T> {
    @Override // Fc.q
    public final void onError(Throwable th) {
        this.f4591a = null;
        this.f4592b = th;
        countDown();
    }

    @Override // Fc.q
    public final void onNext(T t10) {
        this.f4591a = t10;
    }
}
