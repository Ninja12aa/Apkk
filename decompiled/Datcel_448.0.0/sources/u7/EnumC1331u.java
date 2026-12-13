package u7;

import o4.AbstractC1032b;
import q.C1124m;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: u7.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1331u {

    /* renamed from: b, reason: collision with root package name */
    public static final C1124m f16704b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC1331u[] f16705c;

    /* renamed from: a, reason: collision with root package name */
    public final int f16706a;

    static {
        EnumC1331u[] enumC1331uArr = {new EnumC1331u("ALWAYS_ALLOW", 0, 0), new EnumC1331u("COMPATIBILITY_MODE", 1, 1), new EnumC1331u("NEVER_ALLOW", 2, 2)};
        f16705c = enumC1331uArr;
        AbstractC1032b.q(enumC1331uArr);
        f16704b = new C1124m();
    }

    public EnumC1331u(String str, int i9, int i10) {
        this.f16706a = i10;
    }

    public static EnumC1331u valueOf(String str) {
        return (EnumC1331u) Enum.valueOf(EnumC1331u.class, str);
    }

    public static EnumC1331u[] values() {
        return (EnumC1331u[]) f16705c.clone();
    }
}
