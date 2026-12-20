package S5;

import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: renamed from: S5.x3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1213x3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1102i f7823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U3 f7824b;

    public RunnableC1213x3(U3 u10, C1102i c1102i) {
        this.f7823a = c1102i;
        Objects.requireNonNull(u10);
        this.f7824b = u10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        U3 u10 = this.f7824b;
        u10.f7108e.W();
        C1102i c1102i = this.f7823a;
        Object objZza = c1102i.f7368c.zza();
        p6 p6Var = u10.f7108e;
        if (objZza == null) {
            p6Var.getClass();
            String str = c1102i.f7366a;
            C3247p.h(str);
            E6 e6R = p6Var.R(str);
            if (e6R != null) {
                p6Var.b0(c1102i, e6R);
                return;
            }
            return;
        }
        p6Var.getClass();
        String str2 = c1102i.f7366a;
        C3247p.h(str2);
        E6 e6R2 = p6Var.R(str2);
        if (e6R2 != null) {
            p6Var.a0(c1102i, e6R2);
        }
    }
}
