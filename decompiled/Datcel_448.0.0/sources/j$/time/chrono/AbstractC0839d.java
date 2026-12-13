package j$.time.chrono;

import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;
import java.io.Serializable;
import java.util.Objects;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import org.apache.tika.utils.StringUtils;

/* renamed from: j$.time.chrono.d, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
abstract class AbstractC0839d implements InterfaceC0837b, Temporal, j$.time.temporal.l, Serializable {
    private static final long serialVersionUID = 6282433883239719096L;

    abstract InterfaceC0837b K(long j9);

    abstract InterfaceC0837b U(long j9);

    abstract InterfaceC0837b V(long j9);

    @Override // j$.time.chrono.InterfaceC0837b, j$.time.temporal.Temporal
    public /* bridge */ /* synthetic */ Temporal e(long j9, TemporalUnit temporalUnit) {
        return e(j9, temporalUnit);
    }

    static InterfaceC0837b s(l lVar, Temporal temporal) {
        InterfaceC0837b interfaceC0837b = (InterfaceC0837b) temporal;
        if (lVar.equals(interfaceC0837b.h())) {
            return interfaceC0837b;
        }
        throw new ClassCastException("Chronology mismatch, expected: " + lVar.t() + ", actual: " + interfaceC0837b.h().t());
    }

    AbstractC0839d() {
    }

    @Override // j$.time.temporal.Temporal
    public InterfaceC0837b d(long j9, TemporalUnit temporalUnit) {
        boolean z8 = temporalUnit instanceof ChronoUnit;
        if (!z8) {
            if (!z8) {
                return s(h(), temporalUnit.q(this, j9));
            }
            throw new j$.time.temporal.s("Unsupported unit: " + temporalUnit);
        }
        switch (AbstractC0838c.f13042a[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return K(j9);
            case 2:
                return K(Math.multiplyExact(j9, 7));
            case 3:
                return U(j9);
            case 4:
                return V(j9);
            case 5:
                return V(Math.multiplyExact(j9, 10));
            case 6:
                return V(Math.multiplyExact(j9, 100));
            case 7:
                return V(Math.multiplyExact(j9, PipesIterator.DEFAULT_QUEUE_SIZE));
            case 8:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return b(Math.addExact(g(aVar), j9), (j$.time.temporal.p) aVar);
            default:
                throw new j$.time.temporal.s("Unsupported unit: " + temporalUnit);
        }
    }

    @Override // j$.time.chrono.InterfaceC0837b, j$.time.temporal.Temporal
    public long n(Temporal temporal, TemporalUnit temporalUnit) {
        Objects.requireNonNull(temporal, "endExclusive");
        InterfaceC0837b u6 = h().u(temporal);
        if (!(temporalUnit instanceof ChronoUnit)) {
            Objects.requireNonNull(temporalUnit, "unit");
            return temporalUnit.between(this, u6);
        }
        switch (AbstractC0838c.f13042a[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return u6.w() - w();
            case 2:
                return (u6.w() - w()) / 7;
            case 3:
                return C(u6);
            case 4:
                return C(u6) / 12;
            case 5:
                return C(u6) / 120;
            case 6:
                return C(u6) / 1200;
            case 7:
                return C(u6) / 12000;
            case 8:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return u6.g(aVar) - g(aVar);
            default:
                throw new j$.time.temporal.s("Unsupported unit: " + temporalUnit);
        }
    }

    private long C(InterfaceC0837b interfaceC0837b) {
        if (h().W(j$.time.temporal.a.MONTH_OF_YEAR).d() != 12) {
            throw new IllegalStateException("ChronoLocalDateImpl only supports Chronologies with 12 months per year");
        }
        j$.time.temporal.a aVar = j$.time.temporal.a.PROLEPTIC_MONTH;
        long g2 = g(aVar) * 32;
        j$.time.temporal.a aVar2 = j$.time.temporal.a.DAY_OF_MONTH;
        return (((interfaceC0837b.g(aVar) * 32) + interfaceC0837b.i(aVar2)) - (g2 + i(aVar2))) / 32;
    }

    @Override // j$.time.chrono.InterfaceC0837b
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof InterfaceC0837b) && compareTo((InterfaceC0837b) obj) == 0;
    }

    @Override // j$.time.chrono.InterfaceC0837b
    public int hashCode() {
        long w9 = w();
        return ((int) (w9 ^ (w9 >>> 32))) ^ h().hashCode();
    }

    @Override // j$.time.temporal.Temporal
    public InterfaceC0837b m(j$.time.temporal.l lVar) {
        return s(h(), lVar.c(this));
    }

    @Override // j$.time.chrono.InterfaceC0837b
    public String toString() {
        long g2 = g(j$.time.temporal.a.YEAR_OF_ERA);
        long g9 = g(j$.time.temporal.a.MONTH_OF_YEAR);
        long g10 = g(j$.time.temporal.a.DAY_OF_MONTH);
        StringBuilder sb = new StringBuilder(30);
        sb.append(h().toString());
        sb.append(StringUtils.SPACE);
        sb.append(v());
        sb.append(StringUtils.SPACE);
        sb.append(g2);
        sb.append(g9 < 10 ? "-0" : "-");
        sb.append(g9);
        sb.append(g10 < 10 ? "-0" : "-");
        sb.append(g10);
        return sb.toString();
    }

    @Override // j$.time.temporal.Temporal
    public InterfaceC0837b b(long j9, j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            throw new j$.time.temporal.s(j$.time.d.a("Unsupported field: ", pVar));
        }
        return s(h(), pVar.q(this, j9));
    }

    @Override // j$.time.chrono.InterfaceC0837b
    public InterfaceC0837b O(j$.time.temporal.o oVar) {
        return s(h(), oVar.q(this));
    }
}
