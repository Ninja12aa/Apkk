package F0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e {
    private static final /* synthetic */ e[] $VALUES;
    public static final e FINISHED;
    public static final e PENDING;
    public static final e RUNNING;

    /* JADX WARN: Type inference failed for: r0v0, types: [F0.e, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [F0.e, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [F0.e, java.lang.Enum] */
    static {
        ?? r02 = new Enum("PENDING", 0);
        PENDING = r02;
        ?? r12 = new Enum("RUNNING", 1);
        RUNNING = r12;
        ?? r22 = new Enum("FINISHED", 2);
        FINISHED = r22;
        $VALUES = new e[]{r02, r12, r22};
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }
}
