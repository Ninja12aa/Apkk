package S5;

import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class D3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E6 f6805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U3 f6806b;

    public D3(U3 u10, E6 e10) {
        this.f6805a = e10;
        Objects.requireNonNull(u10);
        this.f6806b = u10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        U3 u10 = this.f6806b;
        u10.f7108e.W();
        p6 p6Var = u10.f7108e;
        Dc.a.o(p6Var);
        E6 e10 = this.f6805a;
        C3247p.e(e10.f6838a);
        p6Var.d0(e10);
    }
}
