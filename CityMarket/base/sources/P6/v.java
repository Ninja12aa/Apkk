package P6;

import W5.C1246k;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.3.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1246k f5950a;

    public v() {
        this.f5950a = null;
    }

    public v(C1246k c1246k) {
        this.f5950a = c1246k;
    }

    public void a(Exception exc) {
        C1246k c1246k = this.f5950a;
        if (c1246k != null) {
            c1246k.c(exc);
        }
    }

    public abstract void b();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            b();
        } catch (Exception e10) {
            a(e10);
        }
    }
}
