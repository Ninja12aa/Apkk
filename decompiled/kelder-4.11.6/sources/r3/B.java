package r3;

import X2.E4;
import Y2.AbstractC0501p0;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import n3.AbstractC1651b;

/* loaded from: classes.dex */
public final class B extends AbstractC1719x {

    /* renamed from: g0, reason: collision with root package name */
    public static final Q f11605g0 = new Q(B.class);

    /* renamed from: d0, reason: collision with root package name */
    public AbstractC1651b f11606d0;

    /* renamed from: e0, reason: collision with root package name */
    public final boolean f11607e0;

    /* renamed from: f0, reason: collision with root package name */
    public C1696A f11608f0;

    public B(AbstractC1651b abstractC1651b, boolean z2) {
        int size = abstractC1651b.size();
        this.f11697Z = null;
        this.f11698a0 = size;
        this.f11606d0 = abstractC1651b;
        this.f11607e0 = z2;
    }

    @Override // r3.r
    public final void c() {
        AbstractC1651b abstractC1651b = this.f11606d0;
        this.f11606d0 = null;
        this.f11608f0 = null;
        if ((this.f11687S instanceof C1701e) && (abstractC1651b != null)) {
            boolean p6 = p();
            T2.g it = abstractC1651b.iterator();
            while (it.hasNext()) {
                ((Future) it.next()).cancel(p6);
            }
        }
    }

    @Override // r3.r
    public final void j() {
        C1696A c1696a = this.f11608f0;
        if (c1696a != null) {
            c1696a.c();
        }
    }

    @Override // r3.r
    public final String k() {
        AbstractC1651b abstractC1651b = this.f11606d0;
        if (abstractC1651b == null) {
            return super.k();
        }
        return "futures=" + abstractC1651b;
    }

    public final void q(AbstractC1651b abstractC1651b) {
        int b2 = AbstractC1719x.f11695b0.b(this);
        E4.i(b2 >= 0, "Less than 0 remaining futures");
        if (b2 == 0) {
            if (abstractC1651b != null) {
                T2.g it = abstractC1651b.iterator();
                while (it.hasNext()) {
                    Future future = (Future) it.next();
                    if (!future.isCancelled()) {
                        try {
                            AbstractC0501p0.a(future);
                        } catch (ExecutionException e6) {
                            r(e6.getCause());
                        } catch (Throwable th) {
                            r(th);
                        }
                    }
                }
            }
            this.f11697Z = null;
            C1696A c1696a = this.f11608f0;
            if (c1696a != null) {
                try {
                    c1696a.f11600U.execute(c1696a);
                } catch (RejectedExecutionException e7) {
                    c1696a.f11601V.n(e7);
                }
            }
            this.f11606d0 = null;
        }
    }

    public final void r(Throwable th) {
        th.getClass();
        if (this.f11607e0 && !n(th)) {
            Set set = this.f11697Z;
            if (set == null) {
                Set newSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
                newSetFromMap.getClass();
                if (!(this.f11687S instanceof C1701e)) {
                    Throwable a3 = a();
                    Objects.requireNonNull(a3);
                    while (a3 != null && newSetFromMap.add(a3)) {
                        a3 = a3.getCause();
                    }
                }
                AbstractC1719x.f11695b0.a(this, newSetFromMap);
                set = this.f11697Z;
                Objects.requireNonNull(set);
            }
            for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
                if (set.add(th2)) {
                }
            }
            f11605g0.a().log(Level.SEVERE, th instanceof Error ? "Input Future failed with Error" : "Got more than one input Future failure. Logging failures after the first", th);
            return;
        }
        boolean z2 = th instanceof Error;
        if (z2) {
            f11605g0.a().log(Level.SEVERE, z2 ? "Input Future failed with Error" : "Got more than one input Future failure. Logging failures after the first", th);
        }
    }

    public final void s() {
        Objects.requireNonNull(this.f11606d0);
        if (this.f11606d0.isEmpty()) {
            C1696A c1696a = this.f11608f0;
            if (c1696a != null) {
                try {
                    c1696a.f11600U.execute(c1696a);
                    return;
                } catch (RejectedExecutionException e6) {
                    c1696a.f11601V.n(e6);
                    return;
                }
            }
            return;
        }
        C c6 = C.f11609S;
        if (this.f11607e0) {
            T2.g it = this.f11606d0.iterator();
            int i5 = 0;
            while (it.hasNext()) {
                ListenableFuture listenableFuture = (ListenableFuture) it.next();
                int i6 = i5 + 1;
                if (listenableFuture.isDone()) {
                    t(listenableFuture);
                } else {
                    listenableFuture.addListener(new e.c(this, i5, listenableFuture), c6);
                }
                i5 = i6;
            }
            return;
        }
        AbstractC1651b abstractC1651b = this.f11606d0;
        e.c cVar = new e.c(11, this, (Object) null);
        T2.g it2 = abstractC1651b.iterator();
        while (it2.hasNext()) {
            ListenableFuture listenableFuture2 = (ListenableFuture) it2.next();
            if (listenableFuture2.isDone()) {
                q(null);
            } else {
                listenableFuture2.addListener(cVar, c6);
            }
        }
    }

    public final void t(ListenableFuture listenableFuture) {
        try {
            if (listenableFuture.isCancelled()) {
                this.f11606d0 = null;
                cancel(false);
            } else {
                try {
                    AbstractC0501p0.a(listenableFuture);
                } catch (ExecutionException e6) {
                    r(e6.getCause());
                } catch (Throwable th) {
                    r(th);
                }
            }
        } finally {
            q(null);
        }
    }
}
