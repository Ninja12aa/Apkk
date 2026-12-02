package t1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class q {
    private static final /* synthetic */ q[] $VALUES;
    public static final q LOGIN_RECOVERABLE;
    public static final q OTHER;
    public static final q TRANSIENT;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, t1.q] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, t1.q] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, t1.q] */
    static {
        ?? r02 = new Enum("LOGIN_RECOVERABLE", 0);
        LOGIN_RECOVERABLE = r02;
        ?? r12 = new Enum("OTHER", 1);
        OTHER = r12;
        ?? r22 = new Enum("TRANSIENT", 2);
        TRANSIENT = r22;
        $VALUES = new q[]{r02, r12, r22};
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) $VALUES.clone();
    }
}
