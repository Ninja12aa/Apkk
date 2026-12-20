package com.google.common.math;

import com.google.common.primitives.UnsignedLongs;
import io.flutter.embedding.android.KeyboardMap;

/* JADX INFO: loaded from: classes.dex */
enum LongMath$MillerRabinTester {
    SMALL { // from class: com.google.common.math.LongMath$MillerRabinTester.1
        @Override // com.google.common.math.LongMath$MillerRabinTester
        public long mulMod(long j10, long j11, long j12) {
            return (j10 * j11) % j12;
        }

        @Override // com.google.common.math.LongMath$MillerRabinTester
        public long squareMod(long j10, long j11) {
            return (j10 * j10) % j11;
        }
    },
    LARGE { // from class: com.google.common.math.LongMath$MillerRabinTester.2
        private long plusMod(long j10, long j11, long j12) {
            long j13 = j10 + j11;
            return j10 >= j12 - j11 ? j13 - j12 : j13;
        }

        private long times2ToThe32Mod(long j10, long j11) {
            int i10 = 32;
            do {
                int iMin = Math.min(i10, Long.numberOfLeadingZeros(j10));
                j10 = UnsignedLongs.b(j10 << iMin, j11);
                i10 -= iMin;
            } while (i10 > 0);
            return j10;
        }

        @Override // com.google.common.math.LongMath$MillerRabinTester
        public long mulMod(long j10, long j11, long j12) {
            long j13 = j10 >>> 32;
            long j14 = j11 >>> 32;
            long j15 = j10 & KeyboardMap.kValueMask;
            long j16 = j11 & KeyboardMap.kValueMask;
            long jTimes2ToThe32Mod = (j13 * j16) + times2ToThe32Mod(j13 * j14, j12);
            if (jTimes2ToThe32Mod < 0) {
                jTimes2ToThe32Mod = UnsignedLongs.b(jTimes2ToThe32Mod, j12);
            }
            return plusMod(times2ToThe32Mod((j14 * j15) + jTimes2ToThe32Mod, j12), UnsignedLongs.b(j15 * j16, j12), j12);
        }

        @Override // com.google.common.math.LongMath$MillerRabinTester
        public long squareMod(long j10, long j11) {
            long j12 = j10 >>> 32;
            long j13 = j10 & KeyboardMap.kValueMask;
            long jTimes2ToThe32Mod = times2ToThe32Mod(j12 * j12, j11);
            long jB = j12 * j13 * 2;
            if (jB < 0) {
                jB = UnsignedLongs.b(jB, j11);
            }
            return plusMod(times2ToThe32Mod(jTimes2ToThe32Mod + jB, j11), UnsignedLongs.b(j13 * j13, j11), j11);
        }
    };

    /* synthetic */ LongMath$MillerRabinTester(b bVar) {
        this();
    }

    private long powMod(long j10, long j11, long j12) {
        long jMulMod = 1;
        while (j11 != 0) {
            if ((j11 & 1) != 0) {
                jMulMod = mulMod(jMulMod, j10, j12);
            }
            j10 = squareMod(j10, j12);
            j11 >>= 1;
        }
        return jMulMod;
    }

    public static boolean test(long j10, long j11) {
        return (j11 <= 3037000499L ? SMALL : LARGE).testWitness(j10, j11);
    }

    private boolean testWitness(long j10, long j11) {
        long j12 = j11 - 1;
        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j12);
        long j13 = j12 >> iNumberOfTrailingZeros;
        long j14 = j10 % j11;
        if (j14 == 0) {
            return true;
        }
        long jPowMod = powMod(j14, j13, j11);
        if (jPowMod == 1) {
            return true;
        }
        int i10 = 0;
        while (jPowMod != j12) {
            i10++;
            if (i10 == iNumberOfTrailingZeros) {
                return false;
            }
            jPowMod = squareMod(jPowMod, j11);
        }
        return true;
    }

    public abstract long mulMod(long j10, long j11, long j12);

    public abstract long squareMod(long j10, long j11);
}
