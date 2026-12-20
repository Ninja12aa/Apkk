package Lc;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: BlockingBaseObserver.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class d<T> extends CountDownLatch implements Fc.q<T>, Gc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public T f4591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Throwable f4592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Gc.b f4593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f4594d;

    public d() {
        super(1);
    }

    public final T a() {
        if (getCount() != 0) {
            try {
                await();
            } catch (InterruptedException e10) {
                dispose();
                throw Tc.f.c(e10);
            }
        }
        Throwable th = this.f4592b;
        if (th == null) {
            return this.f4591a;
        }
        throw Tc.f.c(th);
    }

    @Override // Gc.b
    public final void dispose() {
        this.f4594d = true;
        Gc.b bVar = this.f4593c;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    @Override // Fc.q
    public final void onComplete() {
        countDown();
    }

    @Override // Fc.q
    public final void onSubscribe(Gc.b bVar) {
        this.f4593c = bVar;
        if (this.f4594d) {
            bVar.dispose();
        }
    }
}
