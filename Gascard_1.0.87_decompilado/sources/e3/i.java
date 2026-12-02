package e3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i {
    private static final /* synthetic */ i[] $VALUES;
    public static final i CRUNCHY;
    public static final i LEGACY;
    public static final i RAW;
    public static final i TINK;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, e3.i] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, e3.i] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, e3.i] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, e3.i] */
    static {
        ?? r02 = new Enum("TINK", 0);
        TINK = r02;
        ?? r12 = new Enum("LEGACY", 1);
        LEGACY = r12;
        ?? r22 = new Enum("RAW", 2);
        RAW = r22;
        ?? r32 = new Enum("CRUNCHY", 3);
        CRUNCHY = r32;
        $VALUES = new i[]{r02, r12, r22, r32};
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) $VALUES.clone();
    }
}
