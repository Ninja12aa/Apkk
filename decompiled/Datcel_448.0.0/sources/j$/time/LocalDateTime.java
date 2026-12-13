package j$.time;

import j$.time.chrono.ChronoZonedDateTime;
import j$.time.chrono.InterfaceC0837b;
import j$.time.chrono.InterfaceC0840e;
import j$.time.format.DateTimeFormatter;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAccessor;
import j$.time.temporal.TemporalUnit;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;
import org.apache.tika.mime.MimeTypesReaderMetKeys;

/* loaded from: classes2.dex */
public final class LocalDateTime implements Temporal, j$.time.temporal.l, InterfaceC0840e, Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final LocalDateTime f13010c = k0(h.f13164d, l.f13172e);

    /* renamed from: d, reason: collision with root package name */
    public static final LocalDateTime f13011d = k0(h.f13165e, l.f13173f);
    private static final long serialVersionUID = 6207766400415563566L;

    /* renamed from: a, reason: collision with root package name */
    private final h f13012a;

    /* renamed from: b, reason: collision with root package name */
    private final l f13013b;

    @Override // j$.time.temporal.Temporal
    public final Temporal e(long j9, TemporalUnit temporalUnit) {
        ChronoUnit chronoUnit = (ChronoUnit) temporalUnit;
        return j9 == Long.MIN_VALUE ? d(Long.MAX_VALUE, chronoUnit).d(1L, chronoUnit) : d(-j9, chronoUnit);
    }

    public static LocalDateTime i0(int i9) {
        return new LocalDateTime(h.l0(i9, 12, 31), l.e0(0));
    }

    public static LocalDateTime j0(int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
        return new LocalDateTime(h.l0(i9, i10, i11), l.f0(i12, i13, i14, i15));
    }

    public static LocalDateTime k0(h hVar, l lVar) {
        Objects.requireNonNull(hVar, "date");
        Objects.requireNonNull(lVar, "time");
        return new LocalDateTime(hVar, lVar);
    }

    public static LocalDateTime l0(long j9, int i9, ZoneOffset zoneOffset) {
        Objects.requireNonNull(zoneOffset, MimeTypesReaderMetKeys.MATCH_OFFSET_ATTR);
        long j10 = i9;
        j$.time.temporal.a.NANO_OF_SECOND.d0(j10);
        return new LocalDateTime(h.n0(Math.floorDiv(j9 + zoneOffset.e0(), 86400)), l.g0((((int) Math.floorMod(r5, r7)) * 1000000000) + j10));
    }

    public static LocalDateTime C(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof LocalDateTime) {
            return (LocalDateTime) temporalAccessor;
        }
        if (temporalAccessor instanceof ZonedDateTime) {
            return ((ZonedDateTime) temporalAccessor).c0();
        }
        if (temporalAccessor instanceof OffsetDateTime) {
            return ((OffsetDateTime) temporalAccessor).toLocalDateTime();
        }
        try {
            return new LocalDateTime(h.K(temporalAccessor), l.K(temporalAccessor));
        } catch (c e9) {
            throw new c("Unable to obtain LocalDateTime from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName(), e9);
        }
    }

    public static LocalDateTime parse(CharSequence charSequence) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return (LocalDateTime) dateTimeFormatter.d(charSequence, new i());
    }

    private LocalDateTime(h hVar, l lVar) {
        this.f13012a = hVar;
        this.f13013b = lVar;
    }

    private LocalDateTime s0(h hVar, l lVar) {
        return (this.f13012a == hVar && this.f13013b == lVar) ? this : new LocalDateTime(hVar, lVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean f(j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar != null && pVar.Y(this);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        return aVar.V() || aVar.e0();
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.t l(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) pVar).e0() ? this.f13013b.l(pVar) : this.f13012a.l(pVar);
        }
        return pVar.K(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int i(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) pVar).e0() ? this.f13013b.i(pVar) : this.f13012a.i(pVar);
        }
        return super.i(pVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long g(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) pVar).e0() ? this.f13013b.g(pVar) : this.f13012a.g(pVar);
        }
        return pVar.s(this);
    }

    private int s(LocalDateTime localDateTime) {
        int s5 = this.f13012a.s(localDateTime.f13012a);
        return s5 == 0 ? this.f13013b.compareTo(localDateTime.f13013b) : s5;
    }

    @Override // j$.time.chrono.InterfaceC0840e
    public final InterfaceC0837b p() {
        return this.f13012a;
    }

    public final h p0() {
        return this.f13012a;
    }

    public final int f0() {
        return this.f13012a.f0();
    }

    public final int c0() {
        return this.f13012a.d0();
    }

    public final int K() {
        return this.f13012a.V();
    }

    public final DayOfWeek U() {
        return this.f13012a.Y();
    }

    @Override // j$.time.chrono.InterfaceC0840e
    public final l o() {
        return this.f13013b;
    }

    public final int V() {
        return this.f13013b.V();
    }

    public final int Y() {
        return this.f13013b.Y();
    }

    public final int e0() {
        return this.f13013b.d0();
    }

    public final int d0() {
        return this.f13013b.c0();
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: j */
    public final Temporal m(h hVar) {
        return s0(hVar, this.f13013b);
    }

    public final LocalDateTime r0(h hVar) {
        return s0(hVar, this.f13013b);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: q0, reason: merged with bridge method [inline-methods] */
    public final LocalDateTime b(long j9, j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            boolean e02 = ((j$.time.temporal.a) pVar).e0();
            l lVar = this.f13013b;
            h hVar = this.f13012a;
            if (e02) {
                return s0(hVar, lVar.b(j9, pVar));
            }
            return s0(hVar.b(j9, pVar), lVar);
        }
        return (LocalDateTime) pVar.q(this, j9);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: m0, reason: merged with bridge method [inline-methods] */
    public final LocalDateTime d(long j9, TemporalUnit temporalUnit) {
        if (!(temporalUnit instanceof ChronoUnit)) {
            return (LocalDateTime) temporalUnit.q(this, j9);
        }
        switch (j.f13169a[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return o0(this.f13012a, 0L, 0L, 0L, j9);
            case 2:
                LocalDateTime plusDays = plusDays(j9 / 86400000000L);
                return plusDays.o0(plusDays.f13012a, 0L, 0L, 0L, (j9 % 86400000000L) * 1000);
            case 3:
                LocalDateTime plusDays2 = plusDays(j9 / 86400000);
                return plusDays2.o0(plusDays2.f13012a, 0L, 0L, 0L, (j9 % 86400000) * 1000000);
            case 4:
                return n0(j9);
            case 5:
                return o0(this.f13012a, 0L, j9, 0L, 0L);
            case 6:
                return o0(this.f13012a, j9, 0L, 0L, 0L);
            case 7:
                LocalDateTime plusDays3 = plusDays(j9 / 256);
                return plusDays3.o0(plusDays3.f13012a, (j9 % 256) * 12, 0L, 0L, 0L);
            default:
                return s0(this.f13012a.d(j9, temporalUnit), this.f13013b);
        }
    }

    public LocalDateTime plusWeeks(long j9) {
        return s0(this.f13012a.s0(j9), this.f13013b);
    }

    public LocalDateTime plusDays(long j9) {
        return s0(this.f13012a.q0(j9), this.f13013b);
    }

    public final LocalDateTime n0(long j9) {
        return o0(this.f13012a, 0L, 0L, j9, 0L);
    }

    @Override // j$.time.chrono.InterfaceC0840e
    /* renamed from: k */
    public final InterfaceC0840e e(long j9, ChronoUnit chronoUnit) {
        return j9 == Long.MIN_VALUE ? d(Long.MAX_VALUE, chronoUnit).d(1L, chronoUnit) : d(-j9, chronoUnit);
    }

    private LocalDateTime o0(h hVar, long j9, long j10, long j11, long j12) {
        long j13 = j9 | j10 | j11 | j12;
        l lVar = this.f13013b;
        if (j13 == 0) {
            return s0(hVar, lVar);
        }
        long j14 = j9 / 24;
        long j15 = j14 + (j10 / 1440) + (j11 / 86400) + (j12 / 86400000000000L);
        long j16 = 1;
        long j17 = ((j9 % 24) * 3600000000000L) + ((j10 % 1440) * 60000000000L) + ((j11 % 86400) * 1000000000) + (j12 % 86400000000000L);
        long o02 = lVar.o0();
        long j18 = (j17 * j16) + o02;
        long floorDiv = Math.floorDiv(j18, 86400000000000L) + (j15 * j16);
        long floorMod = Math.floorMod(j18, 86400000000000L);
        if (floorMod != o02) {
            lVar = l.g0(floorMod);
        }
        return s0(hVar.q0(floorDiv), lVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object a(j$.time.temporal.r rVar) {
        if (rVar == j$.time.temporal.q.b()) {
            return this.f13012a;
        }
        return super.a(rVar);
    }

    @Override // j$.time.temporal.Temporal
    public final long n(Temporal temporal, TemporalUnit temporalUnit) {
        h hVar;
        long j9;
        long j10;
        LocalDateTime C8 = C(temporal);
        if (!(temporalUnit instanceof ChronoUnit)) {
            return temporalUnit.between(this, C8);
        }
        boolean z8 = ((ChronoUnit) temporalUnit).compareTo(ChronoUnit.DAYS) < 0;
        l lVar = this.f13013b;
        h hVar2 = this.f13012a;
        if (!z8) {
            h hVar3 = C8.f13012a;
            hVar3.getClass();
            l lVar2 = C8.f13013b;
            if (hVar2 == null ? hVar3.w() > hVar2.w() : hVar3.s(hVar2) > 0) {
                if (lVar2.compareTo(lVar) < 0) {
                    hVar = hVar3.q0(-1L);
                    return hVar2.n(hVar, temporalUnit);
                }
            }
            boolean g02 = hVar3.g0(hVar2);
            hVar = hVar3;
            if (g02) {
                hVar = hVar3;
                if (lVar2.compareTo(lVar) > 0) {
                    hVar = hVar3.q0(1L);
                }
            }
            return hVar2.n(hVar, temporalUnit);
        }
        h hVar4 = C8.f13012a;
        hVar2.getClass();
        long w9 = hVar4.w() - hVar2.w();
        l lVar3 = C8.f13013b;
        if (w9 == 0) {
            return lVar.n(lVar3, temporalUnit);
        }
        long o02 = lVar3.o0() - lVar.o0();
        if (w9 > 0) {
            j9 = w9 - 1;
            j10 = o02 + 86400000000000L;
        } else {
            j9 = w9 + 1;
            j10 = o02 - 86400000000000L;
        }
        switch (j.f13169a[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                j9 = Math.multiplyExact(j9, 86400000000000L);
                break;
            case 2:
                j9 = Math.multiplyExact(j9, 86400000000L);
                j10 /= 1000;
                break;
            case 3:
                j9 = Math.multiplyExact(j9, 86400000L);
                j10 /= 1000000;
                break;
            case 4:
                j9 = Math.multiplyExact(j9, 86400);
                j10 /= 1000000000;
                break;
            case 5:
                j9 = Math.multiplyExact(j9, 1440);
                j10 /= 60000000000L;
                break;
            case 6:
                j9 = Math.multiplyExact(j9, 24);
                j10 /= 3600000000000L;
                break;
            case 7:
                j9 = Math.multiplyExact(j9, 2);
                j10 /= 43200000000000L;
                break;
        }
        return Math.addExact(j9, j10);
    }

    public String format(DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return dateTimeFormatter.format(this);
    }

    @Override // j$.time.chrono.InterfaceC0840e
    public final ChronoZonedDateTime I(ZoneId zoneId) {
        return ZonedDateTime.of(this, zoneId);
    }

    @Override // j$.time.chrono.InterfaceC0840e, java.lang.Comparable
    /* renamed from: Z, reason: merged with bridge method [inline-methods] */
    public final int compareTo(InterfaceC0840e interfaceC0840e) {
        if (interfaceC0840e instanceof LocalDateTime) {
            return s((LocalDateTime) interfaceC0840e);
        }
        return super.compareTo(interfaceC0840e);
    }

    public final boolean g0(LocalDateTime localDateTime) {
        if (localDateTime != null) {
            return s(localDateTime) > 0;
        }
        long w9 = this.f13012a.w();
        long w10 = localDateTime.f13012a.w();
        if (w9 <= w10) {
            return w9 == w10 && this.f13013b.o0() > localDateTime.f13013b.o0();
        }
        return true;
    }

    public final boolean h0(LocalDateTime localDateTime) {
        if (localDateTime != null) {
            return s(localDateTime) < 0;
        }
        long w9 = this.f13012a.w();
        long w10 = localDateTime.f13012a.w();
        if (w9 >= w10) {
            return w9 == w10 && this.f13013b.o0() < localDateTime.f13013b.o0();
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalDateTime) {
            LocalDateTime localDateTime = (LocalDateTime) obj;
            if (this.f13012a.equals(localDateTime.f13012a) && this.f13013b.equals(localDateTime.f13013b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f13012a.hashCode() ^ this.f13013b.hashCode();
    }

    public final String toString() {
        return this.f13012a.toString() + "T" + this.f13013b.toString();
    }

    private Object writeReplace() {
        return new u((byte) 5, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    final void t0(DataOutput dataOutput) {
        this.f13012a.z0(dataOutput);
        this.f13013b.s0(dataOutput);
    }
}
