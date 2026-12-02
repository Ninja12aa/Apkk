package t1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class E {
    private static final /* synthetic */ E[] $VALUES;
    public static final E DELETE;
    public static final E GET;
    public static final E POST;

    /* JADX WARN: Type inference failed for: r0v0, types: [t1.E, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [t1.E, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [t1.E, java.lang.Enum] */
    static {
        ?? r02 = new Enum("GET", 0);
        GET = r02;
        ?? r12 = new Enum("POST", 1);
        POST = r12;
        ?? r22 = new Enum("DELETE", 2);
        DELETE = r22;
        $VALUES = new E[]{r02, r12, r22};
    }

    public static E valueOf(String str) {
        return (E) Enum.valueOf(E.class, str);
    }

    public static E[] values() {
        return (E[]) $VALUES.clone();
    }
}
