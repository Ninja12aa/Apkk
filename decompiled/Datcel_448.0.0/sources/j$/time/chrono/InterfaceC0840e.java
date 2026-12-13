package j$.time.chrono;

import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import java.util.Objects;
import org.apache.tika.mime.MimeTypesReaderMetKeys;

/* renamed from: j$.time.chrono.e, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public interface InterfaceC0840e extends Temporal, j$.time.temporal.l, Comparable {
    ChronoZonedDateTime I(ZoneId zoneId);

    j$.time.l o();

    InterfaceC0837b p();

    default l h() {
        return p().h();
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    default InterfaceC0840e e(long j9, ChronoUnit chronoUnit) {
        return C0842g.s(h(), super.e(j9, chronoUnit));
    }

    @Override // j$.time.temporal.TemporalAccessor
    default Object a(j$.time.temporal.r rVar) {
        if (rVar == j$.time.temporal.q.g() || rVar == j$.time.temporal.q.f() || rVar == j$.time.temporal.q.d()) {
            return null;
        }
        if (rVar == j$.time.temporal.q.c()) {
            return o();
        }
        if (rVar == j$.time.temporal.q.a()) {
            return h();
        }
        if (rVar == j$.time.temporal.q.e()) {
            return ChronoUnit.NANOS;
        }
        return rVar.j(this);
    }

    @Override // j$.time.temporal.l
    default Temporal c(Temporal temporal) {
        return temporal.b(p().w(), j$.time.temporal.a.EPOCH_DAY).b(o().o0(), j$.time.temporal.a.NANO_OF_DAY);
    }

    default long b0(ZoneOffset zoneOffset) {
        Objects.requireNonNull(zoneOffset, MimeTypesReaderMetKeys.MATCH_OFFSET_ATTR);
        return ((p().w() * 86400) + o().p0()) - zoneOffset.e0();
    }

    @Override // java.lang.Comparable
    /* renamed from: Z */
    default int compareTo(InterfaceC0840e interfaceC0840e) {
        int compareTo = p().compareTo(interfaceC0840e.p());
        return (compareTo == 0 && (compareTo = o().compareTo(interfaceC0840e.o())) == 0) ? ((AbstractC0836a) h()).t().compareTo(interfaceC0840e.h().t()) : compareTo;
    }
}
