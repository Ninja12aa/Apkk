package Tc;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: BlockingIgnoringReceiver.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends CountDownLatch implements Ic.f<Throwable>, Ic.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Throwable f8195a;

    public d() {
        super(1);
    }

    @Override // Ic.f
    public final void accept(Throwable th) {
        this.f8195a = th;
        countDown();
    }

    @Override // Ic.a
    public final void run() {
        countDown();
    }
}
