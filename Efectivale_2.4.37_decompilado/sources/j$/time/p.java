package j$.time;

import com.onesignal.influence.OSInfluenceConstants;
import j$.util.Objects;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class p implements j$.time.temporal.m, j$.time.temporal.o, Comparable, Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f12275c = 0;
    private static final long serialVersionUID = 7264499704384272492L;

    /* renamed from: a, reason: collision with root package name */
    public final j f12276a;

    /* renamed from: b, reason: collision with root package name */
    public final ZoneOffset f12277b;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        p pVar = (p) obj;
        if (this.f12277b.equals(pVar.f12277b)) {
            return this.f12276a.compareTo(pVar.f12276a);
        }
        int compare = Long.compare(this.f12276a.M() - (this.f12277b.f12132b * 1000000000), pVar.f12276a.M() - (pVar.f12277b.f12132b * 1000000000));
        return compare == 0 ? this.f12276a.compareTo(pVar.f12276a) : compare;
    }

    static {
        j jVar = j.f12259e;
        ZoneOffset zoneOffset = ZoneOffset.f12131g;
        jVar.getClass();
        new p(jVar, zoneOffset);
        j jVar2 = j.f12260f;
        ZoneOffset zoneOffset2 = ZoneOffset.f12130f;
        jVar2.getClass();
        new p(jVar2, zoneOffset2);
    }

    public p(j jVar, ZoneOffset zoneOffset) {
        this.f12276a = (j) Objects.requireNonNull(jVar, OSInfluenceConstants.TIME);
        this.f12277b = (ZoneOffset) Objects.requireNonNull(zoneOffset, "offset");
    }

    public final p C(j jVar, ZoneOffset zoneOffset) {
        return (this.f12276a == jVar && this.f12277b.equals(zoneOffset)) ? this : new p(jVar, zoneOffset);
    }

    @Override // j$.time.temporal.n
    public final boolean e(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? ((j$.time.temporal.a) qVar).v() || qVar == j$.time.temporal.a.OFFSET_SECONDS : qVar != null && qVar.h(this);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.u j(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            if (qVar != j$.time.temporal.a.OFFSET_SECONDS) {
                j jVar = this.f12276a;
                jVar.getClass();
                return j$.time.temporal.r.d(jVar, qVar);
            }
            return ((j$.time.temporal.a) qVar).f12290b;
        }
        return qVar.i(this);
    }

    @Override // j$.time.temporal.n
    public final int h(j$.time.temporal.q qVar) {
        return j$.time.temporal.r.a(this, qVar);
    }

    @Override // j$.time.temporal.n
    public final long v(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            if (qVar == j$.time.temporal.a.OFFSET_SECONDS) {
                return this.f12277b.f12132b;
            }
            return this.f12276a.v(qVar);
        }
        return qVar.k(this);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m c(long j6, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            if (qVar == j$.time.temporal.a.OFFSET_SECONDS) {
                j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
                return C(this.f12276a, ZoneOffset.I(aVar.f12290b.a(j6, aVar)));
            }
            return C(this.f12276a.c(j6, qVar), this.f12277b);
        }
        return (p) qVar.n(this, j6);
    }

    @Override // j$.time.temporal.m
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public final p d(long j6, j$.time.temporal.s sVar) {
        if (sVar instanceof j$.time.temporal.b) {
            return C(this.f12276a.d(j6, sVar), this.f12277b);
        }
        return (p) sVar.h(this, j6);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m r(long j6, j$.time.temporal.b bVar) {
        return j6 == Long.MIN_VALUE ? d(Long.MAX_VALUE, bVar).d(1L, bVar) : d(-j6, bVar);
    }

    @Override // j$.time.temporal.n
    public final Object k(j$.time.format.a aVar) {
        if (aVar == j$.time.temporal.r.f12311d || aVar == j$.time.temporal.r.f12312e) {
            return this.f12277b;
        }
        if (((aVar == j$.time.temporal.r.f12308a) || (aVar == j$.time.temporal.r.f12309b)) || aVar == j$.time.temporal.r.f12313f) {
            return null;
        }
        if (aVar == j$.time.temporal.r.f12314g) {
            return this.f12276a;
        }
        if (aVar == j$.time.temporal.r.f12310c) {
            return j$.time.temporal.b.NANOS;
        }
        return aVar.a(this);
    }

    @Override // j$.time.temporal.o
    public final j$.time.temporal.m n(j$.time.temporal.m mVar) {
        return mVar.c(this.f12276a.M(), j$.time.temporal.a.NANO_OF_DAY).c(this.f12277b.f12132b, j$.time.temporal.a.OFFSET_SECONDS);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (this.f12276a.equals(pVar.f12276a) && this.f12277b.equals(pVar.f12277b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f12276a.hashCode() ^ this.f12277b.f12132b;
    }

    public final String toString() {
        return this.f12276a.toString() + this.f12277b.f12133c;
    }

    private Object writeReplace() {
        return new r((byte) 9, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m i(g gVar) {
        return (p) j$.com.android.tools.r8.a.a(gVar, this);
    }
}
