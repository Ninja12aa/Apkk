package u7;

import o4.AbstractC1032b;
import p7.C1073K;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: u7.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1332v {

    /* renamed from: b, reason: collision with root package name */
    public static final C1073K f16707b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC1332v f16708c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ EnumC1332v[] f16709d;

    /* renamed from: a, reason: collision with root package name */
    public final int f16710a;

    static {
        EnumC1332v enumC1332v = new EnumC1332v("ALWAYS", 0, 0);
        EnumC1332v enumC1332v2 = new EnumC1332v("IF_CONTENT_SCROLLS", 1, 1);
        EnumC1332v enumC1332v3 = new EnumC1332v("NEVER", 2, 2);
        EnumC1332v enumC1332v4 = new EnumC1332v("UNKNOWN", 3, 3);
        f16708c = enumC1332v4;
        EnumC1332v[] enumC1332vArr = {enumC1332v, enumC1332v2, enumC1332v3, enumC1332v4};
        f16709d = enumC1332vArr;
        AbstractC1032b.q(enumC1332vArr);
        f16707b = new C1073K();
    }

    public EnumC1332v(String str, int i9, int i10) {
        this.f16710a = i10;
    }

    public static EnumC1332v valueOf(String str) {
        return (EnumC1332v) Enum.valueOf(EnumC1332v.class, str);
    }

    public static EnumC1332v[] values() {
        return (EnumC1332v[]) f16709d.clone();
    }
}
