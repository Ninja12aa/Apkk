package y2;

import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* renamed from: y2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1895c extends Thread {

    /* renamed from: S, reason: collision with root package name */
    public final WeakReference f12651S;

    /* renamed from: T, reason: collision with root package name */
    public final long f12652T;

    /* renamed from: U, reason: collision with root package name */
    public final CountDownLatch f12653U = new CountDownLatch(1);

    /* renamed from: V, reason: collision with root package name */
    public boolean f12654V = false;

    public C1895c(C1893a c1893a, long j) {
        this.f12651S = new WeakReference(c1893a);
        this.f12652T = j;
        start();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        C1893a c1893a;
        WeakReference weakReference = this.f12651S;
        try {
            if (this.f12653U.await(this.f12652T, TimeUnit.MILLISECONDS) || (c1893a = (C1893a) weakReference.get()) == null) {
                return;
            }
            c1893a.b();
            this.f12654V = true;
        } catch (InterruptedException unused) {
            C1893a c1893a2 = (C1893a) weakReference.get();
            if (c1893a2 != null) {
                c1893a2.b();
                this.f12654V = true;
            }
        }
    }
}
