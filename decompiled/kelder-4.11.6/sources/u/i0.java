package u;

import java.util.concurrent.ScheduledFuture;

/* loaded from: classes.dex */
public final /* synthetic */ class i0 implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f11990S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ l0 f11991T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ long f11992U;

    public /* synthetic */ i0(l0 l0Var, long j, int i5) {
        this.f11990S = i5;
        this.f11991T = l0Var;
        this.f11992U = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11990S) {
            case 0:
                l0 l0Var = this.f11991T;
                l0Var.getClass();
                l0Var.f12027b.execute(new i0(l0Var, this.f11992U, 3));
                break;
            case 1:
                l0 l0Var2 = this.f11991T;
                l0Var2.getClass();
                l0Var2.f12027b.execute(new i0(l0Var2, this.f11992U, 2));
                break;
            case 2:
                l0 l0Var3 = this.f11991T;
                if (this.f11992U == l0Var3.f12035k) {
                    l0Var3.b();
                    break;
                }
                break;
            default:
                l0 l0Var4 = this.f11991T;
                if (this.f11992U == l0Var4.f12035k) {
                    ScheduledFuture scheduledFuture = l0Var4.j;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(true);
                        l0Var4.j = null;
                    }
                    androidx.concurrent.futures.k kVar = l0Var4.f12042r;
                    if (kVar != null) {
                        kVar.b(new B.l0());
                        l0Var4.f12042r = null;
                        break;
                    }
                }
                break;
        }
    }
}
