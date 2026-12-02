package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class q4 extends FutureTask implements Comparable {

    /* renamed from: b, reason: collision with root package name */
    private final long f8575b;

    /* renamed from: e, reason: collision with root package name */
    final boolean f8576e;

    /* renamed from: f, reason: collision with root package name */
    private final String f8577f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ s4 f8578g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q4(s4 s4Var, Runnable runnable, boolean z6, String str) {
        super(runnable, null);
        AtomicLong atomicLong;
        this.f8578g = s4Var;
        t1.e.m(str);
        atomicLong = s4.f8626l;
        long andIncrement = atomicLong.getAndIncrement();
        this.f8575b = andIncrement;
        this.f8577f = str;
        this.f8576e = z6;
        if (andIncrement == Long.MAX_VALUE) {
            s4Var.f8546a.b().r().a("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        q4 q4Var = (q4) obj;
        boolean z6 = this.f8576e;
        if (z6 != q4Var.f8576e) {
            if (z6) {
                return -1;
            }
            return 1;
        }
        long j6 = this.f8575b;
        long j7 = q4Var.f8575b;
        if (j6 < j7) {
            return -1;
        }
        if (j6 > j7) {
            return 1;
        }
        this.f8578g.f8546a.b().t().b("Two tasks share the same index. index", Long.valueOf(this.f8575b));
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    protected final void setException(Throwable th) {
        this.f8578g.f8546a.b().r().b(this.f8577f, th);
        super.setException(th);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q4(s4 s4Var, Callable callable, boolean z6, String str) {
        super(callable);
        AtomicLong atomicLong;
        this.f8578g = s4Var;
        t1.e.m("Task exception on worker thread");
        atomicLong = s4.f8626l;
        long andIncrement = atomicLong.getAndIncrement();
        this.f8575b = andIncrement;
        this.f8577f = "Task exception on worker thread";
        this.f8576e = z6;
        if (andIncrement == Long.MAX_VALUE) {
            s4Var.f8546a.b().r().a("Tasks index overflow");
        }
    }
}
