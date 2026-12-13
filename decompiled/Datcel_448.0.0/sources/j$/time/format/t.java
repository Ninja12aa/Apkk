package j$.time.format;

import j$.time.ZoneId;
import j$.time.chrono.InterfaceC0837b;
import j$.time.temporal.TemporalAccessor;
import java.util.Locale;
import java.util.Objects;

/* loaded from: classes2.dex */
final class t {

    /* renamed from: a, reason: collision with root package name */
    private TemporalAccessor f13146a;

    /* renamed from: b, reason: collision with root package name */
    private DateTimeFormatter f13147b;

    /* renamed from: c, reason: collision with root package name */
    private int f13148c;

    t(TemporalAccessor temporalAccessor, DateTimeFormatter dateTimeFormatter) {
        j$.time.chrono.l a2 = dateTimeFormatter.a();
        if (a2 != null) {
            j$.time.chrono.l lVar = (j$.time.chrono.l) temporalAccessor.a(j$.time.temporal.q.a());
            ZoneId zoneId = (ZoneId) temporalAccessor.a(j$.time.temporal.q.g());
            InterfaceC0837b interfaceC0837b = null;
            a2 = Objects.equals(a2, lVar) ? null : a2;
            if (a2 != null) {
                j$.time.chrono.l lVar2 = a2 != null ? a2 : lVar;
                if (a2 != null) {
                    if (temporalAccessor.f(j$.time.temporal.a.EPOCH_DAY)) {
                        interfaceC0837b = lVar2.u(temporalAccessor);
                    } else if (a2 != j$.time.chrono.s.f13071d || lVar != null) {
                        for (j$.time.temporal.a aVar : j$.time.temporal.a.values()) {
                            if (aVar.V() && temporalAccessor.f(aVar)) {
                                throw new j$.time.c("Unable to apply override chronology '" + a2 + "' because the temporal object being formatted contains date fields but does not represent a whole date: " + temporalAccessor);
                            }
                        }
                    }
                }
                temporalAccessor = new s(interfaceC0837b, temporalAccessor, lVar2, zoneId);
            }
        }
        this.f13146a = temporalAccessor;
        this.f13147b = dateTimeFormatter;
    }

    final TemporalAccessor d() {
        return this.f13146a;
    }

    final Locale c() {
        return this.f13147b.c();
    }

    final w b() {
        return this.f13147b.b();
    }

    final void g() {
        this.f13148c++;
    }

    final void a() {
        this.f13148c--;
    }

    final Object f(C0846a c0846a) {
        TemporalAccessor temporalAccessor = this.f13146a;
        Object a2 = temporalAccessor.a(c0846a);
        if (a2 != null || this.f13148c != 0) {
            return a2;
        }
        throw new j$.time.c("Unable to extract " + c0846a + " from temporal " + temporalAccessor);
    }

    final Long e(j$.time.temporal.p pVar) {
        int i9 = this.f13148c;
        TemporalAccessor temporalAccessor = this.f13146a;
        if (i9 <= 0 || temporalAccessor.f(pVar)) {
            return Long.valueOf(temporalAccessor.g(pVar));
        }
        return null;
    }

    public final String toString() {
        return this.f13146a.toString();
    }
}
