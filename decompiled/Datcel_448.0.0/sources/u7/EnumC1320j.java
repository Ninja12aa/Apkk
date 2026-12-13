package u7;

import o4.AbstractC1032b;
import p7.C1073K;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: u7.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1320j {

    /* renamed from: b, reason: collision with root package name */
    public static final C1073K f16672b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC1320j f16673c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC1320j f16674d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC1320j f16675e;

    /* renamed from: f, reason: collision with root package name */
    public static final EnumC1320j f16676f;

    /* renamed from: t, reason: collision with root package name */
    public static final EnumC1320j f16677t;

    /* renamed from: u, reason: collision with root package name */
    public static final EnumC1320j f16678u;

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ EnumC1320j[] f16679v;

    /* renamed from: a, reason: collision with root package name */
    public final int f16680a;

    static {
        EnumC1320j enumC1320j = new EnumC1320j("DEBUG", 0, 0);
        f16673c = enumC1320j;
        EnumC1320j enumC1320j2 = new EnumC1320j("ERROR", 1, 1);
        f16674d = enumC1320j2;
        EnumC1320j enumC1320j3 = new EnumC1320j("LOG", 2, 2);
        f16675e = enumC1320j3;
        EnumC1320j enumC1320j4 = new EnumC1320j("TIP", 3, 3);
        f16676f = enumC1320j4;
        EnumC1320j enumC1320j5 = new EnumC1320j("WARNING", 4, 4);
        f16677t = enumC1320j5;
        EnumC1320j enumC1320j6 = new EnumC1320j("UNKNOWN", 5, 5);
        f16678u = enumC1320j6;
        EnumC1320j[] enumC1320jArr = {enumC1320j, enumC1320j2, enumC1320j3, enumC1320j4, enumC1320j5, enumC1320j6};
        f16679v = enumC1320jArr;
        AbstractC1032b.q(enumC1320jArr);
        f16672b = new C1073K();
    }

    public EnumC1320j(String str, int i9, int i10) {
        this.f16680a = i10;
    }

    public static EnumC1320j valueOf(String str) {
        return (EnumC1320j) Enum.valueOf(EnumC1320j.class, str);
    }

    public static EnumC1320j[] values() {
        return (EnumC1320j[]) f16679v.clone();
    }
}
