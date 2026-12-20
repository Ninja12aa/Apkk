package S5;

import android.content.SharedPreferences;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C1928w6;
import com.google.android.gms.internal.measurement.C1945x6;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class A4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1928w6 f6747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ R4 f6748b;

    public A4(R4 r10, C1928w6 c1928w6) {
        this.f6747a = c1928w6;
        Objects.requireNonNull(r10);
        this.f6748b = r10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        R4 r10 = this.f6748b;
        C1178s3 c1178s3 = r10.f7124a;
        C1042a3 c1042a3 = c1178s3.f7579e;
        C1178s3.k(c1042a3);
        c1042a3.g();
        c1042a3.g();
        C1928w6 c1928w6C = C1928w6.c(c1042a3.l().getString("dma_consent_settings", null));
        C1928w6 c1928w6 = this.f6747a;
        boolean zM = C1945x6.m(c1928w6.f18442a, c1928w6C.f18442a);
        N2 n10 = c1178s3.f7580f;
        if (!zM) {
            C1178s3.m(n10);
            n10.f7001l.b(Integer.valueOf(c1928w6.f18442a), "Lower precedence consent source ignored, proposed source");
            return;
        }
        SharedPreferences.Editor editorEdit = c1042a3.l().edit();
        editorEdit.putString("dma_consent_settings", c1928w6.f18443b);
        editorEdit.apply();
        C1178s3.m(n10);
        n10.f7003n.b(c1928w6, "Setting DMA consent(FE)");
        C1178s3 c1178s4 = r10.f7124a;
        if (c1178s4.q().r()) {
            final H5 h5Q = c1178s4.q();
            h5Q.g();
            h5Q.h();
            h5Q.v(new Runnable() { // from class: S5.C5
                @Override // java.lang.Runnable
                public final void run() {
                    H5 h10 = h5Q;
                    InterfaceC1219y2 interfaceC1219y2 = h10.f6900d;
                    C1178s3 c1178s5 = h10.f7124a;
                    if (interfaceC1219y2 == null) {
                        N2 n11 = c1178s5.f7580f;
                        C1178s3.m(n11);
                        n11.f6995f.a("Failed to send Dma consent settings to service");
                        return;
                    }
                    try {
                        interfaceC1219y2.M2(h10.x(false));
                        h10.u();
                    } catch (RemoteException e10) {
                        N2 n12 = c1178s5.f7580f;
                        C1178s3.m(n12);
                        n12.f6995f.b(e10, "Failed to send Dma consent settings to the service");
                    }
                }
            });
            return;
        }
        H5 h5Q2 = c1178s4.q();
        h5Q2.g();
        h5Q2.h();
        if (h5Q2.p()) {
            h5Q2.v(new RunnableC1153o5(h5Q2, h5Q2.x(false)));
        }
    }
}
