package j$.time.temporal;

import j$.util.Objects;

/* loaded from: classes2.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    public static final j$.time.format.a f12305a = new j$.time.format.a(1);

    /* renamed from: b, reason: collision with root package name */
    public static final j$.time.format.a f12306b = new j$.time.format.a(2);

    /* renamed from: c, reason: collision with root package name */
    public static final j$.time.format.a f12307c = new j$.time.format.a(3);

    /* renamed from: d, reason: collision with root package name */
    public static final j$.time.format.a f12308d = new j$.time.format.a(4);

    /* renamed from: e, reason: collision with root package name */
    public static final j$.time.format.a f12309e = new j$.time.format.a(5);

    /* renamed from: f, reason: collision with root package name */
    public static final j$.time.format.a f12310f = new j$.time.format.a(6);

    /* renamed from: g, reason: collision with root package name */
    public static final j$.time.format.a f12311g = new j$.time.format.a(7);

    public static u d(n nVar, q qVar) {
        if (qVar instanceof a) {
            if (!nVar.e(qVar)) {
                throw new RuntimeException(j$.time.b.a("Unsupported field: ", qVar));
            }
            return ((a) qVar).f12287b;
        }
        Objects.requireNonNull(qVar, "field");
        return qVar.i(nVar);
    }

    public static int a(n nVar, q qVar) {
        u j6 = nVar.j(qVar);
        if (j6.f12312a < -2147483648L || j6.f12315d > 2147483647L) {
            throw new RuntimeException("Invalid field " + qVar + " for get() method, use getLong() instead");
        }
        long v6 = nVar.v(qVar);
        if (j6.d(v6)) {
            return (int) v6;
        }
        throw new RuntimeException("Invalid value for " + qVar + " (valid values " + j6 + "): " + v6);
    }

    public static Object c(n nVar, j$.time.format.a aVar) {
        if (aVar == f12305a || aVar == f12306b || aVar == f12307c) {
            return null;
        }
        return aVar.a(nVar);
    }

    public static m b(m mVar, long j6, s sVar) {
        long j7;
        if (j6 == Long.MIN_VALUE) {
            mVar = mVar.d(Long.MAX_VALUE, sVar);
            j7 = 1;
        } else {
            j7 = -j6;
        }
        return mVar.d(j7, sVar);
    }
}
