package j$.time.chrono;

import j$.time.Instant;
import j$.time.ZoneId;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public final class v extends AbstractC1193a implements Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final v f10565c = new v();
    private static final long serialVersionUID = 459996390165777884L;

    @Override // j$.time.chrono.l
    public final String q() {
        return "Japanese";
    }

    @Override // j$.time.chrono.l
    public final String u() {
        return "japanese";
    }

    @Override // j$.time.chrono.l
    public final InterfaceC1194b Q(int i6, int i7, int i8) {
        return new x(j$.time.g.b0(i6, i7, i8));
    }

    @Override // j$.time.chrono.l
    public final InterfaceC1194b v(int i6, int i7) {
        return new x(j$.time.g.d0(i6, i7));
    }

    @Override // j$.time.chrono.l
    public final InterfaceC1194b p(long j) {
        return new x(j$.time.g.c0(j));
    }

    @Override // j$.time.chrono.l
    public final InterfaceC1194b M() {
        return new x(j$.time.g.F(j$.time.g.a0(j$.com.android.tools.r8.a.r())));
    }

    @Override // j$.time.chrono.l
    public final InterfaceC1194b G(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof x) {
            return (x) temporalAccessor;
        }
        return new x(j$.time.g.F(temporalAccessor));
    }

    @Override // j$.time.chrono.l
    public final List z() {
        y[] yVarArr = y.f10572e;
        return j$.com.android.tools.r8.a.m((y[]) Arrays.copyOf(yVarArr, yVarArr.length));
    }

    private v() {
    }

    @Override // j$.time.chrono.l
    public final int C(m mVar, int i6) {
        if (!(mVar instanceof y)) {
            throw new ClassCastException("Era must be JapaneseEra");
        }
        int i7 = ((y) mVar).f10574b.f10655a;
        int i8 = (i7 + i6) - 1;
        if (i6 != 1 && (i8 < -999999999 || i8 > 999999999 || i8 < i7 || mVar != y.p(j$.time.g.b0(i8, 1, 1)))) {
            throw new RuntimeException("Invalid yearOfEra value");
        }
        return i8;
    }

    @Override // j$.time.chrono.l
    public final m B(int i6) {
        return y.r(i6);
    }

    @Override // j$.time.chrono.l
    public final j$.time.temporal.u y(j$.time.temporal.a aVar) {
        switch (u.f10564a[aVar.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                throw new RuntimeException("Unsupported field: " + aVar);
            case 5:
                y[] yVarArr = y.f10572e;
                int i6 = yVarArr[yVarArr.length - 1].f10574b.f10655a;
                int i7 = 1000000000 - yVarArr[yVarArr.length - 1].f10574b.f10655a;
                int i8 = yVarArr[0].f10574b.f10655a;
                int i9 = 1;
                while (true) {
                    y[] yVarArr2 = y.f10572e;
                    if (i9 >= yVarArr2.length) {
                        return j$.time.temporal.u.g(i7, 999999999 - i6);
                    }
                    y yVar = yVarArr2[i9];
                    i7 = Math.min(i7, (yVar.f10574b.f10655a - i8) + 1);
                    i8 = yVar.f10574b.f10655a;
                    i9++;
                }
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                y yVar2 = y.f10571d;
                long j = j$.time.temporal.a.DAY_OF_YEAR.f10691b.f10718c;
                for (y yVar3 : y.f10572e) {
                    j = Math.min(j, ((yVar3.f10574b.Y() ? 366 : 365) - yVar3.f10574b.V()) + 1);
                    if (yVar3.q() != null) {
                        j = Math.min(j, yVar3.q().f10574b.V() - 1);
                    }
                }
                return j$.time.temporal.u.g(j, j$.time.temporal.a.DAY_OF_YEAR.f10691b.f10719d);
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                return j$.time.temporal.u.f(x.f10567d.f10655a, 999999999L);
            case 8:
                long j6 = y.f10571d.f10573a;
                y[] yVarArr3 = y.f10572e;
                return j$.time.temporal.u.f(j6, yVarArr3[yVarArr3.length - 1].f10573a);
            default:
                return aVar.f10691b;
        }
    }

    @Override // j$.time.chrono.AbstractC1193a, j$.time.chrono.l
    public final InterfaceC1194b S(Map map, j$.time.format.x xVar) {
        return (x) super.S(map, xVar);
    }

    @Override // j$.time.chrono.AbstractC1193a
    public final InterfaceC1194b V(Map map, j$.time.format.x xVar) {
        j$.time.g d02;
        x Y6;
        j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
        Long l4 = (Long) map.get(aVar);
        y r6 = l4 != null ? y.r(y(aVar).a(l4.longValue(), aVar)) : null;
        j$.time.temporal.a aVar2 = j$.time.temporal.a.YEAR_OF_ERA;
        Long l6 = (Long) map.get(aVar2);
        int a6 = l6 != null ? y(aVar2).a(l6.longValue(), aVar2) : 0;
        if (r6 == null && l6 != null && !map.containsKey(j$.time.temporal.a.YEAR) && xVar != j$.time.format.x.STRICT) {
            y[] yVarArr = y.f10572e;
            r6 = ((y[]) Arrays.copyOf(yVarArr, yVarArr.length))[((y[]) Arrays.copyOf(yVarArr, yVarArr.length)).length - 1];
        }
        if (l6 != null && r6 != null) {
            j$.time.temporal.a aVar3 = j$.time.temporal.a.MONTH_OF_YEAR;
            if (map.containsKey(aVar3)) {
                j$.time.temporal.a aVar4 = j$.time.temporal.a.DAY_OF_MONTH;
                if (map.containsKey(aVar4)) {
                    map.remove(aVar);
                    map.remove(aVar2);
                    if (xVar == j$.time.format.x.LENIENT) {
                        return new x(j$.time.g.b0((r6.f10574b.f10655a + a6) - 1, 1, 1)).P(j$.com.android.tools.r8.a.q(((Long) map.remove(aVar3)).longValue(), 1L), j$.time.temporal.b.MONTHS).P(j$.com.android.tools.r8.a.q(((Long) map.remove(aVar4)).longValue(), 1L), j$.time.temporal.b.DAYS);
                    }
                    int a7 = y(aVar3).a(((Long) map.remove(aVar3)).longValue(), aVar3);
                    int a8 = y(aVar4).a(((Long) map.remove(aVar4)).longValue(), aVar4);
                    if (xVar != j$.time.format.x.SMART) {
                        j$.time.g gVar = x.f10567d;
                        j$.time.g b02 = j$.time.g.b0((r6.f10574b.f10655a + a6) - 1, a7, a8);
                        if (b02.X(r6.f10574b) || r6 != y.p(b02)) {
                            throw new RuntimeException("year, month, and day not valid for Era");
                        }
                        return new x(r6, a6, b02);
                    }
                    if (a6 < 1) {
                        throw new RuntimeException("Invalid YearOfEra: " + a6);
                    }
                    int i6 = (r6.f10574b.f10655a + a6) - 1;
                    try {
                        Y6 = new x(j$.time.g.b0(i6, a7, a8));
                    } catch (j$.time.b unused) {
                        Y6 = new x(j$.time.g.b0(i6, a7, 1)).Y(new j$.time.h(2));
                    }
                    if (Y6.f10569b == r6 || Y6.g(j$.time.temporal.a.YEAR_OF_ERA) <= 1 || a6 <= 1) {
                        return Y6;
                    }
                    throw new RuntimeException("Invalid YearOfEra for Era: " + r6 + " " + a6);
                }
            }
            j$.time.temporal.a aVar5 = j$.time.temporal.a.DAY_OF_YEAR;
            if (map.containsKey(aVar5)) {
                map.remove(aVar);
                map.remove(aVar2);
                if (xVar == j$.time.format.x.LENIENT) {
                    return new x(j$.time.g.d0((r6.f10574b.f10655a + a6) - 1, 1)).P(j$.com.android.tools.r8.a.q(((Long) map.remove(aVar5)).longValue(), 1L), j$.time.temporal.b.DAYS);
                }
                int a9 = y(aVar5).a(((Long) map.remove(aVar5)).longValue(), aVar5);
                j$.time.g gVar2 = x.f10567d;
                if (a6 == 1) {
                    j$.time.g gVar3 = r6.f10574b;
                    d02 = j$.time.g.d0(gVar3.f10655a, (gVar3.V() + a9) - 1);
                } else {
                    d02 = j$.time.g.d0((r6.f10574b.f10655a + a6) - 1, a9);
                }
                if (d02.X(r6.f10574b) || r6 != y.p(d02)) {
                    throw new RuntimeException("Invalid parameters");
                }
                return new x(r6, a6, d02);
            }
        }
        return null;
    }

    @Override // j$.time.chrono.l
    public final ChronoZonedDateTime T(Instant instant, ZoneId zoneId) {
        return k.F(this, instant, zoneId);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public Object writeReplace() {
        return new E((byte) 1, this);
    }
}
