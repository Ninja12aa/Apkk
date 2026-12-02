package O1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c {
    private static final /* synthetic */ c[] $VALUES;
    public static final c Analysis;
    public static final c AnrReport;
    public static final c CrashReport;
    public static final c CrashShield;
    public static final c ThreadCheck;
    public static final c Unknown;

    /* JADX WARN: Type inference failed for: r0v0, types: [O1.c, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [O1.c, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [O1.c, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [O1.c, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r4v2, types: [O1.c, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r5v2, types: [O1.c, java.lang.Enum] */
    static {
        ?? r02 = new Enum("Unknown", 0);
        Unknown = r02;
        ?? r12 = new Enum("Analysis", 1);
        Analysis = r12;
        ?? r22 = new Enum("AnrReport", 2);
        AnrReport = r22;
        ?? r32 = new Enum("CrashReport", 3);
        CrashReport = r32;
        ?? r42 = new Enum("CrashShield", 4);
        CrashShield = r42;
        ?? r52 = new Enum("ThreadCheck", 5);
        ThreadCheck = r52;
        $VALUES = new c[]{r02, r12, r22, r32, r42, r52};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int i6 = b.f2286a[ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 4) {
                        if (i6 != 5) {
                            return "Unknown";
                        }
                        return "ThreadCheck";
                    }
                    return "CrashShield";
                }
                return "CrashReport";
            }
            return "AnrReport";
        }
        return "Analysis";
    }
}
