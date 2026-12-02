package io.sentry.util;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k implements Serializable {

    /* renamed from: M, reason: collision with root package name */
    public static final AtomicLong f10407M = new AtomicLong(System.nanoTime());

    /* renamed from: H, reason: collision with root package name */
    public long f10408H;

    /* renamed from: L, reason: collision with root package name */
    public final long f10409L;

    public k() {
        long a6 = a();
        long a7 = (a() << 1) | 1;
        this.f10409L = a7;
        this.f10408H = a7 + a6;
    }

    public static long a() {
        AtomicLong atomicLong;
        long j;
        long j6;
        do {
            atomicLong = f10407M;
            j = atomicLong.get();
            long j7 = (j >> 12) ^ j;
            long j8 = j7 ^ (j7 << 25);
            j6 = (j8 ^ (j8 >> 27)) * 2685821657736338717L;
        } while (!atomicLong.compareAndSet(j, j6));
        return j6;
    }

    public final void b(byte[] bArr) {
        for (int i6 = 0; i6 < bArr.length; i6++) {
            this.f10408H = (this.f10408H * 6364136223846793005L) + this.f10409L;
            bArr[i6] = (byte) ((((r1 >>> 22) ^ r1) >>> ((int) ((r1 >>> 61) + 22))) >>> 24);
        }
    }

    public final double c() {
        long j = this.f10408H * 6364136223846793005L;
        long j6 = this.f10409L;
        long j7 = j + j6;
        long j8 = (((j7 >>> 22) ^ j7) >>> ((int) ((j7 >>> 61) + 22))) & 4294967295L;
        this.f10408H = (j7 * 6364136223846793005L) + j6;
        return (((j8 >>> 6) << 27) + (((((r0 >>> 22) ^ r0) >>> ((int) ((r0 >>> 61) + 22))) & 4294967295L) >>> 5)) / 9.007199254740992E15d;
    }
}
