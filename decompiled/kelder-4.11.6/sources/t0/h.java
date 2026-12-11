package t0;

import android.os.Process;

/* loaded from: classes.dex */
public final class h extends Thread {

    /* renamed from: S, reason: collision with root package name */
    public final int f11808S;

    public h(Runnable runnable) {
        super(runnable, "fonts-androidx");
        this.f11808S = 10;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.f11808S);
        super.run();
    }
}
