package j$.time.chrono;

import com.onesignal.influence.OSInfluenceConstants;
import j$.time.ZoneOffset;
import j$.util.Objects;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class g implements e, j$.time.temporal.m, j$.time.temporal.o, Serializable {
    private static final long serialVersionUID = 4556003607393004514L;

    /* renamed from: a, reason: collision with root package name */
    public final transient b f12147a;

    /* renamed from: b, reason: collision with root package name */
    public final transient j$.time.j f12148b;

    @Override // j$.time.temporal.n
    public final /* synthetic */ Object k(j$.time.format.a aVar) {
        return j$.com.android.tools.r8.a.t(this, aVar);
    }

    @Override // java.lang.Comparable
    /* renamed from: y */
    public final /* synthetic */ int compareTo(e eVar) {
        return j$.com.android.tools.r8.a.j(this, eVar);
    }

    public static g B(m mVar, j$.time.temporal.m mVar2) {
        g gVar = (g) mVar2;
        if (mVar.equals(gVar.f12147a.a())) {
            return gVar;
        }
        throw new ClassCastException("Chronology mismatch, required: " + mVar.getId() + ", actual: " + gVar.f12147a.a().getId());
    }

    public g(b bVar, j$.time.j jVar) {
        Objects.requireNonNull(bVar, "date");
        Objects.requireNonNull(jVar, OSInfluenceConstants.TIME);
        this.f12147a = bVar;
        this.f12148b = jVar;
    }

    public final g F(j$.time.temporal.m mVar, j$.time.j jVar) {
        b bVar = this.f12147a;
        return (bVar == mVar && this.f12148b == jVar) ? this : new g(d.B(bVar.a(), mVar), jVar);
    }

    @Override // j$.time.chrono.e
    public final m a() {
        return this.f12147a.a();
    }

    @Override // j$.time.chrono.e
    public final b f() {
        return this.f12147a;
    }

    public final int hashCode() {
        return this.f12147a.hashCode() ^ this.f12148b.hashCode();
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m r(long j6, j$.time.temporal.b bVar) {
        return B(this.f12147a.a(), j$.time.temporal.r.b(this, j6, bVar));
    }

    public final String toString() {
        return this.f12147a.toString() + "T" + this.f12148b.toString();
    }

    @Override // j$.time.chrono.e
    public final j$.time.j b() {
        return this.f12148b;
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
            if (!((j$.time.temporal.a) qVar).v()) {
                return this.f12147a.j(qVar);
            }
            j$.time.j jVar = this.f12148b;
            jVar.getClass();
            return j$.time.temporal.r.d(jVar, qVar);
        }
        return qVar.i(this);
    }

    @Override // j$.time.temporal.n
    public final int h(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) qVar).v() ? this.f12148b.h(qVar) : this.f12147a.h(qVar);
        }
        return j(qVar).a(v(qVar), qVar);
    }

    @Override // j$.time.temporal.n
    public final long v(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) qVar).v() ? this.f12148b.v(qVar) : this.f12147a.v(qVar);
        }
        return qVar.k(this);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m i(j$.time.g gVar) {
        return F(gVar, this.f12148b);
    }

    @Override // j$.time.temporal.m
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public final g c(long j6, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            if (((j$.time.temporal.a) qVar).v()) {
                return F(this.f12147a, this.f12148b.c(j6, qVar));
            }
            return F(this.f12147a.c(j6, qVar), this.f12148b);
        }
        return B(this.f12147a.a(), qVar.n(this, j6));
    }

    @Override // j$.time.temporal.m
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final g d(long j6, j$.time.temporal.s sVar) {
        if (!(sVar instanceof j$.time.temporal.b)) {
            return B(this.f12147a.a(), sVar.h(this, j6));
        }
        switch (f.f12144a[((j$.time.temporal.b) sVar).ordinal()]) {
            case 1:
                return D(this.f12147a, 0L, 0L, 0L, j6);
            case 2:
                g F = F(this.f12147a.d(j6 / 86400000000L, (j$.time.temporal.s) j$.time.temporal.b.DAYS), this.f12148b);
                return F.D(F.f12147a, 0L, 0L, 0L, (j6 % 86400000000L) * 1000);
            case 3:
                g F2 = F(this.f12147a.d(j6 / 86400000, (j$.time.temporal.s) j$.time.temporal.b.DAYS), this.f12148b);
                return F2.D(F2.f12147a, 0L, 0L, 0L, (j6 % 86400000) * 1000000);
            case 4:
                return D(this.f12147a, 0L, 0L, j6, 0L);
            case 5:
                return D(this.f12147a, 0L, j6, 0L, 0L);
            case 6:
                return D(this.f12147a, j6, 0L, 0L, 0L);
            case 7:
                g F3 = F(this.f12147a.d(j6 / 256, (j$.time.temporal.s) j$.time.temporal.b.DAYS), this.f12148b);
                return F3.D(F3.f12147a, (j6 % 256) * 12, 0L, 0L, 0L);
            default:
                return F(this.f12147a.d(j6, sVar), this.f12148b);
        }
    }

    public final g D(b bVar, long j6, long j7, long j8, long j9) {
        if ((j6 | j7 | j8 | j9) == 0) {
            return F(bVar, this.f12148b);
        }
        long j10 = j6 / 24;
        long j11 = ((j6 % 24) * 3600000000000L) + ((j7 % 1440) * 60000000000L) + ((j8 % 86400) * 1000000000) + (j9 % 86400000000000L);
        long M = this.f12148b.M();
        long j12 = j11 + M;
        long E = j$.com.android.tools.r8.a.E(j12, 86400000000000L) + j10 + (j7 / 1440) + (j8 / 86400) + (j9 / 86400000000000L);
        long D = j$.com.android.tools.r8.a.D(j12, 86400000000000L);
        return F(bVar.d(E, (j$.time.temporal.s) j$.time.temporal.b.DAYS), D == M ? this.f12148b : j$.time.j.F(D));
    }

    @Override // j$.time.chrono.e
    public final j l(ZoneOffset zoneOffset) {
        return l.B(zoneOffset, null, this);
    }

    @Override // j$.time.temporal.o
    public final j$.time.temporal.m n(j$.time.temporal.m mVar) {
        return mVar.c(f().w(), j$.time.temporal.a.EPOCH_DAY).c(b().M(), j$.time.temporal.a.NANO_OF_DAY);
    }

    private Object writeReplace() {
        return new f0((byte) 2, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && j$.com.android.tools.r8.a.j(this, (e) obj) == 0;
    }
}
