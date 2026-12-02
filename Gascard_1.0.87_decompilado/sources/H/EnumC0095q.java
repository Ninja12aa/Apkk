package H;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: H.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0095q {
    private static final /* synthetic */ EnumC0095q[] $VALUES;
    public static final EnumC0095q ERROR;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, H.q] */
    static {
        ?? r02 = new Enum("ERROR", 0);
        ERROR = r02;
        $VALUES = new EnumC0095q[]{r02};
    }

    public static EnumC0095q valueOf(String str) {
        return (EnumC0095q) Enum.valueOf(EnumC0095q.class, str);
    }

    public static EnumC0095q[] values() {
        return (EnumC0095q[]) $VALUES.clone();
    }
}
