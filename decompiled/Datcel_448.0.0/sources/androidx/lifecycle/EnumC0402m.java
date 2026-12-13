package androidx.lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: androidx.lifecycle.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0402m {
    private static final /* synthetic */ EnumC0402m[] $VALUES;
    public static final C0400k Companion;
    public static final EnumC0402m ON_ANY;
    public static final EnumC0402m ON_CREATE;
    public static final EnumC0402m ON_DESTROY;
    public static final EnumC0402m ON_PAUSE;
    public static final EnumC0402m ON_RESUME;
    public static final EnumC0402m ON_START;
    public static final EnumC0402m ON_STOP;

    static {
        EnumC0402m enumC0402m = new EnumC0402m("ON_CREATE", 0);
        ON_CREATE = enumC0402m;
        EnumC0402m enumC0402m2 = new EnumC0402m("ON_START", 1);
        ON_START = enumC0402m2;
        EnumC0402m enumC0402m3 = new EnumC0402m("ON_RESUME", 2);
        ON_RESUME = enumC0402m3;
        EnumC0402m enumC0402m4 = new EnumC0402m("ON_PAUSE", 3);
        ON_PAUSE = enumC0402m4;
        EnumC0402m enumC0402m5 = new EnumC0402m("ON_STOP", 4);
        ON_STOP = enumC0402m5;
        EnumC0402m enumC0402m6 = new EnumC0402m("ON_DESTROY", 5);
        ON_DESTROY = enumC0402m6;
        EnumC0402m enumC0402m7 = new EnumC0402m("ON_ANY", 6);
        ON_ANY = enumC0402m7;
        $VALUES = new EnumC0402m[]{enumC0402m, enumC0402m2, enumC0402m3, enumC0402m4, enumC0402m5, enumC0402m6, enumC0402m7};
        Companion = new C0400k();
    }

    public static EnumC0402m valueOf(String str) {
        return (EnumC0402m) Enum.valueOf(EnumC0402m.class, str);
    }

    public static EnumC0402m[] values() {
        return (EnumC0402m[]) $VALUES.clone();
    }

    public final EnumC0403n a() {
        switch (AbstractC0401l.f9103a[ordinal()]) {
            case 1:
            case 2:
                return EnumC0403n.f9106c;
            case 3:
            case 4:
                return EnumC0403n.f9107d;
            case 5:
                return EnumC0403n.f9108e;
            case 6:
                return EnumC0403n.f9104a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
