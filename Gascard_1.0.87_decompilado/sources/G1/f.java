package G1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f {
    private static final /* synthetic */ f[] $VALUES;
    public static final f CUSTOM_APP_EVENTS;
    public static final f MOBILE_INSTALL_EVENT;

    /* JADX WARN: Type inference failed for: r0v0, types: [G1.f, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [G1.f, java.lang.Enum] */
    static {
        ?? r02 = new Enum("MOBILE_INSTALL_EVENT", 0);
        MOBILE_INSTALL_EVENT = r02;
        ?? r12 = new Enum("CUSTOM_APP_EVENTS", 1);
        CUSTOM_APP_EVENTS = r12;
        $VALUES = new f[]{r02, r12};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) $VALUES.clone();
    }
}
