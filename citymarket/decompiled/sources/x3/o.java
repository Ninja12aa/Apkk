package x3;

/* loaded from: classes.dex */
public abstract class o {
    public static boolean a(Integer num, Integer num2) {
        return num != null ? num.equals(num2) : num2 == null;
    }

    public static boolean b(Integer num) {
        return (num == null || num.intValue() == 0) ? false : true;
    }
}
