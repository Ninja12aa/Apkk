package j$.util.stream;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: j$.util.stream.j, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC1266j {
    public static final EnumC1266j CONCURRENT;
    public static final EnumC1266j IDENTITY_FINISH;
    public static final EnumC1266j UNORDERED;

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ EnumC1266j[] f11202a;

    public static EnumC1266j valueOf(String str) {
        return (EnumC1266j) Enum.valueOf(EnumC1266j.class, str);
    }

    public static EnumC1266j[] values() {
        return (EnumC1266j[]) f11202a.clone();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, j$.util.stream.j] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, j$.util.stream.j] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, j$.util.stream.j] */
    static {
        ?? r02 = new Enum("CONCURRENT", 0);
        CONCURRENT = r02;
        ?? r12 = new Enum("UNORDERED", 1);
        UNORDERED = r12;
        ?? r22 = new Enum("IDENTITY_FINISH", 2);
        IDENTITY_FINISH = r22;
        f11202a = new EnumC1266j[]{r02, r12, r22};
    }
}
