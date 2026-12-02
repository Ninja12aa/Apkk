package f1;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0936d {
    UNKNOWN(0),
    USE_AFTER_FREE(1),
    DOUBLE_FREE(2),
    INVALID_FREE(3),
    BUFFER_OVERFLOW(4),
    BUFFER_UNDERFLOW(5);

    private final int value;

    EnumC0936d(int i6) {
        this.value = i6;
    }

    public static void a(int i6) {
        EnumC0936d[] values = values();
        int length = values.length;
        for (int i7 = 0; i7 < length && values[i7].value != i6; i7++) {
        }
    }
}
