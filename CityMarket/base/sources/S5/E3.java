package S5;

import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class E3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E6 f6822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U3 f6823b;

    public E3(U3 u10, E6 e10) {
        this.f6822a = e10;
        Objects.requireNonNull(u10);
        this.f6823b = u10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        U3 u10 = this.f6823b;
        u10.f7108e.W();
        p6 p6Var = u10.f7108e;
        Dc.a.o(p6Var);
        E6 e10 = this.f6822a;
        C3247p.e(e10.f6838a);
        p6Var.n0(e10);
        p6Var.o0(e10);
    }
}
