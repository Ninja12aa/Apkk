package x3;

import a0.C0658a;
import io.sentry.C1174q;
import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h extends a0.h implements ScheduledFuture {

    /* renamed from: a0, reason: collision with root package name */
    public final ScheduledFuture f14067a0;

    public h(g gVar) {
        this.f14067a0 = gVar.a(new C1174q(this));
    }

    @Override // a0.h
    public final void c() {
        boolean z3;
        ScheduledFuture scheduledFuture = this.f14067a0;
        Object obj = this.f5381H;
        if ((obj instanceof C0658a) && ((C0658a) obj).f5362a) {
            z3 = true;
        } else {
            z3 = false;
        }
        scheduledFuture.cancel(z3);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.f14067a0.compareTo(delayed);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f14067a0.getDelay(timeUnit);
    }
}
