package p230o8;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f33947b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f33948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f33949d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f33950a = new b();

    public static class b implements Executor {
        public b() {
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            new Handler(Looper.getMainLooper()).post(runnable);
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f33948c = iAvailableProcessors + 1;
        f33949d = (iAvailableProcessors * 2) + 1;
    }
}
