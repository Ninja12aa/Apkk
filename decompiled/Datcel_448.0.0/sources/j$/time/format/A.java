package j$.time.format;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class A {
    public static final A FULL;
    public static final A FULL_STANDALONE;
    public static final A NARROW;
    public static final A NARROW_STANDALONE;
    public static final A SHORT;
    public static final A SHORT_STANDALONE;

    /* renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ A[] f13091a;

    public static A valueOf(String str) {
        return (A) Enum.valueOf(A.class, str);
    }

    public static A[] values() {
        return (A[]) f13091a.clone();
    }

    static {
        A a2 = new A("FULL", 0);
        FULL = a2;
        A a4 = new A("FULL_STANDALONE", 1);
        FULL_STANDALONE = a4;
        A a6 = new A("SHORT", 2);
        SHORT = a6;
        A a9 = new A("SHORT_STANDALONE", 3);
        SHORT_STANDALONE = a9;
        A a10 = new A("NARROW", 4);
        NARROW = a10;
        A a11 = new A("NARROW_STANDALONE", 5);
        NARROW_STANDALONE = a11;
        f13091a = new A[]{a2, a4, a6, a9, a10, a11};
    }
}
