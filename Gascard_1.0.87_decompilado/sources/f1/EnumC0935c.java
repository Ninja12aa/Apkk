package f1;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0935c {
    GWP_ASAN(0),
    SCUDO(1);

    private final int value;

    EnumC0935c(int i6) {
        this.value = i6;
    }

    public static void a(int i6) {
        EnumC0935c[] values = values();
        int length = values.length;
        for (int i7 = 0; i7 < length && values[i7].value != i6; i7++) {
        }
    }
}
