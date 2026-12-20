package S5;

import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: renamed from: S5.u3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1192u3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E6 f7646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U3 f7647b;

    public RunnableC1192u3(U3 u10, E6 e10) {
        this.f7646a = e10;
        Objects.requireNonNull(u10);
        this.f7647b = u10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        U3 u10 = this.f7647b;
        u10.f7108e.W();
        p6 p6Var = u10.f7108e;
        Dc.a.o(p6Var);
        E6 e10 = this.f7646a;
        C3247p.h(e10);
        String str = e10.f6838a;
        C3247p.e(str);
        if (((Boolean) C1198v2.f7731f1.a(null)).booleanValue()) {
            com.google.android.gms.internal.measurement.G6 g10 = p6Var.f7507c;
            p6.V(g10);
            g10.l(str, e10.f6836H);
        }
    }
}
