package j$.util.stream;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class a8 {
    public static final a8 MAYBE_MORE;
    public static final a8 NO_MORE;
    public static final a8 UNLIMITED;

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ a8[] f12551a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.stream.a8, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [j$.util.stream.a8, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v1, types: [j$.util.stream.a8, java.lang.Enum] */
    static {
        ?? r02 = new Enum("NO_MORE", 0);
        NO_MORE = r02;
        ?? r12 = new Enum("MAYBE_MORE", 1);
        MAYBE_MORE = r12;
        ?? r32 = new Enum("UNLIMITED", 2);
        UNLIMITED = r32;
        f12551a = new a8[]{r02, r12, r32};
    }

    public static a8 valueOf(String str) {
        return (a8) Enum.valueOf(a8.class, str);
    }

    public static a8[] values() {
        return (a8[]) f12551a.clone();
    }
}
