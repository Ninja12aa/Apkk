package Q;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: Threads.java */
/* JADX INFO: loaded from: classes.dex */
public final class q {
    private q() {
    }

    public static void a() {
        D0.f.g("Not in application's main thread", b());
    }

    public static boolean b() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public static void c(Runnable runnable) {
        if (b()) {
            runnable.run();
        } else {
            D0.f.g("Unable to post to main thread", new Handler(Looper.getMainLooper()).post(runnable));
        }
    }
}
