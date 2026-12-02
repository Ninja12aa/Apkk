package J;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e implements Executor {

    /* renamed from: M, reason: collision with root package name */
    public static volatile e f1514M;

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f1515H;

    /* renamed from: L, reason: collision with root package name */
    public final Object f1516L;

    public e(Looper looper) {
        this.f1515H = 1;
        this.f1516L = new I2.e(looper, 2);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f1515H) {
            case 0:
                ((ExecutorService) this.f1516L).execute(runnable);
                return;
            case 1:
                ((I2.e) this.f1516L).post(runnable);
                return;
            case 2:
                ((I2.e) this.f1516L).post(runnable);
                return;
            default:
                Handler handler = (Handler) this.f1516L;
                runnable.getClass();
                if (handler.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler + " is shutting down");
        }
    }

    public e(int i6) {
        this.f1515H = i6;
        switch (i6) {
            case 2:
                Handler handler = new Handler(Looper.getMainLooper());
                Looper.getMainLooper();
                this.f1516L = handler;
                return;
            default:
                this.f1516L = Executors.newSingleThreadExecutor(new d(0));
                return;
        }
    }

    public e(Handler handler) {
        this.f1515H = 3;
        this.f1516L = handler;
    }
}
