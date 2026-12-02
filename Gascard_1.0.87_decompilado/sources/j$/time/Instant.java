package j$.time;

import j$.time.format.DateTimeFormatter;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class Instant implements j$.time.temporal.m, j$.time.temporal.n, Comparable<Instant>, Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final Instant f10497c = new Instant(0, 0);
    private static final long serialVersionUID = -665713676816604388L;

    /* renamed from: a, reason: collision with root package name */
    public final long f10498a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10499b;

    public static Instant now() {
        a.f10517b.getClass();
        return ofEpochMilli(System.currentTimeMillis());
    }

    @Override // java.lang.Comparable
    public final int compareTo(Instant instant) {
        Instant instant2 = instant;
        int b6 = j$.com.android.tools.r8.a.b(this.f10498a, instant2.f10498a);
        return b6 != 0 ? b6 : this.f10499b - instant2.f10499b;
    }

    static {
        A(-31557014167219200L, 0L);
        A(31556889864403199L, 999999999L);
    }

    public static Instant A(long j, long j6) {
        return s(j$.com.android.tools.r8.a.a(j, j$.com.android.tools.r8.a.k(j6, 1000000000L)), (int) j$.com.android.tools.r8.a.l(j6, 1000000000L));
    }

    public static Instant ofEpochMilli(long j) {
        long j6 = 1000;
        return s(Math.floorDiv(j, j6), ((int) Math.floorMod(j, j6)) * 1000000);
    }

    public static Instant s(long j, int i6) {
        if ((i6 | j) == 0) {
            return f10497c;
        }
        if (j < -31557014167219200L || j > 31556889864403199L) {
            throw new RuntimeException("Instant exceeds minimum or maximum instant");
        }
        return new Instant(j, i6);
    }

    public Instant(long j, int i6) {
        this.f10498a = j;
        this.f10499b = i6;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean h(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? qVar == j$.time.temporal.a.INSTANT_SECONDS || qVar == j$.time.temporal.a.NANO_OF_SECOND || qVar == j$.time.temporal.a.MICRO_OF_SECOND || qVar == j$.time.temporal.a.MILLI_OF_SECOND : qVar != null && qVar.s(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int g(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            int i6 = e.f10580a[((j$.time.temporal.a) qVar).ordinal()];
            if (i6 == 1) {
                return this.f10499b;
            }
            if (i6 == 2) {
                return this.f10499b / 1000;
            }
            if (i6 == 3) {
                return this.f10499b / 1000000;
            }
            if (i6 == 4) {
                j$.time.temporal.a aVar = j$.time.temporal.a.INSTANT_SECONDS;
                aVar.f10691b.a(this.f10498a, aVar);
            }
            throw new RuntimeException(c.a("Unsupported field: ", qVar));
        }
        return super.l(qVar).a(qVar.P(this), qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long i(j$.time.temporal.q qVar) {
        int i6;
        if (qVar instanceof j$.time.temporal.a) {
            int i7 = e.f10580a[((j$.time.temporal.a) qVar).ordinal()];
            if (i7 == 1) {
                i6 = this.f10499b;
            } else if (i7 == 2) {
                i6 = this.f10499b / 1000;
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        return this.f10498a;
                    }
                    throw new RuntimeException(c.a("Unsupported field: ", qVar));
                }
                i6 = this.f10499b / 1000000;
            }
            return i6;
        }
        return qVar.P(this);
    }

    public long getEpochSecond() {
        return this.f10498a;
    }

    public int getNano() {
        return this.f10499b;
    }

    @Override // j$.time.temporal.m
    /* renamed from: k */
    public final j$.time.temporal.m m(g gVar) {
        return (Instant) gVar.e(this);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m c(long j, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            aVar.X(j);
            int i6 = e.f10580a[aVar.ordinal()];
            if (i6 != 1) {
                if (i6 == 2) {
                    int i7 = ((int) j) * 1000;
                    if (i7 != this.f10499b) {
                        return s(this.f10498a, i7);
                    }
                } else if (i6 == 3) {
                    int i8 = ((int) j) * 1000000;
                    if (i8 != this.f10499b) {
                        return s(this.f10498a, i8);
                    }
                } else {
                    if (i6 != 4) {
                        throw new RuntimeException(c.a("Unsupported field: ", qVar));
                    }
                    if (j != this.f10498a) {
                        return s(j, this.f10499b);
                    }
                }
            } else if (j != this.f10499b) {
                return s(this.f10498a, (int) j);
            }
            return this;
        }
        return (Instant) qVar.V(this, j);
    }

    @Override // j$.time.temporal.m
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public final Instant d(long j, j$.time.temporal.s sVar) {
        if (!(sVar instanceof j$.time.temporal.b)) {
            return (Instant) sVar.s(this, j);
        }
        switch (e.f10581b[((j$.time.temporal.b) sVar).ordinal()]) {
            case 1:
                return F(0L, j);
            case 2:
                return F(j / 1000000, (j % 1000000) * 1000);
            case 3:
                return F(j / 1000, (j % 1000) * 1000000);
            case 4:
                return F(j, 0L);
            case 5:
                return F(Math.multiplyExact(j, 60), 0L);
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return F(Math.multiplyExact(j, 3600), 0L);
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                return F(Math.multiplyExact(j, 43200), 0L);
            case 8:
                return F(Math.multiplyExact(j, 86400), 0L);
            default:
                throw new RuntimeException("Unsupported unit: " + sVar);
        }
    }

    public final Instant F(long j, long j6) {
        if ((j | j6) == 0) {
            return this;
        }
        return A(j$.com.android.tools.r8.a.a(j$.com.android.tools.r8.a.a(this.f10498a, j), j6 / 1000000000), this.f10499b + (j6 % 1000000000));
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m a(long j, j$.time.temporal.s sVar) {
        return j == Long.MIN_VALUE ? d(Long.MAX_VALUE, sVar).d(1L, sVar) : d(-j, sVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object b(h hVar) {
        if (hVar == j$.time.temporal.r.f10711c) {
            return j$.time.temporal.b.NANOS;
        }
        if (hVar == j$.time.temporal.r.f10710b || hVar == j$.time.temporal.r.f10709a || hVar == j$.time.temporal.r.f10713e || hVar == j$.time.temporal.r.f10712d || hVar == j$.time.temporal.r.f10714f || hVar == j$.time.temporal.r.f10715g) {
            return null;
        }
        return hVar.k(this);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.m e(j$.time.temporal.m mVar) {
        return mVar.c(this.f10498a, j$.time.temporal.a.INSTANT_SECONDS).c(this.f10499b, j$.time.temporal.a.NANO_OF_SECOND);
    }

    public OffsetDateTime atOffset(ZoneOffset zoneOffset) {
        return OffsetDateTime.s(this, zoneOffset);
    }

    public long toEpochMilli() {
        long j = this.f10498a;
        if (j < 0 && this.f10499b > 0) {
            return j$.com.android.tools.r8.a.a(Math.multiplyExact(j + 1, 1000), (this.f10499b / 1000000) - 1000);
        }
        return j$.com.android.tools.r8.a.a(Math.multiplyExact(j, 1000), this.f10499b / 1000000);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Instant) {
            Instant instant = (Instant) obj;
            if (this.f10498a == instant.f10498a && this.f10499b == instant.f10499b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f10498a;
        return (this.f10499b * 51) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        return DateTimeFormatter.ISO_INSTANT.format(this);
    }

    private Object writeReplace() {
        return new s((byte) 2, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
