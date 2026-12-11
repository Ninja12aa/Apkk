package j5;

import c5.M;
import c5.r;
import h5.u;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class d extends M implements Executor {

    /* renamed from: U, reason: collision with root package name */
    public static final d f10381U = new d();

    /* renamed from: V, reason: collision with root package name */
    public static final r f10382V;

    static {
        l lVar = l.f10395U;
        int i5 = u.f9953a;
        if (64 >= i5) {
            i5 = 64;
        }
        f10382V = lVar.y(h5.b.l(i5, "kotlinx.coroutines.io.parallelism", 12));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        w(I4.l.f2130S, runnable);
    }

    @Override // c5.r
    public final String toString() {
        return "Dispatchers.IO";
    }

    @Override // c5.r
    public final void w(I4.k kVar, Runnable runnable) {
        f10382V.w(kVar, runnable);
    }
}
