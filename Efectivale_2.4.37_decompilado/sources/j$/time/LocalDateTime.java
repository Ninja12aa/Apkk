package j$.time;

import com.onesignal.influence.OSInfluenceConstants;
import j$.time.format.DateTimeFormatter;
import j$.util.Objects;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class LocalDateTime implements j$.time.temporal.m, j$.time.temporal.o, j$.time.chrono.e, Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final LocalDateTime f12120c = E(g.f12251d, j.f12259e);

    /* renamed from: d, reason: collision with root package name */
    public static final LocalDateTime f12121d = E(g.f12252e, j.f12260f);
    private static final long serialVersionUID = 6207766400415563566L;

    /* renamed from: a, reason: collision with root package name */
    public final g f12122a;

    /* renamed from: b, reason: collision with root package name */
    public final j f12123b;

    @Override // j$.time.chrono.e
    public final j$.time.chrono.m a() {
        return ((g) f()).a();
    }

    @Override // j$.time.chrono.e
    public final j$.time.chrono.j l(ZoneOffset zoneOffset) {
        return y.B(this, zoneOffset, null);
    }

    public static LocalDateTime E(g gVar, j jVar) {
        Objects.requireNonNull(gVar, "date");
        Objects.requireNonNull(jVar, OSInfluenceConstants.TIME);
        return new LocalDateTime(gVar, jVar);
    }

    @Override // j$.time.temporal.o
    public final j$.time.temporal.m n(j$.time.temporal.m mVar) {
        return mVar.c(((g) f()).w(), j$.time.temporal.a.EPOCH_DAY).c(b().M(), j$.time.temporal.a.NANO_OF_DAY);
    }

    public static LocalDateTime F(long j6, int i6, ZoneOffset zoneOffset) {
        Objects.requireNonNull(zoneOffset, "offset");
        long j7 = i6;
        j$.time.temporal.a.NANO_OF_SECOND.r(j7);
        return new LocalDateTime(g.K(j$.com.android.tools.r8.a.E(j6 + zoneOffset.f12132b, 86400)), j.F((((int) j$.com.android.tools.r8.a.D(r5, r7)) * 1000000000) + j7));
    }

    public static LocalDateTime C(j$.time.temporal.n nVar) {
        if (nVar instanceof LocalDateTime) {
            return (LocalDateTime) nVar;
        }
        if (!(nVar instanceof y)) {
            if (nVar instanceof OffsetDateTime) {
                return ((OffsetDateTime) nVar).toLocalDateTime();
            }
            try {
                return new LocalDateTime(g.D(nVar), j.D(nVar));
            } catch (a e6) {
                throw new RuntimeException("Unable to obtain LocalDateTime from TemporalAccessor: " + nVar + " of type " + nVar.getClass().getName(), e6);
            }
        }
        return ((y) nVar).f12328a;
    }

    public LocalDateTime(g gVar, j jVar) {
        this.f12122a = gVar;
        this.f12123b = jVar;
    }

    public final LocalDateTime K(g gVar, j jVar) {
        return (this.f12122a == gVar && this.f12123b == jVar) ? this : new LocalDateTime(gVar, jVar);
    }

    @Override // j$.time.temporal.n
    public final boolean e(j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar != null && qVar.h(this);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        return aVar.isDateBased() || aVar.v();
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.u j(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            if (((j$.time.temporal.a) qVar).v()) {
                j jVar = this.f12123b;
                jVar.getClass();
                return j$.time.temporal.r.d(jVar, qVar);
            }
            return this.f12122a.j(qVar);
        }
        return qVar.i(this);
    }

    @Override // j$.time.temporal.n
    public final int h(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) qVar).v() ? this.f12123b.h(qVar) : this.f12122a.h(qVar);
        }
        return j$.time.temporal.r.a(this, qVar);
    }

    @Override // j$.time.temporal.n
    public final long v(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) qVar).v() ? this.f12123b.v(qVar) : this.f12122a.v(qVar);
        }
        return qVar.k(this);
    }

    @Override // j$.time.chrono.e
    public final j$.time.chrono.b f() {
        return this.f12122a;
    }

    @Override // j$.time.chrono.e
    public final j b() {
        return this.f12123b;
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m i(g gVar) {
        return K(gVar, this.f12123b);
    }

    @Override // j$.time.temporal.m
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public final LocalDateTime c(long j6, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            if (((j$.time.temporal.a) qVar).v()) {
                return K(this.f12122a, this.f12123b.c(j6, qVar));
            }
            return K(this.f12122a.c(j6, qVar), this.f12123b);
        }
        return (LocalDateTime) qVar.n(this, j6);
    }

    @Override // j$.time.temporal.m
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public final LocalDateTime d(long j6, j$.time.temporal.s sVar) {
        if (!(sVar instanceof j$.time.temporal.b)) {
            return (LocalDateTime) sVar.h(this, j6);
        }
        switch (h.f12256a[((j$.time.temporal.b) sVar).ordinal()]) {
            case 1:
                return I(this.f12122a, 0L, 0L, 0L, j6);
            case 2:
                LocalDateTime K = K(this.f12122a.M(j6 / 86400000000L), this.f12123b);
                return K.I(K.f12122a, 0L, 0L, 0L, (j6 % 86400000000L) * 1000);
            case 3:
                LocalDateTime K2 = K(this.f12122a.M(j6 / 86400000), this.f12123b);
                return K2.I(K2.f12122a, 0L, 0L, 0L, (j6 % 86400000) * 1000000);
            case 4:
                return H(j6);
            case 5:
                return I(this.f12122a, 0L, j6, 0L, 0L);
            case 6:
                return I(this.f12122a, j6, 0L, 0L, 0L);
            case 7:
                LocalDateTime K3 = K(this.f12122a.M(j6 / 256), this.f12123b);
                return K3.I(K3.f12122a, (j6 % 256) * 12, 0L, 0L, 0L);
            default:
                return K(this.f12122a.d(j6, sVar), this.f12123b);
        }
    }

    public final LocalDateTime H(long j6) {
        return I(this.f12122a, 0L, 0L, j6, 0L);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m r(long j6, j$.time.temporal.b bVar) {
        return j6 == Long.MIN_VALUE ? d(Long.MAX_VALUE, bVar).d(1L, bVar) : d(-j6, bVar);
    }

    public final LocalDateTime I(g gVar, long j6, long j7, long j8, long j9) {
        if ((j6 | j7 | j8 | j9) == 0) {
            return K(gVar, this.f12123b);
        }
        long j10 = 1;
        long M = this.f12123b.M();
        long j11 = ((((j6 % 24) * 3600000000000L) + ((j7 % 1440) * 60000000000L) + ((j8 % 86400) * 1000000000) + (j9 % 86400000000000L)) * j10) + M;
        long E = j$.com.android.tools.r8.a.E(j11, 86400000000000L) + (((j6 / 24) + (j7 / 1440) + (j8 / 86400) + (j9 / 86400000000000L)) * j10);
        long D = j$.com.android.tools.r8.a.D(j11, 86400000000000L);
        return K(gVar.M(E), D == M ? this.f12123b : j.F(D));
    }

    @Override // j$.time.temporal.n
    public final Object k(j$.time.format.a aVar) {
        if (aVar == j$.time.temporal.r.f12313f) {
            return this.f12122a;
        }
        return j$.com.android.tools.r8.a.t(this, aVar);
    }

    public String format(DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return dateTimeFormatter.a(this);
    }

    @Override // java.lang.Comparable
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final int compareTo(j$.time.chrono.e eVar) {
        if (eVar instanceof LocalDateTime) {
            return B((LocalDateTime) eVar);
        }
        return j$.com.android.tools.r8.a.j(this, eVar);
    }

    public final int B(LocalDateTime localDateTime) {
        int B = this.f12122a.B(localDateTime.f12122a);
        return B == 0 ? this.f12123b.compareTo(localDateTime.f12123b) : B;
    }

    public final boolean D(j$.time.chrono.e eVar) {
        if (eVar instanceof LocalDateTime) {
            return B((LocalDateTime) eVar) < 0;
        }
        long w6 = this.f12122a.w();
        long w7 = eVar.f().w();
        if (w6 >= w7) {
            return w6 == w7 && this.f12123b.M() < eVar.b().M();
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalDateTime) {
            LocalDateTime localDateTime = (LocalDateTime) obj;
            if (this.f12122a.equals(localDateTime.f12122a) && this.f12123b.equals(localDateTime.f12123b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f12122a.hashCode() ^ this.f12123b.hashCode();
    }

    public final String toString() {
        return this.f12122a.toString() + "T" + this.f12123b.toString();
    }

    private Object writeReplace() {
        return new r((byte) 5, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
