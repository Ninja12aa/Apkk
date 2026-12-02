package kotlinx.coroutines.scheduling;

import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.internal.o;
import kotlinx.coroutines.internal.q;
import x5.h0;
import x5.r;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class b extends h0 implements Executor {

    /* renamed from: g, reason: collision with root package name */
    public static final b f13480g = new b();

    /* renamed from: h, reason: collision with root package name */
    private static final r f13481h;

    static {
        int d6;
        l lVar = l.f13500f;
        d6 = q.d("kotlinx.coroutines.io.parallelism", v5.d.b(64, o.a()), 0, 0, 12, null);
        f13481h = lVar.u0(d6);
    }

    private b() {
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        m0(kotlin.coroutines.c.f13341b, runnable);
    }

    @Override // x5.r
    public void m0(CoroutineContext coroutineContext, Runnable runnable) {
        f13481h.m0(coroutineContext, runnable);
    }

    @Override // x5.r
    public String toString() {
        return "Dispatchers.IO";
    }
}
