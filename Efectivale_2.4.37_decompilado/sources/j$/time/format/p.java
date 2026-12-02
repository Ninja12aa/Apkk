package j$.time.format;

import j$.time.ZoneId;
import j$.util.Objects;

/* loaded from: classes2.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final j$.time.temporal.n f12243a;

    /* renamed from: b, reason: collision with root package name */
    public final DateTimeFormatter f12244b;

    /* renamed from: c, reason: collision with root package name */
    public int f12245c;

    public p(j$.time.temporal.n nVar, DateTimeFormatter dateTimeFormatter) {
        j$.time.chrono.m mVar = dateTimeFormatter.f12206d;
        if (mVar != null) {
            j$.time.chrono.m mVar2 = (j$.time.chrono.m) nVar.k(j$.time.temporal.r.f12309b);
            ZoneId zoneId = (ZoneId) nVar.k(j$.time.temporal.r.f12308a);
            j$.time.chrono.b bVar = null;
            mVar = Objects.equals(mVar, mVar2) ? null : mVar;
            Objects.equals(null, zoneId);
            if (mVar != null) {
                j$.time.chrono.m mVar3 = mVar != null ? mVar : mVar2;
                if (mVar != null) {
                    if (nVar.e(j$.time.temporal.a.EPOCH_DAY)) {
                        bVar = mVar3.s(nVar);
                    } else if (mVar != j$.time.chrono.t.f12181c || mVar2 != null) {
                        for (j$.time.temporal.a aVar : j$.time.temporal.a.values()) {
                            if (aVar.isDateBased() && nVar.e(aVar)) {
                                throw new RuntimeException("Unable to apply override chronology '" + mVar + "' because the temporal object being formatted contains date fields but does not represent a whole date: " + nVar);
                            }
                        }
                    }
                }
                nVar = new o(bVar, nVar, mVar3, zoneId);
            }
        }
        this.f12243a = nVar;
        this.f12244b = dateTimeFormatter;
    }

    public final Long a(j$.time.temporal.q qVar) {
        int i6 = this.f12245c;
        j$.time.temporal.n nVar = this.f12243a;
        if (i6 <= 0 || nVar.e(qVar)) {
            return Long.valueOf(nVar.v(qVar));
        }
        return null;
    }

    public final String toString() {
        return this.f12243a.toString();
    }
}
