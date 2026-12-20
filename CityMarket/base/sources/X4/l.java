package X4;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SafeLoggingExecutor.java */
/* JADX INFO: loaded from: classes.dex */
public class l implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f9409a;

    /* JADX INFO: compiled from: SafeLoggingExecutor.java */
    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Runnable f9410a;

        public a(Runnable runnable) {
            this.f9410a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.f9410a.run();
            } catch (Exception e10) {
                p021b5.a.c("Executor", "Background execution failure.", e10);
            }
        }
    }

    public l(Executor executor) {
        this.f9409a = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f9409a.execute(new a(runnable));
    }
}
