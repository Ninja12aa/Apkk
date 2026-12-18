package kotlin.text;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
