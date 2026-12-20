package S5;

import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;
import p275r5.C3247p;

/* JADX INFO: renamed from: S5.w5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1208w5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1219y2 f7803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B5 f7804b;

    public RunnableC1208w5(B5 b10, InterfaceC1219y2 interfaceC1219y2) {
        this.f7803a = interfaceC1219y2;
        Objects.requireNonNull(b10);
        this.f7804b = b10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        B5 b10 = this.f7804b;
        synchronized (b10) {
            try {
                b10.f6766a = false;
                H5 h10 = b10.f6768c;
                if (!h10.y()) {
                    N2 n10 = h10.f7124a.f7580f;
                    C1178s3.m(n10);
                    n10.f7002m.a("Connected to remote service");
                    InterfaceC1219y2 interfaceC1219y2 = this.f7803a;
                    h10.g();
                    C3247p.h(interfaceC1219y2);
                    h10.f6900d = interfaceC1219y2;
                    h10.u();
                    h10.w();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        H5 h11 = this.f7804b.f6768c;
        ScheduledExecutorService scheduledExecutorService = h11.f6903g;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
            h11.f6903g = null;
        }
    }
}
