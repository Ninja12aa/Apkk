package a5;

import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import z.C1549a;

/* loaded from: classes.dex */
public final class i extends z.h implements ScheduledFuture {

    /* renamed from: u, reason: collision with root package name */
    public final ScheduledFuture f8447u;

    public i(h hVar) {
        this.f8447u = hVar.a(new Y6.f(this, 5));
    }

    @Override // z.h
    public final void b() {
        ScheduledFuture scheduledFuture = this.f8447u;
        Object obj = this.f17897a;
        scheduledFuture.cancel((obj instanceof C1549a) && ((C1549a) obj).f17880a);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.f8447u.compareTo(delayed);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f8447u.getDelay(timeUnit);
    }
}
