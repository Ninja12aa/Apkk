package Lc;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: BlockingMultiObserver.java */
/* JADX INFO: loaded from: classes3.dex */
public final class g<T> extends CountDownLatch implements Fc.t<T>, Fc.b, Fc.h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public T f4595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Throwable f4596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Gc.b f4597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f4598d;

    public g() {
        super(1);
    }

    public final T a() {
        if (getCount() != 0) {
            try {
                await();
            } catch (InterruptedException e10) {
                this.f4598d = true;
                Gc.b bVar = this.f4597c;
                if (bVar != null) {
                    bVar.dispose();
                }
                throw Tc.f.c(e10);
            }
        }
        Throwable th = this.f4596b;
        if (th == null) {
            return this.f4595a;
        }
        throw Tc.f.c(th);
    }

    @Override // Fc.b, Fc.h
    public final void onComplete() {
        countDown();
    }

    @Override // Fc.t, Fc.b, Fc.h
    public final void onError(Throwable th) {
        this.f4596b = th;
        countDown();
    }

    @Override // Fc.t, Fc.b, Fc.h
    public final void onSubscribe(Gc.b bVar) {
        this.f4597c = bVar;
        if (this.f4598d) {
            bVar.dispose();
        }
    }

    @Override // Fc.t, Fc.h
    public final void onSuccess(T t10) {
        this.f4595a = t10;
        countDown();
    }
}
