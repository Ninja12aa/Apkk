package S5;

import com.google.android.gms.internal.measurement.V6;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import p227o5.C3125b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class A5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3125b f6749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B5 f6750b;

    public A5(B5 b10, C3125b c3125b) {
        this.f6749a = c3125b;
        Objects.requireNonNull(b10);
        this.f6750b = b10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        H5 h10 = this.f6750b.f6768c;
        h10.f6900d = null;
        if (this.f6749a.f33888b != 7777) {
            h10.w();
            return;
        }
        if (h10.f6903g == null) {
            h10.f6903g = Executors.newScheduledThreadPool(1);
        }
        h10.f6903g.schedule(new Runnable() { // from class: S5.y5
            @Override // java.lang.Runnable
            public final void run() {
                final H5 h11 = this.f7837a.f6750b.f6768c;
                V6 v10 = h11.f7124a.f7581g;
                C1178s3.m(v10);
                v10.q(new Runnable() { // from class: S5.z5
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        h11.m();
                    }
                });
            }
        }, ((Long) C1198v2.f7742j0.a(null)).longValue(), TimeUnit.MILLISECONDS);
    }
}
