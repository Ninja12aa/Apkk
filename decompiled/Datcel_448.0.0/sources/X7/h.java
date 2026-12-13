package X7;

import Q7.Y;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* loaded from: classes.dex */
public abstract class h extends Y {

    /* renamed from: c, reason: collision with root package name */
    public c f7625c;

    @Override // Q7.A
    public final void c(z7.k kVar, Runnable runnable) {
        c cVar = this.f7625c;
        AtomicLongFieldUpdater atomicLongFieldUpdater = c.f7610u;
        cVar.b(runnable, k.f7635g);
    }
}
