package S5;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C1574b7;
import java.util.Objects;

/* JADX INFO: renamed from: S5.j5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1116j5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1574b7 f7395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H5 f7396b;

    public RunnableC1116j5(H5 h10, C1574b7 c1574b7) {
        this.f7395a = c1574b7;
        Objects.requireNonNull(h10);
        this.f7396b = h10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        H5 h10 = this.f7396b;
        InterfaceC1219y2 interfaceC1219y2 = h10.f6900d;
        C1178s3 c1178s3 = h10.f7124a;
        if (interfaceC1219y2 == null) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f6995f.a("Failed to send current screen to service");
            return;
        }
        try {
            C1574b7 c1574b7 = this.f7395a;
            if (c1574b7 == null) {
                interfaceC1219y2.t0(0L, null, null, c1178s3.f7575a.getPackageName());
            } else {
                interfaceC1219y2.t0(c1574b7.f17903c, c1574b7.f17901a, c1574b7.f17902b, c1178s3.f7575a.getPackageName());
            }
            h10.u();
        } catch (RemoteException e10) {
            N2 n11 = c1178s3.f7580f;
            C1178s3.m(n11);
            n11.f6995f.b(e10, "Failed to send current screen to the service");
        }
    }
}
