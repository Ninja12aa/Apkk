package U1;

import android.app.Notification;
import androidx.work.impl.foreground.SystemForegroundService;

/* JADX INFO: compiled from: SystemForegroundService.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Notification f8277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SystemForegroundService f8278c;

    public d(SystemForegroundService systemForegroundService, int i10, Notification notification) {
        this.f8278c = systemForegroundService;
        this.f8276a = i10;
        this.f8277b = notification;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8278c.f16115e.notify(this.f8276a, this.f8277b);
    }
}
