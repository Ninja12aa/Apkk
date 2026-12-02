package I1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f {
    private static final /* synthetic */ f[] $VALUES;
    public static final f OPERATION_SUCCESS;
    public static final f SERVICE_ERROR;
    public static final f SERVICE_NOT_AVAILABLE;

    /* JADX WARN: Type inference failed for: r0v0, types: [I1.f, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [I1.f, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [I1.f, java.lang.Enum] */
    static {
        ?? r02 = new Enum("OPERATION_SUCCESS", 0);
        OPERATION_SUCCESS = r02;
        ?? r12 = new Enum("SERVICE_NOT_AVAILABLE", 1);
        SERVICE_NOT_AVAILABLE = r12;
        ?? r22 = new Enum("SERVICE_ERROR", 2);
        SERVICE_ERROR = r22;
        $VALUES = new f[]{r02, r12, r22};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) $VALUES.clone();
    }
}
