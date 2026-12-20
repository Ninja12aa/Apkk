package N6;

import W5.C1246k;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1246k f5062a;

    public j() {
        this.f5062a = null;
    }

    public j(C1246k c1246k) {
        this.f5062a = c1246k;
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Exception e10) {
            C1246k c1246k = this.f5062a;
            if (c1246k != null) {
                c1246k.c(e10);
            }
        }
    }
}
