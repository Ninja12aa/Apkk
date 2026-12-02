package j$.time.temporal;

import java.util.Objects;

/* loaded from: classes2.dex */
public interface TemporalAccessor {
    boolean h(q qVar);

    long i(q qVar);

    default u l(q qVar) {
        if (qVar instanceof a) {
            if (!h(qVar)) {
                throw new RuntimeException(j$.time.c.a("Unsupported field: ", qVar));
            }
            return ((a) qVar).f10691b;
        }
        Objects.requireNonNull(qVar, "field");
        return qVar.A(this);
    }

    default int g(q qVar) {
        u l4 = l(qVar);
        if (!l4.d()) {
            throw new RuntimeException("Invalid field " + qVar + " for get() method, use getLong() instead");
        }
        long i6 = i(qVar);
        if (l4.e(i6)) {
            return (int) i6;
        }
        throw new RuntimeException("Invalid value for " + qVar + " (valid values " + l4 + "): " + i6);
    }

    default Object b(j$.time.h hVar) {
        if (hVar == r.f10709a || hVar == r.f10710b || hVar == r.f10711c) {
            return null;
        }
        return hVar.k(this);
    }
}
