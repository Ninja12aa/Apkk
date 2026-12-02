package io.reactivex.internal.util;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class Pow2 {
    private Pow2() {
        throw new IllegalStateException("No instances!");
    }

    public static boolean isPowerOfTwo(int i6) {
        if ((i6 & (i6 - 1)) == 0) {
            return true;
        }
        return false;
    }

    public static int roundToPowerOfTwo(int i6) {
        return 1 << (32 - Integer.numberOfLeadingZeros(i6 - 1));
    }
}
