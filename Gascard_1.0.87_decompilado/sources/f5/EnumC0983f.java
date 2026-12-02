package f5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f5.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0983f {
    private static final /* synthetic */ EnumC0983f[] $VALUES;
    public static final EnumC0983f DETACHED;
    public static final EnumC0983f HIDDEN;
    public static final EnumC0983f INACTIVE;
    public static final EnumC0983f PAUSED;
    public static final EnumC0983f RESUMED;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, f5.f] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, f5.f] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, f5.f] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, f5.f] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, f5.f] */
    static {
        ?? r02 = new Enum("DETACHED", 0);
        DETACHED = r02;
        ?? r12 = new Enum("RESUMED", 1);
        RESUMED = r12;
        ?? r22 = new Enum("INACTIVE", 2);
        INACTIVE = r22;
        ?? r32 = new Enum("HIDDEN", 3);
        HIDDEN = r32;
        ?? r42 = new Enum("PAUSED", 4);
        PAUSED = r42;
        $VALUES = new EnumC0983f[]{r02, r12, r22, r32, r42};
    }

    public static EnumC0983f valueOf(String str) {
        return (EnumC0983f) Enum.valueOf(EnumC0983f.class, str);
    }

    public static EnumC0983f[] values() {
        return (EnumC0983f[]) $VALUES.clone();
    }
}
