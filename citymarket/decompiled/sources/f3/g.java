package f3;

/* loaded from: classes.dex */
public abstract class g {
    public static int a(String str) {
        if (str.equalsIgnoreCase("small")) {
            return 4;
        }
        if (str.equalsIgnoreCase("medium")) {
            return 3;
        }
        return (str.equalsIgnoreCase("actualsize") || str.equalsIgnoreCase("actual")) ? 1 : 2;
    }

    public static int b(double d10) {
        int ceil;
        if (d10 >= 1 && (ceil = (int) Math.ceil((d10 * 0.2629d) + 2.2807d)) >= 1) {
            return ceil;
        }
        return 1;
    }

    public static int c(int i10, int i11) {
        return Math.max(i10, i11);
    }
}
