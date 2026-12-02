package K;

import O2.AbstractC0161a6;
import d3.InterfaceFutureC0908a;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class d implements InterfaceFutureC0908a {

    /* renamed from: H, reason: collision with root package name */
    public final InterfaceFutureC0908a f1599H;

    /* renamed from: L, reason: collision with root package name */
    public a0.i f1600L;

    public d(InterfaceFutureC0908a interfaceFutureC0908a) {
        interfaceFutureC0908a.getClass();
        this.f1599H = interfaceFutureC0908a;
    }

    public static d b(InterfaceFutureC0908a interfaceFutureC0908a) {
        if (interfaceFutureC0908a instanceof d) {
            return (d) interfaceFutureC0908a;
        }
        return new d(interfaceFutureC0908a);
    }

    @Override // d3.InterfaceFutureC0908a
    public final void a(Runnable runnable, Executor executor) {
        this.f1599H.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z3) {
        return this.f1599H.cancel(z3);
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return this.f1599H.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f1599H.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f1599H.isDone();
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) {
        return this.f1599H.get(j, timeUnit);
    }

    public d() {
        this.f1599H = AbstractC0161a6.a(new A2.f(7, this));
    }
}
