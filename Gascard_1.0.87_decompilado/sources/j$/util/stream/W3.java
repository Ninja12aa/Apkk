package j$.util.stream;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class W3 {
    public static final W3 MAYBE_MORE;
    public static final W3 NO_MORE;
    public static final W3 UNLIMITED;

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ W3[] f11063a;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, j$.util.stream.W3] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, j$.util.stream.W3] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, j$.util.stream.W3] */
    static {
        ?? r02 = new Enum("NO_MORE", 0);
        NO_MORE = r02;
        ?? r12 = new Enum("MAYBE_MORE", 1);
        MAYBE_MORE = r12;
        ?? r22 = new Enum("UNLIMITED", 2);
        UNLIMITED = r22;
        f11063a = new W3[]{r02, r12, r22};
    }

    public static W3 valueOf(String str) {
        return (W3) Enum.valueOf(W3.class, str);
    }

    public static W3[] values() {
        return (W3[]) f11063a.clone();
    }
}
