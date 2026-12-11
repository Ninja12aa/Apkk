package X2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0228d {

    /* renamed from: S, reason: collision with root package name */
    public static final EnumC0228d f3794S;

    /* renamed from: T, reason: collision with root package name */
    public static final /* synthetic */ EnumC0228d[] f3795T;

    static {
        EnumC0228d enumC0228d = new EnumC0228d("DEFAULT", 0);
        f3794S = enumC0228d;
        f3795T = new EnumC0228d[]{enumC0228d, new EnumC0228d("SIGNED", 1), new EnumC0228d("FIXED", 2)};
    }

    public static EnumC0228d[] values() {
        return (EnumC0228d[]) f3795T.clone();
    }
}
