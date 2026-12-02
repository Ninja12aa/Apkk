package K;

import B0.RunnableC0053p;
import O2.AbstractC0161a6;
import O2.O0;
import d3.InterfaceFutureC0908a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class m implements InterfaceFutureC0908a {

    /* renamed from: H, reason: collision with root package name */
    public ArrayList f1619H;

    /* renamed from: L, reason: collision with root package name */
    public ArrayList f1620L;

    /* renamed from: M, reason: collision with root package name */
    public final boolean f1621M;

    /* renamed from: Q, reason: collision with root package name */
    public final AtomicInteger f1622Q;

    /* renamed from: X, reason: collision with root package name */
    public final a0.m f1623X = AbstractC0161a6.a(new A2.f(8, this));

    /* renamed from: Y, reason: collision with root package name */
    public a0.i f1624Y;

    public m(ArrayList arrayList, boolean z3, J.a aVar) {
        this.f1619H = arrayList;
        this.f1620L = new ArrayList(arrayList.size());
        this.f1621M = z3;
        this.f1622Q = new AtomicInteger(arrayList.size());
        a(new RunnableC0053p(6, this), O0.a());
        if (this.f1619H.isEmpty()) {
            this.f1624Y.a(new ArrayList(this.f1620L));
            return;
        }
        for (int i6 = 0; i6 < this.f1619H.size(); i6++) {
            this.f1620L.add(null);
        }
        ArrayList arrayList2 = this.f1619H;
        for (int i7 = 0; i7 < arrayList2.size(); i7++) {
            InterfaceFutureC0908a interfaceFutureC0908a = (InterfaceFutureC0908a) arrayList2.get(i7);
            interfaceFutureC0908a.a(new l(this, i7, interfaceFutureC0908a), aVar);
        }
    }

    @Override // d3.InterfaceFutureC0908a
    public final void a(Runnable runnable, Executor executor) {
        this.f1623X.f5390L.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z3) {
        ArrayList arrayList = this.f1619H;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceFutureC0908a) it.next()).cancel(z3);
            }
        }
        return this.f1623X.cancel(z3);
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return (List) this.f1623X.f5390L.get(j, timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f1623X.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f1623X.f5390L.isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        ArrayList arrayList = this.f1619H;
        if (arrayList != null && !isDone()) {
            Iterator it = arrayList.iterator();
            loop0: while (it.hasNext()) {
                InterfaceFutureC0908a interfaceFutureC0908a = (InterfaceFutureC0908a) it.next();
                while (!interfaceFutureC0908a.isDone()) {
                    try {
                        interfaceFutureC0908a.get();
                    } catch (Error e5) {
                        throw e5;
                    } catch (InterruptedException e6) {
                        throw e6;
                    } catch (Throwable unused) {
                        if (this.f1621M) {
                            break loop0;
                        }
                    }
                }
            }
        }
        return (List) this.f1623X.f5390L.get();
    }
}
