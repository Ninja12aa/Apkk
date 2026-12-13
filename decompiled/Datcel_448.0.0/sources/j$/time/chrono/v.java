package j$.time.chrono;

import j$.time.Instant;
import j$.time.ZoneId;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes2.dex */
public final class v extends AbstractC0836a implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public static final v f13074d = new v();
    private static final long serialVersionUID = 459996390165777884L;

    @Override // j$.time.chrono.l
    public final String t() {
        return "Japanese";
    }

    @Override // j$.time.chrono.l
    public final String T() {
        return "japanese";
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0837b G(int i9, int i10, int i11) {
        return new x(j$.time.h.l0(i9, i10, i11));
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0837b A(int i9, int i10) {
        return new x(j$.time.h.o0(i9, i10));
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0837b r(long j9) {
        return new x(j$.time.h.n0(j9));
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0837b N() {
        return new x(j$.time.h.K(j$.time.h.k0(j$.time.b.c())));
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0837b u(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof x) {
            return (x) temporalAccessor;
        }
        return new x(j$.time.h.K(temporalAccessor));
    }

    private v() {
    }

    @Override // j$.time.chrono.l
    public final int x(m mVar, int i9) {
        if (!(mVar instanceof y)) {
            throw new ClassCastException("Era must be JapaneseEra");
        }
        y yVar = (y) mVar;
        int f02 = (yVar.t().f0() + i9) - 1;
        if (i9 != 1 && (f02 < -999999999 || f02 > 999999999 || f02 < yVar.t().f0() || mVar != y.r(j$.time.h.l0(f02, 1, 1)))) {
            throw new j$.time.c("Invalid yearOfEra value");
        }
        return f02;
    }

    @Override // j$.time.chrono.l
    public final m P(int i9) {
        return y.x(i9);
    }

    @Override // j$.time.chrono.l
    public final List D() {
        return j$.time.b.b(y.C());
    }

    @Override // j$.time.chrono.l
    public final j$.time.temporal.t W(j$.time.temporal.a aVar) {
        switch (u.f13073a[aVar.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                throw new j$.time.temporal.s("Unsupported field: " + aVar);
            case 5:
                return j$.time.temporal.t.k(y.A(), 999999999 - y.s().t().f0());
            case 6:
                return j$.time.temporal.t.k(y.y(), j$.time.temporal.a.DAY_OF_YEAR.C().d());
            case 7:
                return j$.time.temporal.t.j(x.f13076d.f0(), 999999999L);
            case 8:
                return j$.time.temporal.t.j(y.f13080d.q(), y.s().q());
            default:
                return aVar.C();
        }
    }

    @Override // j$.time.chrono.AbstractC0836a, j$.time.chrono.l
    public final InterfaceC0837b R(Map map, j$.time.format.y yVar) {
        return (x) super.R(map, yVar);
    }

    @Override // j$.time.chrono.AbstractC0836a
    final InterfaceC0837b Y(Map map, j$.time.format.y yVar) {
        x f02;
        j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
        Long l = (Long) map.get(aVar);
        y x8 = l != null ? y.x(W(aVar).a(l.longValue(), aVar)) : null;
        j$.time.temporal.a aVar2 = j$.time.temporal.a.YEAR_OF_ERA;
        Long l8 = (Long) map.get(aVar2);
        int a2 = l8 != null ? W(aVar2).a(l8.longValue(), aVar2) : 0;
        if (x8 == null && l8 != null && !map.containsKey(j$.time.temporal.a.YEAR) && yVar != j$.time.format.y.STRICT) {
            x8 = y.C()[y.C().length - 1];
        }
        if (l8 != null && x8 != null) {
            j$.time.temporal.a aVar3 = j$.time.temporal.a.MONTH_OF_YEAR;
            if (map.containsKey(aVar3)) {
                j$.time.temporal.a aVar4 = j$.time.temporal.a.DAY_OF_MONTH;
                if (map.containsKey(aVar4)) {
                    map.remove(aVar);
                    map.remove(aVar2);
                    if (yVar == j$.time.format.y.LENIENT) {
                        return new x(j$.time.h.l0((x8.t().f0() + a2) - 1, 1, 1)).c0(Math.subtractExact(((Long) map.remove(aVar3)).longValue(), 1L), ChronoUnit.MONTHS).c0(Math.subtractExact(((Long) map.remove(aVar4)).longValue(), 1L), ChronoUnit.DAYS);
                    }
                    int a4 = W(aVar3).a(((Long) map.remove(aVar3)).longValue(), aVar3);
                    int a6 = W(aVar4).a(((Long) map.remove(aVar4)).longValue(), aVar4);
                    if (yVar != j$.time.format.y.SMART) {
                        j$.time.h hVar = x.f13076d;
                        j$.time.h l02 = j$.time.h.l0((x8.t().f0() + a2) - 1, a4, a6);
                        if (l02.g0(x8.t()) || x8 != y.r(l02)) {
                            throw new j$.time.c("year, month, and day not valid for Era");
                        }
                        return new x(x8, a2, l02);
                    }
                    if (a2 < 1) {
                        throw new j$.time.c("Invalid YearOfEra: " + a2);
                    }
                    int f03 = (x8.t().f0() + a2) - 1;
                    try {
                        f02 = new x(j$.time.h.l0(f03, a4, a6));
                    } catch (j$.time.c unused) {
                        f02 = new x(j$.time.h.l0(f03, a4, 1)).f0(new j$.time.temporal.n(0));
                    }
                    if (f02.Y() == x8 || f02.i(j$.time.temporal.a.YEAR_OF_ERA) <= 1 || a2 <= 1) {
                        return f02;
                    }
                    throw new j$.time.c("Invalid YearOfEra for Era: " + x8 + StringUtils.SPACE + a2);
                }
            }
            j$.time.temporal.a aVar5 = j$.time.temporal.a.DAY_OF_YEAR;
            if (map.containsKey(aVar5)) {
                map.remove(aVar);
                map.remove(aVar2);
                if (yVar == j$.time.format.y.LENIENT) {
                    return new x(j$.time.h.o0((x8.t().f0() + a2) - 1, 1)).c0(Math.subtractExact(((Long) map.remove(aVar5)).longValue(), 1L), ChronoUnit.DAYS);
                }
                int a9 = W(aVar5).a(((Long) map.remove(aVar5)).longValue(), aVar5);
                j$.time.h hVar2 = x.f13076d;
                j$.time.h o02 = a2 == 1 ? j$.time.h.o0(x8.t().f0(), (x8.t().c0() + a9) - 1) : j$.time.h.o0((x8.t().f0() + a2) - 1, a9);
                if (o02.g0(x8.t()) || x8 != y.r(o02)) {
                    throw new j$.time.c("Invalid parameters");
                }
                return new x(x8, a2, o02);
            }
        }
        return null;
    }

    @Override // j$.time.chrono.l
    public final ChronoZonedDateTime y(Instant instant, ZoneId zoneId) {
        return k.K(this, instant, zoneId);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    Object writeReplace() {
        return new E((byte) 1, this);
    }
}
