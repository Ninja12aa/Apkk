package C3;

import android.os.Process;
import w0.AbstractC1404c;

/* loaded from: classes.dex */
public final class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1082a;

    /* renamed from: b, reason: collision with root package name */
    public final Runnable f1083b;

    public /* synthetic */ b(Runnable runnable, int i9) {
        this.f1082a = i9;
        this.f1083b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1082a) {
            case 0:
                Process.setThreadPriority(0);
                this.f1083b.run();
                break;
            case 1:
                try {
                    this.f1083b.run();
                    break;
                } catch (Exception e9) {
                    AbstractC1404c.h(e9, "Executor", "Background execution failure.");
                    return;
                }
            default:
                this.f1083b.run();
                break;
        }
    }

    public String toString() {
        switch (this.f1082a) {
            case 2:
                return this.f1083b.toString();
            default:
                return super.toString();
        }
    }
}
