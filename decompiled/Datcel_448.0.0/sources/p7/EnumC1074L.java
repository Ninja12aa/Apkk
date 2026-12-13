package p7;

import o4.AbstractC1032b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: p7.L, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1074L {

    /* renamed from: b, reason: collision with root package name */
    public static final C1073K f15011b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC1074L f15012c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC1074L f15013d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC1074L f15014e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ EnumC1074L[] f15015f;

    /* renamed from: a, reason: collision with root package name */
    public final int f15016a;

    static {
        EnumC1074L enumC1074L = new EnumC1074L("PLATFORM_ENCODED", 0, 0);
        f15012c = enumC1074L;
        EnumC1074L enumC1074L2 = new EnumC1074L("JSON_ENCODED", 1, 1);
        f15013d = enumC1074L2;
        EnumC1074L enumC1074L3 = new EnumC1074L("UNEXPECTED_STRING", 2, 2);
        f15014e = enumC1074L3;
        EnumC1074L[] enumC1074LArr = {enumC1074L, enumC1074L2, enumC1074L3};
        f15015f = enumC1074LArr;
        AbstractC1032b.q(enumC1074LArr);
        f15011b = new C1073K();
    }

    public EnumC1074L(String str, int i9, int i10) {
        this.f15016a = i10;
    }

    public static EnumC1074L valueOf(String str) {
        return (EnumC1074L) Enum.valueOf(EnumC1074L.class, str);
    }

    public static EnumC1074L[] values() {
        return (EnumC1074L[]) f15015f.clone();
    }
}
