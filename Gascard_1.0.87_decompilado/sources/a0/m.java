package a0;

import d3.InterfaceFutureC0908a;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class m implements InterfaceFutureC0908a {

    /* renamed from: H, reason: collision with root package name */
    public final WeakReference f5389H;

    /* renamed from: L, reason: collision with root package name */
    public final l f5390L = new l(this);

    public m(i iVar) {
        this.f5389H = new WeakReference(iVar);
    }

    @Override // d3.InterfaceFutureC0908a
    public final void a(Runnable runnable, Executor executor) {
        this.f5390L.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z3) {
        i iVar = (i) this.f5389H.get();
        boolean cancel = this.f5390L.cancel(z3);
        if (cancel && iVar != null) {
            iVar.f5384a = null;
            iVar.f5385b = null;
            iVar.f5386c.j(null);
        }
        return cancel;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f5390L.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f5390L.f5381H instanceof C0658a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f5390L.isDone();
    }

    public final String toString() {
        return this.f5390L.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.f5390L.get(j, timeUnit);
    }
}
