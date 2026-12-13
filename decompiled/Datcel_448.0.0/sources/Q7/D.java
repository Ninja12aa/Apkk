package Q7;

import o4.AbstractC1032b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class D {

    /* renamed from: a, reason: collision with root package name */
    public static final D f5506a;

    /* renamed from: b, reason: collision with root package name */
    public static final D f5507b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ D[] f5508c;

    static {
        D d4 = new D("DEFAULT", 0);
        f5506a = d4;
        D d7 = new D("LAZY", 1);
        D d9 = new D("ATOMIC", 2);
        f5507b = d9;
        D[] dArr = {d4, d7, d9, new D("UNDISPATCHED", 3)};
        f5508c = dArr;
        AbstractC1032b.q(dArr);
    }

    public static D valueOf(String str) {
        return (D) Enum.valueOf(D.class, str);
    }

    public static D[] values() {
        return (D[]) f5508c.clone();
    }
}
