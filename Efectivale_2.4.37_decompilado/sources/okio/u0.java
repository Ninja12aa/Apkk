package okio;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class u0 {

    /* renamed from: a, reason: collision with root package name */
    public static final u0 f14254a = new u0();

    /* renamed from: b, reason: collision with root package name */
    private static final int f14255b = 65536;

    /* renamed from: c, reason: collision with root package name */
    private static final t0 f14256c = new t0(new byte[0], 0, 0, false, false);

    /* renamed from: d, reason: collision with root package name */
    private static final int f14257d;

    /* renamed from: e, reason: collision with root package name */
    private static final AtomicReference[] f14258e;

    static {
        int highestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f14257d = highestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[highestOneBit];
        for (int i6 = 0; i6 < highestOneBit; i6++) {
            atomicReferenceArr[i6] = new AtomicReference();
        }
        f14258e = atomicReferenceArr;
    }

    private u0() {
    }

    private final AtomicReference a() {
        return f14258e[(int) (Thread.currentThread().getId() & (f14257d - 1))];
    }

    public static final void b(t0 t0Var) {
        int i6;
        s5.h.f(t0Var, "segment");
        if (t0Var.f14251f == null && t0Var.f14252g == null) {
            if (!t0Var.f14249d) {
                AtomicReference a7 = f14254a.a();
                t0 t0Var2 = f14256c;
                t0 t0Var3 = (t0) a7.getAndSet(t0Var2);
                if (t0Var3 == t0Var2) {
                    return;
                }
                if (t0Var3 != null) {
                    i6 = t0Var3.f14248c;
                } else {
                    i6 = 0;
                }
                if (i6 >= f14255b) {
                    a7.set(t0Var3);
                    return;
                }
                t0Var.f14251f = t0Var3;
                t0Var.f14247b = 0;
                t0Var.f14248c = i6 + 8192;
                a7.set(t0Var);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    public static final t0 c() {
        AtomicReference a7 = f14254a.a();
        t0 t0Var = f14256c;
        t0 t0Var2 = (t0) a7.getAndSet(t0Var);
        if (t0Var2 == t0Var) {
            return new t0();
        }
        if (t0Var2 == null) {
            a7.set(null);
            return new t0();
        }
        a7.set(t0Var2.f14251f);
        t0Var2.f14251f = null;
        t0Var2.f14248c = 0;
        return t0Var2;
    }
}
