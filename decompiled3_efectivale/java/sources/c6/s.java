package c6;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class s {
    public static final int a(AtomicInteger atomicInteger, int i6) {
        int i7;
        int i8;
        s5.h.f(atomicInteger, "<this>");
        do {
            i7 = atomicInteger.get();
            if ((i7 & i6) != 0) {
                return 0;
            }
            i8 = i7 | i6;
        } while (!atomicInteger.compareAndSet(i7, i8));
        return i8;
    }
}
