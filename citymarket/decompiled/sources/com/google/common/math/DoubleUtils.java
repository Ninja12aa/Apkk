package com.google.common.math;

import com.google.android.gms.location.places.Place;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import java.math.BigInteger;

@GwtIncompatible
/* loaded from: classes2.dex */
final class DoubleUtils {
    static final int EXPONENT_BIAS = 1023;
    static final long EXPONENT_MASK = 9218868437227405312L;
    static final long IMPLICIT_BIT = 4503599627370496L;

    @VisibleForTesting
    static final long ONE_BITS = 4607182418800017408L;
    static final int SIGNIFICAND_BITS = 52;
    static final long SIGNIFICAND_MASK = 4503599627370495L;
    static final long SIGN_MASK = Long.MIN_VALUE;

    private DoubleUtils() {
    }

    static double bigToDouble(BigInteger bigInteger) {
        BigInteger abs = bigInteger.abs();
        int bitLength = abs.bitLength();
        int i10 = bitLength - 1;
        if (i10 < 63) {
            return bigInteger.longValue();
        }
        if (i10 > 1023) {
            return bigInteger.signum() * Double.POSITIVE_INFINITY;
        }
        int i11 = bitLength - 54;
        long longValue = abs.shiftRight(i11).longValue();
        long j10 = longValue >> 1;
        long j11 = SIGNIFICAND_MASK & j10;
        if ((longValue & 1) != 0 && ((j10 & 1) != 0 || abs.getLowestSetBit() < i11)) {
            j11++;
        }
        return Double.longBitsToDouble((((bitLength + Place.TYPE_SUBLOCALITY) << 52) + j11) | (bigInteger.signum() & SIGN_MASK));
    }

    static double ensureNonNegative(double d10) {
        Preconditions.checkArgument(!Double.isNaN(d10));
        if (d10 > 0.0d) {
            return d10;
        }
        return 0.0d;
    }

    static long getSignificand(double d10) {
        Preconditions.checkArgument(isFinite(d10), "not a normal value");
        int exponent = Math.getExponent(d10);
        long doubleToRawLongBits = Double.doubleToRawLongBits(d10) & SIGNIFICAND_MASK;
        return exponent == -1023 ? doubleToRawLongBits << 1 : doubleToRawLongBits | IMPLICIT_BIT;
    }

    static boolean isFinite(double d10) {
        return Math.getExponent(d10) <= 1023;
    }

    static boolean isNormal(double d10) {
        return Math.getExponent(d10) >= -1022;
    }

    static double nextDown(double d10) {
        return -Math.nextUp(-d10);
    }

    static double scaleNormalize(double d10) {
        return Double.longBitsToDouble((Double.doubleToRawLongBits(d10) & SIGNIFICAND_MASK) | ONE_BITS);
    }
}
