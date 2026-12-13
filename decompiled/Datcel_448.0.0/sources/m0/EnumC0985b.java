package m0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: m0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0985b {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC0985b f14231a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC0985b f14232b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC0985b f14233c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC0985b f14234d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC0985b f14235e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ EnumC0985b[] f14236f;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC0985b EF0;

    static {
        EnumC0985b enumC0985b = new EnumC0985b("PENALTY_LOG", 0);
        EnumC0985b enumC0985b2 = new EnumC0985b("PENALTY_DEATH", 1);
        EnumC0985b enumC0985b3 = new EnumC0985b("DETECT_FRAGMENT_REUSE", 2);
        f14231a = enumC0985b3;
        EnumC0985b enumC0985b4 = new EnumC0985b("DETECT_FRAGMENT_TAG_USAGE", 3);
        f14232b = enumC0985b4;
        EnumC0985b enumC0985b5 = new EnumC0985b("DETECT_WRONG_NESTED_HIERARCHY", 4);
        f14233c = enumC0985b5;
        EnumC0985b enumC0985b6 = new EnumC0985b("DETECT_RETAIN_INSTANCE_USAGE", 5);
        f14234d = enumC0985b6;
        EnumC0985b enumC0985b7 = new EnumC0985b("DETECT_SET_USER_VISIBLE_HINT", 6);
        EnumC0985b enumC0985b8 = new EnumC0985b("DETECT_TARGET_FRAGMENT_USAGE", 7);
        EnumC0985b enumC0985b9 = new EnumC0985b("DETECT_WRONG_FRAGMENT_CONTAINER", 8);
        f14235e = enumC0985b9;
        f14236f = new EnumC0985b[]{enumC0985b, enumC0985b2, enumC0985b3, enumC0985b4, enumC0985b5, enumC0985b6, enumC0985b7, enumC0985b8, enumC0985b9};
    }

    public static EnumC0985b valueOf(String str) {
        return (EnumC0985b) Enum.valueOf(EnumC0985b.class, str);
    }

    public static EnumC0985b[] values() {
        return (EnumC0985b[]) f14236f.clone();
    }
}
