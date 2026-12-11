package G;

import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public final class g implements Executor {

    /* renamed from: U, reason: collision with root package name */
    public static volatile g f1675U;

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f1676S;

    /* renamed from: T, reason: collision with root package name */
    public final Object f1677T;

    public g(Looper looper) {
        this.f1676S = 2;
        this.f1677T = new R2.f(looper, 2);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f1676S) {
            case 0:
                ((ExecutorService) this.f1677T).execute(runnable);
                break;
            case 1:
                ((ExecutorService) this.f1677T).execute(new j(runnable, 2));
                break;
            default:
                ((R2.f) this.f1677T).post(runnable);
                break;
        }
    }

    public g(ExecutorService executorService) {
        this.f1676S = 1;
        this.f1677T = executorService;
    }

    public g() {
        this.f1676S = 0;
        this.f1677T = Executors.newSingleThreadExecutor(new f(0));
    }
}
