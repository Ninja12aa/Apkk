package org.apache.commons.lang.math;

import com.google.android.gms.common.api.Api;
import java.util.Random;

/* loaded from: classes3.dex */
public final class JVMRandom extends Random {
    private static final Random SHARED_RANDOM = new Random();
    private static final long serialVersionUID = 1;
    private boolean constructed = true;

    private static int bitsRequired(long j10) {
        int i10 = 0;
        long j11 = j10;
        while (j10 >= 0) {
            if (j11 == 0) {
                return i10;
            }
            i10++;
            j10 <<= serialVersionUID;
            j11 >>= serialVersionUID;
        }
        return 64 - i10;
    }

    private static long next63bits() {
        return SHARED_RANDOM.nextLong() & Long.MAX_VALUE;
    }

    @Override // java.util.Random
    public boolean nextBoolean() {
        return SHARED_RANDOM.nextBoolean();
    }

    @Override // java.util.Random
    public void nextBytes(byte[] bArr) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Random
    public double nextDouble() {
        return SHARED_RANDOM.nextDouble();
    }

    @Override // java.util.Random
    public float nextFloat() {
        return SHARED_RANDOM.nextFloat();
    }

    @Override // java.util.Random
    public synchronized double nextGaussian() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Random
    public int nextInt() {
        return nextInt(Api.BaseClientBuilder.API_PRIORITY_OTHER);
    }

    @Override // java.util.Random
    public long nextLong() {
        return nextLong(Long.MAX_VALUE);
    }

    @Override // java.util.Random
    public synchronized void setSeed(long j10) {
        if (this.constructed) {
            throw new UnsupportedOperationException();
        }
    }

    public static long nextLong(long j10) {
        long next63bits;
        long j11;
        if (j10 <= 0) {
            throw new IllegalArgumentException("Upper bound for nextInt must be positive");
        }
        if (((-j10) & j10) == j10) {
            return next63bits() >> (63 - bitsRequired(j10 - serialVersionUID));
        }
        do {
            next63bits = next63bits();
            j11 = next63bits % j10;
        } while ((next63bits - j11) + (j10 - serialVersionUID) < 0);
        return j11;
    }

    @Override // java.util.Random
    public int nextInt(int i10) {
        return SHARED_RANDOM.nextInt(i10);
    }
}
