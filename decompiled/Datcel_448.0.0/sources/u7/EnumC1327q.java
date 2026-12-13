package u7;

import o4.AbstractC1032b;
import p7.C1073K;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: u7.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1327q {

    /* renamed from: b, reason: collision with root package name */
    public static final C1073K f16693b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC1327q f16694c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC1327q f16695d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC1327q f16696e;

    /* renamed from: f, reason: collision with root package name */
    public static final EnumC1327q f16697f;

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ EnumC1327q[] f16698t;

    /* renamed from: a, reason: collision with root package name */
    public final int f16699a;

    static {
        EnumC1327q enumC1327q = new EnumC1327q("OPEN", 0, 0);
        f16694c = enumC1327q;
        EnumC1327q enumC1327q2 = new EnumC1327q("OPEN_MULTIPLE", 1, 1);
        f16695d = enumC1327q2;
        EnumC1327q enumC1327q3 = new EnumC1327q("SAVE", 2, 2);
        f16696e = enumC1327q3;
        EnumC1327q enumC1327q4 = new EnumC1327q("UNKNOWN", 3, 3);
        f16697f = enumC1327q4;
        EnumC1327q[] enumC1327qArr = {enumC1327q, enumC1327q2, enumC1327q3, enumC1327q4};
        f16698t = enumC1327qArr;
        AbstractC1032b.q(enumC1327qArr);
        f16693b = new C1073K();
    }

    public EnumC1327q(String str, int i9, int i10) {
        this.f16699a = i10;
    }

    public static EnumC1327q valueOf(String str) {
        return (EnumC1327q) Enum.valueOf(EnumC1327q.class, str);
    }

    public static EnumC1327q[] values() {
        return (EnumC1327q[]) f16698t.clone();
    }
}
