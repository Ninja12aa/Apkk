package com.google.android.gms.internal.measurement;

import androidx.annotation.NonNull;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class T6 extends FutureTask implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f17713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f17714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ V6 f17716d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T6(V6 v10, Runnable runnable, boolean z10, String str) {
        super(runnable, null);
        Objects.requireNonNull(v10);
        this.f17716d = v10;
        C3247p.h(str);
        long andIncrement = V6.f17757k.getAndIncrement();
        this.f17713a = andIncrement;
        this.f17715c = str;
        this.f17714b = z10;
        if (andIncrement == Long.MAX_VALUE) {
            v10.c().f6995f.a("Tasks index overflow");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T6(V6 v10, Callable callable, boolean z10, String str) {
        super(callable);
        Objects.requireNonNull(v10);
        this.f17716d = v10;
        long andIncrement = V6.f17757k.getAndIncrement();
        this.f17713a = andIncrement;
        this.f17715c = "Task exception on worker thread";
        this.f17714b = z10;
        if (andIncrement == Long.MAX_VALUE) {
            v10.c().f6995f.a("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(@NonNull Object obj) {
        T6 t10 = (T6) obj;
        boolean z10 = t10.f17714b;
        boolean z11 = this.f17714b;
        if (z11 == z10) {
            long j10 = t10.f17713a;
            long j11 = this.f17713a;
            if (j11 < j10) {
                return -1;
            }
            if (j11 <= j10) {
                S5.N2 n2C = this.f17716d.c();
                n2C.f6996g.b(Long.valueOf(j11), "Two tasks share the same index. index");
                return 0;
            }
        } else if (z11) {
            return -1;
        }
        return 1;
    }

    @Override // java.util.concurrent.FutureTask
    public final void setException(Throwable th) {
        S5.N2 n2C = this.f17716d.c();
        n2C.f6995f.b(th, this.f17715c);
        super.setException(th);
    }
}
