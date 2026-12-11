package F4;

import X2.E2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: S, reason: collision with root package name */
    public static final /* synthetic */ e[] f1644S;

    static {
        e[] eVarArr = {new e("SYNCHRONIZED", 0), new e("PUBLICATION", 1), new e("NONE", 2)};
        f1644S = eVarArr;
        E2.a(eVarArr);
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f1644S.clone();
    }
}
