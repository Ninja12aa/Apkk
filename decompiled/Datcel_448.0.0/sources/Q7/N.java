package Q7;

import java.util.concurrent.ScheduledFuture;

/* loaded from: classes.dex */
public final class N implements O {

    /* renamed from: a, reason: collision with root package name */
    public final ScheduledFuture f5531a;

    public N(ScheduledFuture scheduledFuture) {
        this.f5531a = scheduledFuture;
    }

    @Override // Q7.O
    public final void a() {
        this.f5531a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.f5531a + ']';
    }
}
