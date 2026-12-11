package c5;

import X2.E2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: c5.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0766u {

    /* renamed from: S, reason: collision with root package name */
    public static final EnumC0766u f6637S;

    /* renamed from: T, reason: collision with root package name */
    public static final EnumC0766u f6638T;

    /* renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ EnumC0766u[] f6639U;

    static {
        EnumC0766u enumC0766u = new EnumC0766u("DEFAULT", 0);
        f6637S = enumC0766u;
        EnumC0766u enumC0766u2 = new EnumC0766u("LAZY", 1);
        EnumC0766u enumC0766u3 = new EnumC0766u("ATOMIC", 2);
        f6638T = enumC0766u3;
        EnumC0766u[] enumC0766uArr = {enumC0766u, enumC0766u2, enumC0766u3, new EnumC0766u("UNDISPATCHED", 3)};
        f6639U = enumC0766uArr;
        E2.a(enumC0766uArr);
    }

    public static EnumC0766u valueOf(String str) {
        return (EnumC0766u) Enum.valueOf(EnumC0766u.class, str);
    }

    public static EnumC0766u[] values() {
        return (EnumC0766u[]) f6639U.clone();
    }
}
