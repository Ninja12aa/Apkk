package U1;

import androidx.work.impl.foreground.SystemForegroundService;

/* JADX INFO: compiled from: SystemForegroundService.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SystemForegroundService f8280b;

    public e(SystemForegroundService systemForegroundService, int i10) {
        this.f8280b = systemForegroundService;
        this.f8279a = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8280b.f16115e.cancel(this.f8279a);
    }
}
