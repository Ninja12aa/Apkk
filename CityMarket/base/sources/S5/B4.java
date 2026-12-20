package S5;

import com.google.android.gms.internal.measurement.C1945x6;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class B4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1945x6 f6762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f6763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f6764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ R4 f6765d;

    public B4(R4 r10, C1945x6 c1945x6, long j10, boolean z10) {
        this.f6762a = c1945x6;
        this.f6763b = j10;
        this.f6764c = z10;
        Objects.requireNonNull(r10);
        this.f6765d = r10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        R4 r10 = this.f6765d;
        C1945x6 c1945x6 = this.f6762a;
        r10.o(c1945x6);
        r10.A(c1945x6, this.f6763b, true, this.f6764c);
    }
}
