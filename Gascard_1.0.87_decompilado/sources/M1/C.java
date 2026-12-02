package M1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class C {
    private static final /* synthetic */ C[] $VALUES;
    public static final C ERROR;
    public static final C LOADING;
    public static final C NOT_LOADED;
    public static final C SUCCESS;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, M1.C] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, M1.C] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, M1.C] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, M1.C] */
    static {
        ?? r02 = new Enum("NOT_LOADED", 0);
        NOT_LOADED = r02;
        ?? r12 = new Enum("LOADING", 1);
        LOADING = r12;
        ?? r22 = new Enum("SUCCESS", 2);
        SUCCESS = r22;
        ?? r32 = new Enum("ERROR", 3);
        ERROR = r32;
        $VALUES = new C[]{r02, r12, r22, r32};
    }

    public static C valueOf(String str) {
        return (C) Enum.valueOf(C.class, str);
    }

    public static C[] values() {
        return (C[]) $VALUES.clone();
    }
}
