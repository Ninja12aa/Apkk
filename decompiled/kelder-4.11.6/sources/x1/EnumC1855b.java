package x1;

import X2.E2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: x1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1855b {

    /* renamed from: T, reason: collision with root package name */
    public static final C1870q f12504T;

    /* renamed from: U, reason: collision with root package name */
    public static final EnumC1855b f12505U;

    /* renamed from: V, reason: collision with root package name */
    public static final EnumC1855b f12506V;

    /* renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ EnumC1855b[] f12507W;

    /* renamed from: S, reason: collision with root package name */
    public final int f12508S;

    static {
        EnumC1855b enumC1855b = new EnumC1855b("YUV_420", 0, 0);
        EnumC1855b enumC1855b2 = new EnumC1855b("BGRA8888", 1, 1);
        EnumC1855b enumC1855b3 = new EnumC1855b("JPEG", 2, 2);
        f12505U = enumC1855b3;
        EnumC1855b enumC1855b4 = new EnumC1855b("NV21", 3, 3);
        f12506V = enumC1855b4;
        EnumC1855b[] enumC1855bArr = {enumC1855b, enumC1855b2, enumC1855b3, enumC1855b4, new EnumC1855b("UNKNOWN", 4, 4)};
        f12507W = enumC1855bArr;
        E2.a(enumC1855bArr);
        f12504T = new C1870q();
    }

    public EnumC1855b(String str, int i5, int i6) {
        this.f12508S = i6;
    }

    public static EnumC1855b valueOf(String str) {
        return (EnumC1855b) Enum.valueOf(EnumC1855b.class, str);
    }

    public static EnumC1855b[] values() {
        return (EnumC1855b[]) f12507W.clone();
    }
}
