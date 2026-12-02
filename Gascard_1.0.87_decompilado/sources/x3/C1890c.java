package x3;

import io.sentry.C1174q;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: x3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1890c implements g {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f14052H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ f f14053L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Runnable f14054M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ long f14055Q;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ long f14056X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ TimeUnit f14057Y;

    public /* synthetic */ C1890c(f fVar, Runnable runnable, long j, long j6, TimeUnit timeUnit, int i6) {
        this.f14052H = i6;
        this.f14053L = fVar;
        this.f14054M = runnable;
        this.f14055Q = j;
        this.f14056X = j6;
        this.f14057Y = timeUnit;
    }

    @Override // x3.g
    public final ScheduledFuture a(C1174q c1174q) {
        switch (this.f14052H) {
            case 0:
                f fVar = this.f14053L;
                return fVar.f14066L.scheduleAtFixedRate(new d(fVar, this.f14054M, c1174q, 0), this.f14055Q, this.f14056X, this.f14057Y);
            default:
                f fVar2 = this.f14053L;
                return fVar2.f14066L.scheduleWithFixedDelay(new d(fVar2, this.f14054M, c1174q, 2), this.f14055Q, this.f14056X, this.f14057Y);
        }
    }
}
