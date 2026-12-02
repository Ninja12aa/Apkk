package K3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d {
    private static final /* synthetic */ d[] $VALUES;
    public static final d BAD_CONFIG;
    public static final d OK;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, K3.d] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, K3.d] */
    static {
        ?? r02 = new Enum("OK", 0);
        OK = r02;
        ?? r12 = new Enum("BAD_CONFIG", 1);
        BAD_CONFIG = r12;
        $VALUES = new d[]{r02, r12};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }
}
