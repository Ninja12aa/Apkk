package androidx.lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: androidx.lifecycle.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0689n {
    private static final /* synthetic */ EnumC0689n[] $VALUES;
    public static final C0687l Companion;
    public static final EnumC0689n ON_ANY;
    public static final EnumC0689n ON_CREATE;
    public static final EnumC0689n ON_DESTROY;
    public static final EnumC0689n ON_PAUSE;
    public static final EnumC0689n ON_RESUME;
    public static final EnumC0689n ON_START;
    public static final EnumC0689n ON_STOP;

    static {
        EnumC0689n enumC0689n = new EnumC0689n("ON_CREATE", 0);
        ON_CREATE = enumC0689n;
        EnumC0689n enumC0689n2 = new EnumC0689n("ON_START", 1);
        ON_START = enumC0689n2;
        EnumC0689n enumC0689n3 = new EnumC0689n("ON_RESUME", 2);
        ON_RESUME = enumC0689n3;
        EnumC0689n enumC0689n4 = new EnumC0689n("ON_PAUSE", 3);
        ON_PAUSE = enumC0689n4;
        EnumC0689n enumC0689n5 = new EnumC0689n("ON_STOP", 4);
        ON_STOP = enumC0689n5;
        EnumC0689n enumC0689n6 = new EnumC0689n("ON_DESTROY", 5);
        ON_DESTROY = enumC0689n6;
        EnumC0689n enumC0689n7 = new EnumC0689n("ON_ANY", 6);
        ON_ANY = enumC0689n7;
        $VALUES = new EnumC0689n[]{enumC0689n, enumC0689n2, enumC0689n3, enumC0689n4, enumC0689n5, enumC0689n6, enumC0689n7};
        Companion = new C0687l();
    }

    public static EnumC0689n valueOf(String str) {
        return (EnumC0689n) Enum.valueOf(EnumC0689n.class, str);
    }

    public static EnumC0689n[] values() {
        return (EnumC0689n[]) $VALUES.clone();
    }

    public final EnumC0690o a() {
        switch (AbstractC0688m.f6183a[ordinal()]) {
            case 1:
            case 2:
                return EnumC0690o.f6186U;
            case 3:
            case 4:
                return EnumC0690o.f6187V;
            case 5:
                return EnumC0690o.f6188W;
            case 6:
                return EnumC0690o.f6184S;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
