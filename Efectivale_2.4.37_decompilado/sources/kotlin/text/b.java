package kotlin.text;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class b {
    public static int a(int i6) {
        if (2 <= i6 && i6 < 37) {
            return i6;
        }
        throw new IllegalArgumentException("radix " + i6 + " was not in valid range " + new v5.c(2, 36));
    }

    public static final int b(char c7, int i6) {
        return Character.digit((int) c7, i6);
    }

    public static final boolean c(char c7) {
        if (!Character.isWhitespace(c7) && !Character.isSpaceChar(c7)) {
            return false;
        }
        return true;
    }
}
