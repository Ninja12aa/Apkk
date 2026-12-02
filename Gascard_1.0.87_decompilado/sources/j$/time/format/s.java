package j$.time.format;

import j$.time.ZoneId;
import j$.time.chrono.InterfaceC1194b;
import j$.time.temporal.TemporalAccessor;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final TemporalAccessor f10636a;

    /* renamed from: b, reason: collision with root package name */
    public final DateTimeFormatter f10637b;

    /* renamed from: c, reason: collision with root package name */
    public int f10638c;

    public s(TemporalAccessor temporalAccessor, DateTimeFormatter dateTimeFormatter) {
        j$.time.chrono.l lVar = dateTimeFormatter.f10588e;
        if (lVar != null) {
            j$.time.chrono.l lVar2 = (j$.time.chrono.l) temporalAccessor.b(j$.time.temporal.r.f10710b);
            ZoneId zoneId = (ZoneId) temporalAccessor.b(j$.time.temporal.r.f10709a);
            InterfaceC1194b interfaceC1194b = null;
            lVar = Objects.equals(lVar, lVar2) ? null : lVar;
            if (lVar != null) {
                j$.time.chrono.l lVar3 = lVar != null ? lVar : lVar2;
                if (lVar != null) {
                    if (temporalAccessor.h(j$.time.temporal.a.EPOCH_DAY)) {
                        interfaceC1194b = lVar3.G(temporalAccessor);
                    } else if (lVar != j$.time.chrono.s.f10562c || lVar2 != null) {
                        for (j$.time.temporal.a aVar : j$.time.temporal.a.values()) {
                            if (aVar.isDateBased() && temporalAccessor.h(aVar)) {
                                throw new RuntimeException("Unable to apply override chronology '" + lVar + "' because the temporal object being formatted contains date fields but does not represent a whole date: " + temporalAccessor);
                            }
                        }
                    }
                }
                temporalAccessor = new r(interfaceC1194b, temporalAccessor, lVar3, zoneId);
            }
        }
        this.f10636a = temporalAccessor;
        this.f10637b = dateTimeFormatter;
    }

    public final Long a(j$.time.temporal.q qVar) {
        int i6 = this.f10638c;
        TemporalAccessor temporalAccessor = this.f10636a;
        if (i6 <= 0 || temporalAccessor.h(qVar)) {
            return Long.valueOf(temporalAccessor.i(qVar));
        }
        return null;
    }

    public final String toString() {
        return this.f10636a.toString();
    }
}
