package ea;

import aa.k;
import ea.b;
import java.util.NoSuchElementException;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public abstract class g extends f {
    public static int b(int i10, int i11) {
        return i10 < i11 ? i11 : i10;
    }

    public static int c(int i10, int i11) {
        return i10 > i11 ? i11 : i10;
    }

    public static long d(long j10, long j11) {
        return j10 > j11 ? j11 : j10;
    }

    public static int e(int i10, int i11, int i12) {
        if (i11 <= i12) {
            return i10 < i11 ? i11 : i10 > i12 ? i12 : i10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i12 + " is less than minimum " + i11 + '.');
    }

    public static b f(int i10, int i11) {
        return b.f27365d.a(i10, i11, -1);
    }

    public static int g(d dVar, ca.c cVar) {
        k.f(dVar, "<this>");
        k.f(cVar, "random");
        try {
            return ca.d.d(cVar, dVar);
        } catch (IllegalArgumentException e10) {
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    public static b h(b bVar, int i10) {
        k.f(bVar, "<this>");
        f.a(i10 > 0, Integer.valueOf(i10));
        b.a aVar = b.f27365d;
        int o10 = bVar.o();
        int q10 = bVar.q();
        if (bVar.s() <= 0) {
            i10 = -i10;
        }
        return aVar.a(o10, q10, i10);
    }

    public static d i(int i10, int i11) {
        return i11 <= Integer.MIN_VALUE ? d.f27373e.a() : new d(i10, i11 - 1);
    }
}
