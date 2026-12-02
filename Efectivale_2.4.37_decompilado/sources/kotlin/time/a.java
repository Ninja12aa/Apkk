package kotlin.time;

import s5.f;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a implements Comparable {

    /* renamed from: b, reason: collision with root package name */
    public static final C0147a f13390b = new C0147a(null);

    /* renamed from: e, reason: collision with root package name */
    private static final long f13391e = a(0);

    /* renamed from: f, reason: collision with root package name */
    private static final long f13392f;

    /* renamed from: g, reason: collision with root package name */
    private static final long f13393g;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: kotlin.time.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0147a {
        public /* synthetic */ C0147a(f fVar) {
            this();
        }

        private C0147a() {
        }
    }

    static {
        long b7;
        long b8;
        b7 = c.b(4611686018427387903L);
        f13392f = b7;
        b8 = c.b(-4611686018427387903L);
        f13393g = b8;
    }

    public static long a(long j6) {
        if (b.a()) {
            if (h(j6)) {
                long e6 = e(j6);
                if (-4611686018426999999L <= e6 && e6 < 4611686018427000000L) {
                    return j6;
                }
                throw new AssertionError(e(j6) + " ns is out of nanoseconds range");
            }
            long e7 = e(j6);
            if (-4611686018427387903L <= e7 && e7 < 4611686018427387904L) {
                long e8 = e(j6);
                if (-4611686018426L <= e8) {
                    if (e8 >= 4611686018427L) {
                        return j6;
                    }
                    throw new AssertionError(e(j6) + " ms is denormalized");
                }
                return j6;
            }
            throw new AssertionError(e(j6) + " ms is out of milliseconds range");
        }
        return j6;
    }

    public static final long b(long j6) {
        if (g(j6) && f(j6)) {
            return e(j6);
        }
        return l(j6, d.f13398g);
    }

    public static final long c(long j6) {
        return l(j6, d.f13399h);
    }

    private static final d d(long j6) {
        if (h(j6)) {
            return d.f13396e;
        }
        return d.f13398g;
    }

    private static final long e(long j6) {
        return j6 >> 1;
    }

    public static final boolean f(long j6) {
        return !i(j6);
    }

    private static final boolean g(long j6) {
        if ((((int) j6) & 1) == 1) {
            return true;
        }
        return false;
    }

    private static final boolean h(long j6) {
        if ((((int) j6) & 1) == 0) {
            return true;
        }
        return false;
    }

    public static final boolean i(long j6) {
        if (j6 != f13392f && j6 != f13393g) {
            return false;
        }
        return true;
    }

    public static final boolean j(long j6) {
        if (j6 < 0) {
            return true;
        }
        return false;
    }

    public static final boolean k(long j6) {
        if (j6 > 0) {
            return true;
        }
        return false;
    }

    public static final long l(long j6, d dVar) {
        h.f(dVar, "unit");
        if (j6 == f13392f) {
            return Long.MAX_VALUE;
        }
        if (j6 == f13393g) {
            return Long.MIN_VALUE;
        }
        return e.a(e(j6), d(j6), dVar);
    }
}
