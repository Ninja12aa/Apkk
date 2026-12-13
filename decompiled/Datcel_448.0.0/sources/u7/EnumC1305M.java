package u7;

import o4.AbstractC1032b;
import q.C1124m;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: u7.M, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1305M {

    /* renamed from: b, reason: collision with root package name */
    public static final C1124m f16598b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC1305M f16599c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC1305M f16600d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC1305M f16601e;

    /* renamed from: f, reason: collision with root package name */
    public static final EnumC1305M f16602f;

    /* renamed from: t, reason: collision with root package name */
    public static final EnumC1305M f16603t;

    /* renamed from: u, reason: collision with root package name */
    public static final EnumC1305M f16604u;

    /* renamed from: v, reason: collision with root package name */
    public static final EnumC1305M f16605v;

    /* renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ EnumC1305M[] f16606w;

    /* renamed from: a, reason: collision with root package name */
    public final int f16607a;

    static {
        EnumC1305M enumC1305M = new EnumC1305M("DATE_INVALID", 0, 0);
        f16599c = enumC1305M;
        EnumC1305M enumC1305M2 = new EnumC1305M("EXPIRED", 1, 1);
        f16600d = enumC1305M2;
        EnumC1305M enumC1305M3 = new EnumC1305M("ID_MISMATCH", 2, 2);
        f16601e = enumC1305M3;
        EnumC1305M enumC1305M4 = new EnumC1305M("INVALID", 3, 3);
        f16602f = enumC1305M4;
        EnumC1305M enumC1305M5 = new EnumC1305M("NOT_YET_VALID", 4, 4);
        f16603t = enumC1305M5;
        EnumC1305M enumC1305M6 = new EnumC1305M("UNTRUSTED", 5, 5);
        f16604u = enumC1305M6;
        EnumC1305M enumC1305M7 = new EnumC1305M("UNKNOWN", 6, 6);
        f16605v = enumC1305M7;
        EnumC1305M[] enumC1305MArr = {enumC1305M, enumC1305M2, enumC1305M3, enumC1305M4, enumC1305M5, enumC1305M6, enumC1305M7};
        f16606w = enumC1305MArr;
        AbstractC1032b.q(enumC1305MArr);
        f16598b = new C1124m();
    }

    public EnumC1305M(String str, int i9, int i10) {
        this.f16607a = i10;
    }

    public static EnumC1305M valueOf(String str) {
        return (EnumC1305M) Enum.valueOf(EnumC1305M.class, str);
    }

    public static EnumC1305M[] values() {
        return (EnumC1305M[]) f16606w.clone();
    }
}
