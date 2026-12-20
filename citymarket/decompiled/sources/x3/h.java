package x3;

/* loaded from: classes.dex */
public abstract class h {
    public static int a(int i10, int i11, int i12) {
        return i10 < i11 ? i11 : i10 > i12 ? i12 : i10;
    }

    public static float b(float f10, float f11) {
        return f10 * (f11 / 100.0f);
    }

    public static boolean c(int i10, int i11, int i12) {
        return i10 >= i11 && i10 <= i12;
    }

    public static int d(float f10) {
        return (int) (f10 + 0.5f);
    }
}
