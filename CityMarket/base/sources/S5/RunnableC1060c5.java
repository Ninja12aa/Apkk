package S5;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzfg;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import p275r5.C3247p;

/* JADX INFO: renamed from: S5.c5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1060c5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f7246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E6 f7247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H5 f7248c;

    public RunnableC1060c5(H5 h10, AtomicReference atomicReference, E6 e10) {
        this.f7246a = atomicReference;
        this.f7247b = e10;
        Objects.requireNonNull(h10);
        this.f7248c = h10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        AtomicReference atomicReference2 = this.f7246a;
        synchronized (atomicReference2) {
            try {
                try {
                    H5 h10 = this.f7248c;
                    C1178s3 c1178s3 = h10.f7124a;
                    C1042a3 c1042a3 = c1178s3.f7579e;
                    C1178s3.k(c1042a3);
                    if (!c1042a3.n().j(zzfg.ANALYTICS_STORAGE)) {
                        N2 n10 = c1178s3.f7580f;
                        C1178s3.m(n10);
                        n10.f7000k.a("Analytics storage consent denied; will not get app instance id");
                        R4 r10 = h10.f7124a.f7587m;
                        C1178s3.l(r10);
                        r10.f7065g.set(null);
                        C1042a3 c1042a4 = c1178s3.f7579e;
                        C1178s3.k(c1042a4);
                        c1042a4.f7192g.b(null);
                        atomicReference2.set(null);
                        atomicReference2.notify();
                        return;
                    }
                    InterfaceC1219y2 interfaceC1219y2 = h10.f6900d;
                    if (interfaceC1219y2 == null) {
                        N2 n11 = c1178s3.f7580f;
                        C1178s3.m(n11);
                        n11.f6995f.a("Failed to get app instance id");
                        atomicReference2.notify();
                        return;
                    }
                    E6 e10 = this.f7247b;
                    C3247p.h(e10);
                    atomicReference2.set(interfaceC1219y2.u0(e10));
                    String str = (String) atomicReference2.get();
                    if (str != null) {
                        R4 r11 = h10.f7124a.f7587m;
                        C1178s3.l(r11);
                        r11.f7065g.set(str);
                        C1042a3 c1042a5 = c1178s3.f7579e;
                        C1178s3.k(c1042a5);
                        c1042a5.f7192g.b(str);
                    }
                    h10.u();
                    atomicReference = this.f7246a;
                    atomicReference.notify();
                } catch (RemoteException e11) {
                    N2 n12 = this.f7248c.f7124a.f7580f;
                    C1178s3.m(n12);
                    n12.f6995f.b(e11, "Failed to get app instance id");
                    atomicReference = this.f7246a;
                }
            } catch (Throwable th) {
                this.f7246a.notify();
                throw th;
            }
        }
    }
}
