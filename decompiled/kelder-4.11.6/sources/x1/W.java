package x1;

/* loaded from: classes.dex */
public abstract /* synthetic */ class W {
    public static int a(int i5, String str, int i6) {
        return (str.hashCode() + i5) * i6;
    }

    public static /* synthetic */ int b(String str) {
        if (str == null) {
            throw new NullPointerException("Name is null");
        }
        if (str.equals("NONE")) {
            return 1;
        }
        if (str.equals("ON")) {
            return 2;
        }
        if (str.equals("AUTO")) {
            return 3;
        }
        if (str.equals("ALWAYS")) {
            return 4;
        }
        throw new IllegalArgumentException("No enum constant com.apparence.camerawesome.models.FlashMode.".concat(str));
    }
}
