package k0;

import android.os.Process;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h extends Thread {

    /* renamed from: H, reason: collision with root package name */
    public final int f11414H;

    public h(Runnable runnable) {
        super(runnable, "fonts-androidx");
        this.f11414H = 10;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.f11414H);
        super.run();
    }
}
