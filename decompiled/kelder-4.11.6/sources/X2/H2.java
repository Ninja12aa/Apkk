package X2;

/* loaded from: classes.dex */
public abstract class H2 {
    public static int a(int i5) {
        if (i5 == 0) {
            return 0;
        }
        if (i5 == 90) {
            return 1;
        }
        if (i5 == 180) {
            return 2;
        }
        if (i5 == 270) {
            return 3;
        }
        throw new IllegalArgumentException(android.support.v4.media.session.a.l(i5, "Invalid rotation: "));
    }
}
