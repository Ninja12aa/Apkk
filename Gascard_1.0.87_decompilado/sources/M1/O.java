package M1;

import java.util.EnumSet;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public enum O {
    None(0),
    Enabled(1),
    RequireConfirm(2);

    private static final EnumSet<O> ALL;
    public static final N Companion = new Object();
    private final long value;

    /* JADX WARN: Type inference failed for: r0v2, types: [M1.N, java.lang.Object] */
    static {
        EnumSet<O> allOf = EnumSet.allOf(O.class);
        G5.i.e("allOf(SmartLoginOption::class.java)", allOf);
        ALL = allOf;
    }

    O(int i6) {
        this.value = r1;
    }

    public final long b() {
        return this.value;
    }
}
