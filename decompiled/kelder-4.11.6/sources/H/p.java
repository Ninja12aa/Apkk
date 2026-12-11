package H;

import X2.AbstractC0329u;
import X2.K3;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class p implements ListenableFuture {

    /* renamed from: S, reason: collision with root package name */
    public ArrayList f1763S;

    /* renamed from: T, reason: collision with root package name */
    public ArrayList f1764T;

    /* renamed from: U, reason: collision with root package name */
    public final boolean f1765U;

    /* renamed from: V, reason: collision with root package name */
    public final AtomicInteger f1766V;

    /* renamed from: W, reason: collision with root package name */
    public final androidx.concurrent.futures.n f1767W = K3.a(new J3.c(19, this));

    /* renamed from: X, reason: collision with root package name */
    public androidx.concurrent.futures.k f1768X;

    public p(ArrayList arrayList, boolean z2, G.b bVar) {
        this.f1763S = arrayList;
        this.f1764T = new ArrayList(arrayList.size());
        this.f1765U = z2;
        this.f1766V = new AtomicInteger(arrayList.size());
        addListener(new A3.a(8, this), AbstractC0329u.a());
        if (this.f1763S.isEmpty()) {
            this.f1768X.b(new ArrayList(this.f1764T));
            return;
        }
        for (int i5 = 0; i5 < this.f1763S.size(); i5++) {
            this.f1764T.add(null);
        }
        ArrayList arrayList2 = this.f1763S;
        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
            ListenableFuture listenableFuture = (ListenableFuture) arrayList2.get(i6);
            listenableFuture.addListener(new o(this, i6, listenableFuture), bVar);
        }
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void addListener(Runnable runnable, Executor executor) {
        this.f1767W.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z2) {
        ArrayList arrayList = this.f1763S;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((ListenableFuture) it.next()).cancel(z2);
            }
        }
        return this.f1767W.cancel(z2);
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return (List) this.f1767W.f5597T.get(j, timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f1767W.f5597T.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f1767W.f5597T.isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        ArrayList arrayList = this.f1763S;
        if (arrayList != null && !isDone()) {
            Iterator it = arrayList.iterator();
            loop0: while (it.hasNext()) {
                ListenableFuture listenableFuture = (ListenableFuture) it.next();
                while (!listenableFuture.isDone()) {
                    try {
                        listenableFuture.get();
                    } catch (Error e6) {
                        throw e6;
                    } catch (InterruptedException e7) {
                        throw e7;
                    } catch (Throwable unused) {
                        if (this.f1765U) {
                            break loop0;
                        }
                    }
                }
            }
        }
        return (List) this.f1767W.f5597T.get();
    }
}
