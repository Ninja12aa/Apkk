package m5;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class c {
    private static final int a(int i6, int i7, int i8) {
        return c(c(i6, i8) - c(i7, i8), i8);
    }

    public static final int b(int i6, int i7, int i8) {
        if (i8 > 0) {
            if (i6 < i7) {
                return i7 - a(i7, i6, i8);
            }
        } else if (i8 < 0) {
            if (i6 > i7) {
                return i7 + a(i6, i7, -i8);
            }
        } else {
            throw new IllegalArgumentException("Step is zero.");
        }
        return i7;
    }

    private static final int c(int i6, int i7) {
        int i8 = i6 % i7;
        if (i8 >= 0) {
            return i8;
        }
        return i8 + i7;
    }
}
