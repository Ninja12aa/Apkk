package j$.time.temporal;

import j$.time.ZoneId;
import j$.time.ZoneOffset;

/* loaded from: classes2.dex */
public final /* synthetic */ class n implements r, l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13216a;

    public /* synthetic */ n(int i9) {
        this.f13216a = i9;
    }

    @Override // j$.time.temporal.l
    public Temporal c(Temporal temporal) {
        a aVar = a.DAY_OF_MONTH;
        return temporal.b(temporal.l(aVar).d(), aVar);
    }

    @Override // j$.time.temporal.r
    public Object j(TemporalAccessor temporalAccessor) {
        switch (this.f13216a) {
            case 1:
                return (ZoneId) temporalAccessor.a(q.f13217a);
            case 2:
                return (j$.time.chrono.l) temporalAccessor.a(q.f13218b);
            case 3:
                return (TemporalUnit) temporalAccessor.a(q.f13219c);
            case 4:
                a aVar = a.OFFSET_SECONDS;
                if (temporalAccessor.f(aVar)) {
                    return ZoneOffset.h0(temporalAccessor.i(aVar));
                }
                return null;
            case 5:
                ZoneId zoneId = (ZoneId) temporalAccessor.a(q.f13217a);
                return zoneId != null ? zoneId : (ZoneId) temporalAccessor.a(q.f13220d);
            case 6:
                a aVar2 = a.EPOCH_DAY;
                if (temporalAccessor.f(aVar2)) {
                    return j$.time.h.n0(temporalAccessor.g(aVar2));
                }
                return null;
            default:
                a aVar3 = a.NANO_OF_DAY;
                if (temporalAccessor.f(aVar3)) {
                    return j$.time.l.g0(temporalAccessor.g(aVar3));
                }
                return null;
        }
    }

    public String toString() {
        switch (this.f13216a) {
            case 1:
                return "ZoneId";
            case 2:
                return "Chronology";
            case 3:
                return "Precision";
            case 4:
                return "ZoneOffset";
            case 5:
                return "Zone";
            case 6:
                return "LocalDate";
            case 7:
                return "LocalTime";
            default:
                return super.toString();
        }
    }
}
