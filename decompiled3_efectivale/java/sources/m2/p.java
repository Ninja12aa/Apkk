package m2;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class p {
    public static int a(int i6) {
        boolean z6;
        if (i6 != 0 && i6 != 1) {
            if (i6 == 2) {
                i6 = 2;
            } else {
                z6 = false;
                t1.e.c(z6, "granularity %d must be a Granularity.GRANULARITY_* constant", Integer.valueOf(i6));
                return i6;
            }
        }
        z6 = true;
        t1.e.c(z6, "granularity %d must be a Granularity.GRANULARITY_* constant", Integer.valueOf(i6));
        return i6;
    }

    public static String b(int i6) {
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 == 2) {
                    return "GRANULARITY_FINE";
                }
                throw new IllegalArgumentException();
            }
            return "GRANULARITY_COARSE";
        }
        return "GRANULARITY_PERMISSION_LEVEL";
    }
}
