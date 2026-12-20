package S5;

import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class L5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p6 f6979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f6980b;

    public L5(Q5 q10, p6 p6Var, Runnable runnable) {
        this.f6979a = p6Var;
        this.f6980b = runnable;
        Objects.requireNonNull(q10);
    }

    @Override // java.lang.Runnable
    public final void run() {
        p6 p6Var = this.f6979a;
        p6Var.W();
        p6Var.e().g();
        if (p6Var.f7522r == null) {
            p6Var.f7522r = new ArrayList();
        }
        p6Var.f7522r.add(this.f6980b);
        p6Var.r();
    }
}
