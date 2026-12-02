package V4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class t {
    private static final /* synthetic */ t[] $VALUES;
    public static final t BOTH;
    public static final t LEFT;
    public static final t NONE;
    public static final t RIGHT;

    /* JADX WARN: Type inference failed for: r0v0, types: [V4.t, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [V4.t, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [V4.t, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [V4.t, java.lang.Enum] */
    static {
        ?? r02 = new Enum("NONE", 0);
        NONE = r02;
        ?? r12 = new Enum("LEFT", 1);
        LEFT = r12;
        ?? r22 = new Enum("RIGHT", 2);
        RIGHT = r22;
        ?? r32 = new Enum("BOTH", 3);
        BOTH = r32;
        $VALUES = new t[]{r02, r12, r22, r32};
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) $VALUES.clone();
    }
}
