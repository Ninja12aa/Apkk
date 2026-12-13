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
public final class A extends AbstractC0836a implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public static final A f13028d = new A();
    private static final long serialVersionUID = 1039765215346859963L;

    @Override // j$.time.chrono.l
    public final String t() {
        return "Minguo";
    }

    @Override // j$.time.chrono.l
    public final m P(int i9) {
        if (i9 == 0) {
            return D.BEFORE_ROC;
        }
        if (i9 == 1) {
            return D.ROC;
        }
        throw new j$.time.c("Invalid era: " + i9);
    }

    @Override // j$.time.chrono.l
    public final String T() {
        return "roc";
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0837b G(int i9, int i10, int i11) {
        return new C(j$.time.h.l0(i9 + 1911, i10, i11));
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0837b A(int i9, int i10) {
        return new C(j$.time.h.o0(i9 + 1911, i10));
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0837b r(long j9) {
        return new C(j$.time.h.n0(j9));
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0837b N() {
        return new C(j$.time.h.K(j$.time.h.k0(j$.time.b.c())));
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0837b u(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof C) {
            return (C) temporalAccessor;
        }
        return new C(j$.time.h.K(temporalAccessor));
    }

    @Override // j$.time.chrono.l
    public final int x(m mVar, int i9) {
        if (mVar instanceof D) {
            return mVar == D.ROC ? i9 : 1 - i9;
        }
        throw new ClassCastException("Era must be MinguoEra");
    }

    @Override // j$.time.chrono.l
    public final List D() {
        return j$.time.b.b(D.values());
    }

    @Override // j$.time.chrono.l
    public final j$.time.temporal.t W(j$.time.temporal.a aVar) {
        int i9 = z.f13085a[aVar.ordinal()];
        if (i9 == 1) {
            j$.time.temporal.t C8 = j$.time.temporal.a.PROLEPTIC_MONTH.C();
            return j$.time.temporal.t.j(C8.e() - 22932, C8.d() - 22932);
        }
        if (i9 == 2) {
            j$.time.temporal.t C9 = j$.time.temporal.a.YEAR.C();
            return j$.time.temporal.t.k(C9.d() - 1911, (-C9.e()) + 1912);
        }
        if (i9 == 3) {
            j$.time.temporal.t C10 = j$.time.temporal.a.YEAR.C();
            return j$.time.temporal.t.j(C10.e() - 1911, C10.d() - 1911);
        }
        return aVar.C();
    }

    @Override // j$.time.chrono.AbstractC0836a, j$.time.chrono.l
    public final InterfaceC0837b R(Map map, j$.time.format.y yVar) {
        return (C) super.R(map, yVar);
    }

    private A() {
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.chrono.l
    public final ChronoZonedDateTime y(Instant instant, ZoneId zoneId) {
        return k.K(this, instant, zoneId);
    }

    Object writeReplace() {
        return new E((byte) 1, this);
    }
}
