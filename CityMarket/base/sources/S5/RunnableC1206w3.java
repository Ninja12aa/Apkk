package S5;

import java.util.Objects;

/* JADX INFO: renamed from: S5.w3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1206w3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1102i f7798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E6 f7799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ U3 f7800c;

    public RunnableC1206w3(U3 u10, C1102i c1102i, E6 e10) {
        this.f7798a = c1102i;
        this.f7799b = e10;
        Objects.requireNonNull(u10);
        this.f7800c = u10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        U3 u10 = this.f7800c;
        u10.f7108e.W();
        C1102i c1102i = this.f7798a;
        Object objZza = c1102i.f7368c.zza();
        E6 e10 = this.f7799b;
        p6 p6Var = u10.f7108e;
        if (objZza == null) {
            p6Var.b0(c1102i, e10);
        } else {
            p6Var.a0(c1102i, e10);
        }
    }
}
