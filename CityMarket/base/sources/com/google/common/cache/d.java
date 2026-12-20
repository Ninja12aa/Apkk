package com.google.common.cache;

import com.google.common.base.o;
import java.util.Arrays;

/* JADX INFO: compiled from: CacheStats.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f20667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f20668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f20669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f20670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f20671e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f20672f;

    public d(long j10, long j11, long j12, long j13, long j14, long j15) {
        o.e(j10 >= 0);
        o.e(j11 >= 0);
        o.e(j12 >= 0);
        o.e(j13 >= 0);
        o.e(j14 >= 0);
        o.e(j15 >= 0);
        this.f20667a = j10;
        this.f20668b = j11;
        this.f20669c = j12;
        this.f20670d = j13;
        this.f20671e = j14;
        this.f20672f = j15;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f20667a == dVar.f20667a && this.f20668b == dVar.f20668b && this.f20669c == dVar.f20669c && this.f20670d == dVar.f20670d && this.f20671e == dVar.f20671e && this.f20672f == dVar.f20672f;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f20667a), Long.valueOf(this.f20668b), Long.valueOf(this.f20669c), Long.valueOf(this.f20670d), Long.valueOf(this.f20671e), Long.valueOf(this.f20672f)});
    }

    public final String toString() {
        com.google.common.base.k.b bVar = new com.google.common.base.k.b(d.class.getSimpleName());
        bVar.a(this.f20667a, "hitCount");
        bVar.a(this.f20668b, "missCount");
        bVar.a(this.f20669c, "loadSuccessCount");
        bVar.a(this.f20670d, "loadExceptionCount");
        bVar.a(this.f20671e, "totalLoadTime");
        bVar.a(this.f20672f, "evictionCount");
        return bVar.toString();
    }
}
