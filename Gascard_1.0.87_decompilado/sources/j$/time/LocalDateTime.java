package j$.time;

import j$.time.chrono.ChronoZonedDateTime;
import j$.time.chrono.InterfaceC1194b;
import j$.time.chrono.InterfaceC1197e;
import j$.time.format.DateTimeFormatter;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class LocalDateTime implements j$.time.temporal.m, j$.time.temporal.n, InterfaceC1197e, Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final LocalDateTime f10500c = I(g.f10653d, k.f10662e);

    /* renamed from: d, reason: collision with root package name */
    public static final LocalDateTime f10501d = I(g.f10654e, k.f10663f);
    private static final long serialVersionUID = 6207766400415563566L;

    /* renamed from: a, reason: collision with root package name */
    public final g f10502a;

    /* renamed from: b, reason: collision with root package name */
    public final k f10503b;

    public static LocalDateTime I(g gVar, k kVar) {
        Objects.requireNonNull(gVar, "date");
        Objects.requireNonNull(kVar, "time");
        return new LocalDateTime(gVar, kVar);
    }

    public static LocalDateTime P(long j, int i6, ZoneOffset zoneOffset) {
        Objects.requireNonNull(zoneOffset, "offset");
        long j6 = i6;
        j$.time.temporal.a.NANO_OF_SECOND.X(j6);
        return new LocalDateTime(g.c0(Math.floorDiv(j + zoneOffset.f10512b, 86400)), k.V((((int) Math.floorMod(r5, r7)) * 1000000000) + j6));
    }

    public static LocalDateTime A(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof LocalDateTime) {
            return (LocalDateTime) temporalAccessor;
        }
        if (!(temporalAccessor instanceof ZonedDateTime)) {
            if (temporalAccessor instanceof OffsetDateTime) {
                return ((OffsetDateTime) temporalAccessor).toLocalDateTime();
            }
            try {
                return new LocalDateTime(g.F(temporalAccessor), k.F(temporalAccessor));
            } catch (b e5) {
                throw new RuntimeException("Unable to obtain LocalDateTime from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName(), e5);
            }
        }
        return ((ZonedDateTime) temporalAccessor).f10514a;
    }

    public static LocalDateTime parse(CharSequence charSequence) {
        String charSequence2;
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        h hVar = new h(0);
        Objects.requireNonNull(charSequence, "text");
        try {
            return (LocalDateTime) dateTimeFormatter.a(charSequence).b(hVar);
        } catch (j$.time.format.q e5) {
            throw e5;
        } catch (RuntimeException e6) {
            if (charSequence.length() > 64) {
                charSequence2 = charSequence.subSequence(0, 64).toString() + "...";
            } else {
                charSequence2 = charSequence.toString();
            }
            RuntimeException runtimeException = new RuntimeException("Text '" + charSequence2 + "' could not be parsed: " + e6.getMessage(), e6);
            charSequence.toString();
            throw runtimeException;
        }
    }

    public LocalDateTime(g gVar, k kVar) {
        this.f10502a = gVar;
        this.f10503b = kVar;
    }

    public final LocalDateTime a0(g gVar, k kVar) {
        return (this.f10502a == gVar && this.f10503b == kVar) ? this : new LocalDateTime(gVar, kVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean h(j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar != null && qVar.s(this);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        return aVar.isDateBased() || aVar.Y();
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.u l(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) qVar).Y() ? this.f10503b.l(qVar) : this.f10502a.l(qVar);
        }
        return qVar.A(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int g(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) qVar).Y() ? this.f10503b.g(qVar) : this.f10502a.g(qVar);
        }
        return super.g(qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long i(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) qVar).Y() ? this.f10503b.i(qVar) : this.f10502a.i(qVar);
        }
        return qVar.P(this);
    }

    @Override // j$.time.chrono.InterfaceC1197e
    public final InterfaceC1194b n() {
        return this.f10502a;
    }

    @Override // j$.time.chrono.InterfaceC1197e
    public final k j() {
        return this.f10503b;
    }

    @Override // j$.time.temporal.m
    /* renamed from: k */
    public final j$.time.temporal.m m(g gVar) {
        return a0(gVar, this.f10503b);
    }

    @Override // j$.time.temporal.m
    /* renamed from: Z, reason: merged with bridge method [inline-methods] */
    public final LocalDateTime c(long j, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            if (((j$.time.temporal.a) qVar).Y()) {
                return a0(this.f10502a, this.f10503b.c(j, qVar));
            }
            return a0(this.f10502a.c(j, qVar), this.f10503b);
        }
        return (LocalDateTime) qVar.V(this, j);
    }

    @Override // j$.time.temporal.m
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public final LocalDateTime d(long j, j$.time.temporal.s sVar) {
        if (!(sVar instanceof j$.time.temporal.b)) {
            return (LocalDateTime) sVar.s(this, j);
        }
        switch (i.f10659a[((j$.time.temporal.b) sVar).ordinal()]) {
            case 1:
                return Y(this.f10502a, 0L, 0L, 0L, j);
            case 2:
                LocalDateTime plusDays = plusDays(j / 86400000000L);
                return plusDays.Y(plusDays.f10502a, 0L, 0L, 0L, (j % 86400000000L) * 1000);
            case 3:
                LocalDateTime plusDays2 = plusDays(j / 86400000);
                return plusDays2.Y(plusDays2.f10502a, 0L, 0L, 0L, (j % 86400000) * 1000000);
            case 4:
                return X(j);
            case 5:
                return Y(this.f10502a, 0L, j, 0L, 0L);
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return Y(this.f10502a, j, 0L, 0L, 0L);
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                LocalDateTime plusDays3 = plusDays(j / 256);
                return plusDays3.Y(plusDays3.f10502a, (j % 256) * 12, 0L, 0L, 0L);
            default:
                return a0(this.f10502a.d(j, sVar), this.f10503b);
        }
    }

    public LocalDateTime plusWeeks(long j) {
        return a0(this.f10502a.h0(j), this.f10503b);
    }

    public LocalDateTime plusDays(long j) {
        return a0(this.f10502a.f0(j), this.f10503b);
    }

    public final LocalDateTime X(long j) {
        return Y(this.f10502a, 0L, 0L, j, 0L);
    }

    @Override // j$.time.temporal.m
    public final InterfaceC1197e a(long j, j$.time.temporal.s sVar) {
        return j == Long.MIN_VALUE ? d(Long.MAX_VALUE, sVar).d(1L, sVar) : d(-j, sVar);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m a(long j, j$.time.temporal.s sVar) {
        return j == Long.MIN_VALUE ? d(Long.MAX_VALUE, sVar).d(1L, sVar) : d(-j, sVar);
    }

    public final LocalDateTime Y(g gVar, long j, long j6, long j7, long j8) {
        if ((j | j6 | j7 | j8) == 0) {
            return a0(gVar, this.f10503b);
        }
        long j9 = 1;
        long d02 = this.f10503b.d0();
        long j10 = ((((j % 24) * 3600000000000L) + ((j6 % 1440) * 60000000000L) + ((j7 % 86400) * 1000000000) + (j8 % 86400000000000L)) * j9) + d02;
        long k6 = j$.com.android.tools.r8.a.k(j10, 86400000000000L) + (((j / 24) + (j6 / 1440) + (j7 / 86400) + (j8 / 86400000000000L)) * j9);
        long l4 = j$.com.android.tools.r8.a.l(j10, 86400000000000L);
        return a0(gVar.f0(k6), l4 == d02 ? this.f10503b : k.V(l4));
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object b(h hVar) {
        if (hVar == j$.time.temporal.r.f10714f) {
            return this.f10502a;
        }
        return super.b(hVar);
    }

    public String format(DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return dateTimeFormatter.format(this);
    }

    @Override // j$.time.chrono.InterfaceC1197e
    public final ChronoZonedDateTime E(ZoneId zoneId) {
        return ZonedDateTime.of(this, zoneId);
    }

    @Override // j$.time.chrono.InterfaceC1197e, java.lang.Comparable
    /* renamed from: O, reason: merged with bridge method [inline-methods] */
    public final int compareTo(InterfaceC1197e interfaceC1197e) {
        if (interfaceC1197e instanceof LocalDateTime) {
            return s((LocalDateTime) interfaceC1197e);
        }
        return super.compareTo(interfaceC1197e);
    }

    public final int s(LocalDateTime localDateTime) {
        int s6 = this.f10502a.s(localDateTime.f10502a);
        return s6 == 0 ? this.f10503b.compareTo(localDateTime.f10503b) : s6;
    }

    public final boolean F(InterfaceC1197e interfaceC1197e) {
        if (interfaceC1197e instanceof LocalDateTime) {
            return s((LocalDateTime) interfaceC1197e) < 0;
        }
        long K6 = this.f10502a.K();
        long K7 = interfaceC1197e.n().K();
        if (K6 >= K7) {
            return K6 == K7 && this.f10503b.d0() < interfaceC1197e.j().d0();
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalDateTime) {
            LocalDateTime localDateTime = (LocalDateTime) obj;
            if (this.f10502a.equals(localDateTime.f10502a) && this.f10503b.equals(localDateTime.f10503b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f10502a.hashCode() ^ this.f10503b.hashCode();
    }

    public final String toString() {
        return this.f10502a.toString() + "T" + this.f10503b.toString();
    }

    private Object writeReplace() {
        return new s((byte) 5, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
