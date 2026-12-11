package x1;

import X2.E2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: x1.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1861h {

    /* renamed from: T, reason: collision with root package name */
    public static final C1870q f12529T;

    /* renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ EnumC1861h[] f12530U;

    /* renamed from: S, reason: collision with root package name */
    public final int f12531S;

    static {
        EnumC1861h[] enumC1861hArr = {new EnumC1861h("ROTATION0DEG", 0, 0), new EnumC1861h("ROTATION90DEG", 1, 1), new EnumC1861h("ROTATION180DEG", 2, 2), new EnumC1861h("ROTATION270DEG", 3, 3)};
        f12530U = enumC1861hArr;
        E2.a(enumC1861hArr);
        f12529T = new C1870q();
    }

    public EnumC1861h(String str, int i5, int i6) {
        this.f12531S = i6;
    }

    public static EnumC1861h valueOf(String str) {
        return (EnumC1861h) Enum.valueOf(EnumC1861h.class, str);
    }

    public static EnumC1861h[] values() {
        return (EnumC1861h[]) f12530U.clone();
    }
}
