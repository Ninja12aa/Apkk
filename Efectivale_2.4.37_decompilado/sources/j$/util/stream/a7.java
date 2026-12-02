package j$.util.stream;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class a7 {
    public static final a7 DOUBLE_VALUE;
    public static final a7 INT_VALUE;
    public static final a7 LONG_VALUE;
    public static final a7 REFERENCE;

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ a7[] f12550a;

    public static a7 valueOf(String str) {
        return (a7) Enum.valueOf(a7.class, str);
    }

    public static a7[] values() {
        return (a7[]) f12550a.clone();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.stream.a7, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [j$.util.stream.a7, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v1, types: [j$.util.stream.a7, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r5v1, types: [j$.util.stream.a7, java.lang.Enum] */
    static {
        ?? r02 = new Enum("REFERENCE", 0);
        REFERENCE = r02;
        ?? r12 = new Enum("INT_VALUE", 1);
        INT_VALUE = r12;
        ?? r32 = new Enum("LONG_VALUE", 2);
        LONG_VALUE = r32;
        ?? r52 = new Enum("DOUBLE_VALUE", 3);
        DOUBLE_VALUE = r52;
        f12550a = new a7[]{r02, r12, r32, r52};
    }
}
