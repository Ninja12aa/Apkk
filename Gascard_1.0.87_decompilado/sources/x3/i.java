package x3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i {
    private static final /* synthetic */ i[] $VALUES;
    public static final i IDLE;
    public static final i QUEUED;
    public static final i QUEUING;
    public static final i RUNNING;

    /* JADX WARN: Type inference failed for: r0v0, types: [x3.i, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [x3.i, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [x3.i, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [x3.i, java.lang.Enum] */
    static {
        ?? r02 = new Enum("IDLE", 0);
        IDLE = r02;
        ?? r12 = new Enum("QUEUING", 1);
        QUEUING = r12;
        ?? r22 = new Enum("QUEUED", 2);
        QUEUED = r22;
        ?? r32 = new Enum("RUNNING", 3);
        RUNNING = r32;
        $VALUES = new i[]{r02, r12, r22, r32};
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) $VALUES.clone();
    }
}
