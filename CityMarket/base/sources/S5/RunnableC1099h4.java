package S5;

import java.util.Objects;

/* JADX INFO: renamed from: S5.h4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1099h4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f7356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ R4 f7357b;

    public RunnableC1099h4(R4 r10, long j10) {
        this.f7356a = j10;
        Objects.requireNonNull(r10);
        this.f7357b = r10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1178s3 c1178s3 = this.f7357b.f7124a;
        C1042a3 c1042a3 = c1178s3.f7579e;
        C1178s3.k(c1042a3);
        X2 x10 = c1042a3.f7196k;
        long j10 = this.f7356a;
        x10.b(j10);
        N2 n10 = c1178s3.f7580f;
        C1178s3.m(n10);
        n10.f7002m.b(Long.valueOf(j10), "Session timeout duration set");
    }
}
