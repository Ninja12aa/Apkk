package S5;

import java.util.Objects;

/* JADX INFO: renamed from: S5.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1063d0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f7252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E0 f7253b;

    public RunnableC1063d0(E0 e10, long j10) {
        this.f7252a = j10;
        Objects.requireNonNull(e10);
        this.f7253b = e10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7253b.m(this.f7252a);
    }
}
