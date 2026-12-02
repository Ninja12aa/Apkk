package j$.time.chrono;

import j$.time.ZoneId;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* renamed from: j$.time.chrono.g, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1199g implements InterfaceC1197e, j$.time.temporal.m, j$.time.temporal.n, Serializable {
    private static final long serialVersionUID = 4556003607393004514L;

    /* renamed from: a, reason: collision with root package name */
    public final transient InterfaceC1194b f10534a;

    /* renamed from: b, reason: collision with root package name */
    public final transient j$.time.k f10535b;

    public static C1199g s(l lVar, j$.time.temporal.m mVar) {
        C1199g c1199g = (C1199g) mVar;
        if (lVar.equals(c1199g.f())) {
            return c1199g;
        }
        throw new ClassCastException("Chronology mismatch, required: " + lVar.q() + ", actual: " + c1199g.f().q());
    }

    public C1199g(InterfaceC1194b interfaceC1194b, j$.time.k kVar) {
        Objects.requireNonNull(kVar, "time");
        this.f10534a = interfaceC1194b;
        this.f10535b = kVar;
    }

    public final C1199g P(j$.time.temporal.m mVar, j$.time.k kVar) {
        InterfaceC1194b interfaceC1194b = this.f10534a;
        return (interfaceC1194b == mVar && this.f10535b == kVar) ? this : new C1199g(AbstractC1196d.s(interfaceC1194b.f(), mVar), kVar);
    }

    public final int hashCode() {
        return this.f10534a.hashCode() ^ this.f10535b.hashCode();
    }

    @Override // j$.time.chrono.InterfaceC1197e
    public final InterfaceC1194b n() {
        return this.f10534a;
    }

    public final String toString() {
        return this.f10534a.toString() + "T" + this.f10535b.toString();
    }

    @Override // j$.time.chrono.InterfaceC1197e
    public final j$.time.k j() {
        return this.f10535b;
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
            return (((j$.time.temporal.a) qVar).Y() ? this.f10535b : this.f10534a).l(qVar);
        }
        return qVar.A(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int g(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) qVar).Y() ? this.f10535b.g(qVar) : this.f10534a.g(qVar);
        }
        return l(qVar).a(i(qVar), qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long i(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) qVar).Y() ? this.f10535b.i(qVar) : this.f10534a.i(qVar);
        }
        return qVar.P(this);
    }

    @Override // j$.time.temporal.m
    /* renamed from: k */
    public final j$.time.temporal.m m(j$.time.g gVar) {
        return P(gVar, this.f10535b);
    }

    @Override // j$.time.temporal.m
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public final C1199g c(long j, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            if (((j$.time.temporal.a) qVar).Y()) {
                return P(this.f10534a, this.f10535b.c(j, qVar));
            }
            return P(this.f10534a.c(j, qVar), this.f10535b);
        }
        return s(this.f10534a.f(), qVar.V(this, j));
    }

    @Override // j$.time.temporal.m
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public final C1199g d(long j, j$.time.temporal.s sVar) {
        if (!(sVar instanceof j$.time.temporal.b)) {
            return s(this.f10534a.f(), sVar.s(this, j));
        }
        switch (AbstractC1198f.f10533a[((j$.time.temporal.b) sVar).ordinal()]) {
            case 1:
                return F(this.f10534a, 0L, 0L, 0L, j);
            case 2:
                C1199g P6 = P(this.f10534a.d(j / 86400000000L, (j$.time.temporal.s) j$.time.temporal.b.DAYS), this.f10535b);
                return P6.F(P6.f10534a, 0L, 0L, 0L, (j % 86400000000L) * 1000);
            case 3:
                C1199g P7 = P(this.f10534a.d(j / 86400000, (j$.time.temporal.s) j$.time.temporal.b.DAYS), this.f10535b);
                return P7.F(P7.f10534a, 0L, 0L, 0L, (j % 86400000) * 1000000);
            case 4:
                return F(this.f10534a, 0L, 0L, j, 0L);
            case 5:
                return F(this.f10534a, 0L, j, 0L, 0L);
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return F(this.f10534a, j, 0L, 0L, 0L);
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                C1199g P8 = P(this.f10534a.d(j / 256, (j$.time.temporal.s) j$.time.temporal.b.DAYS), this.f10535b);
                return P8.F(P8.f10534a, (j % 256) * 12, 0L, 0L, 0L);
            default:
                return P(this.f10534a.d(j, sVar), this.f10535b);
        }
    }

    public final C1199g F(InterfaceC1194b interfaceC1194b, long j, long j6, long j7, long j8) {
        if ((j | j6 | j7 | j8) == 0) {
            return P(interfaceC1194b, this.f10535b);
        }
        long j9 = j / 24;
        long j10 = ((j % 24) * 3600000000000L) + ((j6 % 1440) * 60000000000L) + ((j7 % 86400) * 1000000000) + (j8 % 86400000000000L);
        long d02 = this.f10535b.d0();
        long j11 = j10 + d02;
        long k6 = j$.com.android.tools.r8.a.k(j11, 86400000000000L) + j9 + (j6 / 1440) + (j7 / 86400) + (j8 / 86400000000000L);
        long l4 = j$.com.android.tools.r8.a.l(j11, 86400000000000L);
        return P(interfaceC1194b.d(k6, (j$.time.temporal.s) j$.time.temporal.b.DAYS), l4 == d02 ? this.f10535b : j$.time.k.V(l4));
    }

    @Override // j$.time.chrono.InterfaceC1197e
    public final ChronoZonedDateTime E(ZoneId zoneId) {
        return k.A(zoneId, null, this);
    }

    private Object writeReplace() {
        return new E((byte) 2, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof InterfaceC1197e) && compareTo((InterfaceC1197e) obj) == 0;
    }
}
