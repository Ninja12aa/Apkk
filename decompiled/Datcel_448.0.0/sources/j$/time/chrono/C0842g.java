package j$.time.chrono;

import j$.time.ZoneId;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.Objects;

/* renamed from: j$.time.chrono.g, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0842g implements InterfaceC0840e, Temporal, j$.time.temporal.l, Serializable {
    private static final long serialVersionUID = 4556003607393004514L;

    /* renamed from: a, reason: collision with root package name */
    private final transient InterfaceC0837b f13044a;

    /* renamed from: b, reason: collision with root package name */
    private final transient j$.time.l f13045b;

    static C0842g C(InterfaceC0837b interfaceC0837b, j$.time.l lVar) {
        return new C0842g(interfaceC0837b, lVar);
    }

    static C0842g s(l lVar, Temporal temporal) {
        C0842g c0842g = (C0842g) temporal;
        if (lVar.equals(c0842g.h())) {
            return c0842g;
        }
        throw new ClassCastException("Chronology mismatch, required: " + lVar.t() + ", actual: " + c0842g.h().t());
    }

    private C0842g(InterfaceC0837b interfaceC0837b, j$.time.l lVar) {
        Objects.requireNonNull(lVar, "time");
        this.f13044a = interfaceC0837b;
        this.f13045b = lVar;
    }

    private C0842g c0(Temporal temporal, j$.time.l lVar) {
        InterfaceC0837b interfaceC0837b = this.f13044a;
        return (interfaceC0837b == temporal && this.f13045b == lVar) ? this : new C0842g(AbstractC0839d.s(interfaceC0837b.h(), temporal), lVar);
    }

    @Override // j$.time.chrono.InterfaceC0840e
    public final InterfaceC0837b p() {
        return this.f13044a;
    }

    @Override // j$.time.chrono.InterfaceC0840e
    public final j$.time.l o() {
        return this.f13045b;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean f(j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar != null && pVar.Y(this);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        return aVar.V() || aVar.e0();
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.t l(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return (((j$.time.temporal.a) pVar).e0() ? this.f13045b : this.f13044a).l(pVar);
        }
        return pVar.K(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int i(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) pVar).e0() ? this.f13045b.i(pVar) : this.f13044a.i(pVar);
        }
        return l(pVar).a(g(pVar), pVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long g(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) pVar).e0() ? this.f13045b.g(pVar) : this.f13044a.g(pVar);
        }
        return pVar.s(this);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: j */
    public final Temporal m(j$.time.h hVar) {
        return c0(hVar, this.f13045b);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public final C0842g b(long j9, j$.time.temporal.p pVar) {
        boolean z8 = pVar instanceof j$.time.temporal.a;
        InterfaceC0837b interfaceC0837b = this.f13044a;
        if (z8) {
            boolean e02 = ((j$.time.temporal.a) pVar).e0();
            j$.time.l lVar = this.f13045b;
            if (e02) {
                return c0(interfaceC0837b, lVar.b(j9, pVar));
            }
            return c0(interfaceC0837b.b(j9, pVar), lVar);
        }
        return s(interfaceC0837b.h(), pVar.q(this, j9));
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public final C0842g d(long j9, TemporalUnit temporalUnit) {
        boolean z8 = temporalUnit instanceof ChronoUnit;
        InterfaceC0837b interfaceC0837b = this.f13044a;
        if (z8) {
            int i9 = AbstractC0841f.f13043a[((ChronoUnit) temporalUnit).ordinal()];
            j$.time.l lVar = this.f13045b;
            switch (i9) {
                case 1:
                    return V(this.f13044a, 0L, 0L, 0L, j9);
                case 2:
                    C0842g c02 = c0(interfaceC0837b.d(j9 / 86400000000L, (TemporalUnit) ChronoUnit.DAYS), lVar);
                    return c02.V(c02.f13044a, 0L, 0L, 0L, (j9 % 86400000000L) * 1000);
                case 3:
                    C0842g c03 = c0(interfaceC0837b.d(j9 / 86400000, (TemporalUnit) ChronoUnit.DAYS), lVar);
                    return c03.V(c03.f13044a, 0L, 0L, 0L, (j9 % 86400000) * 1000000);
                case 4:
                    return U(j9);
                case 5:
                    return V(this.f13044a, 0L, j9, 0L, 0L);
                case 6:
                    return V(this.f13044a, j9, 0L, 0L, 0L);
                case 7:
                    C0842g c04 = c0(interfaceC0837b.d(j9 / 256, (TemporalUnit) ChronoUnit.DAYS), lVar);
                    return c04.V(c04.f13044a, (j9 % 256) * 12, 0L, 0L, 0L);
                default:
                    return c0(interfaceC0837b.d(j9, temporalUnit), lVar);
            }
        }
        return s(interfaceC0837b.h(), temporalUnit.q(this, j9));
    }

    final C0842g U(long j9) {
        return V(this.f13044a, 0L, 0L, j9, 0L);
    }

    private C0842g V(InterfaceC0837b interfaceC0837b, long j9, long j10, long j11, long j12) {
        long j13 = j9 | j10 | j11 | j12;
        j$.time.l lVar = this.f13045b;
        if (j13 == 0) {
            return c0(interfaceC0837b, lVar);
        }
        long j14 = j10 / 1440;
        long j15 = j9 / 24;
        long j16 = (j10 % 1440) * 60000000000L;
        long j17 = ((j9 % 24) * 3600000000000L) + j16 + ((j11 % 86400) * 1000000000) + (j12 % 86400000000000L);
        long o02 = lVar.o0();
        long j18 = j17 + o02;
        long floorDiv = Math.floorDiv(j18, 86400000000000L) + j15 + j14 + (j11 / 86400) + (j12 / 86400000000000L);
        long floorMod = Math.floorMod(j18, 86400000000000L);
        if (floorMod != o02) {
            lVar = j$.time.l.g0(floorMod);
        }
        return c0(interfaceC0837b.d(floorDiv, (TemporalUnit) ChronoUnit.DAYS), lVar);
    }

    @Override // j$.time.chrono.InterfaceC0840e
    public final ChronoZonedDateTime I(ZoneId zoneId) {
        return k.C(zoneId, null, this);
    }

    @Override // j$.time.temporal.Temporal
    public final long n(Temporal temporal, TemporalUnit temporalUnit) {
        Objects.requireNonNull(temporal, "endExclusive");
        InterfaceC0840e a02 = h().a0(temporal);
        if (!(temporalUnit instanceof ChronoUnit)) {
            Objects.requireNonNull(temporalUnit, "unit");
            return temporalUnit.between(this, a02);
        }
        ChronoUnit chronoUnit = ChronoUnit.DAYS;
        boolean z8 = ((ChronoUnit) temporalUnit).compareTo(chronoUnit) < 0;
        j$.time.l lVar = this.f13045b;
        InterfaceC0837b interfaceC0837b = this.f13044a;
        if (!z8) {
            InterfaceC0837b p9 = a02.p();
            if (a02.o().compareTo(lVar) < 0) {
                p9 = p9.e(1L, (TemporalUnit) chronoUnit);
            }
            return interfaceC0837b.n(p9, temporalUnit);
        }
        j$.time.temporal.a aVar = j$.time.temporal.a.EPOCH_DAY;
        long g2 = a02.g(aVar) - interfaceC0837b.g(aVar);
        switch (AbstractC0841f.f13043a[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                g2 = Math.multiplyExact(g2, 86400000000000L);
                break;
            case 2:
                g2 = Math.multiplyExact(g2, 86400000000L);
                break;
            case 3:
                g2 = Math.multiplyExact(g2, 86400000L);
                break;
            case 4:
                g2 = Math.multiplyExact(g2, 86400);
                break;
            case 5:
                g2 = Math.multiplyExact(g2, 1440);
                break;
            case 6:
                g2 = Math.multiplyExact(g2, 24);
                break;
            case 7:
                g2 = Math.multiplyExact(g2, 2);
                break;
        }
        return Math.addExact(g2, lVar.n(a02.o(), temporalUnit));
    }

    private Object writeReplace() {
        return new E((byte) 2, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    final void writeExternal(ObjectOutput objectOutput) {
        objectOutput.writeObject(this.f13044a);
        objectOutput.writeObject(this.f13045b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof InterfaceC0840e) && compareTo((InterfaceC0840e) obj) == 0;
    }

    public final int hashCode() {
        return this.f13044a.hashCode() ^ this.f13045b.hashCode();
    }

    public final String toString() {
        return this.f13044a.toString() + "T" + this.f13045b.toString();
    }
}
