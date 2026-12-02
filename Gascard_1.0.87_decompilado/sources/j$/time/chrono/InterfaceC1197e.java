package j$.time.chrono;

import j$.time.ZoneId;
import j$.time.ZoneOffset;
import java.util.Objects;

/* renamed from: j$.time.chrono.e, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public interface InterfaceC1197e extends j$.time.temporal.m, j$.time.temporal.n, Comparable {
    ChronoZonedDateTime E(ZoneId zoneId);

    j$.time.k j();

    InterfaceC1194b n();

    default l f() {
        return n().f();
    }

    @Override // j$.time.temporal.m
    default InterfaceC1197e a(long j, j$.time.temporal.s sVar) {
        return C1199g.s(f(), super.a(j, sVar));
    }

    @Override // j$.time.temporal.TemporalAccessor
    default Object b(j$.time.h hVar) {
        if (hVar == j$.time.temporal.r.f10709a || hVar == j$.time.temporal.r.f10713e || hVar == j$.time.temporal.r.f10712d) {
            return null;
        }
        if (hVar == j$.time.temporal.r.f10715g) {
            return j();
        }
        if (hVar == j$.time.temporal.r.f10710b) {
            return f();
        }
        if (hVar == j$.time.temporal.r.f10711c) {
            return j$.time.temporal.b.NANOS;
        }
        return hVar.k(this);
    }

    @Override // j$.time.temporal.n
    default j$.time.temporal.m e(j$.time.temporal.m mVar) {
        return mVar.c(n().K(), j$.time.temporal.a.EPOCH_DAY).c(j().d0(), j$.time.temporal.a.NANO_OF_DAY);
    }

    default long w(ZoneOffset zoneOffset) {
        Objects.requireNonNull(zoneOffset, "offset");
        return ((n().K() * 86400) + j().e0()) - zoneOffset.f10512b;
    }

    @Override // java.lang.Comparable
    /* renamed from: O */
    default int compareTo(InterfaceC1197e interfaceC1197e) {
        int compareTo = n().compareTo(interfaceC1197e.n());
        return (compareTo == 0 && (compareTo = j().compareTo(interfaceC1197e.j())) == 0) ? ((AbstractC1193a) f()).q().compareTo(interfaceC1197e.f().q()) : compareTo;
    }
}
