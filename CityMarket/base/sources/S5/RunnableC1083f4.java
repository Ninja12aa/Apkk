package S5;

import java.util.Objects;

/* JADX INFO: renamed from: S5.f4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1083f4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f7287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ R4 f7288b;

    public RunnableC1083f4(R4 r10, boolean z10) {
        this.f7287a = z10;
        Objects.requireNonNull(r10);
        this.f7288b = r10;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004c  */
    @Override // java.lang.Runnable
    public final void run() {
        R4 r10 = this.f7288b;
        C1178s3 c1178s3 = r10.f7124a;
        boolean zG = c1178s3.g();
        boolean z10 = false;
        boolean z11 = c1178s3.f7600z != null && c1178s3.f7600z.booleanValue();
        boolean z12 = this.f7287a;
        c1178s3.f7600z = Boolean.valueOf(z12);
        if (z11 == z12) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f7003n.b(Boolean.valueOf(z12), "Default data collection state already set to");
        }
        if (c1178s3.g() != zG) {
            boolean zG2 = c1178s3.g();
            if (c1178s3.f7600z != null && c1178s3.f7600z.booleanValue()) {
                z10 = true;
            }
            if (zG2 != z10) {
                N2 n11 = c1178s3.f7580f;
                C1178s3.m(n11);
                n11.f7000k.c(Boolean.valueOf(z12), Boolean.valueOf(zG), "Default data collection is different than actual status");
            }
        } else {
            N2 n12 = c1178s3.f7580f;
            C1178s3.m(n12);
            n12.f7000k.c(Boolean.valueOf(z12), Boolean.valueOf(zG), "Default data collection is different than actual status");
        }
        r10.D();
    }
}
