package Q;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes.dex */
public final class b implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5369a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f5370b;

    public /* synthetic */ b(Handler handler, int i9) {
        this.f5369a = i9;
        this.f5370b = handler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f5369a) {
            case 0:
                runnable.getClass();
                Handler handler = this.f5370b;
                if (handler.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler + " is shutting down");
            case 1:
                runnable.getClass();
                Handler handler2 = this.f5370b;
                if (handler2.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler2 + " is shutting down");
            case 2:
                this.f5370b.post(runnable);
                return;
            case 3:
                this.f5370b.post(runnable);
                return;
            default:
                this.f5370b.post(runnable);
                return;
        }
    }

    public b(int i9) {
        this.f5369a = i9;
        switch (i9) {
            case 3:
                this.f5370b = new Handler(Looper.getMainLooper());
                break;
            case 4:
                this.f5370b = new Handler(Looper.getMainLooper());
                break;
            default:
                this.f5370b = new Handler(Looper.getMainLooper());
                break;
        }
    }
}
