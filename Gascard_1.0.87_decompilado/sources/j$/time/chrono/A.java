package j$.time.chrono;

import j$.time.Instant;
import j$.time.ZoneId;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public final class A extends AbstractC1193a implements Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final A f10519c = new A();
    private static final long serialVersionUID = 1039765215346859963L;

    @Override // j$.time.chrono.l
    public final String q() {
        return "Minguo";
    }

    @Override // j$.time.chrono.l
    public final m B(int i6) {
        if (i6 == 0) {
            return D.BEFORE_ROC;
        }
        if (i6 == 1) {
            return D.ROC;
        }
        throw new RuntimeException("Invalid era: " + i6);
    }

    @Override // j$.time.chrono.l
    public final String u() {
        return "roc";
    }

    @Override // j$.time.chrono.l
    public final InterfaceC1194b Q(int i6, int i7, int i8) {
        return new C(j$.time.g.b0(i6 + 1911, i7, i8));
    }

    @Override // j$.time.chrono.l
    public final InterfaceC1194b v(int i6, int i7) {
        return new C(j$.time.g.d0(i6 + 1911, i7));
    }

    @Override // j$.time.chrono.l
    public final InterfaceC1194b p(long j) {
        return new C(j$.time.g.c0(j));
    }

    @Override // j$.time.chrono.l
    public final InterfaceC1194b M() {
        return new C(j$.time.g.F(j$.time.g.a0(j$.com.android.tools.r8.a.r())));
    }

    @Override // j$.time.chrono.l
    public final InterfaceC1194b G(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof C) {
            return (C) temporalAccessor;
        }
        return new C(j$.time.g.F(temporalAccessor));
    }

    @Override // j$.time.chrono.l
    public final int C(m mVar, int i6) {
        if (mVar instanceof D) {
            return mVar == D.ROC ? i6 : 1 - i6;
        }
        throw new ClassCastException("Era must be MinguoEra");
    }

    @Override // j$.time.chrono.l
    public final List z() {
        return j$.com.android.tools.r8.a.m(D.values());
    }

    @Override // j$.time.chrono.l
    public final j$.time.temporal.u y(j$.time.temporal.a aVar) {
        int i6 = z.f10576a[aVar.ordinal()];
        if (i6 == 1) {
            j$.time.temporal.u uVar = j$.time.temporal.a.PROLEPTIC_MONTH.f10691b;
            return j$.time.temporal.u.f(uVar.f10716a - 22932, uVar.f10719d - 22932);
        }
        if (i6 == 2) {
            j$.time.temporal.u uVar2 = j$.time.temporal.a.YEAR.f10691b;
            return j$.time.temporal.u.g(uVar2.f10719d - 1911, (-uVar2.f10716a) + 1912);
        }
        if (i6 != 3) {
            return aVar.f10691b;
        }
        j$.time.temporal.u uVar3 = j$.time.temporal.a.YEAR.f10691b;
        return j$.time.temporal.u.f(uVar3.f10716a - 1911, uVar3.f10719d - 1911);
    }

    @Override // j$.time.chrono.AbstractC1193a, j$.time.chrono.l
    public final InterfaceC1194b S(Map map, j$.time.format.x xVar) {
        return (C) super.S(map, xVar);
    }

    private A() {
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.chrono.l
    public final ChronoZonedDateTime T(Instant instant, ZoneId zoneId) {
        return k.F(this, instant, zoneId);
    }

    public Object writeReplace() {
        return new E((byte) 1, this);
    }
}
