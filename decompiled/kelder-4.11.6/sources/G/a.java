package G;

import B.r;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes.dex */
public final class a implements Executor {

    /* renamed from: U, reason: collision with root package name */
    public static volatile a f1661U;

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f1662S;

    /* renamed from: T, reason: collision with root package name */
    public final Object f1663T;

    public /* synthetic */ a(Handler handler, int i5) {
        this.f1662S = i5;
        this.f1663T = handler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f1662S) {
            case 0:
                ((ExecutorService) this.f1663T).execute(runnable);
                return;
            case 1:
                ((R2.f) this.f1663T).post(runnable);
                return;
            case 2:
                ((R2.f) this.f1663T).post(runnable);
                return;
            default:
                runnable.getClass();
                Handler handler = (Handler) this.f1663T;
                if (handler.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler + " is shutting down");
        }
    }

    public a(int i5) {
        this.f1662S = i5;
        switch (i5) {
            case 2:
                R2.f fVar = new R2.f(Looper.getMainLooper());
                Looper.getMainLooper();
                this.f1663T = fVar;
                break;
            default:
                this.f1663T = Executors.newFixedThreadPool(2, new r(1));
                break;
        }
    }
}
