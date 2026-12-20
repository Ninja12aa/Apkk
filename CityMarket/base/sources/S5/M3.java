package S5;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class M3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E6 f6985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U3 f6986b;

    public M3(U3 u10, E6 e10) {
        this.f6985a = e10;
        Objects.requireNonNull(u10);
        this.f6986b = u10;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        U3 u10 = this.f6986b;
        u10.f7108e.W();
        u10.f7108e.Z(this.f6985a);
    }
}
