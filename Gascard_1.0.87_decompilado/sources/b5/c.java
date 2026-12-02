package b5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c {
    private static final /* synthetic */ c[] $VALUES;
    public static final c CLIP_PATH;
    public static final c CLIP_RECT;
    public static final c CLIP_RRECT;
    public static final c OPACITY;
    public static final c TRANSFORM;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, b5.c] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, b5.c] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, b5.c] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, b5.c] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, b5.c] */
    static {
        ?? r02 = new Enum("CLIP_RECT", 0);
        CLIP_RECT = r02;
        ?? r12 = new Enum("CLIP_RRECT", 1);
        CLIP_RRECT = r12;
        ?? r22 = new Enum("CLIP_PATH", 2);
        CLIP_PATH = r22;
        ?? r32 = new Enum("TRANSFORM", 3);
        TRANSFORM = r32;
        ?? r42 = new Enum("OPACITY", 4);
        OPACITY = r42;
        $VALUES = new c[]{r02, r12, r22, r32, r42};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }
}
