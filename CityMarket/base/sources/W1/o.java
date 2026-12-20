package W1;

import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SerialExecutorImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class o implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f8764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Runnable f8765c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayDeque<a> f8763a = new ArrayDeque<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f8766d = new Object();

    /* JADX INFO: compiled from: SerialExecutorImpl.java */
    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final o f8767a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Runnable f8768b;

        public a(@NonNull o oVar, @NonNull Runnable runnable) {
            this.f8767a = oVar;
            this.f8768b = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.f8768b.run();
                synchronized (this.f8767a.f8766d) {
                    this.f8767a.a();
                }
            } catch (Throwable th) {
                synchronized (this.f8767a.f8766d) {
                    this.f8767a.a();
                    throw th;
                }
            }
        }
    }

    public o(@NonNull Executor executor) {
        this.f8764b = executor;
    }

    public final void a() {
        a aVarPoll = this.f8763a.poll();
        this.f8765c = aVarPoll;
        if (aVarPoll != null) {
            this.f8764b.execute(aVarPoll);
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(@NonNull Runnable runnable) {
        synchronized (this.f8766d) {
            try {
                this.f8763a.add(new a(this, runnable));
                if (this.f8765c == null) {
                    a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
