package androidx.camera.core;

import android.os.Process;

/* JADX INFO: renamed from: androidx.camera.core.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1430q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f13934b;

    public /* synthetic */ RunnableC1430q(Runnable runnable, int i10) {
        this.f13933a = i10;
        this.f13934b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable = this.f13934b;
        switch (this.f13933a) {
            case 0:
                Process.setThreadPriority(-3);
                runnable.run();
                break;
            default:
                p290s4.f fVar = p290s4.f.f35764a;
                if (runnable != null) {
                    runnable.run();
                }
                break;
        }
    }
}
