package S5;

import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: S5.e4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC1075e4 implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadFactory f7279a;

    public ThreadFactoryC1075e4(R4 r10) {
        Objects.requireNonNull(r10);
        this.f7279a = Executors.defaultThreadFactory();
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f7279a.newThread(runnable);
        threadNewThread.setName("ScionClientUpload");
        return threadNewThread;
    }
}
