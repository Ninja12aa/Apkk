package B0;

import android.os.Process;
import androidx.annotation.NonNull;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: RequestExecutor.java */
/* JADX INFO: loaded from: classes.dex */
public class n implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f350b;

    /* JADX INFO: compiled from: RequestExecutor.java */
    public static class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f351a;

        public a(Runnable runnable, String str, int i10) {
            super(runnable, str);
            this.f351a = i10;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            Process.setThreadPriority(this.f351a);
            super.run();
        }
    }

    public n(@NonNull String str, int i10) {
        this.f349a = str;
        this.f350b = i10;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new a(runnable, this.f349a, this.f350b);
    }
}
