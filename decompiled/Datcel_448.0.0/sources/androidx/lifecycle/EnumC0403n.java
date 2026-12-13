package androidx.lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: androidx.lifecycle.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0403n {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC0403n f9104a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC0403n f9105b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC0403n f9106c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC0403n f9107d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC0403n f9108e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ EnumC0403n[] f9109f;

    static {
        EnumC0403n enumC0403n = new EnumC0403n("DESTROYED", 0);
        f9104a = enumC0403n;
        EnumC0403n enumC0403n2 = new EnumC0403n("INITIALIZED", 1);
        f9105b = enumC0403n2;
        EnumC0403n enumC0403n3 = new EnumC0403n("CREATED", 2);
        f9106c = enumC0403n3;
        EnumC0403n enumC0403n4 = new EnumC0403n("STARTED", 3);
        f9107d = enumC0403n4;
        EnumC0403n enumC0403n5 = new EnumC0403n("RESUMED", 4);
        f9108e = enumC0403n5;
        f9109f = new EnumC0403n[]{enumC0403n, enumC0403n2, enumC0403n3, enumC0403n4, enumC0403n5};
    }

    public static EnumC0403n valueOf(String str) {
        return (EnumC0403n) Enum.valueOf(EnumC0403n.class, str);
    }

    public static EnumC0403n[] values() {
        return (EnumC0403n[]) f9109f.clone();
    }
}
