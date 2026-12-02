package j0;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: j0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ExecutorC1354b implements Executor {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f11350H;

    /* renamed from: L, reason: collision with root package name */
    public final Handler f11351L;

    public /* synthetic */ ExecutorC1354b(Handler handler, int i6) {
        this.f11350H = i6;
        this.f11351L = handler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f11350H) {
            case 0:
                runnable.getClass();
                Handler handler = this.f11351L;
                if (handler.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler + " is shutting down");
            default:
                this.f11351L.post(runnable);
                return;
        }
    }
}
