package c6;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
