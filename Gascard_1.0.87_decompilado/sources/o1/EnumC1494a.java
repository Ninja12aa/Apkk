package o1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: o1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1494a {
    private static final /* synthetic */ EnumC1494a[] $VALUES;
    public static final EnumC1494a always;
    public static final EnumC1494a denied;
    public static final EnumC1494a deniedForever;
    public static final EnumC1494a whileInUse;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, o1.a] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, o1.a] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, o1.a] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, o1.a] */
    static {
        ?? r02 = new Enum("denied", 0);
        denied = r02;
        ?? r12 = new Enum("deniedForever", 1);
        deniedForever = r12;
        ?? r22 = new Enum("whileInUse", 2);
        whileInUse = r22;
        ?? r32 = new Enum("always", 3);
        always = r32;
        $VALUES = new EnumC1494a[]{r02, r12, r22, r32};
    }

    public static EnumC1494a valueOf(String str) {
        return (EnumC1494a) Enum.valueOf(EnumC1494a.class, str);
    }

    public static EnumC1494a[] values() {
        return (EnumC1494a[]) $VALUES.clone();
    }
}
