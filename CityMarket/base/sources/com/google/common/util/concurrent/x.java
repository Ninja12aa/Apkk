package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: ImmediateFuture.java */
/* JADX INFO: loaded from: classes.dex */
public class x<V> implements ListenableFuture<V> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x f21085b = new x(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Logger f21086c = Logger.getLogger(x.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V f21087a;

    /* JADX INFO: compiled from: ImmediateFuture.java */
    public static final class a<V> extends AbstractC2403b.j<V> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final a<Object> f21088h;

        static {
            f21088h = AbstractC2403b.f21022d ? null : new a<>();
        }

        public a() {
            cancel(false);
        }
    }

    /* JADX INFO: compiled from: ImmediateFuture.java */
    public static final class b<V> extends AbstractC2403b.j<V> {
        public b(Throwable th) {
            o(th);
        }
    }

    public x(V v10) {
        this.f21087a = v10;
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void c(Runnable runnable, Executor executor) {
        com.google.common.base.o.i(executor, "Executor was null.");
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            Level level = Level.SEVERE;
            String strValueOf = String.valueOf(runnable);
            String strValueOf2 = String.valueOf(executor);
            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + strValueOf.length() + 57);
            sb2.append("RuntimeException while executing runnable ");
            sb2.append(strValueOf);
            sb2.append(" with executor ");
            sb2.append(strValueOf2);
            f21086c.log(level, sb2.toString(), (Throwable) e10);
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final V get() {
        return this.f21087a;
    }

    @Override // java.util.concurrent.Future
    public final V get(long j10, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this.f21087a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }

    public final String toString() {
        String string = super.toString();
        String strValueOf = String.valueOf(this.f21087a);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + p183l7.i.e(27, string));
        sb2.append(string);
        sb2.append("[status=SUCCESS, result=[");
        sb2.append(strValueOf);
        sb2.append("]]");
        return sb2.toString();
    }
}
