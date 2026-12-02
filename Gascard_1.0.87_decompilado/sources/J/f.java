package J;

import B.ThreadFactoryC0029q;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f implements Executor {

    /* renamed from: M, reason: collision with root package name */
    public static volatile f f1517M;

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f1518H;

    /* renamed from: L, reason: collision with root package name */
    public final Executor f1519L;

    public f(ExecutorService executorService) {
        this.f1518H = 1;
        this.f1519L = executorService;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f1518H) {
            case 0:
                ((ExecutorService) this.f1519L).execute(runnable);
                return;
            default:
                this.f1519L.execute(new D2.b(runnable, 2));
                return;
        }
    }

    public f() {
        this.f1518H = 0;
        this.f1519L = Executors.newFixedThreadPool(2, new ThreadFactoryC0029q(1));
    }
}
