package S5;

import java.util.Objects;

/* JADX INFO: renamed from: S5.z4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1228z4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Boolean f7846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ R4 f7847b;

    public RunnableC1228z4(R4 r10, Boolean bool) {
        this.f7846a = bool;
        Objects.requireNonNull(r10);
        this.f7847b = r10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7847b.C(this.f7846a, true);
    }
}
