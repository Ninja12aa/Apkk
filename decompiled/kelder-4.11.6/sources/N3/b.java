package N3;

import F2.C;
import H.k;
import androidx.lifecycle.EnumC0689n;
import androidx.lifecycle.G;
import androidx.lifecycle.InterfaceC0694t;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import k3.C1488a;
import k3.C1498k;

/* loaded from: classes.dex */
public abstract class b implements Closeable, InterfaceC0694t {

    /* renamed from: W, reason: collision with root package name */
    public static final E1.a f2755W = new E1.a("MobileVisionBase");

    /* renamed from: S, reason: collision with root package name */
    public final AtomicBoolean f2756S = new AtomicBoolean(false);

    /* renamed from: T, reason: collision with root package name */
    public final Q3.a f2757T;

    /* renamed from: U, reason: collision with root package name */
    public final C1488a f2758U;

    /* renamed from: V, reason: collision with root package name */
    public final Executor f2759V;

    public b(Q3.a aVar, Executor executor) {
        this.f2757T = aVar;
        C1488a c1488a = new C1488a();
        this.f2758U = c1488a;
        this.f2759V = executor;
        aVar.f2279b.incrementAndGet();
        aVar.a(executor, f.f2764a, c1488a.f10494a).n(d.f2760S);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    @G(EnumC0689n.ON_DESTROY)
    public synchronized void close() {
        boolean z2 = true;
        if (this.f2756S.getAndSet(true)) {
            return;
        }
        this.f2758U.a();
        Q3.a aVar = this.f2757T;
        Executor executor = this.f2759V;
        if (aVar.f2279b.get() <= 0) {
            z2 = false;
        }
        C.j(z2);
        aVar.f2278a.d(new k(6, aVar, new C1498k()), executor);
    }
}
