package j$.time.format;

import j$.time.ZoneId;
import j$.time.chrono.InterfaceC1194b;
import j$.time.temporal.TemporalAccessor;

/* loaded from: classes2.dex */
public final class r implements TemporalAccessor {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1194b f10632a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TemporalAccessor f10633b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j$.time.chrono.l f10634c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ZoneId f10635d;

    public r(InterfaceC1194b interfaceC1194b, TemporalAccessor temporalAccessor, j$.time.chrono.l lVar, ZoneId zoneId) {
        this.f10632a = interfaceC1194b;
        this.f10633b = temporalAccessor;
        this.f10634c = lVar;
        this.f10635d = zoneId;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean h(j$.time.temporal.q qVar) {
        InterfaceC1194b interfaceC1194b = this.f10632a;
        if (interfaceC1194b != null && qVar.isDateBased()) {
            return interfaceC1194b.h(qVar);
        }
        return this.f10633b.h(qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.u l(j$.time.temporal.q qVar) {
        InterfaceC1194b interfaceC1194b = this.f10632a;
        if (interfaceC1194b != null && qVar.isDateBased()) {
            return interfaceC1194b.l(qVar);
        }
        return this.f10633b.l(qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long i(j$.time.temporal.q qVar) {
        InterfaceC1194b interfaceC1194b = this.f10632a;
        if (interfaceC1194b != null && qVar.isDateBased()) {
            return interfaceC1194b.i(qVar);
        }
        return this.f10633b.i(qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object b(j$.time.h hVar) {
        if (hVar == j$.time.temporal.r.f10710b) {
            return this.f10634c;
        }
        if (hVar == j$.time.temporal.r.f10709a) {
            return this.f10635d;
        }
        if (hVar == j$.time.temporal.r.f10711c) {
            return this.f10633b.b(hVar);
        }
        return hVar.k(this);
    }

    public final String toString() {
        String str;
        String str2 = "";
        j$.time.chrono.l lVar = this.f10634c;
        if (lVar != null) {
            str = " with chronology " + lVar;
        } else {
            str = "";
        }
        ZoneId zoneId = this.f10635d;
        if (zoneId != null) {
            str2 = " with zone " + zoneId;
        }
        return this.f10633b + str + str2;
    }
}
