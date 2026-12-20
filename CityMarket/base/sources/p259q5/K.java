package p259q5;

import U5.d;
import U5.l;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class K extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WeakReference f34946e;

    public K(N n10) {
        this.f34946e = new WeakReference(n10);
    }

    @Override // U5.d, U5.f
    public final void f3(l lVar) {
        N n10 = (N) this.f34946e.get();
        if (n10 == null) {
            return;
        }
        J j10 = new J(this, n10, n10, lVar);
        W w10 = n10.f34954a.f35029i;
        w10.sendMessage(w10.obtainMessage(1, j10));
    }
}
