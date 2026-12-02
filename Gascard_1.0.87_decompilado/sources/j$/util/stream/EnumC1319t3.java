package j$.util.stream;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: j$.util.stream.t3, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC1319t3 {
    public static final EnumC1319t3 OP;
    public static final EnumC1319t3 SPLITERATOR;
    public static final EnumC1319t3 STREAM;
    public static final EnumC1319t3 TERMINAL_OP;
    public static final EnumC1319t3 UPSTREAM_TERMINAL_OP;

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ EnumC1319t3[] f11275a;

    public static EnumC1319t3 valueOf(String str) {
        return (EnumC1319t3) Enum.valueOf(EnumC1319t3.class, str);
    }

    public static EnumC1319t3[] values() {
        return (EnumC1319t3[]) f11275a.clone();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, j$.util.stream.t3] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, j$.util.stream.t3] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, j$.util.stream.t3] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, j$.util.stream.t3] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, j$.util.stream.t3] */
    static {
        ?? r02 = new Enum("SPLITERATOR", 0);
        SPLITERATOR = r02;
        ?? r12 = new Enum("STREAM", 1);
        STREAM = r12;
        ?? r22 = new Enum("OP", 2);
        OP = r22;
        ?? r32 = new Enum("TERMINAL_OP", 3);
        TERMINAL_OP = r32;
        ?? r42 = new Enum("UPSTREAM_TERMINAL_OP", 4);
        UPSTREAM_TERMINAL_OP = r42;
        f11275a = new EnumC1319t3[]{r02, r12, r22, r32, r42};
    }
}
