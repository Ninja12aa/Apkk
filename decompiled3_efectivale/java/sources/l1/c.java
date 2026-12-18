package l1;

import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class c extends Thread {

    /* renamed from: b, reason: collision with root package name */
    private final WeakReference f13531b;

    /* renamed from: e, reason: collision with root package name */
    private final long f13532e;

    /* renamed from: f, reason: collision with root package name */
    final CountDownLatch f13533f = new CountDownLatch(1);

    /* renamed from: g, reason: collision with root package name */
    boolean f13534g = false;

    public c(a aVar, long j6) {
        this.f13531b = new WeakReference(aVar);
        this.f13532e = j6;
        start();
    }

    private final void a() {
        a aVar = (a) this.f13531b.get();
        if (aVar != null) {
            aVar.c();
            this.f13534g = true;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            if (!this.f13533f.await(this.f13532e, TimeUnit.MILLISECONDS)) {
                a();
            }
        } catch (InterruptedException unused) {
            a();
        }
    }
}
