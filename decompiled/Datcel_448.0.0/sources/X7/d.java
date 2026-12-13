package X7;

import Q7.A;
import Q7.Y;
import V7.w;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class d extends Y implements Executor {

    /* renamed from: c, reason: collision with root package name */
    public static final d f7621c = new d();

    /* renamed from: d, reason: collision with root package name */
    public static final A f7622d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [V7.i] */
    static {
        l lVar = l.f7637c;
        int i9 = w.f7156a;
        if (64 >= i9) {
            i9 = 64;
        }
        int j9 = V7.a.j(i9, 12, "kotlinx.coroutines.io.parallelism");
        lVar.getClass();
        if (j9 < 1) {
            throw new IllegalArgumentException(h.e.i(j9, "Expected positive parallelism level, but got ").toString());
        }
        if (j9 < k.f7632d) {
            if (j9 < 1) {
                throw new IllegalArgumentException(h.e.i(j9, "Expected positive parallelism level, but got ").toString());
            }
            lVar = new V7.i(lVar, j9);
        }
        f7622d = lVar;
    }

    @Override // Q7.A
    public final void c(z7.k kVar, Runnable runnable) {
        f7622d.c(kVar, runnable);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c(z7.l.f18074a, runnable);
    }

    @Override // Q7.A
    public final String toString() {
        return "Dispatchers.IO";
    }
}
