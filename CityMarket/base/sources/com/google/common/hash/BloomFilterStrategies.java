package com.google.common.hash;

import com.google.common.base.z;
import com.google.common.primitives.Longs;
import java.io.Serializable;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: loaded from: classes.dex */
enum BloomFilterStrategies implements Serializable {
    MURMUR128_MITZ_32 { // from class: com.google.common.hash.BloomFilterStrategies.1
        @Override // com.google.common.hash.BloomFilterStrategies
        public <T> boolean mightContain(T t10, f<? super T> fVar, int i10, a aVar) {
            long length = ((long) aVar.f20900a.length()) * 64;
            int i11 = Hashing.f20902a;
            long jC = n.f20917b.b(t10, fVar).c();
            int i12 = (int) jC;
            int i13 = (int) (jC >>> 32);
            for (int i14 = 1; i14 <= i10; i14++) {
                int i15 = (i14 * i13) + i12;
                if (i15 < 0) {
                    i15 = ~i15;
                }
                if (!aVar.a(((long) i15) % length)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.common.hash.BloomFilterStrategies
        public <T> boolean put(T t10, f<? super T> fVar, int i10, a aVar) {
            long length = ((long) aVar.f20900a.length()) * 64;
            int i11 = Hashing.f20902a;
            long jC = n.f20917b.b(t10, fVar).c();
            int i12 = (int) jC;
            int i13 = (int) (jC >>> 32);
            boolean zB = false;
            for (int i14 = 1; i14 <= i10; i14++) {
                int i15 = (i14 * i13) + i12;
                if (i15 < 0) {
                    i15 = ~i15;
                }
                zB |= aVar.b(((long) i15) % length);
            }
            return zB;
        }
    },
    MURMUR128_MITZ_64 { // from class: com.google.common.hash.BloomFilterStrategies.2
        private long lowerEight(byte[] bArr) {
            return Longs.a(bArr[7], bArr[6], bArr[5], bArr[4], bArr[3], bArr[2], bArr[1], bArr[0]);
        }

        private long upperEight(byte[] bArr) {
            return Longs.a(bArr[15], bArr[14], bArr[13], bArr[12], bArr[11], bArr[10], bArr[9], bArr[8]);
        }

        @Override // com.google.common.hash.BloomFilterStrategies
        public <T> boolean mightContain(T t10, f<? super T> fVar, int i10, a aVar) {
            long length = ((long) aVar.f20900a.length()) * 64;
            int i11 = Hashing.f20902a;
            byte[] bArrF = n.f20917b.b(t10, fVar).f();
            long jLowerEight = lowerEight(bArrF);
            long jUpperEight = upperEight(bArrF);
            for (int i12 = 0; i12 < i10; i12++) {
                if (!aVar.a((Long.MAX_VALUE & jLowerEight) % length)) {
                    return false;
                }
                jLowerEight += jUpperEight;
            }
            return true;
        }

        @Override // com.google.common.hash.BloomFilterStrategies
        public <T> boolean put(T t10, f<? super T> fVar, int i10, a aVar) {
            long length = ((long) aVar.f20900a.length()) * 64;
            int i11 = Hashing.f20902a;
            byte[] bArrF = n.f20917b.b(t10, fVar).f();
            long jLowerEight = lowerEight(bArrF);
            long jUpperEight = upperEight(bArrF);
            boolean zB = false;
            for (int i12 = 0; i12 < i10; i12++) {
                zB |= aVar.b((Long.MAX_VALUE & jLowerEight) % length);
                jLowerEight += jUpperEight;
            }
            return zB;
        }
    };

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicLongArray f20900a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final k f20901b;

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:27:0x0068  */
        public a(long j10) {
            com.google.common.base.o.d("data length is zero!", j10 > 0);
            RoundingMode roundingMode = RoundingMode.CEILING;
            roundingMode.getClass();
            long j11 = j10 / 64;
            long j12 = j10 - (64 * j11);
            if (j12 != 0) {
                int i10 = ((int) ((j10 ^ 64) >> 63)) | 1;
                switch (com.google.common.math.b.f20946a[roundingMode.ordinal()]) {
                    case 1:
                        if (j12 != 0) {
                            throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                        }
                        break;
                    case 2:
                        break;
                    case 3:
                        if (i10 < 0) {
                            j11 += (long) i10;
                        }
                        break;
                    case 4:
                        j11 += (long) i10;
                        break;
                    case 5:
                        if (i10 > 0) {
                            j11 += (long) i10;
                        }
                        break;
                    case 6:
                    case 7:
                    case 8:
                        long jAbs = Math.abs(j12);
                        long jAbs2 = jAbs - (Math.abs(64L) - jAbs);
                        if (jAbs2 != 0 ? jAbs2 > 0 : !(roundingMode != RoundingMode.HALF_UP && (roundingMode != RoundingMode.HALF_EVEN || (1 & j11) == 0))) {
                            j11 += (long) i10;
                        }
                        break;
                    default:
                        throw new AssertionError();
                }
            }
            int i11 = (int) j11;
            if (!(((long) i11) == j11)) {
                throw new IllegalArgumentException(z.a("Out of range: %s", Long.valueOf(j11)));
            }
            this.f20900a = new AtomicLongArray(i11);
            this.f20901b = l.f20916a.get();
        }

        public a(long[] jArr) {
            com.google.common.base.o.d("data length is zero!", jArr.length > 0);
            this.f20900a = new AtomicLongArray(jArr);
            this.f20901b = l.f20916a.get();
            long jBitCount = 0;
            for (long j10 : jArr) {
                jBitCount += (long) Long.bitCount(j10);
            }
            this.f20901b.b(jBitCount);
        }

        public static long[] c(AtomicLongArray atomicLongArray) {
            int length = atomicLongArray.length();
            long[] jArr = new long[length];
            for (int i10 = 0; i10 < length; i10++) {
                jArr[i10] = atomicLongArray.get(i10);
            }
            return jArr;
        }

        public final boolean a(long j10) {
            return ((1 << ((int) j10)) & this.f20900a.get((int) (j10 >>> 6))) != 0;
        }

        public final boolean b(long j10) {
            AtomicLongArray atomicLongArray;
            long j11;
            long j12;
            if (a(j10)) {
                return false;
            }
            int i10 = (int) (j10 >>> 6);
            long j13 = 1 << ((int) j10);
            do {
                atomicLongArray = this.f20900a;
                j11 = atomicLongArray.get(i10);
                j12 = j11 | j13;
                if (j11 == j12) {
                    return false;
                }
            } while (!atomicLongArray.compareAndSet(i10, j11, j12));
            this.f20901b.a();
            return true;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                return Arrays.equals(c(this.f20900a), c(((a) obj).f20900a));
            }
            return false;
        }

        public final int hashCode() {
            return Arrays.hashCode(c(this.f20900a));
        }
    }

    public abstract /* synthetic */ boolean mightContain(Object obj, f fVar, int i10, a aVar);

    public abstract /* synthetic */ boolean put(Object obj, f fVar, int i10, a aVar);
}
