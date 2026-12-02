package io.sentry.android.core.internal.util;

import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final long f9269a;

    /* renamed from: d, reason: collision with root package name */
    public final int f9272d;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicInteger f9271c = new AtomicInteger(0);

    /* renamed from: e, reason: collision with root package name */
    public final AtomicLong f9273e = new AtomicLong(0);

    /* renamed from: b, reason: collision with root package name */
    public final d f9270b = d.f9263H;

    public g(long j, int i6) {
        this.f9269a = j;
        this.f9272d = i6 <= 0 ? 1 : i6;
    }

    public final boolean a() {
        this.f9270b.getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        AtomicLong atomicLong = this.f9273e;
        long j = atomicLong.get();
        AtomicInteger atomicInteger = this.f9271c;
        if (j != 0 && atomicLong.get() + this.f9269a > uptimeMillis) {
            if (atomicInteger.incrementAndGet() < this.f9272d) {
                return false;
            }
            atomicInteger.set(0);
            return true;
        }
        atomicInteger.set(0);
        atomicLong.set(uptimeMillis);
        return false;
    }
}
