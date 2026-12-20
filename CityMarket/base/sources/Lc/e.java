package Lc;

/* JADX INFO: compiled from: BlockingFirstObserver.java */
/* JADX INFO: loaded from: classes3.dex */
public final class e<T> extends d<T> {
    @Override // Fc.q
    public final void onError(Throwable th) {
        if (this.f4591a == null) {
            this.f4592b = th;
        }
        countDown();
    }

    @Override // Fc.q
    public final void onNext(T t10) {
        if (this.f4591a == null) {
            this.f4591a = t10;
            this.f4593c.dispose();
            countDown();
        }
    }
}
