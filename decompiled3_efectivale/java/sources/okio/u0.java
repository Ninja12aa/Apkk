package okio;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class u0 {

    /* renamed from: a, reason: collision with root package name */
    public static final u0 f14251a = new u0();

    /* renamed from: b, reason: collision with root package name */
    private static final int f14252b = 65536;

    /* renamed from: c, reason: collision with root package name */
    private static final t0 f14253c = new t0(new byte[0], 0, 0, false, false);

    /* renamed from: d, reason: collision with root package name */
    private static final int f14254d;

    /* renamed from: e, reason: collision with root package name */
    private static final AtomicReference[] f14255e;

    static {
        int highestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f14254d = highestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[highestOneBit];
        for (int i6 = 0; i6 < highestOneBit; i6++) {
            atomicReferenceArr[i6] = new AtomicReference();
        }
        f14255e = atomicReferenceArr;
    }

    private u0() {
    }

    private final AtomicReference a() {
        return f14255e[(int) (Thread.currentThread().getId() & (f14254d - 1))];
    }

    public static final void b(t0 t0Var) {
        int i6;
        s5.h.f(t0Var, "segment");
        if (t0Var.f14248f == null && t0Var.f14249g == null) {
            if (!t0Var.f14246d) {
                AtomicReference a7 = f14251a.a();
                t0 t0Var2 = f14253c;
                t0 t0Var3 = (t0) a7.getAndSet(t0Var2);
                if (t0Var3 == t0Var2) {
                    return;
                }
                if (t0Var3 != null) {
                    i6 = t0Var3.f14245c;
                } else {
                    i6 = 0;
                }
                if (i6 >= f14252b) {
                    a7.set(t0Var3);
                    return;
                }
                t0Var.f14248f = t0Var3;
                t0Var.f14244b = 0;
                t0Var.f14245c = i6 + 8192;
                a7.set(t0Var);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    public static final t0 c() {
        AtomicReference a7 = f14251a.a();
        t0 t0Var = f14253c;
        t0 t0Var2 = (t0) a7.getAndSet(t0Var);
        if (t0Var2 == t0Var) {
            return new t0();
        }
        if (t0Var2 == null) {
            a7.set(null);
            return new t0();
        }
        a7.set(t0Var2.f14248f);
        t0Var2.f14248f = null;
        t0Var2.f14245c = 0;
        return t0Var2;
    }
}
