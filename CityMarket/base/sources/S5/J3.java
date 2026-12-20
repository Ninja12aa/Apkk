package S5;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class J3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u6 f6926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E6 f6927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ U3 f6928c;

    public J3(U3 u10, u6 u6Var, E6 e10) {
        this.f6926a = u6Var;
        this.f6927b = e10;
        Objects.requireNonNull(u10);
        this.f6928c = u10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        U3 u10 = this.f6928c;
        u10.f7108e.W();
        u6 u6Var = this.f6926a;
        Object objZza = u6Var.zza();
        E6 e10 = this.f6927b;
        p6 p6Var = u10.f7108e;
        if (objZza == null) {
            p6Var.Y(u6Var.f7652b, e10);
        } else {
            p6Var.X(u6Var, e10);
        }
    }
}
