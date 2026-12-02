package j$.util.stream;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: j$.util.stream.v3, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC1329v3 {
    public static final EnumC1329v3 DOUBLE_VALUE;
    public static final EnumC1329v3 INT_VALUE;
    public static final EnumC1329v3 LONG_VALUE;
    public static final EnumC1329v3 REFERENCE;

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ EnumC1329v3[] f11306a;

    public static EnumC1329v3 valueOf(String str) {
        return (EnumC1329v3) Enum.valueOf(EnumC1329v3.class, str);
    }

    public static EnumC1329v3[] values() {
        return (EnumC1329v3[]) f11306a.clone();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, j$.util.stream.v3] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, j$.util.stream.v3] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, j$.util.stream.v3] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, j$.util.stream.v3] */
    static {
        ?? r02 = new Enum("REFERENCE", 0);
        REFERENCE = r02;
        ?? r12 = new Enum("INT_VALUE", 1);
        INT_VALUE = r12;
        ?? r22 = new Enum("LONG_VALUE", 2);
        LONG_VALUE = r22;
        ?? r32 = new Enum("DOUBLE_VALUE", 3);
        DOUBLE_VALUE = r32;
        f11306a = new EnumC1329v3[]{r02, r12, r22, r32};
    }
}
