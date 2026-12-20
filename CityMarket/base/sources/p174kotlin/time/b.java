package p174kotlin.time;

import okhttp3.internal.http2.Http2Connection;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p268qe.c;
import p268qe.d;

/* JADX INFO: compiled from: Duration.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: compiled from: Duration.kt */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32975a;

        static {
            int[] iArr = new int[DurationUnit.values().length];
            try {
                iArr[DurationUnit.MICROSECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DurationUnit.NANOSECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DurationUnit.MILLISECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DurationUnit.SECONDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DurationUnit.MINUTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DurationUnit.HOURS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[DurationUnit.DAYS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f32975a = iArr;
        }
    }

    public static final long a(long j10, long j11) {
        if (j10 != 4611686018427387903L && j10 != -4611686018427387903L) {
            return (j11 == 4611686018427387903L || j11 == -4611686018427387903L) ? j11 : p174kotlin.ranges.b.d(j10 + j11, -4611686018427387903L, 4611686018427387903L);
        }
        if ((-4611686018427387903L >= j11 || j11 >= 4611686018427387903L) && (j11 ^ j10) < 0) {
            return 9223372036854759646L;
        }
        return j10;
    }

    public static final long b(long j10) {
        long j11 = (j10 << 1) + 1;
        Duration.f32970b.getClass();
        int i10 = p268qe.a.f35415a;
        return j11;
    }

    public static final long c(long j10) {
        long j11 = j10 << 1;
        Duration.f32970b.getClass();
        int i10 = p268qe.a.f35415a;
        return j11;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x015e A[LOOP:5: B:99:0x015c->B:100:0x015e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:103:0x0175  */
    /* JADX WARN: Code duplicated, block: B:110:0x0195 A[LOOP:7: B:109:0x0193->B:110:0x0195, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:114:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:116:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:121:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:208:0x0234 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:0x01b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x01b3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x007d  */
    public static long d(String str) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        long j10;
        int i16;
        char c10;
        DurationUnit durationUnit;
        long j11;
        long jA;
        int i17;
        int iMin;
        int i18;
        int i19;
        int i20;
        double d10;
        char cCharAt;
        char cCharAt2;
        char cCharAt3;
        int i21;
        char cCharAt4;
        char c11 = '0';
        if (str.length() == 0) {
            throw new IllegalArgumentException("The string is empty");
        }
        char cCharAt5 = str.charAt(0);
        char c12 = '-';
        char c13 = '+';
        if (cCharAt5 != '+') {
            i10 = cCharAt5 != '-' ? 0 : 1;
            i11 = i10;
        } else {
            i10 = 1;
            i11 = 0;
        }
        if (str.length() <= i10) {
            throw new IllegalArgumentException("No components");
        }
        if (str.charAt(i10) != 'P') {
            throw new IllegalArgumentException("");
        }
        int i22 = i10 + 1;
        if (i22 == str.length()) {
            throw new IllegalArgumentException("");
        }
        boolean z10 = false;
        DurationUnit durationUnit2 = null;
        long jRound = 0;
        long j12 = 0;
        while (i22 < str.length()) {
            char cCharAt6 = str.charAt(i22);
            if (cCharAt6 != 'T') {
                LongParser.f32976e.getClass();
                LongParser longParser = LongParser.f32977f;
                if (longParser.f32979b) {
                    char cCharAt7 = str.charAt(i22);
                    if (cCharAt7 == c13) {
                        i13 = i22 + 1;
                        i12 = 1;
                    } else if (cCharAt7 != c12) {
                        i12 = 1;
                        i13 = i22;
                    } else {
                        i13 = i22 + 1;
                        i12 = -1;
                    }
                } else {
                    i12 = 1;
                    i13 = i22;
                }
                while (i13 < str.length() && str.charAt(i13) == c11) {
                    i13++;
                }
                long j13 = 0;
                while (true) {
                    if (i13 >= str.length() || c11 > (cCharAt3 = str.charAt(i13)) || cCharAt3 >= ':') {
                        i14 = i11;
                        i15 = i13;
                        if (i15 != str.length()) {
                            if (i15 != i22 + ((cCharAt6 == '+' || cCharAt6 == '-') ? 1 : 0)) {
                                j10 = j13;
                            }
                        }
                        throw new IllegalArgumentException("");
                    }
                    int i23 = cCharAt3 - c11;
                    i14 = i11;
                    long j14 = longParser.f32980c;
                    if (j13 <= j14) {
                        if (j13 == j14) {
                            i21 = i13;
                            if (i23 > longParser.f32981d) {
                            }
                        } else {
                            i21 = i13;
                        }
                        j13 = (j13 << 3) + (j13 << 1) + ((long) i23);
                        i13 = i21 + 1;
                        i11 = i14;
                        c11 = '0';
                    } else {
                        i21 = i13;
                    }
                    i15 = i21;
                    while (i15 < str.length() && '0' <= (cCharAt4 = str.charAt(i15)) && cCharAt4 < ':') {
                        i15++;
                    }
                    if (i15 != str.length()) {
                        if (i15 != i22 + ((cCharAt6 == '+' || cCharAt6 == '-') ? 1 : 0)) {
                            j10 = longParser.f32978a;
                        }
                    }
                    throw new IllegalArgumentException("");
                    if (str.charAt(i15) == '.') {
                        int i24 = i15 + 1;
                        int i25 = d.f35417a;
                        int iMin2 = Math.min(i15 + 7, str.length());
                        int i26 = 0;
                        for (int i27 = i24; i27 < iMin2; i27++) {
                            char cCharAt8 = str.charAt(i27);
                            if ('0' > cCharAt8 || cCharAt8 >= ':') {
                                for (i17 = 0; i17 < 6 - (i27 - i24); i17++) {
                                    i26 = (i26 << 3) + (i26 << 1);
                                }
                                iMin = Math.min(i27 + 9, str.length());
                                i15 = i27;
                                i18 = 0;
                                while (i15 < iMin) {
                                    cCharAt2 = str.charAt(i15);
                                    if ('0' <= cCharAt2 || cCharAt2 >= ':') {
                                        i19 = 9 - (i15 - i27);
                                        for (i20 = 0; i20 < i19; i20++) {
                                            i18 = (i18 << 1) + (i18 << 3);
                                        }
                                        while (true) {
                                            if (i15 < str.length()) {
                                                cCharAt = str.charAt(i15);
                                                c10 = '0';
                                                if ('0' > cCharAt && cCharAt < ':') {
                                                    i15++;
                                                }
                                            } else {
                                                c10 = '0';
                                            }
                                        }
                                        if (i15 != i24 || i15 == str.length() || str.charAt(i15) != 'S') {
                                            throw new IllegalArgumentException("");
                                        }
                                        long j15 = (((long) i26) * ((long) Http2Connection.DEGRADED_PONG_TIMEOUT_NS)) + ((long) i18);
                                        i16 = i12;
                                        long j16 = i16;
                                        DurationUnit durationUnit3 = DurationUnit.SECONDS;
                                        double d11 = j15;
                                        switch (a.f32975a[durationUnit3.ordinal()]) {
                                            case 1:
                                                d10 = 1.0E-12d;
                                                break;
                                            case 2:
                                                d10 = 1.0E-15d;
                                                break;
                                            case 3:
                                                d10 = 1.0E-9d;
                                                break;
                                            case 4:
                                                d10 = 1.0E-6d;
                                                break;
                                            case 5:
                                                d10 = 6.0E-5d;
                                                break;
                                            case 6:
                                                d10 = 0.0036d;
                                                break;
                                            case 7:
                                                d10 = 0.0864d;
                                                break;
                                            default:
                                                throw new IllegalStateException(("Unknown unit: " + durationUnit3).toString());
                                        }
                                        double d12 = d11 * d10;
                                        if (Double.isNaN(d12)) {
                                            throw new IllegalArgumentException("Cannot round NaN value.");
                                        }
                                        jRound = Math.round(d12) * j16;
                                    } else {
                                        i18 = (cCharAt2 - '0') + (i18 << 3) + (i18 << 1);
                                        i15++;
                                    }
                                }
                                i19 = 9 - (i15 - i27);
                                while (i20 < i19) {
                                    i18 = (i18 << 1) + (i18 << 3);
                                }
                                while (true) {
                                    if (i15 < str.length()) {
                                        cCharAt = str.charAt(i15);
                                        c10 = '0';
                                        if ('0' > cCharAt) {
                                        }
                                    } else {
                                        c10 = '0';
                                    }
                                    i15++;
                                }
                                if (i15 != i24) {
                                }
                                throw new IllegalArgumentException("");
                            }
                            i26 = (cCharAt8 - '0') + (i26 << 3) + (i26 << 1);
                        }
                        while (i17 < 6 - (i27 - i24)) {
                            i26 = (i26 << 3) + (i26 << 1);
                        }
                        iMin = Math.min(i27 + 9, str.length());
                        i15 = i27;
                        i18 = 0;
                        while (i15 < iMin) {
                            cCharAt2 = str.charAt(i15);
                            if ('0' <= cCharAt2) {
                            }
                            i19 = 9 - (i15 - i27);
                            while (i20 < i19) {
                                i18 = (i18 << 1) + (i18 << 3);
                            }
                            while (true) {
                                if (i15 < str.length()) {
                                    cCharAt = str.charAt(i15);
                                    c10 = '0';
                                    if ('0' > cCharAt) {
                                    }
                                } else {
                                    c10 = '0';
                                }
                                i15++;
                            }
                            if (i15 != i24) {
                            }
                            throw new IllegalArgumentException("");
                        }
                        i19 = 9 - (i15 - i27);
                        while (i20 < i19) {
                            i18 = (i18 << 1) + (i18 << 3);
                        }
                        while (true) {
                            if (i15 < str.length()) {
                                cCharAt = str.charAt(i15);
                                c10 = '0';
                                if ('0' > cCharAt) {
                                }
                            } else {
                                c10 = '0';
                            }
                            i15++;
                        }
                        if (i15 != i24) {
                        }
                        throw new IllegalArgumentException("");
                    }
                    i16 = i12;
                    c10 = '0';
                    char cCharAt9 = str.charAt(i15);
                    if (cCharAt9 == 'D') {
                        durationUnit = DurationUnit.DAYS;
                    } else if (cCharAt9 == 'H') {
                        durationUnit = DurationUnit.HOURS;
                    } else if (cCharAt9 != 'M') {
                        durationUnit = cCharAt9 != 'S' ? null : DurationUnit.SECONDS;
                    } else {
                        durationUnit = DurationUnit.MINUTES;
                    }
                    if (durationUnit == null) {
                        throw new IllegalArgumentException("Unknown duration unit short name: " + str.charAt(i15));
                    }
                    if (durationUnit2 != null && durationUnit2.compareTo(durationUnit) <= 0) {
                        throw new IllegalArgumentException("Unexpected order of duration components");
                    }
                    if (durationUnit == DurationUnit.DAYS) {
                        if (z10) {
                            throw new IllegalArgumentException("");
                        }
                        jA = c.b(j10, durationUnit) * ((long) i16);
                    } else {
                        if (!z10) {
                            throw new IllegalArgumentException("");
                        }
                        jA = a(j11, c.b(j10, durationUnit) * ((long) i16));
                        if (jA == 9223372036854759646L) {
                            j11 = j12;
                            throw new IllegalArgumentException("");
                        }
                    }
                    j11 = j12;
                    j12 = jA;
                    durationUnit2 = durationUnit;
                    i11 = i14;
                    c12 = '-';
                    c13 = '+';
                    i22 = i15 + 1;
                    c11 = c10;
                }
            } else {
                if (z10 || (i22 = i22 + 1) == str.length()) {
                    throw new IllegalArgumentException("");
                }
                z10 = true;
            }
        }
        int i28 = i11;
        long jL = Duration.l(f(j12, DurationUnit.MILLISECONDS), f(jRound, DurationUnit.NANOSECONDS));
        if (i28 == 0) {
            return jL;
        }
        Duration.a aVar = Duration.f32970b;
        aVar.getClass();
        if (jL == Duration.f32973e) {
            return jL;
        }
        long j17 = ((long) (((int) jL) & 1)) + ((-(jL >> 1)) << 1);
        aVar.getClass();
        int i29 = p268qe.a.f35415a;
        return j17;
    }

    public static final long e(int i10, @NotNull DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return unit.compareTo(DurationUnit.SECONDS) <= 0 ? c(p268qe.b.a(i10, unit, DurationUnit.NANOSECONDS)) : f(i10, unit);
    }

    public static final long f(long j10, @NotNull DurationUnit sourceUnit) {
        Intrinsics.checkNotNullParameter(sourceUnit, "unit");
        DurationUnit durationUnit = DurationUnit.NANOSECONDS;
        long jA = p268qe.b.a(4611686018426999999L, durationUnit, sourceUnit);
        if ((-jA) <= j10 && j10 <= jA) {
            return c(p268qe.b.a(j10, sourceUnit, durationUnit));
        }
        DurationUnit targetUnit = DurationUnit.MILLISECONDS;
        if (sourceUnit.compareTo(targetUnit) < 0) {
            Intrinsics.checkNotNullParameter(sourceUnit, "sourceUnit");
            Intrinsics.checkNotNullParameter(targetUnit, "targetUnit");
            return b(p174kotlin.ranges.b.d(targetUnit.getTimeUnit().convert(j10, sourceUnit.getTimeUnit()), -4611686018427387903L, 4611686018427387903L));
        }
        long jSignum = Long.signum(j10);
        if (j10 < -9223372036854775807L) {
            j10 = -9223372036854775807L;
        }
        return b(c.b(Math.abs(j10), sourceUnit) * jSignum);
    }
}
