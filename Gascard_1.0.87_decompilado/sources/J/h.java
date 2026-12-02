package J;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h {
    private static final /* synthetic */ h[] $VALUES;
    public static final h IDLE;
    public static final h QUEUED;
    public static final h QUEUING;
    public static final h RUNNING;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, J.h] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, J.h] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, J.h] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, J.h] */
    static {
        ?? r02 = new Enum("IDLE", 0);
        IDLE = r02;
        ?? r12 = new Enum("QUEUING", 1);
        QUEUING = r12;
        ?? r22 = new Enum("QUEUED", 2);
        QUEUED = r22;
        ?? r32 = new Enum("RUNNING", 3);
        RUNNING = r32;
        $VALUES = new h[]{r02, r12, r22, r32};
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) $VALUES.clone();
    }
}
