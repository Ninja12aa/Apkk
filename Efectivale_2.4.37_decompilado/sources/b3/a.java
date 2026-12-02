package b3;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a {
    public static float a(float f6, float f7, float f8, float f9) {
        return (float) Math.hypot(f8 - f6, f9 - f7);
    }

    public static float b(float f6, float f7, float f8, float f9, float f10, float f11) {
        return d(a(f6, f7, f8, f9), a(f6, f7, f10, f9), a(f6, f7, f10, f11), a(f6, f7, f8, f11));
    }

    public static float c(float f6, float f7, float f8) {
        return ((1.0f - f8) * f6) + (f8 * f7);
    }

    private static float d(float f6, float f7, float f8, float f9) {
        if (f6 > f7 && f6 > f8 && f6 > f9) {
            return f6;
        }
        if (f7 > f8 && f7 > f9) {
            return f7;
        }
        if (f8 > f9) {
            return f8;
        }
        return f9;
    }
}
