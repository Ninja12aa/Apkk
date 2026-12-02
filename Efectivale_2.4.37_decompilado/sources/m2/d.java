package m2;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class d {
    public static int a(int i6) {
        boolean z6;
        if (i6 != 100 && i6 != 102 && i6 != 104) {
            if (i6 == 105) {
                i6 = 105;
            } else {
                z6 = false;
                t1.e.c(z6, "priority %d must be a Priority.PRIORITY_* constant", Integer.valueOf(i6));
                return i6;
            }
        }
        z6 = true;
        t1.e.c(z6, "priority %d must be a Priority.PRIORITY_* constant", Integer.valueOf(i6));
        return i6;
    }

    public static String b(int i6) {
        if (i6 != 100) {
            if (i6 != 102) {
                if (i6 != 104) {
                    if (i6 == 105) {
                        return "PASSIVE";
                    }
                    throw new IllegalArgumentException();
                }
                return "LOW_POWER";
            }
            return "BALANCED_POWER_ACCURACY";
        }
        return "HIGH_ACCURACY";
    }
}
