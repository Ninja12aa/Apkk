package j$.time.chrono;

import io.sentry.protocol.User;
import j$.time.Instant;
import j$.time.LocalDateTime;
import j$.time.ZoneId;
import j$.time.temporal.TemporalAccessor;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;

/* loaded from: classes2.dex */
public interface l extends Comparable {
    m B(int i6);

    int C(m mVar, int i6);

    InterfaceC1194b G(TemporalAccessor temporalAccessor);

    InterfaceC1194b M();

    InterfaceC1194b Q(int i6, int i7, int i8);

    InterfaceC1194b S(Map map, j$.time.format.x xVar);

    ChronoZonedDateTime T(Instant instant, ZoneId zoneId);

    boolean equals(Object obj);

    int hashCode();

    InterfaceC1194b p(long j);

    String q();

    String toString();

    String u();

    InterfaceC1194b v(int i6, int i7);

    j$.time.temporal.u y(j$.time.temporal.a aVar);

    List z();

    static l r(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        l lVar = (l) temporalAccessor.b(j$.time.temporal.r.f10710b);
        s sVar = s.f10562c;
        if (lVar != null) {
            return lVar;
        }
        Objects.requireNonNull(sVar, "defaultObj");
        return sVar;
    }

    static l of(String str) {
        ConcurrentHashMap concurrentHashMap = AbstractC1193a.f10530a;
        Objects.requireNonNull(str, User.JsonKeys.ID);
        while (true) {
            ConcurrentHashMap concurrentHashMap2 = AbstractC1193a.f10530a;
            l lVar = (l) concurrentHashMap2.get(str);
            if (lVar == null) {
                lVar = (l) AbstractC1193a.f10531b.get(str);
            }
            if (lVar != null) {
                return lVar;
            }
            if (concurrentHashMap2.get("ISO") != null) {
                Iterator it = ServiceLoader.load(l.class).iterator();
                while (it.hasNext()) {
                    l lVar2 = (l) it.next();
                    if (str.equals(lVar2.q()) || str.equals(lVar2.u())) {
                        return lVar2;
                    }
                }
                throw new RuntimeException("Unknown chronology: ".concat(str));
            }
            o oVar = o.f10547l;
            oVar.getClass();
            AbstractC1193a.A(oVar, "Hijrah-umalqura");
            v vVar = v.f10565c;
            vVar.getClass();
            AbstractC1193a.A(vVar, "Japanese");
            A a6 = A.f10519c;
            a6.getClass();
            AbstractC1193a.A(a6, "Minguo");
            G g6 = G.f10526c;
            g6.getClass();
            AbstractC1193a.A(g6, "ThaiBuddhist");
            try {
                for (AbstractC1193a abstractC1193a : Arrays.asList(new AbstractC1193a[0])) {
                    if (!abstractC1193a.q().equals("ISO")) {
                        AbstractC1193a.A(abstractC1193a, abstractC1193a.q());
                    }
                }
                s sVar = s.f10562c;
                sVar.getClass();
                AbstractC1193a.A(sVar, "ISO");
            } catch (Throwable th) {
                throw new ServiceConfigurationError(th.getMessage(), th);
            }
        }
    }

    default InterfaceC1197e H(LocalDateTime localDateTime) {
        try {
            return G(localDateTime).L(j$.time.k.F(localDateTime));
        } catch (j$.time.b e5) {
            throw new RuntimeException("Unable to obtain ChronoLocalDateTime from TemporalAccessor: " + LocalDateTime.class, e5);
        }
    }
}
