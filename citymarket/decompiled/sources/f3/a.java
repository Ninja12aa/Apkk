package f3;

/* loaded from: classes.dex */
public abstract class a {
    public static int a(String str) {
        if ("Above Text".equals(str)) {
            return 48;
        }
        if ("Below Text".equals(str)) {
            return 80;
        }
        if ("Before Text".equals(str)) {
            return 8388611;
        }
        if ("After Text".equals(str)) {
            return 8388613;
        }
        return "Behind Text".equals(str) ? 17 : 0;
    }

    public static int b(String str, int i10) {
        return "Platform Default".equalsIgnoreCase(str) ? i10 : a(str);
    }
}
