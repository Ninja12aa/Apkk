package j$.time.chrono;

/* renamed from: j$.time.chrono.b, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public interface InterfaceC1194b extends j$.time.temporal.m, j$.time.temporal.n, Comparable {
    InterfaceC1194b R(j$.time.temporal.p pVar);

    @Override // j$.time.temporal.m
    InterfaceC1194b c(long j, j$.time.temporal.q qVar);

    @Override // j$.time.temporal.m
    InterfaceC1194b d(long j, j$.time.temporal.s sVar);

    boolean equals(Object obj);

    l f();

    int hashCode();

    InterfaceC1194b m(j$.time.temporal.n nVar);

    String toString();

    default InterfaceC1197e L(j$.time.k kVar) {
        return new C1199g(this, kVar);
    }

    default m N() {
        return f().B(g(j$.time.temporal.a.ERA));
    }

    @Override // j$.time.temporal.TemporalAccessor
    default boolean h(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) qVar).isDateBased();
        }
        return qVar != null && qVar.s(this);
    }

    @Override // j$.time.temporal.m
    default InterfaceC1194b a(long j, j$.time.temporal.s sVar) {
        return AbstractC1196d.s(f(), super.a(j, sVar));
    }

    @Override // j$.time.temporal.TemporalAccessor
    default Object b(j$.time.h hVar) {
        if (hVar == j$.time.temporal.r.f10709a || hVar == j$.time.temporal.r.f10713e || hVar == j$.time.temporal.r.f10712d || hVar == j$.time.temporal.r.f10715g) {
            return null;
        }
        if (hVar == j$.time.temporal.r.f10710b) {
            return f();
        }
        if (hVar == j$.time.temporal.r.f10711c) {
            return j$.time.temporal.b.DAYS;
        }
        return hVar.k(this);
    }

    @Override // j$.time.temporal.n
    default j$.time.temporal.m e(j$.time.temporal.m mVar) {
        return mVar.c(K(), j$.time.temporal.a.EPOCH_DAY);
    }

    default long K() {
        return i(j$.time.temporal.a.EPOCH_DAY);
    }

    @Override // java.lang.Comparable
    /* renamed from: U */
    default int compareTo(InterfaceC1194b interfaceC1194b) {
        int b6 = j$.com.android.tools.r8.a.b(K(), interfaceC1194b.K());
        if (b6 != 0) {
            return b6;
        }
        return ((AbstractC1193a) f()).q().compareTo(interfaceC1194b.f().q());
    }
}
