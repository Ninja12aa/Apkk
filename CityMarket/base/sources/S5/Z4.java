package S5;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Z4 extends B2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f7178e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ H5 f7179f;

    public Z4(H5 h10, AtomicReference atomicReference) {
        this.f7178e = atomicReference;
        Objects.requireNonNull(h10);
        this.f7179f = h10;
    }

    @Override // S5.C2
    public final void W(X5 x10) {
        AtomicReference atomicReference = this.f7178e;
        synchronized (atomicReference) {
            N2 n10 = this.f7179f.f7124a.f7580f;
            C1178s3.m(n10);
            n10.f7003n.b(Integer.valueOf(x10.f7149a.size()), "[sgtm] Got upload batches from service. count");
            atomicReference.set(x10);
            atomicReference.notifyAll();
        }
    }
}
