package j$.time.format;

import j$.time.ZoneId;
import j$.time.chrono.InterfaceC0837b;
import j$.time.temporal.TemporalAccessor;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes2.dex */
final class s implements TemporalAccessor {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ InterfaceC0837b f13142a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ TemporalAccessor f13143b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ j$.time.chrono.l f13144c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ ZoneId f13145d;

    s(InterfaceC0837b interfaceC0837b, TemporalAccessor temporalAccessor, j$.time.chrono.l lVar, ZoneId zoneId) {
        this.f13142a = interfaceC0837b;
        this.f13143b = temporalAccessor;
        this.f13144c = lVar;
        this.f13145d = zoneId;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean f(j$.time.temporal.p pVar) {
        InterfaceC0837b interfaceC0837b = this.f13142a;
        if (interfaceC0837b != null && pVar.V()) {
            return interfaceC0837b.f(pVar);
        }
        return this.f13143b.f(pVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.t l(j$.time.temporal.p pVar) {
        InterfaceC0837b interfaceC0837b = this.f13142a;
        if (interfaceC0837b != null && pVar.V()) {
            return interfaceC0837b.l(pVar);
        }
        return this.f13143b.l(pVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long g(j$.time.temporal.p pVar) {
        InterfaceC0837b interfaceC0837b = this.f13142a;
        if (interfaceC0837b != null && pVar.V()) {
            return interfaceC0837b.g(pVar);
        }
        return this.f13143b.g(pVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object a(j$.time.temporal.r rVar) {
        if (rVar == j$.time.temporal.q.a()) {
            return this.f13144c;
        }
        if (rVar == j$.time.temporal.q.g()) {
            return this.f13145d;
        }
        if (rVar == j$.time.temporal.q.e()) {
            return this.f13143b.a(rVar);
        }
        return rVar.j(this);
    }

    public final String toString() {
        String str;
        String str2 = StringUtils.EMPTY;
        j$.time.chrono.l lVar = this.f13144c;
        if (lVar != null) {
            str = " with chronology " + lVar;
        } else {
            str = StringUtils.EMPTY;
        }
        ZoneId zoneId = this.f13145d;
        if (zoneId != null) {
            str2 = " with zone " + zoneId;
        }
        return this.f13143b + str + str2;
    }
}
