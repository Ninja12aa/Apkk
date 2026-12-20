package p259q5;

import android.os.Looper;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.Lock;
import p227o5.C3125b;
import p243p5.a;
import p275r5.AbstractC3234c;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class E implements AbstractC3234c.InterfaceC0450c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f34926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f34927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f34928c;

    public E(N n10, a aVar, boolean z10) {
        this.f34926a = new WeakReference(n10);
        this.f34927b = aVar;
        this.f34928c = z10;
    }

    @Override // p275r5.AbstractC3234c.InterfaceC0450c
    public final void a(@NonNull C3125b c3125b) {
        N n10 = (N) this.f34926a.get();
        if (n10 == null) {
            return;
        }
        C3247p.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", Looper.myLooper() == n10.f34954a.f35038r.f34999g);
        Lock lock = n10.f34955b;
        lock.lock();
        try {
            if (n10.n(0)) {
                if (!c3125b.v()) {
                    n10.j(c3125b, this.f34927b, this.f34928c);
                }
                if (n10.o()) {
                    n10.h();
                }
            }
        } finally {
            lock.unlock();
        }
    }
}
