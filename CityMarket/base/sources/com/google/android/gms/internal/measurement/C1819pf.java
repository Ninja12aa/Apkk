package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.AbstractC2403b;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SequentialExecutor;
import io.flutter.embedding.android.KeyboardMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.pf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1819pf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RunnableC1717jf f18248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicLong f18249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference f18250c = new AtomicReference(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReference f18251d = new AtomicReference(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SequentialExecutor f18252e = new SequentialExecutor(com.google.common.util.concurrent.C.a());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.common.util.concurrent.D f18253f;

    public C1819pf(com.google.common.util.concurrent.i iVar, Executor executor) {
        long j10 = Integer.MIN_VALUE;
        this.f18249b = new AtomicLong((j10 & KeyboardMap.kValueMask) | (j10 << 32));
        com.google.common.util.concurrent.D dR = com.google.common.util.concurrent.D.r();
        this.f18253f = dR;
        RunnableC1717jf runnableC1717jf = new RunnableC1717jf(iVar, executor);
        this.f18248a = runnableC1717jf;
        dR.c(runnableC1717jf, com.google.common.util.concurrent.C.a());
    }

    public final AbstractC2403b a() {
        AtomicLong atomicLong;
        long j10;
        final int i10;
        Runnable runnableA;
        com.google.common.util.concurrent.D d10 = this.f18253f;
        if (d10.isDone()) {
            return d10;
        }
        do {
            atomicLong = this.f18249b;
            j10 = atomicLong.get();
            i10 = (int) (j10 >>> 32);
        } while (!atomicLong.compareAndSet(j10, (((long) (((int) j10) + 1)) & KeyboardMap.kValueMask) | (((long) i10) << 32)));
        AtomicReference atomicReference = this.f18251d;
        final com.google.common.util.concurrent.D dR = com.google.common.util.concurrent.D.r();
        ListenableFuture listenableFuture = (ListenableFuture) atomicReference.getAndSet(dR);
        if (listenableFuture == null) {
            Zf zfA = dg.a(new com.google.common.util.concurrent.i() { // from class: com.google.android.gms.internal.measurement.lf
                @Override // com.google.common.util.concurrent.i
                public final /* synthetic */ ListenableFuture call() {
                    return this.f18147a.b(i10);
                }
            });
            Executor executorA = com.google.common.util.concurrent.C.a();
            runnableA = new com.google.common.util.concurrent.E(zfA);
            executorA.execute(runnableA);
        } else {
            runnableA = com.google.common.util.concurrent.t.a(listenableFuture, Throwable.class, dg.b(new com.google.common.util.concurrent.j() { // from class: com.google.android.gms.internal.measurement.kf
                @Override // com.google.common.util.concurrent.j
                public final /* synthetic */ ListenableFuture apply(Object obj) {
                    return this.f18127a.b(i10);
                }
            }), this.f18252e);
        }
        dR.p(runnableA);
        final C1785nf c1785nf = new C1785nf(this, i10, null);
        dR.c(new Runnable() { // from class: com.google.android.gms.internal.measurement.mf
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                com.google.common.util.concurrent.D d11 = dR;
                C1785nf c1785nf2 = c1785nf;
                C1819pf c1819pf = this.f18166a;
                c1819pf.getClass();
                try {
                    Object objB = com.google.common.util.concurrent.t.b(d11);
                    com.google.common.util.concurrent.D d12 = c1819pf.f18253f;
                    d12.n(objB);
                    c1785nf2.p(d12);
                } catch (Throwable unused) {
                    c1785nf2.p(d11);
                }
            }
        }, com.google.common.util.concurrent.C.a());
        return c1785nf;
    }

    public final AbstractC2403b b(int i10) {
        Executor executor;
        AtomicLong atomicLong = this.f18249b;
        if (((int) (atomicLong.get() >>> 32)) > i10) {
            com.google.common.util.concurrent.x.a<Object> aVar = com.google.common.util.concurrent.x.a.f21088h;
            return aVar != null ? aVar : new com.google.common.util.concurrent.x.a();
        }
        C1802of c1802of = new C1802of(i10);
        while (true) {
            AtomicReference atomicReference = this.f18250c;
            C1802of c1802of2 = (C1802of) atomicReference.get();
            if (c1802of2 != null && c1802of2.f18215h > i10) {
                com.google.common.util.concurrent.x.a<Object> aVar2 = com.google.common.util.concurrent.x.a.f21088h;
                return aVar2 != null ? aVar2 : new com.google.common.util.concurrent.x.a();
            }
            do {
                if (atomicReference.compareAndSet(c1802of2, c1802of)) {
                    if (((int) (atomicLong.get() >>> 32)) > i10) {
                        c1802of.cancel(true);
                        while (!atomicReference.compareAndSet(c1802of, null) && atomicReference.get() == c1802of) {
                        }
                        return c1802of;
                    }
                    RunnableC1717jf runnableC1717jf = this.f18248a;
                    com.google.common.util.concurrent.i iVar = runnableC1717jf.f18106a;
                    if (iVar == null || (executor = runnableC1717jf.f18107b) == null) {
                        c1802of.p(this.f18253f);
                    } else {
                        com.google.common.util.concurrent.E e10 = new com.google.common.util.concurrent.E(dg.a(iVar));
                        executor.execute(e10);
                        c1802of.p(e10);
                    }
                    return c1802of;
                }
            } while (atomicReference.get() == c1802of2);
        }
    }
}
