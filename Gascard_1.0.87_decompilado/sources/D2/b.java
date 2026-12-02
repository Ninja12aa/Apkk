package D2;

import O2.F6;
import android.os.Process;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f743H;

    /* renamed from: L, reason: collision with root package name */
    public final Runnable f744L;

    public /* synthetic */ b(Runnable runnable, int i6) {
        this.f743H = i6;
        this.f744L = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f743H) {
            case 0:
                Process.setThreadPriority(0);
                this.f744L.run();
                return;
            case 1:
                this.f744L.run();
                return;
            case 2:
                try {
                    this.f744L.run();
                    return;
                } catch (Exception e5) {
                    F6.b("Executor", "Background execution failure.", e5);
                    return;
                }
            default:
                this.f744L.run();
                return;
        }
    }

    public String toString() {
        switch (this.f743H) {
            case 3:
                return this.f744L.toString();
            default:
                return super.toString();
        }
    }
}
