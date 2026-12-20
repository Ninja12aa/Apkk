package com.google.firebase.concurrent;

import android.annotation.SuppressLint;
import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: DelegatingScheduledFuture.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedApi"})
public class j<V> extends p111h0.a<V> implements ScheduledFuture<V> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f21463i = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ScheduledFuture<?> f21464h;

    /* JADX INFO: compiled from: DelegatingScheduledFuture.java */
    public class a {
        public a() {
        }
    }

    /* JADX INFO: compiled from: DelegatingScheduledFuture.java */
    public interface b<T> {
        ScheduledFuture a(a aVar);
    }

    public j(b<V> bVar) {
        this.f21464h = bVar.a(new a());
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.f21464h.compareTo(delayed);
    }

    @Override // p111h0.a
    public final void d() {
        ScheduledFuture<?> scheduledFuture = this.f21464h;
        Object obj = this.f28602a;
        scheduledFuture.cancel((obj instanceof h0.a.c) && ((h0.a.c) obj).f28607a);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f21464h.getDelay(timeUnit);
    }
}
