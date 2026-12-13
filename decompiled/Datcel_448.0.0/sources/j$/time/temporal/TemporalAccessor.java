package j$.time.temporal;

import java.util.Objects;

/* loaded from: classes2.dex */
public interface TemporalAccessor {
    boolean f(p pVar);

    long g(p pVar);

    default t l(p pVar) {
        if (!(pVar instanceof a)) {
            Objects.requireNonNull(pVar, "field");
            return pVar.K(this);
        }
        if (f(pVar)) {
            return ((a) pVar).C();
        }
        throw new s(j$.time.d.a("Unsupported field: ", pVar));
    }

    default int i(p pVar) {
        t l = l(pVar);
        if (!l.h()) {
            throw new s("Invalid field " + pVar + " for get() method, use getLong() instead");
        }
        long g2 = g(pVar);
        if (l.i(g2)) {
            return (int) g2;
        }
        throw new j$.time.c("Invalid value for " + pVar + " (valid values " + l + "): " + g2);
    }

    default Object a(r rVar) {
        if (rVar == q.f13217a || rVar == q.f13218b || rVar == q.f13219c) {
            return null;
        }
        return rVar.j(this);
    }
}
