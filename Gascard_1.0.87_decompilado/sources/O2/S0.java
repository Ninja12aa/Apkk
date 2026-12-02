package O2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class S0 {
    public static void a(int i6, int i7) {
        String a6;
        if (i6 >= 0 && i6 < i7) {
            return;
        }
        if (i6 >= 0) {
            if (i7 < 0) {
                StringBuilder sb = new StringBuilder(String.valueOf(i7).length() + 15);
                sb.append("negative size: ");
                sb.append(i7);
                throw new IllegalArgumentException(sb.toString());
            }
            a6 = T0.a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i6), Integer.valueOf(i7));
        } else {
            a6 = T0.a("%s (%s) must not be negative", "index", Integer.valueOf(i6));
        }
        throw new IndexOutOfBoundsException(a6);
    }

    public static void b(int i6, int i7, int i8) {
        String c6;
        if (i6 >= 0 && i7 >= i6 && i7 <= i8) {
            return;
        }
        if (i6 >= 0 && i6 <= i8) {
            if (i7 >= 0 && i7 <= i8) {
                c6 = T0.a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i7), Integer.valueOf(i6));
            } else {
                c6 = c("end index", i7, i8);
            }
        } else {
            c6 = c("start index", i6, i8);
        }
        throw new IndexOutOfBoundsException(c6);
    }

    public static String c(String str, int i6, int i7) {
        if (i6 < 0) {
            return T0.a("%s (%s) must not be negative", str, Integer.valueOf(i6));
        }
        if (i7 >= 0) {
            return T0.a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i6), Integer.valueOf(i7));
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i7).length() + 15);
        sb.append("negative size: ");
        sb.append(i7);
        throw new IllegalArgumentException(sb.toString());
    }
}
