package kotlin.time;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* compiled from: Duration.kt */
/* loaded from: classes2.dex */
public final class Duration implements Comparable {
    private static final long INFINITE;
    private static final long NEG_INFINITE;
    private final long rawValue;
    public static final Companion Companion = new Companion(null);
    private static final long ZERO = m460constructorimpl(0);

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Duration m458boximpl(long j) {
        return new Duration(j);
    }

    /* renamed from: equals-impl, reason: not valid java name */
    public static boolean m461equalsimpl(long j, Object obj) {
        return (obj instanceof Duration) && j == ((Duration) obj).m490unboximpl();
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m462equalsimpl0(long j, long j2) {
        return j == j2;
    }

    /* renamed from: getValue-impl, reason: not valid java name */
    private static final long m475getValueimpl(long j) {
        return j >> 1;
    }

    /* renamed from: hashCode-impl, reason: not valid java name */
    public static int m476hashCodeimpl(long j) {
        return Long.hashCode(j);
    }

    /* renamed from: isInMillis-impl, reason: not valid java name */
    private static final boolean m478isInMillisimpl(long j) {
        return (((int) j) & 1) == 1;
    }

    /* renamed from: isInNanos-impl, reason: not valid java name */
    private static final boolean m479isInNanosimpl(long j) {
        return (((int) j) & 1) == 0;
    }

    /* renamed from: isNegative-impl, reason: not valid java name */
    public static final boolean m481isNegativeimpl(long j) {
        return j < 0;
    }

    /* renamed from: isPositive-impl, reason: not valid java name */
    public static final boolean m482isPositiveimpl(long j) {
        return j > 0;
    }

    public boolean equals(Object obj) {
        return m461equalsimpl(this.rawValue, obj);
    }

    public int hashCode() {
        return m476hashCodeimpl(this.rawValue);
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m490unboximpl() {
        return this.rawValue;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return m489compareToLRDsOJo(((Duration) obj).m490unboximpl());
    }

    private /* synthetic */ Duration(long j) {
        this.rawValue = j;
    }

    /* renamed from: getStorageUnit-impl, reason: not valid java name */
    private static final DurationUnit m474getStorageUnitimpl(long j) {
        return m479isInNanosimpl(j) ? DurationUnit.NANOSECONDS : DurationUnit.MILLISECONDS;
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m460constructorimpl(long j) {
        if (!DurationJvmKt.getDurationAssertionsEnabled()) {
            return j;
        }
        if (m479isInNanosimpl(j)) {
            long m475getValueimpl = m475getValueimpl(j);
            if (-4611686018426999999L <= m475getValueimpl && m475getValueimpl < 4611686018427000000L) {
                return j;
            }
            throw new AssertionError(m475getValueimpl(j) + " ns is out of nanoseconds range");
        }
        long m475getValueimpl2 = m475getValueimpl(j);
        if (-4611686018427387903L > m475getValueimpl2 || m475getValueimpl2 >= 4611686018427387904L) {
            throw new AssertionError(m475getValueimpl(j) + " ms is out of milliseconds range");
        }
        long m475getValueimpl3 = m475getValueimpl(j);
        if (-4611686018426L > m475getValueimpl3 || m475getValueimpl3 >= 4611686018427L) {
            return j;
        }
        throw new AssertionError(m475getValueimpl(j) + " ms is denormalized");
    }

    /* compiled from: Duration.kt */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* renamed from: getZERO-UwyO8pc, reason: not valid java name */
        public final long m492getZEROUwyO8pc() {
            return Duration.ZERO;
        }

        /* renamed from: getINFINITE-UwyO8pc, reason: not valid java name */
        public final long m491getINFINITEUwyO8pc() {
            return Duration.INFINITE;
        }

        /* renamed from: parseIsoString-UwyO8pc, reason: not valid java name */
        public final long m493parseIsoStringUwyO8pc(String value) {
            long parseDuration;
            Intrinsics.checkNotNullParameter(value, "value");
            try {
                parseDuration = DurationKt.parseDuration(value, true);
                return parseDuration;
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Invalid ISO duration string format: '" + value + "'.", e);
            }
        }
    }

    static {
        long durationOfMillis;
        long durationOfMillis2;
        durationOfMillis = DurationKt.durationOfMillis(4611686018427387903L);
        INFINITE = durationOfMillis;
        durationOfMillis2 = DurationKt.durationOfMillis(-4611686018427387903L);
        NEG_INFINITE = durationOfMillis2;
    }

    /* renamed from: unaryMinus-UwyO8pc, reason: not valid java name */
    public static final long m488unaryMinusUwyO8pc(long j) {
        long durationOf;
        durationOf = DurationKt.durationOf(-m475getValueimpl(j), ((int) j) & 1);
        return durationOf;
    }

    /* renamed from: plus-LRDsOJo, reason: not valid java name */
    public static final long m484plusLRDsOJo(long j, long j2) {
        long durationOfMillisNormalized;
        long durationOfNanosNormalized;
        if (m480isInfiniteimpl(j)) {
            if (m477isFiniteimpl(j2) || (j2 ^ j) >= 0) {
                return j;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (m480isInfiniteimpl(j2)) {
            return j2;
        }
        if ((((int) j) & 1) == (((int) j2) & 1)) {
            long m475getValueimpl = m475getValueimpl(j) + m475getValueimpl(j2);
            if (m479isInNanosimpl(j)) {
                durationOfNanosNormalized = DurationKt.durationOfNanosNormalized(m475getValueimpl);
                return durationOfNanosNormalized;
            }
            durationOfMillisNormalized = DurationKt.durationOfMillisNormalized(m475getValueimpl);
            return durationOfMillisNormalized;
        }
        if (m478isInMillisimpl(j)) {
            return m456addValuesMixedRangesUwyO8pc(j, m475getValueimpl(j), m475getValueimpl(j2));
        }
        return m456addValuesMixedRangesUwyO8pc(j, m475getValueimpl(j2), m475getValueimpl(j));
    }

    /* renamed from: addValuesMixedRanges-UwyO8pc, reason: not valid java name */
    private static final long m456addValuesMixedRangesUwyO8pc(long j, long j2, long j3) {
        long nanosToMillis;
        long durationOfMillis;
        long millisToNanos;
        long millisToNanos2;
        long durationOfNanos;
        nanosToMillis = DurationKt.nanosToMillis(j3);
        long j4 = j2 + nanosToMillis;
        if (-4611686018426L > j4 || j4 >= 4611686018427L) {
            durationOfMillis = DurationKt.durationOfMillis(RangesKt.coerceIn(j4, -4611686018427387903L, 4611686018427387903L));
            return durationOfMillis;
        }
        millisToNanos = DurationKt.millisToNanos(nanosToMillis);
        long j5 = j3 - millisToNanos;
        millisToNanos2 = DurationKt.millisToNanos(j4);
        durationOfNanos = DurationKt.durationOfNanos(millisToNanos2 + j5);
        return durationOfNanos;
    }

    /* renamed from: minus-LRDsOJo, reason: not valid java name */
    public static final long m483minusLRDsOJo(long j, long j2) {
        return m484plusLRDsOJo(j, m488unaryMinusUwyO8pc(j2));
    }

    /* renamed from: isInfinite-impl, reason: not valid java name */
    public static final boolean m480isInfiniteimpl(long j) {
        return j == INFINITE || j == NEG_INFINITE;
    }

    /* renamed from: isFinite-impl, reason: not valid java name */
    public static final boolean m477isFiniteimpl(long j) {
        return !m480isInfiniteimpl(j);
    }

    /* renamed from: getAbsoluteValue-UwyO8pc, reason: not valid java name */
    public static final long m463getAbsoluteValueUwyO8pc(long j) {
        return m481isNegativeimpl(j) ? m488unaryMinusUwyO8pc(j) : j;
    }

    /* renamed from: compareTo-LRDsOJo, reason: not valid java name */
    public int m489compareToLRDsOJo(long j) {
        return m459compareToLRDsOJo(this.rawValue, j);
    }

    /* renamed from: compareTo-LRDsOJo, reason: not valid java name */
    public static int m459compareToLRDsOJo(long j, long j2) {
        long j3 = j ^ j2;
        if (j3 < 0 || (((int) j3) & 1) == 0) {
            return Intrinsics.compare(j, j2);
        }
        int i = (((int) j) & 1) - (((int) j2) & 1);
        return m481isNegativeimpl(j) ? -i : i;
    }

    /* renamed from: getHoursComponent-impl, reason: not valid java name */
    public static final int m464getHoursComponentimpl(long j) {
        if (m480isInfiniteimpl(j)) {
            return 0;
        }
        return (int) (m466getInWholeHoursimpl(j) % 24);
    }

    /* renamed from: getMinutesComponent-impl, reason: not valid java name */
    public static final int m471getMinutesComponentimpl(long j) {
        if (m480isInfiniteimpl(j)) {
            return 0;
        }
        return (int) (m468getInWholeMinutesimpl(j) % 60);
    }

    /* renamed from: getSecondsComponent-impl, reason: not valid java name */
    public static final int m473getSecondsComponentimpl(long j) {
        if (m480isInfiniteimpl(j)) {
            return 0;
        }
        return (int) (m470getInWholeSecondsimpl(j) % 60);
    }

    /* renamed from: getNanosecondsComponent-impl, reason: not valid java name */
    public static final int m472getNanosecondsComponentimpl(long j) {
        long m475getValueimpl;
        if (m480isInfiniteimpl(j)) {
            return 0;
        }
        if (m478isInMillisimpl(j)) {
            m475getValueimpl = DurationKt.millisToNanos(m475getValueimpl(j) % 1000);
        } else {
            m475getValueimpl = m475getValueimpl(j) % 1000000000;
        }
        return (int) m475getValueimpl;
    }

    /* renamed from: toLong-impl, reason: not valid java name */
    public static final long m486toLongimpl(long j, DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (j == INFINITE) {
            return Long.MAX_VALUE;
        }
        if (j == NEG_INFINITE) {
            return Long.MIN_VALUE;
        }
        return DurationUnitKt__DurationUnitJvmKt.convertDurationUnit(m475getValueimpl(j), m474getStorageUnitimpl(j), unit);
    }

    /* renamed from: getInWholeDays-impl, reason: not valid java name */
    public static final long m465getInWholeDaysimpl(long j) {
        return m486toLongimpl(j, DurationUnit.DAYS);
    }

    /* renamed from: getInWholeHours-impl, reason: not valid java name */
    public static final long m466getInWholeHoursimpl(long j) {
        return m486toLongimpl(j, DurationUnit.HOURS);
    }

    /* renamed from: getInWholeMinutes-impl, reason: not valid java name */
    public static final long m468getInWholeMinutesimpl(long j) {
        return m486toLongimpl(j, DurationUnit.MINUTES);
    }

    /* renamed from: getInWholeSeconds-impl, reason: not valid java name */
    public static final long m470getInWholeSecondsimpl(long j) {
        return m486toLongimpl(j, DurationUnit.SECONDS);
    }

    /* renamed from: getInWholeMilliseconds-impl, reason: not valid java name */
    public static final long m467getInWholeMillisecondsimpl(long j) {
        return (m478isInMillisimpl(j) && m477isFiniteimpl(j)) ? m475getValueimpl(j) : m486toLongimpl(j, DurationUnit.MILLISECONDS);
    }

    /* renamed from: getInWholeNanoseconds-impl, reason: not valid java name */
    public static final long m469getInWholeNanosecondsimpl(long j) {
        long millisToNanos;
        long m475getValueimpl = m475getValueimpl(j);
        if (m479isInNanosimpl(j)) {
            return m475getValueimpl;
        }
        if (m475getValueimpl > 9223372036854L) {
            return Long.MAX_VALUE;
        }
        if (m475getValueimpl < -9223372036854L) {
            return Long.MIN_VALUE;
        }
        millisToNanos = DurationKt.millisToNanos(m475getValueimpl);
        return millisToNanos;
    }

    public String toString() {
        return m487toStringimpl(this.rawValue);
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m487toStringimpl(long j) {
        if (j == 0) {
            return "0s";
        }
        if (j == INFINITE) {
            return "Infinity";
        }
        if (j == NEG_INFINITE) {
            return "-Infinity";
        }
        boolean m481isNegativeimpl = m481isNegativeimpl(j);
        StringBuilder sb = new StringBuilder();
        if (m481isNegativeimpl) {
            sb.append('-');
        }
        long m463getAbsoluteValueUwyO8pc = m463getAbsoluteValueUwyO8pc(j);
        long m465getInWholeDaysimpl = m465getInWholeDaysimpl(m463getAbsoluteValueUwyO8pc);
        int m464getHoursComponentimpl = m464getHoursComponentimpl(m463getAbsoluteValueUwyO8pc);
        int m471getMinutesComponentimpl = m471getMinutesComponentimpl(m463getAbsoluteValueUwyO8pc);
        int m473getSecondsComponentimpl = m473getSecondsComponentimpl(m463getAbsoluteValueUwyO8pc);
        int m472getNanosecondsComponentimpl = m472getNanosecondsComponentimpl(m463getAbsoluteValueUwyO8pc);
        int i = 0;
        boolean z = m465getInWholeDaysimpl != 0;
        boolean z2 = m464getHoursComponentimpl != 0;
        boolean z3 = m471getMinutesComponentimpl != 0;
        boolean z4 = (m473getSecondsComponentimpl == 0 && m472getNanosecondsComponentimpl == 0) ? false : true;
        if (z) {
            sb.append(m465getInWholeDaysimpl);
            sb.append('d');
            i = 1;
        }
        if (z2 || (z && (z3 || z4))) {
            int i2 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(m464getHoursComponentimpl);
            sb.append('h');
            i = i2;
        }
        if (z3 || (z4 && (z2 || z))) {
            int i3 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(m471getMinutesComponentimpl);
            sb.append('m');
            i = i3;
        }
        if (z4) {
            int i4 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            if (m473getSecondsComponentimpl != 0 || z || z2 || z3) {
                m457appendFractionalimpl(j, sb, m473getSecondsComponentimpl, m472getNanosecondsComponentimpl, 9, "s", false);
            } else if (m472getNanosecondsComponentimpl >= 1000000) {
                m457appendFractionalimpl(j, sb, m472getNanosecondsComponentimpl / 1000000, m472getNanosecondsComponentimpl % 1000000, 6, "ms", false);
            } else if (m472getNanosecondsComponentimpl >= 1000) {
                m457appendFractionalimpl(j, sb, m472getNanosecondsComponentimpl / 1000, m472getNanosecondsComponentimpl % 1000, 3, "us", false);
            } else {
                sb.append(m472getNanosecondsComponentimpl);
                sb.append("ns");
            }
            i = i4;
        }
        if (m481isNegativeimpl && i > 1) {
            sb.insert(1, '(').append(')');
        }
        return sb.toString();
    }

    /* renamed from: appendFractional-impl, reason: not valid java name */
    private static final void m457appendFractionalimpl(long j, StringBuilder sb, int i, int i2, int i3, String str, boolean z) {
        sb.append(i);
        if (i2 != 0) {
            sb.append('.');
            String padStart = StringsKt.padStart(String.valueOf(i2), i3, '0');
            int i4 = -1;
            int length = padStart.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i5 = length - 1;
                    if (padStart.charAt(length) != '0') {
                        i4 = length;
                        break;
                    } else if (i5 < 0) {
                        break;
                    } else {
                        length = i5;
                    }
                }
            }
            int i6 = i4 + 1;
            if (!z && i6 < 3) {
                sb.append((CharSequence) padStart, 0, i6);
                Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            } else {
                sb.append((CharSequence) padStart, 0, ((i4 + 3) / 3) * 3);
                Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            }
        }
        sb.append(str);
    }

    /* renamed from: toIsoString-impl, reason: not valid java name */
    public static final String m485toIsoStringimpl(long j) {
        StringBuilder sb = new StringBuilder();
        if (m481isNegativeimpl(j)) {
            sb.append('-');
        }
        sb.append("PT");
        long m463getAbsoluteValueUwyO8pc = m463getAbsoluteValueUwyO8pc(j);
        long m466getInWholeHoursimpl = m466getInWholeHoursimpl(m463getAbsoluteValueUwyO8pc);
        int m471getMinutesComponentimpl = m471getMinutesComponentimpl(m463getAbsoluteValueUwyO8pc);
        int m473getSecondsComponentimpl = m473getSecondsComponentimpl(m463getAbsoluteValueUwyO8pc);
        int m472getNanosecondsComponentimpl = m472getNanosecondsComponentimpl(m463getAbsoluteValueUwyO8pc);
        long j2 = m480isInfiniteimpl(j) ? 9999999999999L : m466getInWholeHoursimpl;
        boolean z = false;
        boolean z2 = j2 != 0;
        boolean z3 = (m473getSecondsComponentimpl == 0 && m472getNanosecondsComponentimpl == 0) ? false : true;
        if (m471getMinutesComponentimpl != 0 || (z3 && z2)) {
            z = true;
        }
        if (z2) {
            sb.append(j2);
            sb.append('H');
        }
        if (z) {
            sb.append(m471getMinutesComponentimpl);
            sb.append('M');
        }
        if (z3 || (!z2 && !z)) {
            m457appendFractionalimpl(j, sb, m473getSecondsComponentimpl, m472getNanosecondsComponentimpl, 9, "S", true);
        }
        return sb.toString();
    }
}
