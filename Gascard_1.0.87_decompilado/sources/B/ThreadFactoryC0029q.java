package B;

import java.util.Locale;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ThreadFactoryC0029q implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f295a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicInteger f296b;

    public ThreadFactoryC0029q(int i6) {
        this.f295a = i6;
        switch (i6) {
            case 1:
                this.f296b = new AtomicInteger(0);
                return;
            case 2:
                this.f296b = new AtomicInteger(0);
                return;
            default:
                this.f296b = new AtomicInteger(0);
                return;
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f295a) {
            case 0:
                Thread thread = new Thread(new A.d(1, runnable));
                thread.setPriority(7);
                Locale locale = Locale.US;
                thread.setName("CameraX-core_camera_" + this.f296b.getAndIncrement());
                return thread;
            case 1:
                Thread thread2 = new Thread(runnable);
                Locale locale2 = Locale.US;
                thread2.setName("CameraX-camerax_io_" + this.f296b.getAndIncrement());
                return thread2;
            default:
                Thread thread3 = new Thread(runnable);
                thread3.setName("arch_disk_io_" + this.f296b.getAndIncrement());
                return thread3;
        }
    }
}
