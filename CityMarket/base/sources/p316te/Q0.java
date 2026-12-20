package p316te;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import p376xb.a;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class Q0 implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36262a = 1;

    public /* synthetic */ Q0() {
    }

    public /* synthetic */ Q0(AtomicInteger atomicInteger) {
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f36262a) {
            case 0:
                Thread thread = new Thread(runnable, "OSOperationRepoScope");
                thread.setDaemon(true);
                return thread;
            default:
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = a.f37401f;
                Thread thread2 = new Thread(runnable, "OS_BroadcastDeadline");
                thread2.setDaemon(true);
                thread2.setPriority(4);
                return thread2;
        }
    }
}
