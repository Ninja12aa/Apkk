package j$.time.chrono;

import j$.time.Instant;
import j$.time.LocalDateTime;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.util.Objects;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public final class l implements j, Serializable {
    private static final long serialVersionUID = -5261813987200935591L;

    /* renamed from: a, reason: collision with root package name */
    public final transient g f12161a;

    /* renamed from: b, reason: collision with root package name */
    public final transient ZoneOffset f12162b;

    /* renamed from: c, reason: collision with root package name */
    public final transient ZoneId f12163c;

    @Override // j$.time.chrono.j
    public final /* synthetic */ long A() {
        return j$.com.android.tools.r8.a.x(this);
    }

    @Override // j$.time.temporal.n
    public final /* synthetic */ int h(j$.time.temporal.q qVar) {
        return j$.com.android.tools.r8.a.m(this, qVar);
    }

    @Override // j$.time.temporal.n
    public final /* synthetic */ Object k(j$.time.format.a aVar) {
        return j$.com.android.tools.r8.a.u(this, aVar);
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return j$.com.android.tools.r8.a.k(this, (j) obj);
    }

    public static l B(ZoneId zoneId, ZoneOffset zoneOffset, g gVar) {
        Objects.requireNonNull(gVar, "localDateTime");
        Objects.requireNonNull(zoneId, "zone");
        if (zoneId instanceof ZoneOffset) {
            return new l(zoneId, (ZoneOffset) zoneId, gVar);
        }
        j$.time.zone.f B = zoneId.B();
        LocalDateTime C = LocalDateTime.C(gVar);
        List f6 = B.f(C);
        if (f6.size() == 1) {
            zoneOffset = (ZoneOffset) f6.get(0);
        } else if (f6.size() != 0) {
            if (zoneOffset == null || !f6.contains(zoneOffset)) {
                zoneOffset = (ZoneOffset) f6.get(0);
            }
            gVar = gVar;
        } else {
            Object e6 = B.e(C);
            j$.time.zone.b bVar = e6 instanceof j$.time.zone.b ? (j$.time.zone.b) e6 : null;
            gVar = gVar.D(gVar.f12147a, 0L, 0L, j$.time.d.h(bVar.f12337d.f12132b - bVar.f12336c.f12132b, 0).f12196a, 0L);
            zoneOffset = bVar.f12337d;
        }
        Objects.requireNonNull(zoneOffset, "offset");
        return new l(zoneId, zoneOffset, gVar);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.u j(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            if (qVar != j$.time.temporal.a.INSTANT_SECONDS && qVar != j$.time.temporal.a.OFFSET_SECONDS) {
                return ((g) o()).j(qVar);
            }
            return ((j$.time.temporal.a) qVar).f12290b;
        }
        return qVar.i(this);
    }

    public static l n(m mVar, j$.time.temporal.m mVar2) {
        l lVar = (l) mVar2;
        if (mVar.equals(lVar.a())) {
            return lVar;
        }
        throw new ClassCastException("Chronology mismatch, required: " + mVar.getId() + ", actual: " + lVar.a().getId());
    }

    @Override // j$.time.temporal.n
    public final long v(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            int i6 = i.f12156a[((j$.time.temporal.a) qVar).ordinal()];
            if (i6 == 1) {
                return A();
            }
            if (i6 != 2) {
                return ((g) o()).v(qVar);
            }
            return g().f12132b;
        }
        return qVar.k(this);
    }

    public l(ZoneId zoneId, ZoneOffset zoneOffset, g gVar) {
        this.f12161a = (g) Objects.requireNonNull(gVar, "dateTime");
        this.f12162b = (ZoneOffset) Objects.requireNonNull(zoneOffset, "offset");
        this.f12163c = (ZoneId) Objects.requireNonNull(zoneId, "zone");
    }

    @Override // j$.time.chrono.j
    public final ZoneOffset g() {
        return this.f12162b;
    }

    @Override // j$.time.chrono.j
    public final b f() {
        return ((g) o()).f();
    }

    @Override // j$.time.chrono.j
    public final j$.time.j b() {
        return ((g) o()).b();
    }

    public final int hashCode() {
        return (this.f12161a.hashCode() ^ this.f12162b.f12132b) ^ Integer.rotateLeft(this.f12163c.hashCode(), 3);
    }

    @Override // j$.time.chrono.j
    public final e o() {
        return this.f12161a;
    }

    public final String toString() {
        String str = this.f12161a.toString() + this.f12162b.f12133c;
        ZoneOffset zoneOffset = this.f12162b;
        ZoneId zoneId = this.f12163c;
        if (zoneOffset == zoneId) {
            return str;
        }
        return str + "[" + zoneId.toString() + "]";
    }

    @Override // j$.time.chrono.j
    public final ZoneId u() {
        return this.f12163c;
    }

    @Override // j$.time.chrono.j
    public final m a() {
        return f().a();
    }

    @Override // j$.time.chrono.j
    public final j q(ZoneId zoneId) {
        return B(zoneId, this.f12162b, this.f12161a);
    }

    @Override // j$.time.temporal.n
    public final boolean e(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return true;
        }
        return qVar != null && qVar.h(this);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m c(long j6, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            int i6 = k.f12159a[aVar.ordinal()];
            if (i6 == 1) {
                return d(j6 - j$.com.android.tools.r8.a.x(this), j$.time.temporal.b.SECONDS);
            }
            if (i6 == 2) {
                ZoneOffset I = ZoneOffset.I(aVar.f12290b.a(j6, aVar));
                g gVar = this.f12161a;
                gVar.getClass();
                Instant C = Instant.C(j$.com.android.tools.r8.a.w(gVar, I), gVar.f12148b.f12266d);
                ZoneId zoneId = this.f12163c;
                m a7 = a();
                ZoneOffset d6 = zoneId.B().d(C);
                Objects.requireNonNull(d6, "offset");
                return new l(zoneId, d6, (g) a7.t(LocalDateTime.F(C.f12118a, C.f12119b, d6)));
            }
            return B(this.f12163c, this.f12162b, this.f12161a.c(j6, qVar));
        }
        return n(a(), qVar.n(this, j6));
    }

    @Override // j$.time.temporal.m
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final l d(long j6, j$.time.temporal.s sVar) {
        if (sVar instanceof j$.time.temporal.b) {
            return n(a(), this.f12161a.d(j6, sVar).n(this));
        }
        return n(a(), sVar.h(this, j6));
    }

    private Object writeReplace() {
        return new f0((byte) 3, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && j$.com.android.tools.r8.a.k(this, (j) obj) == 0;
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m i(j$.time.g gVar) {
        return n(a(), gVar.n(this));
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m r(long j6, j$.time.temporal.b bVar) {
        return n(a(), j$.time.temporal.r.b(this, j6, bVar));
    }
}
