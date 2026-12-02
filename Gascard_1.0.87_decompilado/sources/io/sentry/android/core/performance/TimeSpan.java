package io.sentry.android.core.performance;

import android.os.SystemClock;
import io.sentry.j1;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class TimeSpan implements Comparable {

    /* renamed from: H, reason: collision with root package name */
    public String f9354H;

    /* renamed from: L, reason: collision with root package name */
    public long f9355L;

    /* renamed from: M, reason: collision with root package name */
    public long f9356M;

    /* renamed from: Q, reason: collision with root package name */
    public long f9357Q;

    public final long a() {
        if (f()) {
            return this.f9357Q - this.f9356M;
        }
        return 0L;
    }

    public final long b() {
        if (e()) {
            return a() + this.f9355L;
        }
        return 0L;
    }

    public final j1 c() {
        if (e()) {
            return new j1(this.f9355L * 1000000);
        }
        return null;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f9355L, ((TimeSpan) obj).f9355L);
    }

    public final boolean d() {
        if (this.f9357Q == 0) {
            return true;
        }
        return false;
    }

    public final boolean e() {
        if (this.f9356M != 0) {
            return true;
        }
        return false;
    }

    public final boolean f() {
        if (this.f9357Q != 0) {
            return true;
        }
        return false;
    }

    public final void g(long j) {
        this.f9356M = j;
        this.f9355L = System.currentTimeMillis() - (SystemClock.uptimeMillis() - this.f9356M);
    }
}
