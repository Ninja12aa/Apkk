package G;

import B.r;
import android.os.Handler;
import g3.C1390o0;
import g3.C1396q0;
import g3.T0;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes.dex */
public final class h implements Executor {

    /* renamed from: U, reason: collision with root package name */
    public static volatile h f1678U;

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f1679S;

    /* renamed from: T, reason: collision with root package name */
    public final Object f1680T;

    public h(T0 t02) {
        this.f1679S = 1;
        Objects.requireNonNull(t02);
        this.f1680T = t02;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f1679S) {
            case 0:
                ((ExecutorService) this.f1680T).execute(runnable);
                return;
            case 1:
                C1390o0 c1390o0 = ((C1396q0) ((T0) this.f1680T).f2277S).f9714Y;
                C1396q0.i(c1390o0);
                c1390o0.L(runnable);
                return;
            default:
                runnable.getClass();
                Handler handler = (Handler) this.f1680T;
                if (handler.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler + " is shutting down");
        }
    }

    public h() {
        this.f1679S = 0;
        this.f1680T = Executors.newFixedThreadPool(2, new r(2));
    }

    public h(Handler handler) {
        this.f1679S = 2;
        this.f1680T = handler;
    }
}
