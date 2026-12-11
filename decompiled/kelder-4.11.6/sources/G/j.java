package G;

import Y2.AbstractC0438i0;
import android.os.Process;

/* loaded from: classes.dex */
public final class j implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f1682S;

    /* renamed from: T, reason: collision with root package name */
    public final Runnable f1683T;

    public /* synthetic */ j(Runnable runnable, int i5) {
        this.f1682S = i5;
        this.f1683T = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1682S) {
            case 0:
                this.f1683T.run();
                break;
            case 1:
                Process.setThreadPriority(0);
                this.f1683T.run();
                break;
            case 2:
                try {
                    this.f1683T.run();
                    break;
                } catch (Exception e6) {
                    AbstractC0438i0.b("Executor", "Background execution failure.", e6);
                    return;
                }
            default:
                this.f1683T.run();
                break;
        }
    }

    public String toString() {
        switch (this.f1682S) {
            case 3:
                return this.f1683T.toString();
            default:
                return super.toString();
        }
    }
}
