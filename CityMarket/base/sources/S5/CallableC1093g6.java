package S5;

import com.google.android.gms.internal.measurement.C1945x6;
import com.google.android.gms.internal.measurement.zzfg;
import java.util.Objects;
import java.util.concurrent.Callable;
import p275r5.C3247p;

/* JADX INFO: renamed from: S5.g6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class CallableC1093g6 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E6 f7302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p6 f7303b;

    public CallableC1093g6(p6 p6Var, E6 e10) {
        this.f7302a = e10;
        Objects.requireNonNull(p6Var);
        this.f7303b = p6Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        E6 e10 = this.f7302a;
        String str = e10.f6838a;
        C3247p.h(str);
        p6 p6Var = this.f7303b;
        C1945x6 c1945x6A = p6Var.a(str);
        zzfg zzfgVar = zzfg.ANALYTICS_STORAGE;
        if (c1945x6A.j(zzfgVar) && C1945x6.d(100, e10.f6856s).j(zzfgVar)) {
            return p6Var.d0(e10).I();
        }
        p6Var.c().f7003n.a("Analytics storage consent denied. Returning null app instance id");
        return null;
    }
}
