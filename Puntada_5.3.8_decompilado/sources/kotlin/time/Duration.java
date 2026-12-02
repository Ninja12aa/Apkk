package kotlin.time;

import androidx.camera.camera2.internal.compat.params.OutputConfigurationCompatApi24Impl$OutputConfigurationParamsApi24$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* loaded from: classes2.dex */
public final class Duration implements Comparable {
    private final long rawValue;
    public static final Companion Companion = new Companion(null);
    private static final long ZERO = m524constructorimpl(0);
    private static final long INFINITE = DurationKt.access$durationOfMillis(4611686018427387903L);
    private static final long NEG_INFINITE = DurationKt.access$durationOfMillis(-4611686018427387903L);

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Duration m522boximpl(long j) {
        return new Duration(j);
    }

    /* renamed from: equals-impl, reason: not valid java name */
    public static boolean m525equalsimpl(long j, Object obj) {
        return (obj instanceof Duration) && j == ((Duration) obj).m552unboximpl();
    }

    /* renamed from: getValue-impl, reason: not valid java name */
    private static final long m538getValueimpl(long j) {
        return j >> 1;
    }

    /* renamed from: hashCode-impl, reason: not valid java name */
    public static int m539hashCodeimpl(long j) {
        return OutputConfigurationCompatApi24Impl$OutputConfigurationParamsApi24$$ExternalSyntheticBackport0.m(j);
    }

    /* renamed from: isInMillis-impl, reason: not valid java name */
    private static final boolean m541isInMillisimpl(long j) {
        return (((int) j) & 1) == 1;
    }

    /* renamed from: isInNanos-impl, reason: not valid java name */
    private static final boolean m542isInNanosimpl(long j) {
        return (((int) j) & 1) == 0;
    }

    /* renamed from: isNegative-impl, reason: not valid java name */
    public static final boolean m544isNegativeimpl(long j) {
        return j < 0;
    }

    /* renamed from: isPositive-impl, reason: not valid java name */
    public static final boolean m545isPositiveimpl(long j) {
        return j > 0;
    }

    public boolean equals(Object obj) {
        return m525equalsimpl(this.rawValue, obj);
    }

    public int hashCode() {
        return m539hashCodeimpl(this.rawValue);
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m552unboximpl() {
        return this.rawValue;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return m551compareToLRDsOJo(((Duration) obj).m552unboximpl());
    }

    private /* synthetic */ Duration(long j) {
        this.rawValue = j;
    }

    /* renamed from: getStorageUnit-impl, reason: not valid java name */
    private static final DurationUnit m537getStorageUnitimpl(long j) {
        return m542isInNanosimpl(j) ? DurationUnit.NANOSECONDS : DurationUnit.MILLISECONDS;
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m524constructorimpl(long j) {
        if (DurationJvmKt.getDurationAssertionsEnabled()) {
            if (m542isInNanosimpl(j)) {
                long m538getValueimpl = m538getValueimpl(j);
                if (-4611686018426999999L > m538getValueimpl || m538getValueimpl >= 4611686018427000000L) {
                    throw new AssertionError(m538getValueimpl(j) + " ns is out of nanoseconds range");
                }
            } else {
                long m538getValueimpl2 = m538getValueimpl(j);
                if (-4611686018427387903L > m538getValueimpl2 || m538getValueimpl2 >= 4611686018427387904L) {
                    throw new AssertionError(m538getValueimpl(j) + " ms is out of milliseconds range");
                }
                long m538getValueimpl3 = m538getValueimpl(j);
                if (-4611686018426L <= m538getValueimpl3 && m538getValueimpl3 < 4611686018427L) {
                    throw new AssertionError(m538getValueimpl(j) + " ms is denormalized");
                }
            }
        }
        return j;
    }

    /* loaded from: classes2.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* renamed from: getZERO-UwyO8pc, reason: not valid java name */
        public final long m554getZEROUwyO8pc() {
            return Duration.ZERO;
        }

        /* renamed from: getINFINITE-UwyO8pc, reason: not valid java name */
        public final long m553getINFINITEUwyO8pc() {
            return Duration.INFINITE;
        }

        /* renamed from: parseIsoString-UwyO8pc, reason: not valid java name */
        public final long m555parseIsoStringUwyO8pc(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            try {
                return DurationKt.access$parseDuration(value, true);
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Invalid ISO duration string format: '" + value + "'.", e);
            }
        }
    }

    /* renamed from: unaryMinus-UwyO8pc, reason: not valid java name */
    public static final long m550unaryMinusUwyO8pc(long j) {
        return DurationKt.access$durationOf(-m538getValueimpl(j), ((int) j) & 1);
    }

    /* renamed from: plus-LRDsOJo, reason: not valid java name */
    public static final long m546plusLRDsOJo(long j, long j2) {
        if (m543isInfiniteimpl(j)) {
            if (m540isFiniteimpl(j2) || (j2 ^ j) >= 0) {
                return j;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (m543isInfiniteimpl(j2)) {
            return j2;
        }
        if ((((int) j) & 1) == (((int) j2) & 1)) {
            long m538getValueimpl = m538getValueimpl(j) + m538getValueimpl(j2);
            if (m542isInNanosimpl(j)) {
                return DurationKt.access$durationOfNanosNormalized(m538getValueimpl);
            }
            return DurationKt.access$durationOfMillisNormalized(m538getValueimpl);
        }
        if (m541isInMillisimpl(j)) {
            return m520addValuesMixedRangesUwyO8pc(j, m538getValueimpl(j), m538getValueimpl(j2));
        }
        return m520addValuesMixedRangesUwyO8pc(j, m538getValueimpl(j2), m538getValueimpl(j));
    }

    /* renamed from: addValuesMixedRanges-UwyO8pc, reason: not valid java name */
    private static final long m520addValuesMixedRangesUwyO8pc(long j, long j2, long j3) {
        long access$nanosToMillis = DurationKt.access$nanosToMillis(j3);
        long j4 = j2 + access$nanosToMillis;
        if (-4611686018426L <= j4 && j4 < 4611686018427L) {
            return DurationKt.access$durationOfNanos(DurationKt.access$millisToNanos(j4) + (j3 - DurationKt.access$millisToNanos(access$nanosToMillis)));
        }
        return DurationKt.access$durationOfMillis(RangesKt.coerceIn(j4, -4611686018427387903L, 4611686018427387903L));
    }

    /* renamed from: isInfinite-impl, reason: not valid java name */
    public static final boolean m543isInfiniteimpl(long j) {
        return j == INFINITE || j == NEG_INFINITE;
    }

    /* renamed from: isFinite-impl, reason: not valid java name */
    public static final boolean m540isFiniteimpl(long j) {
        return !m543isInfiniteimpl(j);
    }

    /* renamed from: getAbsoluteValue-UwyO8pc, reason: not valid java name */
    public static final long m526getAbsoluteValueUwyO8pc(long j) {
        return m544isNegativeimpl(j) ? m550unaryMinusUwyO8pc(j) : j;
    }

    /* renamed from: compareTo-LRDsOJo, reason: not valid java name */
    public int m551compareToLRDsOJo(long j) {
        return m523compareToLRDsOJo(this.rawValue, j);
    }

    /* renamed from: compareTo-LRDsOJo, reason: not valid java name */
    public static int m523compareToLRDsOJo(long j, long j2) {
        long j3 = j ^ j2;
        if (j3 < 0 || (((int) j3) & 1) == 0) {
            return Intrinsics.compare(j, j2);
        }
        int i = (((int) j) & 1) - (((int) j2) & 1);
        return m544isNegativeimpl(j) ? -i : i;
    }

    /* renamed from: getHoursComponent-impl, reason: not valid java name */
    public static final int m527getHoursComponentimpl(long j) {
        if (m543isInfiniteimpl(j)) {
            return 0;
        }
        return (int) (m529getInWholeHoursimpl(j) % 24);
    }

    /* renamed from: getMinutesComponent-impl, reason: not valid java name */
    public static final int m534getMinutesComponentimpl(long j) {
        if (m543isInfiniteimpl(j)) {
            return 0;
        }
        return (int) (m531getInWholeMinutesimpl(j) % 60);
    }

    /* renamed from: getSecondsComponent-impl, reason: not valid java name */
    public static final int m536getSecondsComponentimpl(long j) {
        if (m543isInfiniteimpl(j)) {
            return 0;
        }
        return (int) (m533getInWholeSecondsimpl(j) % 60);
    }

    /* renamed from: getNanosecondsComponent-impl, reason: not valid java name */
    public static final int m535getNanosecondsComponentimpl(long j) {
        if (m543isInfiniteimpl(j)) {
            return 0;
        }
        return (int) (m541isInMillisimpl(j) ? DurationKt.access$millisToNanos(m538getValueimpl(j) % 1000) : m538getValueimpl(j) % 1000000000);
    }

    /* renamed from: toLong-impl, reason: not valid java name */
    public static final long m548toLongimpl(long j, DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (j == INFINITE) {
            return Long.MAX_VALUE;
        }
        if (j == NEG_INFINITE) {
            return Long.MIN_VALUE;
        }
        return DurationUnitKt__DurationUnitJvmKt.convertDurationUnit(m538getValueimpl(j), m537getStorageUnitimpl(j), unit);
    }

    /* renamed from: getInWholeDays-impl, reason: not valid java name */
    public static final long m528getInWholeDaysimpl(long j) {
        return m548toLongimpl(j, DurationUnit.DAYS);
    }

    /* renamed from: getInWholeHours-impl, reason: not valid java name */
    public static final long m529getInWholeHoursimpl(long j) {
        return m548toLongimpl(j, DurationUnit.HOURS);
    }

    /* renamed from: getInWholeMinutes-impl, reason: not valid java name */
    public static final long m531getInWholeMinutesimpl(long j) {
        return m548toLongimpl(j, DurationUnit.MINUTES);
    }

    /* renamed from: getInWholeSeconds-impl, reason: not valid java name */
    public static final long m533getInWholeSecondsimpl(long j) {
        return m548toLongimpl(j, DurationUnit.SECONDS);
    }

    /* renamed from: getInWholeMilliseconds-impl, reason: not valid java name */
    public static final long m530getInWholeMillisecondsimpl(long j) {
        return (m541isInMillisimpl(j) && m540isFiniteimpl(j)) ? m538getValueimpl(j) : m548toLongimpl(j, DurationUnit.MILLISECONDS);
    }

    /* renamed from: getInWholeNanoseconds-impl, reason: not valid java name */
    public static final long m532getInWholeNanosecondsimpl(long j) {
        long m538getValueimpl = m538getValueimpl(j);
        if (m542isInNanosimpl(j)) {
            return m538getValueimpl;
        }
        if (m538getValueimpl > 9223372036854L) {
            return Long.MAX_VALUE;
        }
        if (m538getValueimpl < -9223372036854L) {
            return Long.MIN_VALUE;
        }
        return DurationKt.access$millisToNanos(m538getValueimpl);
    }

    public String toString() {
        return m549toStringimpl(this.rawValue);
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m549toStringimpl(long j) {
        if (j == 0) {
            return "0s";
        }
        if (j == INFINITE) {
            return "Infinity";
        }
        if (j == NEG_INFINITE) {
            return "-Infinity";
        }
        boolean m544isNegativeimpl = m544isNegativeimpl(j);
        StringBuilder sb = new StringBuilder();
        if (m544isNegativeimpl) {
            sb.append('-');
        }
        long m526getAbsoluteValueUwyO8pc = m526getAbsoluteValueUwyO8pc(j);
        long m528getInWholeDaysimpl = m528getInWholeDaysimpl(m526getAbsoluteValueUwyO8pc);
        int m527getHoursComponentimpl = m527getHoursComponentimpl(m526getAbsoluteValueUwyO8pc);
        int m534getMinutesComponentimpl = m534getMinutesComponentimpl(m526getAbsoluteValueUwyO8pc);
        int m536getSecondsComponentimpl = m536getSecondsComponentimpl(m526getAbsoluteValueUwyO8pc);
        int m535getNanosecondsComponentimpl = m535getNanosecondsComponentimpl(m526getAbsoluteValueUwyO8pc);
        int i = 0;
        boolean z = m528getInWholeDaysimpl != 0;
        boolean z2 = m527getHoursComponentimpl != 0;
        boolean z3 = m534getMinutesComponentimpl != 0;
        boolean z4 = (m536getSecondsComponentimpl == 0 && m535getNanosecondsComponentimpl == 0) ? false : true;
        if (z) {
            sb.append(m528getInWholeDaysimpl);
            sb.append('d');
            i = 1;
        }
        if (z2 || (z && (z3 || z4))) {
            int i2 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(m527getHoursComponentimpl);
            sb.append('h');
            i = i2;
        }
        if (z3 || (z4 && (z2 || z))) {
            int i3 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(m534getMinutesComponentimpl);
            sb.append('m');
            i = i3;
        }
        if (z4) {
            int i4 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            if (m536getSecondsComponentimpl != 0 || z || z2 || z3) {
                m521appendFractionalimpl(j, sb, m536getSecondsComponentimpl, m535getNanosecondsComponentimpl, 9, "s", false);
            } else if (m535getNanosecondsComponentimpl >= 1000000) {
                m521appendFractionalimpl(j, sb, m535getNanosecondsComponentimpl / 1000000, m535getNanosecondsComponentimpl % 1000000, 6, "ms", false);
            } else if (m535getNanosecondsComponentimpl >= 1000) {
                m521appendFractionalimpl(j, sb, m535getNanosecondsComponentimpl / 1000, m535getNanosecondsComponentimpl % 1000, 3, "us", false);
            } else {
                sb.append(m535getNanosecondsComponentimpl);
                sb.append("ns");
            }
            i = i4;
        }
        if (m544isNegativeimpl && i > 1) {
            sb.insert(1, '(').append(')');
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    /* renamed from: appendFractional-impl, reason: not valid java name */
    private static final void m521appendFractionalimpl(long j, StringBuilder sb, int i, int i2, int i3, String str, boolean z) {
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
    public static final String m547toIsoStringimpl(long j) {
        StringBuilder sb = new StringBuilder();
        if (m544isNegativeimpl(j)) {
            sb.append('-');
        }
        sb.append("PT");
        long m526getAbsoluteValueUwyO8pc = m526getAbsoluteValueUwyO8pc(j);
        long m529getInWholeHoursimpl = m529getInWholeHoursimpl(m526getAbsoluteValueUwyO8pc);
        int m534getMinutesComponentimpl = m534getMinutesComponentimpl(m526getAbsoluteValueUwyO8pc);
        int m536getSecondsComponentimpl = m536getSecondsComponentimpl(m526getAbsoluteValueUwyO8pc);
        int m535getNanosecondsComponentimpl = m535getNanosecondsComponentimpl(m526getAbsoluteValueUwyO8pc);
        if (m543isInfiniteimpl(j)) {
            m529getInWholeHoursimpl = 9999999999999L;
        }
        boolean z = false;
        boolean z2 = m529getInWholeHoursimpl != 0;
        boolean z3 = (m536getSecondsComponentimpl == 0 && m535getNanosecondsComponentimpl == 0) ? false : true;
        if (m534getMinutesComponentimpl != 0 || (z3 && z2)) {
            z = true;
        }
        if (z2) {
            sb.append(m529getInWholeHoursimpl);
            sb.append('H');
        }
        if (z) {
            sb.append(m534getMinutesComponentimpl);
            sb.append('M');
        }
        if (z3 || (!z2 && !z)) {
            m521appendFractionalimpl(j, sb, m536getSecondsComponentimpl, m535getNanosecondsComponentimpl, 9, "S", true);
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }
}
