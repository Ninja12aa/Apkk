package S5;

import com.google.android.gms.internal.measurement.C1945x6;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1945x6 f6780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f6781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f6782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ R4 f6783d;

    public C4(R4 r10, C1945x6 c1945x6, long j10, boolean z10) {
        this.f6780a = c1945x6;
        this.f6781b = j10;
        this.f6782c = z10;
        Objects.requireNonNull(r10);
        this.f6783d = r10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        R4 r10 = this.f6783d;
        C1945x6 c1945x6 = this.f6780a;
        r10.o(c1945x6);
        r10.A(c1945x6, this.f6781b, false, this.f6782c);
    }
}
