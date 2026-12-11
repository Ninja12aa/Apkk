package B;

import java.util.Locale;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class r implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f257a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicInteger f258b;

    public r(int i5) {
        this.f257a = i5;
        switch (i5) {
            case 1:
                this.f258b = new AtomicInteger(0);
                break;
            case 2:
                this.f258b = new AtomicInteger(0);
                break;
            case 3:
                this.f258b = new AtomicInteger(0);
                break;
            default:
                this.f258b = new AtomicInteger(0);
                break;
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f257a) {
            case 0:
                Thread thread = new Thread(runnable);
                Locale locale = Locale.US;
                thread.setName("CameraX-core_camera_" + this.f258b.getAndIncrement());
                return thread;
            case 1:
                Thread thread2 = new Thread(new A.b(7, runnable));
                Locale locale2 = Locale.US;
                thread2.setName("CameraX-camerax_audio_" + this.f258b.getAndIncrement());
                return thread2;
            case 2:
                Thread thread3 = new Thread(runnable);
                Locale locale3 = Locale.US;
                thread3.setName("CameraX-camerax_io_" + this.f258b.getAndIncrement());
                return thread3;
            default:
                Thread thread4 = new Thread(runnable);
                thread4.setName("arch_disk_io_" + this.f258b.getAndIncrement());
                return thread4;
        }
    }
}
