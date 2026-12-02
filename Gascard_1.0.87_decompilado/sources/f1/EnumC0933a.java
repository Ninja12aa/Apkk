package f1;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0933a {
    ARM32(0),
    ARM64(1),
    X86(2),
    X86_64(3),
    RISCV64(4),
    NONE(5);

    private final int value;

    EnumC0933a(int i6) {
        this.value = i6;
    }

    public static EnumC0933a a(int i6) {
        for (EnumC0933a enumC0933a : values()) {
            if (enumC0933a.value == i6) {
                return enumC0933a;
            }
        }
        return NONE;
    }
}
