package androidx.camera.core.impl.utils.executor;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: HighPriorityExecutor.java */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile d f13830b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f13831a = Executors.newSingleThreadExecutor(new a(this));

    /* JADX INFO: compiled from: HighPriorityExecutor.java */
    public class a implements ThreadFactory {
        public a(d dVar) {
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setPriority(10);
            thread.setName("CameraX-camerax_high_priority");
            return thread;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f13831a.execute(runnable);
    }
}
