package kotlinx.coroutines.scheduling;

import ia.c1;
import ia.d0;
import java.util.concurrent.Executor;
import kotlinx.coroutines.internal.x;
import kotlinx.coroutines.internal.z;

/* loaded from: classes3.dex */
public final class b extends c1 implements Executor {

    /* renamed from: d, reason: collision with root package name */
    public static final b f30409d = new b();

    /* renamed from: e, reason: collision with root package name */
    private static final d0 f30410e;

    static {
        int b10;
        int d10;
        m mVar = m.f30429c;
        b10 = ea.g.b(64, x.a());
        d10 = z.d("kotlinx.coroutines.io.parallelism", b10, 0, 0, 12, null);
        f30410e = mVar.u(d10);
    }

    private b() {
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO".toString());
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        g(r9.h.f33484a, runnable);
    }

    @Override // ia.d0
    public void g(r9.g gVar, Runnable runnable) {
        f30410e.g(gVar, runnable);
    }

    @Override // ia.d0
    public String toString() {
        return "Dispatchers.IO";
    }
}
