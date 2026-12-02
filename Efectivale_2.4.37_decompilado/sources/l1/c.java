package l1;

import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class c extends Thread {

    /* renamed from: b, reason: collision with root package name */
    private final WeakReference f13534b;

    /* renamed from: e, reason: collision with root package name */
    private final long f13535e;

    /* renamed from: f, reason: collision with root package name */
    final CountDownLatch f13536f = new CountDownLatch(1);

    /* renamed from: g, reason: collision with root package name */
    boolean f13537g = false;

    public c(a aVar, long j6) {
        this.f13534b = new WeakReference(aVar);
        this.f13535e = j6;
        start();
    }

    private final void a() {
        a aVar = (a) this.f13534b.get();
        if (aVar != null) {
            aVar.c();
            this.f13537g = true;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            if (!this.f13536f.await(this.f13535e, TimeUnit.MILLISECONDS)) {
                a();
            }
        } catch (InterruptedException unused) {
            a();
        }
    }
}
