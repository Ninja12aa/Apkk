package j$.time;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class q implements j$.time.temporal.m, j$.time.temporal.n, Comparable, Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f10678c = 0;
    private static final long serialVersionUID = 7264499704384272492L;

    /* renamed from: a, reason: collision with root package name */
    public final k f10679a;

    /* renamed from: b, reason: collision with root package name */
    public final ZoneOffset f10680b;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        q qVar = (q) obj;
        if (this.f10680b.equals(qVar.f10680b)) {
            return this.f10679a.compareTo(qVar.f10679a);
        }
        int b6 = j$.com.android.tools.r8.a.b(this.f10679a.d0() - (this.f10680b.f10512b * 1000000000), qVar.f10679a.d0() - (qVar.f10680b.f10512b * 1000000000));
        return b6 == 0 ? this.f10679a.compareTo(qVar.f10679a) : b6;
    }

    static {
        k kVar = k.f10662e;
        ZoneOffset zoneOffset = ZoneOffset.f10511g;
        kVar.getClass();
        new q(kVar, zoneOffset);
        k kVar2 = k.f10663f;
        ZoneOffset zoneOffset2 = ZoneOffset.f10510f;
        kVar2.getClass();
        new q(kVar2, zoneOffset2);
    }

    public q(k kVar, ZoneOffset zoneOffset) {
        Objects.requireNonNull(kVar, "time");
        this.f10679a = kVar;
        Objects.requireNonNull(zoneOffset, "offset");
        this.f10680b = zoneOffset;
    }

    public final q A(k kVar, ZoneOffset zoneOffset) {
        return (this.f10679a == kVar && this.f10680b.equals(zoneOffset)) ? this : new q(kVar, zoneOffset);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean h(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? ((j$.time.temporal.a) qVar).Y() || qVar == j$.time.temporal.a.OFFSET_SECONDS : qVar != null && qVar.s(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.u l(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            if (qVar != j$.time.temporal.a.OFFSET_SECONDS) {
                return this.f10679a.l(qVar);
            }
            return ((j$.time.temporal.a) qVar).f10691b;
        }
        return qVar.A(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long i(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            if (qVar == j$.time.temporal.a.OFFSET_SECONDS) {
                return this.f10680b.f10512b;
            }
            return this.f10679a.i(qVar);
        }
        return qVar.P(this);
    }

    @Override // j$.time.temporal.m
    /* renamed from: k */
    public final j$.time.temporal.m m(g gVar) {
        return (q) gVar.e(this);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m c(long j, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            if (qVar == j$.time.temporal.a.OFFSET_SECONDS) {
                j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
                return A(this.f10679a, ZoneOffset.Y(aVar.f10691b.a(j, aVar)));
            }
            return A(this.f10679a.c(j, qVar), this.f10680b);
        }
        return (q) qVar.V(this, j);
    }

    @Override // j$.time.temporal.m
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public final q d(long j, j$.time.temporal.s sVar) {
        if (sVar instanceof j$.time.temporal.b) {
            return A(this.f10679a.d(j, sVar), this.f10680b);
        }
        return (q) sVar.s(this, j);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m a(long j, j$.time.temporal.s sVar) {
        return j == Long.MIN_VALUE ? d(Long.MAX_VALUE, sVar).d(1L, sVar) : d(-j, sVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object b(h hVar) {
        if (hVar == j$.time.temporal.r.f10712d || hVar == j$.time.temporal.r.f10713e) {
            return this.f10680b;
        }
        if (((hVar == j$.time.temporal.r.f10709a) || (hVar == j$.time.temporal.r.f10710b)) || hVar == j$.time.temporal.r.f10714f) {
            return null;
        }
        if (hVar == j$.time.temporal.r.f10715g) {
            return this.f10679a;
        }
        if (hVar == j$.time.temporal.r.f10711c) {
            return j$.time.temporal.b.NANOS;
        }
        return hVar.k(this);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.m e(j$.time.temporal.m mVar) {
        return mVar.c(this.f10679a.d0(), j$.time.temporal.a.NANO_OF_DAY).c(this.f10680b.f10512b, j$.time.temporal.a.OFFSET_SECONDS);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q) {
            q qVar = (q) obj;
            if (this.f10679a.equals(qVar.f10679a) && this.f10680b.equals(qVar.f10680b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f10679a.hashCode() ^ this.f10680b.f10512b;
    }

    public final String toString() {
        return this.f10679a.toString() + this.f10680b.f10513c;
    }

    private Object writeReplace() {
        return new s((byte) 9, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
