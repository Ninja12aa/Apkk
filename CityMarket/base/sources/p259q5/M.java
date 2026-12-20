package p259q5;

import java.util.Objects;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class M implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ N f34952a;

    public /* synthetic */ M(N n10, byte[] bArr) {
        Objects.requireNonNull(n10);
        this.f34952a = n10;
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        N n10 = this.f34952a;
        Lock lock = n10.f34955b;
        Lock lock2 = n10.f34955b;
        lock.lock();
        try {
            try {
                if (Thread.interrupted()) {
                    return;
                }
                a();
            } catch (RuntimeException e10) {
                W w10 = n10.f34954a.f35029i;
                w10.sendMessage(w10.obtainMessage(2, e10));
            }
        } finally {
            lock2.unlock();
        }
    }
}
