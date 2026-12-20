package A0;

import android.os.CancellationSignal;
import p382y1.C3361h;

/* JADX INFO: compiled from: CancellationSignal.java */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f68a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C3361h f69b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CancellationSignal f70c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f71d;

    public final void a() {
        synchronized (this) {
            try {
                if (this.f68a) {
                    return;
                }
                this.f68a = true;
                this.f71d = true;
                C3361h c3361h = this.f69b;
                CancellationSignal cancellationSignal = this.f70c;
                if (c3361h != null) {
                    try {
                        c3361h.f37725a.cancel();
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.f71d = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                if (cancellationSignal != null) {
                    cancellationSignal.cancel();
                }
                synchronized (this) {
                    this.f71d = false;
                    notifyAll();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
