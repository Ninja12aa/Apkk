package j$.time;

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
import org.apache.tika.pipes.pipesiterator.PipesIterator;

/* loaded from: classes2.dex */
public final class Instant implements Temporal, j$.time.temporal.l, Comparable<Instant>, Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final Instant f13007c = new Instant(0, 0);
    private static final long serialVersionUID = -665713676816604388L;

    /* renamed from: a, reason: collision with root package name */
    private final long f13008a;

    /* renamed from: b, reason: collision with root package name */
    private final int f13009b;

    public static Instant now() {
        C0835a.f13026b.getClass();
        return V(System.currentTimeMillis());
    }

    @Override // java.lang.Comparable
    public final int compareTo(Instant instant) {
        Instant instant2 = instant;
        int compare = Long.compare(this.f13008a, instant2.f13008a);
        return compare != 0 ? compare : this.f13009b - instant2.f13009b;
    }

    static {
        c0(-31557014167219200L, 0L);
        c0(31556889864403199L, 999999999L);
    }

    public static Instant Y(long j9) {
        return s(j9, 0);
    }

    public static Instant c0(long j9, long j10) {
        return s(Math.addExact(j9, Math.floorDiv(j10, 1000000000L)), (int) Math.floorMod(j10, 1000000000L));
    }

    public static Instant V(long j9) {
        long j10 = PipesIterator.DEFAULT_QUEUE_SIZE;
        return s(Math.floorDiv(j9, j10), ((int) Math.floorMod(j9, j10)) * 1000000);
    }

    public static Instant C(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof Instant) {
            return (Instant) temporalAccessor;
        }
        Objects.requireNonNull(temporalAccessor, "temporal");
        try {
            return c0(temporalAccessor.g(j$.time.temporal.a.INSTANT_SECONDS), temporalAccessor.i(j$.time.temporal.a.NANO_OF_SECOND));
        } catch (c e9) {
            throw new c("Unable to obtain Instant from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName(), e9);
        }
    }

    private static Instant s(long j9, int i9) {
        if ((i9 | j9) == 0) {
            return f13007c;
        }
        if (j9 < -31557014167219200L || j9 > 31556889864403199L) {
            throw new c("Instant exceeds minimum or maximum instant");
        }
        return new Instant(j9, i9);
    }

    private Instant(long j9, int i9) {
        this.f13008a = j9;
        this.f13009b = i9;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean f(j$.time.temporal.p pVar) {
        return pVar instanceof j$.time.temporal.a ? pVar == j$.time.temporal.a.INSTANT_SECONDS || pVar == j$.time.temporal.a.NANO_OF_SECOND || pVar == j$.time.temporal.a.MICRO_OF_SECOND || pVar == j$.time.temporal.a.MILLI_OF_SECOND : pVar != null && pVar.Y(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int i(j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return super.l(pVar).a(pVar.s(this), pVar);
        }
        int i9 = f.f13089a[((j$.time.temporal.a) pVar).ordinal()];
        int i10 = this.f13009b;
        if (i9 == 1) {
            return i10;
        }
        if (i9 == 2) {
            return i10 / PipesIterator.DEFAULT_QUEUE_SIZE;
        }
        if (i9 == 3) {
            return i10 / 1000000;
        }
        if (i9 == 4) {
            j$.time.temporal.a.INSTANT_SECONDS.c0(this.f13008a);
        }
        throw new j$.time.temporal.s(d.a("Unsupported field: ", pVar));
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long g(j$.time.temporal.p pVar) {
        int i9;
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar.s(this);
        }
        int i10 = f.f13089a[((j$.time.temporal.a) pVar).ordinal()];
        int i11 = this.f13009b;
        if (i10 == 1) {
            return i11;
        }
        if (i10 == 2) {
            i9 = i11 / PipesIterator.DEFAULT_QUEUE_SIZE;
        } else {
            if (i10 != 3) {
                if (i10 == 4) {
                    return this.f13008a;
                }
                throw new j$.time.temporal.s(d.a("Unsupported field: ", pVar));
            }
            i9 = i11 / 1000000;
        }
        return i9;
    }

    public final long K() {
        return this.f13008a;
    }

    public final int U() {
        return this.f13009b;
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: j */
    public final Temporal m(h hVar) {
        return (Instant) hVar.c(this);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal b(long j9, j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return (Instant) pVar.q(this, j9);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        aVar.d0(j9);
        int i9 = f.f13089a[aVar.ordinal()];
        int i10 = this.f13009b;
        long j10 = this.f13008a;
        if (i9 != 1) {
            if (i9 == 2) {
                int i11 = ((int) j9) * PipesIterator.DEFAULT_QUEUE_SIZE;
                if (i11 != i10) {
                    return s(j10, i11);
                }
            } else if (i9 == 3) {
                int i12 = ((int) j9) * 1000000;
                if (i12 != i10) {
                    return s(j10, i12);
                }
            } else {
                if (i9 != 4) {
                    throw new j$.time.temporal.s(d.a("Unsupported field: ", pVar));
                }
                if (j9 != j10) {
                    return s(j9, i10);
                }
            }
        } else if (j9 != i10) {
            return s(j10, (int) j9);
        }
        return this;
    }

    public Instant truncatedTo(TemporalUnit temporalUnit) {
        if (temporalUnit == ChronoUnit.NANOS) {
            return this;
        }
        e s5 = temporalUnit.s();
        if (s5.C() > 86400) {
            throw new j$.time.temporal.s("Unit is too large to be used for truncation");
        }
        long Y3 = s5.Y();
        if (86400000000000L % Y3 != 0) {
            throw new j$.time.temporal.s("Unit must divide into a standard day without remainder");
        }
        long j9 = ((this.f13008a % 86400) * 1000000000) + this.f13009b;
        return d0(0L, (Math.floorDiv(j9, Y3) * Y3) - j9);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: e0, reason: merged with bridge method [inline-methods] */
    public final Instant d(long j9, TemporalUnit temporalUnit) {
        if (!(temporalUnit instanceof ChronoUnit)) {
            return (Instant) temporalUnit.q(this, j9);
        }
        switch (f.f13090b[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return d0(0L, j9);
            case 2:
                return d0(j9 / 1000000, (j9 % 1000000) * 1000);
            case 3:
                return d0(j9 / 1000, (j9 % 1000) * 1000000);
            case 4:
                return d0(j9, 0L);
            case 5:
                return d0(Math.multiplyExact(j9, 60), 0L);
            case 6:
                return d0(Math.multiplyExact(j9, 3600), 0L);
            case 7:
                return d0(Math.multiplyExact(j9, 43200), 0L);
            case 8:
                return d0(Math.multiplyExact(j9, 86400), 0L);
            default:
                throw new j$.time.temporal.s("Unsupported unit: " + temporalUnit);
        }
    }

    private Instant d0(long j9, long j10) {
        if ((j9 | j10) == 0) {
            return this;
        }
        return c0(Math.addExact(Math.addExact(this.f13008a, j9), j10 / 1000000000), this.f13009b + (j10 % 1000000000));
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal e(long j9, TemporalUnit temporalUnit) {
        return j9 == Long.MIN_VALUE ? d(Long.MAX_VALUE, temporalUnit).d(1L, temporalUnit) : d(-j9, temporalUnit);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object a(j$.time.temporal.r rVar) {
        if (rVar == j$.time.temporal.q.e()) {
            return ChronoUnit.NANOS;
        }
        if (rVar == j$.time.temporal.q.a() || rVar == j$.time.temporal.q.g() || rVar == j$.time.temporal.q.f() || rVar == j$.time.temporal.q.d() || rVar == j$.time.temporal.q.b() || rVar == j$.time.temporal.q.c()) {
            return null;
        }
        return rVar.j(this);
    }

    @Override // j$.time.temporal.l
    public final Temporal c(Temporal temporal) {
        return temporal.b(this.f13008a, j$.time.temporal.a.INSTANT_SECONDS).b(this.f13009b, j$.time.temporal.a.NANO_OF_SECOND);
    }

    @Override // j$.time.temporal.Temporal
    public final long n(Temporal temporal, TemporalUnit temporalUnit) {
        Instant C8 = C(temporal);
        if (temporalUnit instanceof ChronoUnit) {
            int i9 = f.f13090b[((ChronoUnit) temporalUnit).ordinal()];
            int i10 = this.f13009b;
            long j9 = this.f13008a;
            switch (i9) {
                case 1:
                    return Math.addExact(Math.multiplyExact(Math.subtractExact(C8.f13008a, j9), 1000000000L), C8.f13009b - i10);
                case 2:
                    return Math.addExact(Math.multiplyExact(Math.subtractExact(C8.f13008a, j9), 1000000000L), C8.f13009b - i10) / 1000;
                case 3:
                    return Math.subtractExact(C8.toEpochMilli(), toEpochMilli());
                case 4:
                    return f0(C8);
                case 5:
                    return f0(C8) / 60;
                case 6:
                    return f0(C8) / 3600;
                case 7:
                    return f0(C8) / 43200;
                case 8:
                    return f0(C8) / 86400;
                default:
                    throw new j$.time.temporal.s("Unsupported unit: " + temporalUnit);
            }
        }
        return temporalUnit.between(this, C8);
    }

    private long f0(Instant instant) {
        long subtractExact = Math.subtractExact(instant.f13008a, this.f13008a);
        long j9 = instant.f13009b - this.f13009b;
        return (subtractExact <= 0 || j9 >= 0) ? (subtractExact >= 0 || j9 <= 0) ? subtractExact : subtractExact + 1 : subtractExact - 1;
    }

    public OffsetDateTime atOffset(ZoneOffset zoneOffset) {
        return OffsetDateTime.C(this, zoneOffset);
    }

    public long toEpochMilli() {
        long j9 = this.f13008a;
        return (j9 >= 0 || this.f13009b <= 0) ? Math.addExact(Math.multiplyExact(j9, PipesIterator.DEFAULT_QUEUE_SIZE), r5 / 1000000) : Math.addExact(Math.multiplyExact(j9 + 1, PipesIterator.DEFAULT_QUEUE_SIZE), (r5 / 1000000) - PipesIterator.DEFAULT_QUEUE_SIZE);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Instant) {
            Instant instant = (Instant) obj;
            if (this.f13008a == instant.f13008a && this.f13009b == instant.f13009b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j9 = this.f13008a;
        return (this.f13009b * 51) + ((int) (j9 ^ (j9 >>> 32)));
    }

    public String toString() {
        return DateTimeFormatter.f13092f.format(this);
    }

    private Object writeReplace() {
        return new u((byte) 2, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    final void g0(DataOutput dataOutput) {
        dataOutput.writeLong(this.f13008a);
        dataOutput.writeInt(this.f13009b);
    }
}
