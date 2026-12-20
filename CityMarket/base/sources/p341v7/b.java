package p341v7;

import I9.a;
import W5.K;
import W5.m;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p155jc.h;

/* JADX INFO: compiled from: CrashlyticsWorker.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f36686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f36687b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Task<?> f36688c = m.e(null);

    public b(ExecutorService executorService) {
        this.f36686a = executorService;
    }

    public final Task<Void> a(Runnable runnable) {
        Task taskH;
        synchronized (this.f36687b) {
            taskH = this.f36688c.h(this.f36686a, new a(runnable, 23));
            this.f36688c = taskH;
        }
        return taskH;
    }

    public final <T> Task<T> b(Callable<Task<T>> callable) {
        K k10;
        synchronized (this.f36687b) {
            k10 = (Task<T>) this.f36688c.h(this.f36686a, new h(callable, 8));
            this.f36688c = k10;
        }
        return k10;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f36686a.execute(runnable);
    }
}
