package W5;

import P5.L;
import P5.r;
import U5.u;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e extends L implements Executor {

    /* renamed from: M, reason: collision with root package name */
    public static final e f5007M = new r();

    /* renamed from: Q, reason: collision with root package name */
    public static final r f5008Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [P5.r, W5.e] */
    static {
        m mVar = m.f5021M;
        int i6 = u.f4532a;
        if (64 >= i6) {
            i6 = 64;
        }
        f5008Q = mVar.Q(U5.b.k("kotlinx.coroutines.io.parallelism", i6, 12));
    }

    @Override // P5.r
    public final void N(v5.j jVar, Runnable runnable) {
        f5008Q.N(jVar, runnable);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        N(v5.k.f13850H, runnable);
    }

    @Override // P5.r
    public final String toString() {
        return "Dispatchers.IO";
    }
}
