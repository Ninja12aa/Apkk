package u;

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class X implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f13179H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Z f13180L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ long f13181M;

    public /* synthetic */ X(Z z3, long j, int i6) {
        this.f13179H = i6;
        this.f13180L = z3;
        this.f13181M = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13179H) {
            case 0:
                Z z3 = this.f13180L;
                z3.f13184b.execute(new X(z3, this.f13181M, 3));
                return;
            case 1:
                Z z4 = this.f13180L;
                z4.f13184b.execute(new X(z4, this.f13181M, 2));
                return;
            case 2:
                long j = this.f13181M;
                Z z6 = this.f13180L;
                if (j == z6.f13192k) {
                    z6.a();
                    return;
                }
                return;
            default:
                long j6 = this.f13181M;
                Z z7 = this.f13180L;
                if (j6 == z7.f13192k) {
                    ScheduledFuture scheduledFuture = z7.j;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(true);
                        z7.j = null;
                    }
                    a0.i iVar = z7.f13199r;
                    if (iVar != null) {
                        iVar.a(new Object());
                        z7.f13199r = null;
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
