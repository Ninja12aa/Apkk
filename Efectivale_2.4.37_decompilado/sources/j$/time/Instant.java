package j$.time;

import j$.time.format.DateTimeFormatter;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class Instant implements j$.time.temporal.m, j$.time.temporal.o, Comparable<Instant>, Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final Instant f12117c = new Instant(0, 0);
    private static final long serialVersionUID = -665713676816604388L;

    /* renamed from: a, reason: collision with root package name */
    public final long f12118a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12119b;

    @Override // java.lang.Comparable
    public final int compareTo(Instant instant) {
        Instant instant2 = instant;
        int compare = Long.compare(this.f12118a, instant2.f12118a);
        return compare != 0 ? compare : this.f12119b - instant2.f12119b;
    }

    static {
        C(-31557014167219200L, 0L);
        C(31556889864403199L, 999999999L);
    }

    public static Instant C(long j6, long j7) {
        return B(j$.com.android.tools.r8.a.A(j6, j$.com.android.tools.r8.a.E(j7, 1000000000L)), (int) j$.com.android.tools.r8.a.D(j7, 1000000000L));
    }

    public static Instant B(long j6, int i6) {
        if ((i6 | j6) == 0) {
            return f12117c;
        }
        if (j6 < -31557014167219200L || j6 > 31556889864403199L) {
            throw new RuntimeException("Instant exceeds minimum or maximum instant");
        }
        return new Instant(j6, i6);
    }

    public Instant(long j6, int i6) {
        this.f12118a = j6;
        this.f12119b = i6;
    }

    @Override // j$.time.temporal.n
    public final boolean e(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? qVar == j$.time.temporal.a.INSTANT_SECONDS || qVar == j$.time.temporal.a.NANO_OF_SECOND || qVar == j$.time.temporal.a.MICRO_OF_SECOND || qVar == j$.time.temporal.a.MILLI_OF_SECOND : qVar != null && qVar.h(this);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.u j(j$.time.temporal.q qVar) {
        return j$.time.temporal.r.d(this, qVar);
    }

    @Override // j$.time.temporal.n
    public final int h(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            int i6 = e.f12198a[((j$.time.temporal.a) qVar).ordinal()];
            if (i6 == 1) {
                return this.f12119b;
            }
            if (i6 == 2) {
                return this.f12119b / 1000;
            }
            if (i6 == 3) {
                return this.f12119b / 1000000;
            }
            if (i6 == 4) {
                j$.time.temporal.a aVar = j$.time.temporal.a.INSTANT_SECONDS;
                aVar.f12290b.a(this.f12118a, aVar);
            }
            throw new RuntimeException(b.a("Unsupported field: ", qVar));
        }
        return j$.time.temporal.r.d(this, qVar).a(qVar.k(this), qVar);
    }

    @Override // j$.time.temporal.n
    public final long v(j$.time.temporal.q qVar) {
        int i6;
        if (qVar instanceof j$.time.temporal.a) {
            int i7 = e.f12198a[((j$.time.temporal.a) qVar).ordinal()];
            if (i7 == 1) {
                i6 = this.f12119b;
            } else if (i7 == 2) {
                i6 = this.f12119b / 1000;
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        return this.f12118a;
                    }
                    throw new RuntimeException(b.a("Unsupported field: ", qVar));
                }
                i6 = this.f12119b / 1000000;
            }
            return i6;
        }
        return qVar.k(this);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m c(long j6, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            aVar.r(j6);
            int i6 = e.f12198a[aVar.ordinal()];
            if (i6 != 1) {
                if (i6 == 2) {
                    int i7 = ((int) j6) * 1000;
                    if (i7 != this.f12119b) {
                        return B(this.f12118a, i7);
                    }
                } else if (i6 == 3) {
                    int i8 = ((int) j6) * 1000000;
                    if (i8 != this.f12119b) {
                        return B(this.f12118a, i8);
                    }
                } else {
                    if (i6 != 4) {
                        throw new RuntimeException(b.a("Unsupported field: ", qVar));
                    }
                    if (j6 != this.f12118a) {
                        return B(j6, this.f12119b);
                    }
                }
            } else if (j6 != this.f12119b) {
                return B(this.f12118a, (int) j6);
            }
            return this;
        }
        return (Instant) qVar.n(this, j6);
    }

    @Override // j$.time.temporal.m
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public final Instant d(long j6, j$.time.temporal.s sVar) {
        if (!(sVar instanceof j$.time.temporal.b)) {
            return (Instant) sVar.h(this, j6);
        }
        switch (e.f12199b[((j$.time.temporal.b) sVar).ordinal()]) {
            case 1:
                return D(0L, j6);
            case 2:
                return D(j6 / 1000000, (j6 % 1000000) * 1000);
            case 3:
                return D(j6 / 1000, (j6 % 1000) * 1000000);
            case 4:
                return D(j6, 0L);
            case 5:
                return D(j$.com.android.tools.r8.a.z(j6, 60), 0L);
            case 6:
                return D(j$.com.android.tools.r8.a.z(j6, 3600), 0L);
            case 7:
                return D(j$.com.android.tools.r8.a.z(j6, 43200), 0L);
            case 8:
                return D(j$.com.android.tools.r8.a.z(j6, 86400), 0L);
            default:
                throw new RuntimeException("Unsupported unit: " + sVar);
        }
    }

    public final Instant D(long j6, long j7) {
        if ((j6 | j7) == 0) {
            return this;
        }
        return C(j$.com.android.tools.r8.a.A(j$.com.android.tools.r8.a.A(this.f12118a, j6), j7 / 1000000000), this.f12119b + (j7 % 1000000000));
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m r(long j6, j$.time.temporal.b bVar) {
        return j6 == Long.MIN_VALUE ? d(Long.MAX_VALUE, bVar).d(1L, bVar) : d(-j6, bVar);
    }

    @Override // j$.time.temporal.n
    public final Object k(j$.time.format.a aVar) {
        if (aVar == j$.time.temporal.r.f12310c) {
            return j$.time.temporal.b.NANOS;
        }
        if (aVar == j$.time.temporal.r.f12309b || aVar == j$.time.temporal.r.f12308a || aVar == j$.time.temporal.r.f12312e || aVar == j$.time.temporal.r.f12311d || aVar == j$.time.temporal.r.f12313f || aVar == j$.time.temporal.r.f12314g) {
            return null;
        }
        return aVar.a(this);
    }

    @Override // j$.time.temporal.o
    public final j$.time.temporal.m n(j$.time.temporal.m mVar) {
        return mVar.c(this.f12118a, j$.time.temporal.a.INSTANT_SECONDS).c(this.f12119b, j$.time.temporal.a.NANO_OF_SECOND);
    }

    public OffsetDateTime atOffset(ZoneOffset zoneOffset) {
        return OffsetDateTime.B(this, zoneOffset);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Instant) {
            Instant instant = (Instant) obj;
            if (this.f12118a == instant.f12118a && this.f12119b == instant.f12119b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j6 = this.f12118a;
        return (this.f12119b * 51) + ((int) (j6 ^ (j6 >>> 32)));
    }

    public final String toString() {
        return DateTimeFormatter.f12202e.a(this);
    }

    private Object writeReplace() {
        return new r((byte) 2, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m i(g gVar) {
        return (Instant) j$.com.android.tools.r8.a.a(gVar, this);
    }
}
