package j5;

import c5.M;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* loaded from: classes.dex */
public abstract class h extends M {

    /* renamed from: U, reason: collision with root package name */
    public c f10385U;

    @Override // c5.r
    public final void w(I4.k kVar, Runnable runnable) {
        c cVar = this.f10385U;
        AtomicLongFieldUpdater atomicLongFieldUpdater = c.f10370Z;
        cVar.c(runnable, false);
    }
}
